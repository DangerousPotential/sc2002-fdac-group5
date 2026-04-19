package arena.effects;
import arena.entities.Combatant;

public class ArcaneBlastBuff implements StatusEffect {
    private final int attackBoost;

    public ArcaneBlastBuff(int attackBoost) {
        this.attackBoost = attackBoost;
    }

    @Override
    public void applyEffect(Combatant target) {
        target.setAttack(target.getAttack() + attackBoost);
    }

    @Override
    public void removeEffect(Combatant target) {
        // Lasts until end of level
    }

    @Override
    public void tick(Combatant target) {
        // Doesn't decay over turns, lasts until end of level
    }

    @Override
    public int getRemainingTurns() {
        return 1; // Always returns 1 so it doesn't expire with tick
    }

    @Override
    public String getName() {
        return "ArcaneBlastBuff";
    }
}
