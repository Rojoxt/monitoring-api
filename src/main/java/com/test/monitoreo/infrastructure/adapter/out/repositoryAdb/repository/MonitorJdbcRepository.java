package com.test.monitoreo.infrastructure.adapter.out.repositoryAdb.repository;

import com.test.monitoreo.infrastructure.adapter.out.repositoryAdb.dto.MonitorDto;
import com.test.monitoreo.infrastructure.adapter.out.repositoryAdb.dto.MonitorErrorDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@RequiredArgsConstructor
@Slf4j
public class MonitorJdbcRepository {
    private final JdbcTemplate jdbcTemplate;

    @Transactional
    public int save(MonitorDto monitor) {
        String sql = """
                    INSERT INTO T_YOB_MONITOREO_USERS
                      (NOMBRE, CORREO, FECHA, MODULO, URL_BUSQUEDA, ESTADO, MODULO_ID, ES_SUBMODULO)
                    VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                """;
        int rows = jdbcTemplate.update(sql,
                monitor.name(),
                monitor.email(),
                monitor.date(),
                monitor.module(),
                monitor.url(),
                monitor.isAvailable(),
                monitor.moduleId(),
                monitor.isSubmodule()
        );
        //log.info("[MONITOR-INSERT] Filas afectadas: {}", rows);
        return rows;
    }

    @Transactional
    public int saveError(MonitorErrorDto dto) {
        String sql = """
                    INSERT INTO T_YOB_MONITOREO_ERROR_USERS
                      (ID_MODULO, IS_SUBMODULO, FECHA, ERROR, URL_BUSQUEDA)
                    VALUES (?, ?, ?, ?, ?)
                """;
        int rows = jdbcTemplate.update(sql,
                dto.moduleId(),
                dto.isSubmodule(),
                dto.date(),
                dto.errorMessage(),
                dto.url()
        );
        //log.info("[MONITOR-ERROR-INSERT] Filas afectadas: {}", rows);
        return rows;
    }
}