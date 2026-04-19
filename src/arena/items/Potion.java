package arena.items;

import arena.entities.Combatant;
import arena.engine.BattleEngine;

public class Potion implements Item {
    @Override
    public void use(Combatant user, Combatant target, BattleEngine engine) {
        user.heal(100); // logic for heal handled there...
        engine.logMessage(user.getName() + " uses a Potion and heals 100 HP! Current HP: " + user.getHp() + "/" + user.getMaxHp());
    }

    @Override
    public String getName() {
        return "Potion";
    }

    @Override
    public String getDescription() {
        return "Heal 100HP";
    }
}
