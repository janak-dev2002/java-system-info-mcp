package com.jdev.mcp;

import io.modelcontextprotocol.server.McpServerFeatures;
import io.modelcontextprotocol.spec.McpSchema;

import java.util.List;
import java.util.Map;
import java.util.Properties;

public class Tools {

    private static final SystemUtils systemUtils = new SystemUtils();

    /**
     * Tool: Get comprehensive system information
     */
    public static McpServerFeatures.SyncToolSpecification getSystemInfoTool() {

        var schema = """
            {
              "type" : "object",
              "properties" : {}
            }
            """;

        var syncToolSpecification = new McpServerFeatures.SyncToolSpecification(

                new McpSchema.Tool("get_system_info","Get comprehensive system information including OS, memory, CPU, disk, and runtime details", schema),
                (exchange, arguments) -> {
                    // Tool implementation
                    Map<String, Object> systemInfo = systemUtils.getSystemInfo();
//                    String s = formatMapToString(systemInfo);
                    McpSchema.TextContent content = new McpSchema.TextContent(formatMapToString(systemInfo));
                    return new McpSchema.CallToolResult(List.of(content), false);
                }

        );

        return syncToolSpecification;
    }



/**
 * Tool: Get Operating System information
 */
public static McpServerFeatures.SyncToolSpecification getOSInfoTool() {

    var schema = """
        {
          "type" : "object",
          "properties" : {}
        }
        """;


    return new McpServerFeatures.SyncToolSpecification(new McpSchema.Tool(
            "get_os_info",
            "Get operating system information including name, version, architecture, and user details",
            schema
    ), (exchange, arguments) -> {
        Map<String, String> osInfo = systemUtils.getOSInfo();
        McpSchema.TextContent content = new McpSchema.TextContent(formatMapToString(osInfo));
        return McpSchema.CallToolResult.builder().content(List.of(content)).build();
    });
}

    /**
     * Tool: Get Memory information
     */
    public static McpServerFeatures.SyncToolSpecification getMemoryInfoTool() {

        var schema = """
            {
              "type" : "object",
              "properties" : {}
            }
            """;

        return new McpServerFeatures.SyncToolSpecification(new McpSchema.Tool(
                "get_memory_info",
                "Get memory usage information including total, free, used, and max memory",
                schema
        ), (exchange, arguments) -> {
            Map<String, String> memInfo = systemUtils.getMemoryInfo();
            McpSchema.TextContent content = new McpSchema.TextContent(formatMapToString(memInfo));
            return McpSchema.CallToolResult.builder().content(List.of(content)).build();
        });

    }

    /**
     * Tool: Get CPU information
     */
    public static McpServerFeatures.SyncToolSpecification getCPUInfoTool() {

        var schema = """
            {
              "type" : "object",
              "properties" : {}
            }
            """;

        return new McpServerFeatures.SyncToolSpecification(new McpSchema.Tool(
                "get_cpu_info",
                "Get CPU information including available processors, system load average, and architecture",
                schema
        ), (exchange, arguments) -> {
            Map<String, String> cpuInfo = systemUtils.getCPUInfo();
            McpSchema.TextContent content = new McpSchema.TextContent(formatMapToString(cpuInfo));
            return McpSchema.CallToolResult.builder().content(List.of(content)).build();
        });
    }

    /**
     * Tool: Get Disk information
     */
    public static McpServerFeatures.SyncToolSpecification getDiskInfoTool() {

        var schema = """
            {
              "type" : "object",
              "properties" : {}
            }
            """;

        return new McpServerFeatures.SyncToolSpecification(new McpSchema.Tool(
                "get_disk_info",
                "Get disk space information for all available file system roots",
                schema
        ), (exchange, arguments) -> {
            Map<String, String> diskInfo = systemUtils.getDiskInfo();
            McpSchema.TextContent content = new McpSchema.TextContent(formatMapToString(diskInfo));
            return McpSchema.CallToolResult.builder().content(List.of(content)).build();
        });
    }

    /**
     * Tool: Get Runtime information
     */
    public static McpServerFeatures.SyncToolSpecification getRuntimeInfoTool() {

        var schema = """
            {
              "type" : "object",
              "properties" : {}
            }
            """;

        return new McpServerFeatures.SyncToolSpecification(new McpSchema.Tool(
                "get_runtime_info",
                "Get Java runtime information including JVM version, vendor, and uptime",
                schema
        ), (exchange, arguments) -> {
            Map<String, String> runtimeInfo = systemUtils.getRuntimeInfo();
            McpSchema.TextContent content = new McpSchema.TextContent(formatMapToString(runtimeInfo));
            return McpSchema.CallToolResult.builder().content(List.of(content)).build();
        });
    }

