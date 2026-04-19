package arena.entities;

import static arena.support.TestRunner.*;

import java.util.List;

import arena.actions.Action;
import arena.actions.BasicAttackAction;
import arena.actions.DefendAction;
import arena.actions.ShieldBashAction;
import arena.actions.UseItemAction;
import arena.items.Potion;
import arena.items.SmokeBomb;
import arena.support.TestRunner;

public class WarriorTest {

    public static void runAll(TestRunner r) {
        r.run("warriorHasSpecStats", () -> {
            Warrior w = new Warrior();
            assertEquals("Warrior", w.getName());
            assertEquals(260, w.getMaxHp());
            assertEquals(260, w.getHp());
            assertEquals(40, w.getAttack());
            assertEquals(20, w.getDefense());
            assertEquals(30, w.getSpeed());
        });

        r.run("defaultActionsIncludeShieldBash", () -> {
            Warrior w = new Warrior();
            List<Action> actions = w.getAvailableActions();
            boolean basic = false, defend = false, bash = false;
            for (Action a : actions) {
                if (a instanceof BasicAttackAction) basic = true;
                if (a instanceof DefendAction) defend = true;
                if (a instanceof ShieldBashAction) bash = true;
            }
            assertTrue(basic);
            assertTrue(defend);
            assertTrue(bash);
        });

        r.run("shieldBashHiddenOnCooldown", () -> {
            Warrior w = new Warrior();
            w.setSkillCooldown(3);
            for (Action a : w.getAvailableActions()) {
                assertFalse(a instanceof ShieldBashAction);
            }
        });

        r.run("itemsShowUpAsUseItemActions", () -> {
            Warrior w = new Warrior();
            w.addItem(new Potion());
            w.addItem(new SmokeBomb());
            int useCount = 0;
            for (Action a : w.getAvailableActions()) {
                if (a instanceof UseItemAction) useCount++;
            }
            assertEquals(2, useCount);
        });

        r.run("inventoryCapIsTwo", () -> {
            Warrior w = new Warrior();
            w.addItem(new Potion());
            w.addItem(new Potion());
            w.addItem(new Potion()); // should be ignored
            assertEquals(2, w.getInventory().size());
        });
    }
}
