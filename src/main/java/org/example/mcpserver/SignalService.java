package org.example.mcpserver;

import org.springframework.stereotype.Service;
import org.springframework.ai.tool.annotation.Tool;

@Service
public class SignalService {

    @Tool(description = "Get a sample signal status")
    public String getSignalStatus(String signalId) {
        return "Signal " + signalId + " is currently ACTIVE and stable.";
    }

    @Tool(description = "Send a signal to a specific destination")
    public String sendSignal(String signalId, String destination) {
        return "Signal " + signalId + " has been successfully sent to " + destination + ".";
    }
}
