package arena.effects;
import arena.entities.Combatant;

public interface StatusEffect {
    void applyEffect(Combatant target);
    void removeEffect(Combatant target);
    void tick(Combatant target);
    int getRemainingTurns();
    String getName();
    
    // OCP...
    default boolean canAct() { return true; }
    default String getSkippedTurnMessage(Combatant target) { return ""; }
}
