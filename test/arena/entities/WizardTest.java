package arena.entities;

import static arena.support.TestRunner.*;

import arena.actions.*;
import arena.items.Potion;
import arena.support.TestRunner;

import java.util.List;

public class WizardTest {

    public static void runAll(TestRunner r) {
        r.run("wizardSpecStats", () -> {
            Wizard w = new Wizard();
            assertEquals("Wizard", w.getName());
            assertEquals(200, w.getMaxHp());
            assertEquals(50, w.getAttack());
            assertEquals(10, w.getDefense());
            assertEquals(20, w.getSpeed());
        });

        r.run("arcaneBlastAvailableAtStart", () -> {
            Wizard w = new Wizard();
            assertTrue(hasAction(w.getAvailableActions(), ArcaneBlastAction.class));
            assertTrue(hasAction(w.getAvailableActions(), BasicAttackAction.class));
            assertTrue(hasAction(w.getAvailableActions(), DefendAction.class));
        });

        r.run("arcaneBlastRemovedDuringCooldown", () -> {
            Wizard w = new Wizard();
            w.setSkillCooldown(2);
            assertFalse(hasAction(w.getAvailableActions(), ArcaneBlastAction.class));
        });

        r.run("itemShowsUpInActions", () -> {
            Wizard w = new Wizard();
            w.addItem(new Potion());
            assertTrue(hasAction(w.getAvailableActions(), UseItemAction.class));
        });
    }

    private static boolean hasAction(List<Action> actions, Class<?> type) {
        for (Action a : actions) {
            if (type.isInstance(a)) return true;
        }
        return false;
    }
}