    /**
     * Tool: Get specific system property
     */
    public static McpServerFeatures.SyncToolSpecification getSystemPropertyTool() {

        var schema = """
            {
              "type" : "object",
              "properties" : {
                "key" : {
                  "type" : "string",
                  "description" : "System property key to retrieve (e.g., 'java.version', 'user.home')"
                }
              },
              "required" : ["key"]
            }
            """;

        return new McpServerFeatures.SyncToolSpecification(new McpSchema.Tool(
                "get_system_property",
                "Get a specific system property by key (e.g., 'java.version', 'user.home')",
                schema
        ), (exchange, arguments) -> {
            String key = (String) arguments.get("key");
            String value = systemUtils.getSystemProperty(key);
            String result = value != null ? key + ": " + value : "Property '" + key + "' not found";
            McpSchema.TextContent content = new McpSchema.TextContent(result);
            return McpSchema.CallToolResult.builder().content(List.of(content)).build();
        });
    }

    /**
     * Tool: Get environment variable
     */
    public static McpServerFeatures.SyncToolSpecification getEnvironmentVariableTool() {

        var schema = """
            {
              "type" : "object",
              "properties" : {
                "name" : {
                  "type" : "string",
                  "description" : "Environment variable name to retrieve (e.g., 'PATH', 'JAVA_HOME')"
                }
              },
              "required" : ["name"]
            }
            """;

        return new McpServerFeatures.SyncToolSpecification(new McpSchema.Tool(
                "get_env_variable",
                "Get an environment variable by name (e.g., 'PATH', 'JAVA_HOME')",
                schema
        ), (exchange, arguments) -> {
            String name = (String) arguments.get("name");
            String value = systemUtils.getEnvironmentVariable(name);
            String result = value != null ? name + ": " + value : "Environment variable '" + name + "' not found";
            McpSchema.TextContent content = new McpSchema.TextContent(result);
            return McpSchema.CallToolResult.builder().content(List.of(content)).build();
        });
    }

    /**
     * Tool: Get all system properties
     */
    public static McpServerFeatures.SyncToolSpecification getAllSystemPropertiesTool() {

        var schema = """
            {
              "type" : "object",
              "properties" : {}
            }
            """;

        return new McpServerFeatures.SyncToolSpecification(new McpSchema.Tool(
                "get_all_system_properties",
                "Get all system properties available in the JVM",
                schema
        ), (exchange, arguments) -> {
            Properties props = systemUtils.getAllSystemProperties();
            StringBuilder result = new StringBuilder("System Properties:\n");
            props.forEach((key, value) -> result.append(key).append(": ").append(value).append("\n"));
            McpSchema.TextContent content = new McpSchema.TextContent(result.toString());
            return McpSchema.CallToolResult.builder().content(List.of(content)).build();
        });
    }

    /**
     * Tool: Get all environment variables
     */
    public static McpServerFeatures.SyncToolSpecification getAllEnvironmentVariablesTool() {

        var schema = """
            {
              "type" : "object",
              "properties" : {}
            }
            """;

        return new McpServerFeatures.SyncToolSpecification(new McpSchema.Tool(
                "get_all_env_variables",
                "Get all environment variables available in the system",
                schema
        ), (exchange, arguments) -> {
            Map<String, String> envVars = systemUtils.getAllEnvironmentVariables();
            McpSchema.TextContent content = new McpSchema.TextContent(formatMapToString(envVars));
            return McpSchema.CallToolResult.builder().content(List.of(content)).build();
        });
    }

    /**
     * Helper method to format Map to readable string
     */
    private static String formatMapToString(Map<?, ?> map) {
        StringBuilder sb = new StringBuilder();
        map.forEach((key, value) -> {
            sb.append(key).append(": ");
            if (value instanceof Map) {
                sb.append("\n");
                ((Map<?, ?>) value).forEach((k, v) -> sb.append("  ").append(k).append(": ").append(v).append("\n"));
            } else {
                sb.append(value).append("\n");
            }
        });
        return sb.toString();
    }
}
