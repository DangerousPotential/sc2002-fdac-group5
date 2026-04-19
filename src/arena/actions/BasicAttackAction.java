package arena.actions;

import arena.entities.Combatant;
import arena.entities.Enemy;
import arena.engine.BattleEngine;

public class BasicAttackAction implements Action {
    @Override
    public void execute(Combatant source, Combatant target, BattleEngine engine) {
        int damage = source.getAttack() - target.getDefense();
        if (damage < 0) damage = 0; // No Negative Damage
        
        if (source instanceof Enemy && target.hasEffect("SmokeBomb")) {
            damage = 0;
            engine.logMessage(target.getName() + " is protected by Smoke Bomb! 0 damage taken.");
        }
        
        target.takeDamage(damage);
        engine.logMessage(source.getName() + " attacks " + target.getName() + " for " + damage + " damage!");
    }

    @Override
    public String getName() {
        return "Basic Attack";
    }
}
