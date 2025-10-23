package com.test.monitoreo.model;

import java.time.LocalDateTime;

public class MonitorError {
    private final int moduleId;
    private final boolean isSubmodule;
    private final String url;
    private final String errorMessage;
    private final LocalDateTime errorDate;

    public MonitorError(int moduleId, boolean isSubmodule, String url, String errorMessage) {
        this.moduleId = moduleId;
        this.isSubmodule = isSubmodule;
        this.url = url;
        this.errorMessage = errorMessage;
        this.errorDate = LocalDateTime.now();
    }

    public int getModuleId() {
        return moduleId;
    }

    public boolean isSubmodule() {
        return isSubmodule;
    }

    public String getUrl() {
        return url;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public LocalDateTime getErrorDate() {
        return errorDate;
    }
}