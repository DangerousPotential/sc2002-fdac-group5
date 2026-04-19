package arena.actions;

import arena.effects.DefendEffect;
import arena.entities.Combatant;
import arena.engine.BattleEngine;

public class DefendAction implements Action {
    @Override
    public void execute(Combatant source, Combatant target, BattleEngine engine) {
        // Defend increases defense by 10 for current and next round (2 turns)
        source.addEffect(new DefendEffect(2));
        engine.logMessage(source.getName() + " takes a defensive stance! Defense increased by 10.");
    }

    @Override
    public String getName() {
        return "Defend";
    }
    // OCP
    @Override
    public boolean requiresTarget() {
        return false;
    }
}
