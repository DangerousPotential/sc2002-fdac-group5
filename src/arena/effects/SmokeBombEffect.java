package arena.effects;
import arena.entities.Combatant;

public class SmokeBombEffect implements StatusEffect {
    private int remainingTurns;

    public SmokeBombEffect(int turns) {
        this.remainingTurns = turns;
    }

    @Override
    public void applyEffect(Combatant target) {
        // No direct stat to modify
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
        return "SmokeBomb";
    }
}
