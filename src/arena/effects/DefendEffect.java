package arena.effects;
import arena.entities.Combatant;

public class DefendEffect implements StatusEffect {
    private int remainingTurns;
    private final int defenseBoost = 10;

    public DefendEffect(int turns) {
        this.remainingTurns = turns;
    }

    @Override
    public void applyEffect(Combatant target) {
        target.setDefense(target.getDefense() + defenseBoost);
    }

    @Override
    public void removeEffect(Combatant target) {
        target.setDefense(target.getDefense() - defenseBoost);
    }

    @Override
    public void tick(Combatant target) {
        if (remainingTurns > 0) remainingTurns--; // Decrement by 1
    }

    @Override
    public int getRemainingTurns() {
        return remainingTurns;
    }

    @Override
    public String getName() {
        return "Defend";
    }
}
