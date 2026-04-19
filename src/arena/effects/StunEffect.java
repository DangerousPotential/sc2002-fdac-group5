package arena.effects;
import arena.entities.Combatant;

public class StunEffect implements StatusEffect {
    private int remainingTurns;

    public StunEffect(int turns) {
        this.remainingTurns = turns;
    }

    @Override
    public void applyEffect(Combatant target) {
        // Stun doesn't modify stats, it skips turns in the engine
    }

    @Override
    public void removeEffect(Combatant target) {
        // Nothing to revert
    }

    @Override
    public void tick(Combatant target) {
        if (remainingTurns > 0) remainingTurns--;
    }

    @Override
    public int getRemainingTurns() {
        return remainingTurns;
    }

    @Override
    public String getName() {
        return "Stun";
    }

    @Override
    public boolean canAct() {
        return false;
    }

    @Override
    public String getSkippedTurnMessage(Combatant target) {
        return target.getName() + " is STUNNED and skips their turn!";
    }
}
