package arena.items;

import arena.effects.SmokeBombEffect;
import arena.entities.Combatant;
import arena.engine.BattleEngine;

public class SmokeBomb implements Item {
    @Override
    public void use(Combatant user, Combatant target, BattleEngine engine) {
        // Active for current turn and next turn (2 turns)
        user.addEffect(new SmokeBombEffect(2));
        engine.logMessage(user.getName() + " throws a Smoke Bomb! Enemy attacks deal 0 damage for 2 turns.");
    }

    @Override
    public String getName() {
        return "Smoke Bomb";
    }

    @Override
    public String getDescription() {
        return "Enemy attacks do 0 damage this turn and next turn";
    }
}
