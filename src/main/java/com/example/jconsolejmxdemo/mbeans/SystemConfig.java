package com.example.jconsolejmxdemo.mbeans;

import org.springframework.jmx.export.annotation.ManagedAttribute;
import org.springframework.jmx.export.annotation.ManagedOperation;
import org.springframework.jmx.export.annotation.ManagedResource;
import org.springframework.stereotype.Component;

@Component
@ManagedResource(objectName = "com.example.jmxdemo:type=SystemConfig", description = "Custom JMX Bean for System Config")
public class SystemConfig {

    private int threadPoolSize = 10;
    private String schemaName = "default";

    @ManagedAttribute(description = "Thread pool size")
    public int getThreadPoolSize() {
        return threadPoolSize;
    }

    @ManagedAttribute(description = "Thread pool size")
    public void setThreadPoolSize(int threadPoolSize) {
        this.threadPoolSize = threadPoolSize;
    }

    @ManagedAttribute(description = "Schema name")
    public String getSchemaName() {
        return schemaName;
    }

    @ManagedAttribute(description = "Schema name")
    public void setSchemaName(String schemaName) {
        this.schemaName = schemaName;
    }

    @ManagedOperation(description = "Reset configuration to defaults")
    public void resetConfig() {
        this.threadPoolSize = 10;
        this.schemaName = "default";
    }
}