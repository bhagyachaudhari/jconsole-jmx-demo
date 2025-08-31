package com.example.jconsolejmxdemo.client;

import javax.management.MBeanServerConnection;
import javax.management.ObjectName;
import javax.management.remote.JMXConnector;
import javax.management.remote.JMXConnectorFactory;
import javax.management.remote.JMXServiceURL;

public class JmxClient {
    public static void main(String[] args) throws Exception {
        // Connect to Spring Boot app's JMX server (port must be enabled via JVM args)
        JMXServiceURL url = new JMXServiceURL(
                "service:jmx:rmi:///jndi/rmi://localhost:9090/jmxrmi");
        JMXConnector connector = JMXConnectorFactory.connect(url, null);
        MBeanServerConnection connection = connector.getMBeanServerConnection();

        ObjectName objectName = new ObjectName("com.example.jconsolejmxdemo.client:type=SystemConfig");

        // Read attribute
        Integer poolSize = (Integer) connection.getAttribute(objectName, "ThreadPoolSize");
        System.out.println("ThreadPoolSize = " + poolSize);

        // Update attribute
        connection.setAttribute(objectName,
                new javax.management.Attribute("ThreadPoolSize", 20));
        System.out.println("Updated ThreadPoolSize to 20");

        // Invoke operation
        connection.invoke(objectName, "resetConfig", null, null);
        System.out.println("resetConfig() invoked");

        // Verify reset
        Integer resetPoolSize = (Integer) connection.getAttribute(objectName, "ThreadPoolSize");
        System.out.println("After reset, ThreadPoolSize = " + resetPoolSize);

        connector.close();
    }
}

