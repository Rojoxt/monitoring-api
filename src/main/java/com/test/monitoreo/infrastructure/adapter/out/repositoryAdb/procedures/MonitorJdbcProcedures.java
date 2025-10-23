package com.test.monitoreo.infrastructure.adapter.out.repositoryAdb.procedures;

import com.test.monitoreo.infrastructure.adapter.in.web.dto.GetMonitorParam;
import com.test.monitoreo.shared.procedures.JdbcProcedureExecutor;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
@RequiredArgsConstructor
public class MonitorJdbcProcedures {
    private final JdbcProcedureExecutor executor;

    public Map<String, List<Map<String, Object>>> getMonitorByEmail(GetMonitorParam request){
        SimpleJdbcCall call = executor.registerProcedure(
                "PKG_MONITOR",
                "SP_GET_MONITOR_BY_EMAIL",
                List.of("p_resultado", "p_metadata")
        );

        Map<String, Object> params = new HashMap<>();
        params.put("p_correo", request.email());
        params.put("p_fecha_inicio", request.startDate());
        params.put("p_fecha_fin",request.endDate());
        params.put("p_page_number", request.pageNumber());
        params.put("p_page_size", request.pageSize());
        params.put("p_module_id", request.moduleId());

       return executor.execute(call, params, List.of("p_resultado", "p_metadata"));
    }
}