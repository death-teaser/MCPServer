package org.example.mcpserver;

import org.springframework.stereotype.Service;
import org.springframework.ai.tool.annotation.Tool;

@Service
public class CalculatorService {

    @Tool(description = "Add two numbers")
    public double add(double a, double b) {
        return a + b;
    }

    @Tool(description = "Subtract b from a")
    public double subtract(double a, double b) {
        return a - b;
    }

    @Tool(description = "Multiply two numbers")
    public double multiply(double a, double b) {
        return a * b;
    }

    @Tool(description = "Divide a by b")
    public double divide(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return a / b;
    }
}
