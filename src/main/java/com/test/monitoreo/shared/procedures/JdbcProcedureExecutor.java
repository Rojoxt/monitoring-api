package com.test.monitoreo.shared.procedures;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * **JdbcProcedureExecutor**
 * <p>
 * Clase utilitaria para simplificar la ejecución de procedimientos almacenados en bases de datos a través de JDBC.
 * Está diseñada para manejar procedimientos con uno o múltiples cursores de salida.
 * </p>
 * <p>
 * Utiliza {@link JdbcTemplate} y {@link SimpleJdbcCall}
 * para una configuración y ejecución de llamadas a procedimientos más sencilla.
 * Incluye un mapeador de resultados especializado que maneja tipos de datos específicos de bases de datos como Oracle.
 * </p>
 */
@Getter
@Component
@RequiredArgsConstructor
public class JdbcProcedureExecutor {

    private final JdbcTemplate jdbcTemplate;

    /**
     * **Registra y configura un procedimiento almacenado para su posterior ejecución.**
     * <p>
     * Este método inicializa un objeto {@link SimpleJdbcCall} con el nombre del catálogo y el procedimiento.
     * También registra los parámetros de salida de tipo cursor (`outParams`), lo que permite que el procedimiento
     * retorne uno o más conjuntos de resultados.
     * </p>
     * <p>
     * **Ejemplo para un solo cursor:**
     * <pre>{@code
     * SimpleJdbcCall call = executor.registerProcedure("PKG_MONITOR", "SP_GET_MONITOR_BY_EMAIL", List.of("p_resultado"));
     * }</pre>
     * </p>
     * <p>
     * **Ejemplo para múltiples cursores:**
     * <pre>{@code
     * SimpleJdbcCall call = executor.registerProcedure("PKG_MONITOR", "SP_GET_MONITOR_BY_EMAIL", List.of("p_resultado", "p_metadata"));
     * }</pre>
     * </p>
     *
     * @param catalog    El nombre del catálogo o paquete donde se encuentra el procedimiento.
     * @param procedure  El nombre del procedimiento almacenado.
     * @param outParams  Una lista de los nombres de los parámetros de salida de tipo cursor. Puede ser {@code null} o una lista vacía si no hay cursores.
     * @return Un objeto {@link SimpleJdbcCall} configurado y listo para ser ejecutado.
     */
    public SimpleJdbcCall registerProcedure(String catalog, String procedure, List<String> outParams) {
        SimpleJdbcCall call = new SimpleJdbcCall(jdbcTemplate)
                .withCatalogName(catalog)
                .withProcedureName(procedure);

        if (outParams != null) {
            outParams.forEach(out -> call.returningResultSet(out, this::mapRowToMap));
        }

        return call;
    }

    @SuppressWarnings("unchecked")
    public Map<String, List<Map<String, Object>>> execute(
            SimpleJdbcCall call,
            Map<String, ?> inParams,
            List<String> outParams
    ) {
        // 1. Ejecutar el procedimiento y obtener el mapa de resultados completo.
        // Si la ejecución falla, se lanzará una excepción aquí.
        Map<String, Object> result = (inParams == null || inParams.isEmpty())
                ? call.execute()
                : call.execute(inParams);

        // 2. Si no se especifican cursores para procesar, se retorna un mapa vacío.
        // La confirmación del éxito se basa en que no se lanzó una excepción.
        if (outParams == null || outParams.isEmpty()) {
            return new HashMap<>();
        }

        // 3. Procesar solo los cursores especificados.
        Map<String, List<Map<String, Object>>> output = new HashMap<>();

        for (String outParam : outParams) {
            Object data = result.get(outParam);
            if (data instanceof List<?> rawList && !rawList.isEmpty() && rawList.get(0) instanceof Map) {
                output.put(outParam, (List<Map<String, Object>>) rawList);
            } else {
                output.put(outParam, List.of());
            }
        }
        return output;
    }

    public Map<String, Object> mapRowToMap(ResultSet rs, int rowNum) throws SQLException {
        var metaData = rs.getMetaData();
        var row = new HashMap<String, Object>(metaData.getColumnCount());

        for (int i = 1; i <= metaData.getColumnCount(); i++) {
            String columnLabel = metaData.getColumnLabel(i);
            Object value = rs.getObject(i);

            // 🔹 TIMESTAMP a LocalDateTime
            if (value instanceof java.sql.Timestamp timestamp) {
                value = timestamp.toLocalDateTime();
            }
            // 🔹 Oracle TIMESTAMP (oracle.sql.TIMESTAMP) a LocalDateTime
            else if (value != null && value.getClass().getName().equals("oracle.sql.TIMESTAMP")) {
                try {
                    var method = value.getClass().getMethod("timestampValue");
                    Object ts = method.invoke(value);
                    value = ts instanceof java.sql.Timestamp
                            ? ((java.sql.Timestamp) ts).toLocalDateTime()
                            : ts.toString();
                } catch (Exception e) {
                    value = null;
                }
            }
            // 🔹 Oracle CLOB (java.sql.Clob) a String
            else if (value instanceof java.sql.Clob clob) {
                try {
                    int length = (int) clob.length();
                    value = clob.getSubString(1, length);
                } catch (Exception e) {
                    value = null;
                }
            }
            // 🔹 Oracle CLOB (oracle.sql.CLOB) reflection fallback
            else if (value != null && value.getClass().getName().equals("oracle.sql.CLOB")) {
                try {
                    var method = value.getClass().getMethod("getSubString", long.class, int.class);
                    long length = (long) value.getClass().getMethod("length").invoke(value);
                    value = method.invoke(value, 1L, (int) length);
                } catch (Exception e) {
                    value = null;
                }
            }

            row.put(columnLabel, value);
        }

        return row;
    }
}