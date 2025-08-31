package com.codersim.mcp.client;
import java.util.Map;

import com.codersim.mcp.server.util.JsonUtil;
import org.springframework.web.reactive.function.client.WebClient;
import io.modelcontextprotocol.client.McpClient;
import io.modelcontextprotocol.client.transport.WebFluxSseClientTransport;
import io.modelcontextprotocol.spec.McpClientTransport;
import io.modelcontextprotocol.spec.McpSchema.CallToolRequest;
import io.modelcontextprotocol.spec.McpSchema.CallToolResult;
import io.modelcontextprotocol.spec.McpSchema.ListToolsResult;

/**
 * @Author： yijun
 * @DATE: 2025/8/17 11:50
 * @Description
 */
public class SDKClient {
    /**
     * Created a main method that sets up an SSE transport pointing
     * to http://localhost:8080 where our MCP server will be running.
     * Created a client class that takes the transport as a constructor parameter.
     * @param args
     */
    public static void main(String[] args) {
//        String url = "http://localhost:8080";
        // 154.8.220.102
        String url = "http://154.8.220.102:8080";
        var transport = new WebFluxSseClientTransport(WebClient.builder()
                .baseUrl(url));
        new SDKClient(transport).run();
    }

    private final McpClientTransport transport;

    public SDKClient(McpClientTransport transport) {
        this.transport = transport;
    }

    public void run() {
        var client = McpClient.sync(this.transport).build();
        client.initialize();

        // Your client logic goes here

        // List and demonstrate tools
        ListToolsResult toolsList = client.listTools();
        System.out.println("Available Tools = " + JsonUtil.toJson(toolsList));
        // You can also ping the server to verify connection
        client.ping();

        // Call various calculator tools
        CallToolResult resultAdd = client.callTool(new CallToolRequest("add", Map.of("a", 5.0, "b", 3.0)));
        System.out.println("Add Result = " + resultAdd);

        CallToolResult resultSubtract = client.callTool(new CallToolRequest("subtract", Map.of("a", 10.0, "b", 4.0)));
        System.out.println("Subtract Result = " + resultSubtract);

        CallToolResult resultMultiply = client.callTool(new CallToolRequest("multiply", Map.of("a", 6.0, "b", 7.0)));
        System.out.println("Multiply Result = " + resultMultiply);

        CallToolResult resultDivide = client.callTool(new CallToolRequest("divide", Map.of("a", 20.0, "b", 4.0)));
        System.out.println("Divide Result = " + resultDivide);

        CallToolResult resultHelp = client.callTool(new CallToolRequest("help", Map.of()));
        System.out.println("Help = " + resultHelp);
    }
}
