package arena.actions;

import arena.entities.Combatant;
import arena.engine.BattleEngine;

public class RestAction implements Action {
    @Override
    public void execute(Combatant source, Combatant target, BattleEngine engine) {
        engine.logMessage(source.getName() + " rests to recover HP and focus!");
        source.heal(20);
        // Decrease cooldown by 1 extra (it naturally decreases by 1 in BattleEngine)
        source.decreaseCooldown(); 
    }

    @Override
    public String getName() {
        return "Rest";
    }

    @Override
    public boolean requiresTarget() {
        return false;
    }
}
