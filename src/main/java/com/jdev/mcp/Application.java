package com.jdev.mcp;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.modelcontextprotocol.server.McpServer;
import io.modelcontextprotocol.server.McpServerFeatures;
import io.modelcontextprotocol.server.McpSyncServer;
import io.modelcontextprotocol.server.transport.StdioServerTransportProvider;
import io.modelcontextprotocol.spec.McpSchema;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class Application {

    private static final Logger log = LoggerFactory.getLogger(Application.class);

    public static void main(String[] args) {

        // Stdio Server Transport (Support for SSE also available)
        var transportProvider = new StdioServerTransportProvider(new ObjectMapper());
        // Sync tool specification
        var syncToolSpecification = getSyncToolSpecification();

        // Create a server with custom configuration
        McpSyncServer syncServer = McpServer.sync(transportProvider)
                .serverInfo("system-info-mcp-server", "2.0.0")
                .capabilities(McpSchema.ServerCapabilities.builder()
                        .tools(true)
                        .logging()
                        .build())
                // Register tools, resources, and prompts
                .tools(syncToolSpecification)
                .build();


        log.info("Starting System Info MCP Server...");

    }

    private static List<McpServerFeatures.SyncToolSpecification> getSyncToolSpecification() {

        return List.of(
                Tools.getSystemInfoTool(),
                Tools.getOSInfoTool(),
                Tools.getMemoryInfoTool(),
                Tools.getCPUInfoTool(),
                Tools.getDiskInfoTool(),
                Tools.getRuntimeInfoTool(),
                Tools.getSystemPropertyTool(),
                Tools.getEnvironmentVariableTool(),
                Tools.getAllSystemPropertiesTool(),
                Tools.getAllEnvironmentVariablesTool()
        );
    }

}