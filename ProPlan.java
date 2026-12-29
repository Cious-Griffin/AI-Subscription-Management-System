/**
 * Write a description of class ProPlan here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */

public class ProPlan extends AIModel {
    
    private int teamSlots; // available slots for team members
    
    
    public ProPlan(String modelName, double price, int parameterCount, int contextWindow, int teamSlots) {
        super(modelName, price, parameterCount, contextWindow);
        this.teamSlots = teamSlots;
    }
    
    // getter
    public int getTeamSlots() {
        return teamSlots;
    }
    
    
    // enterPrompt for pro plan - checks context but does not reduce tokens
    public String enterPrompt(String promptText, int expectedOutputTokens) {
        
        int tokensUsed;
        
        try {
            tokensUsed = calculateTotalToken(promptText, expectedOutputTokens);
        } catch (IllegalArgumentException e) {
            return "Error: " + e.getMessage();
        }
        
        // pro plan doesn't deduct tokens - unlimited usage
        return "Prompt sent: " + promptText + "\n" +
               "Tokens used this prompt: " + tokensUsed + "\n" +
               "Pro Plan: No token deduction.";
    }
    
    
    public String addTeamMember(String memberName) {
        if (teamSlots > 0) {
            teamSlots = teamSlots - 1;
            return memberName + " added to the team. Slots left: " + teamSlots;
        } else {
            return "No team slots available. Cannot add " + memberName;
        }
    }
    
    
    public String removeTeamMember(String memberName) {
        teamSlots = teamSlots + 1;
        return memberName + " removed. Slots available: " + teamSlots;
    }
    
    
    @Override
    public String display() {
        return getModelInfo() + "\n" +
               "Plan Type: Pro Plan\n" +
               "Team Slots Available: " + teamSlots;
    }
}
