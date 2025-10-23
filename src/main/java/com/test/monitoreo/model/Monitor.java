package com.test.monitoreo.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Monitor {
    UUID id;
    String name;
    String email;
    LocalDateTime date;
    String module;
    String urlSearch;
    boolean isAvailable;
    int moduleId;
    boolean isSubmodule;
    private MonitorError error;

    public Monitor(String name, String email, String module, boolean isAvailable, int moduleId, boolean isSubmodule, String urlSearch) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.email = email;
        this.date = LocalDateTime.now();
        this.module = module;
        this.isAvailable = isAvailable;
        this.moduleId = moduleId;
        this.isSubmodule = isSubmodule;
        this.urlSearch = urlSearch;
    }

    public boolean isSubmodule() {return isSubmodule;}

    public String getName() {return name;}

    public String getEmail() {return email;}

    public LocalDateTime getDate() {return date;}

    public String getModule() {return module;}

    public boolean isAvailable() {return isAvailable;}

    public int getModuleId() {return moduleId;}

    public MonitorError getError() {return error;}

    public void registerError(String errorMessage) {
        this.error = new MonitorError(moduleId, isSubmodule, this.urlSearch, errorMessage);
    }

    public boolean hasError() {
        return error != null;
    }

    public String getUrl() {return urlSearch;}
}