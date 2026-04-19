package arena.actions;
import arena.entities.Combatant;
import arena.engine.BattleEngine;
// Execute as main
public interface Action {
    void execute(Combatant source, Combatant target, BattleEngine engine);
    String getName();
    default boolean requiresTarget() { return true; }
}
