package arena.items;
import arena.entities.Combatant;
import arena.engine.BattleEngine;

public interface Item {
    void use(Combatant user, Combatant target, BattleEngine engine);
    String getName();
    String getDescription();
}
