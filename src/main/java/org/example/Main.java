package org.example;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.modelcontextprotocol.server.McpServer;
import io.modelcontextprotocol.server.McpSyncServer;
import io.modelcontextprotocol.server.transport.StdioServerTransportProvider;
import io.modelcontextprotocol.spec.McpSchema;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static final EmployeeTool employeeTool = new EmployeeTool(new EmployeeService());
    public static void main(String[] args) {
        StdioServerTransportProvider transportProvider = new StdioServerTransportProvider(new ObjectMapper());
        McpSyncServer server = McpServer.sync(transportProvider)
                .serverInfo("custom-server", "0.0.1")
                .capabilities(McpSchema.ServerCapabilities.builder()
                        .tools(true)
                        .logging()
                        .build())
                .build();
        server.addTool(employeeTool.getAllEmployeesTool());

        System.out.println("Starting MCP Invoice Server ...");

        Thread shutdownHook = new Thread(() -> {
            System.out.println("Shutting down MCP Invoice Server ...");
            server.close();
        });
        Runtime.getRuntime().addShutdownHook(shutdownHook);
    }
}