package arena.actions;

import arena.effects.ArcaneBlastBuff;
import arena.entities.Combatant;
import arena.entities.Enemy;
import arena.engine.BattleEngine;
import java.util.List;

public class ArcaneBlastAction implements Action {
    @Override
    public void execute(Combatant source, Combatant selectedTarget, BattleEngine engine) {
        source.setSkillCooldown(3);
        engine.logMessage(source.getName() + " channels Arcane Blast!");
        
        List<Combatant> enemies = engine.getAliveEnemies();
        for (Combatant target : enemies) {
            int damage = source.getAttack() - target.getDefense();
            if (damage < 0) damage = 0;
            
            if (source instanceof Enemy && target.hasEffect("SmokeBomb")) {
                damage = 0;
                engine.logMessage(target.getName() + " is protected by Smoke Bomb! 0 damage taken.");
            }
            
            target.takeDamage(damage);
            engine.logMessage("Arcane Blast hits " + target.getName() + " for " + damage + " damage!");
            
            if (target.isDefeated()) {
                engine.logMessage(target.getName() + " has been defeated by Arcane Blast!");
                source.addEffect(new ArcaneBlastBuff(10));
                engine.logMessage(source.getName() + " gains +10 Attack from Arcane Blast kill!");
            }
        }
    }

    @Override
    public String getName() {
        return "Arcane Blast";
    }

    @Override
    public boolean requiresTarget() {
        return false;
    }
}
