/**
 * Write a description of class PersonalPlan here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */

public class PersonalPlan extends AIModel {
    
    private int availableTokens; // how many tokens the user has
    
    // constructor
    public PersonalPlan(String modelName, double price, int parameterCount, int contextWindow, int availableTokens) {
        super(modelName, price, parameterCount, contextWindow);
        this.availableTokens = availableTokens;
    }
    
    // getter
    public int getAvailableTokens() {
        return availableTokens;
    }
    
    
    // purchase method - user buys more tokens
    public String purchase(int tokenAmount) {
        if (tokenAmount < 0) {
            return "Please enter a positive value or upgrade to pro plan.";
        }
        availableTokens = availableTokens + tokenAmount;
        return "Purchased " + tokenAmount + " tokens. Total now: " + availableTokens;
    }
    
    
    // enterPrompt - uses tokens, calls parent calculateTotalToken
    public String enterPrompt(String promptText, int expectedOutputTokens) {
        
        int tokensUsed;
        
        // try to calculate tokens using parent method
        try {
            tokensUsed = calculateTotalToken(promptText, expectedOutputTokens);
        } catch (IllegalArgumentException e) {
            return "Error: " + e.getMessage();
        }
        
        // check if user has enough tokens
        if (tokensUsed > availableTokens) {
            return "Not enough tokens. You need " + tokensUsed + " but only have " + availableTokens + ". Please purchase more tokens.";
        }
        
        // deduct tokens
        availableTokens = availableTokens - tokensUsed;
        
        return "Prompt sent: " + promptText + "\n" +
               "Tokens used: " + tokensUsed + "\n" +
               "Tokens remaining: " + availableTokens;
    }
    
    
    
    // display personal plan
    @Override
    public String display() {
        return getModelInfo() + "\n" +
               "Plan Type: Personal Plan\n" +
               "Available Tokens: " + availableTokens;
    }
}
