public class PersonalPlan extends AIModel {
    private int promptsRemaining;

    public PersonalPlan(String modelName, double price, int parameterCount,
                        String contextWindow, int promptsRemaining) {

        super(modelName, price, parameterCount, contextWindow);
        this.promptsRemaining = promptsRemaining;
    }

    public int getPromptsRemaining() {
        return promptsRemaining;
    }
    
    public String purchasePrompts(int additionalPrompts) {

        if (additionalPrompts < 0) {
            return "Invalid value. Enter positive prompt amount or upgrade to Pro Plan.";
        }

        promptsRemaining += additionalPrompts;
        return "Prompts successfully added. Total prompts: " + promptsRemaining;
    }

    public String makePrompt(String promptText, int responseLength) {

        if (promptsRemaining > 0) {
            promptsRemaining--;

            return "Prompt: " + promptText +
                   "Response Length (tokens): " + responseLength +
                   "Remaining Prompts: " + promptsRemaining;
        }

        return "Monthly prompt quota reached.";
    }

    @Override
    public String display() {
        return super.display() +
               "Remaining Monthly Prompts: " + promptsRemaining;
    }
}