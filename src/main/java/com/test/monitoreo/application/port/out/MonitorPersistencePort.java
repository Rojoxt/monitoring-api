package com.test.monitoreo.application.port.out;


import com.test.monitoreo.model.Monitor;
import com.test.monitoreo.model.MonitorError;

public interface MonitorPersistencePort {
    void save(Monitor monitor);
    void saveError(MonitorError error);
}