public class ProPlan extends AIModel {
    private int availableSlots;

    public ProPlan(String modelName, double price, int parameterCount,
                   String contextWindow, int availableSlots) {

        super(modelName, price, parameterCount, contextWindow);
        this.availableSlots = availableSlots;
    }

    public String addTeamMember(String memberName) {

        if (availableSlots > 0) {
            availableSlots--;
            return "Team member '" + memberName +
                   "' added successfully. Remaining slots: " + availableSlots;
        }

        return "No available slots. Upgrade required.";
    }

    public String removeTeamMember(String memberName) {

        availableSlots++;
        return "Team member '" + memberName +
               "' removed. Available slots: " + availableSlots;
    }

    @Override
    public String display() {
        return super.display() +
               "Available Team Slots: " + availableSlots;
    }
}