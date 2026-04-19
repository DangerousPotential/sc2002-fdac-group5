package arena.items;

import arena.actions.ArcaneBlastAction;
import arena.actions.ShieldBashAction;
import arena.entities.Combatant;
import arena.entities.Warrior;
import arena.entities.Wizard;
import arena.engine.BattleEngine;

public class PowerStone implements Item {
    @Override
    public void use(Combatant user, Combatant target, BattleEngine engine) {
        engine.logMessage(user.getName() + " activates the Power Stone! Triggering Special Skill...");
        int oldCooldown = user.getSkillCooldown();
        
        if (user instanceof Warrior) {
            new ShieldBashAction().execute(user, target, engine); // depend on 2 character
        } else if (user instanceof Wizard) {
            new ArcaneBlastAction().execute(user, target, engine);
        }
        
        // Restore cooldown since Power Stone doesn't start or change it
        user.setSkillCooldown(oldCooldown); // immediately revert to previous state
    }

    @Override
    public String getName() {
        return "Power Stone";
    }

    @Override
    public String getDescription() {
        return "Trigger Special Skill once without affecting cooldown";
    }
}
