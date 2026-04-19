package arena.actions;

import arena.effects.StunEffect;
import arena.entities.Combatant;
import arena.entities.Enemy;
import arena.engine.BattleEngine;

public class ShieldBashAction implements Action {
    @Override
    public void execute(Combatant source, Combatant target, BattleEngine engine) {
        source.setSkillCooldown(3);
        int damage = source.getAttack() - target.getDefense();
        if (damage < 0) damage = 0;
        
        if (source instanceof Enemy && target.hasEffect("SmokeBomb")) {
            damage = 0;
            engine.logMessage(target.getName() + " is protected by Smoke Bomb! 0 damage taken.");
        }
        
        target.takeDamage(damage);
        engine.logMessage(source.getName() + " uses Shield Bash on " + target.getName() + " for " + damage + " damage!");
        
        if (!target.isDefeated()) {
            target.addEffect(new StunEffect(2));
            engine.logMessage(target.getName() + " is STUNNED for 2 turns!");
        }
    }

    @Override
    public String getName() {
        return "Shield Bash";
    }
}
