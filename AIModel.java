/**
 * Write a description of class AIModel here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */

public abstract class AIModel {
    
    // attributes
    private String modelName;
    private double price; // price in NPR per 1 lakh tokens
    private int parameterCount; // in billions
    private int contextWindow; // storing as int now instead of string
    
    
     // Constructor for AIModel
    public AIModel(String modelName, double price, int parameterCount, int contextWindow) {
        this.modelName = modelName;
        this.price = price;
        this.parameterCount = parameterCount;
        this.contextWindow = contextWindow;
    }
    
    // getters
    public String getModelName() {
        return modelName;
    }
    
    public double getPrice() {
        return price;
    }
    
    public int getParameterCount() {
        return parameterCount;
    }
    
    public int getContextWindow() {
        return contextWindow;
    }
    
    // calculateTotalToken method
    // it splits the prompt by spaces to count words as tokens
    public int calculateTotalToken(String promptText, int expectedOutputTokens) {
        
        // split by spaces to get rough token count
        String[] words = promptText.split(" ");
        int inputTokens = words.length;
        
        int totalTokens = inputTokens + expectedOutputTokens;
        
        // check if totalTokens goes beyond the context window limit
        if (totalTokens > contextWindow) {
            throw new IllegalArgumentException("Total tokens (" + totalTokens + ") exceeds context window (" + contextWindow + ")");
        }
        
        return totalTokens;
    }
    
    // helper method so subclasses can get the base info
    // they call this instead of super.display()
    public String getModelInfo() {
        return "Model Name: " + modelName + "\n" +
               "Price (NPR per 1L tokens): " + price + "\n" +
               "Parameters: " + parameterCount + "B\n" +
               "Context Window: " + contextWindow;
    }
    
    // abstract display - each subclass must implement this
    public abstract String display();
}
