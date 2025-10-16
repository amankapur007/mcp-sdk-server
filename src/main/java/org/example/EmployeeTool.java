package org.example;

import io.modelcontextprotocol.server.McpServerFeatures;
import io.modelcontextprotocol.spec.McpSchema;

public class EmployeeTool {

    private final EmployeeService employeeService;

    public EmployeeTool(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    public McpServerFeatures.SyncToolSpecification getAllEmployeesTool(){
        return new McpServerFeatures.SyncToolSpecification(
                        new McpSchema.Tool("get-all-employee",
                                "Get all employee",
                                """
                                {
                                  "type": "object",
                                  "properties": {
                                   },
                                  "required": []
                                }
                                """
                        ),(mcpSyncServerExchange, stringObjectMap) -> {
                            Object employees = employeeService.getAllEmployees();
                    return new McpSchema.CallToolResult(employees.toString(),false);
                }

                );
    }
}
