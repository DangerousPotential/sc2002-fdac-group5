package arena.entities;

import static arena.support.TestRunner.*;

import arena.actions.Action;
import arena.actions.BasicAttackAction;
import arena.support.TestRunner;

import java.util.List;

public class EnemyTest {

    public static void runAll(TestRunner r) {
        r.run("goblinStats", () -> {
            Goblin g = new Goblin();
            assertEquals("Goblin", g.getName());
            assertEquals(55, g.getHp());
            assertEquals(55, g.getMaxHp());
            assertEquals(35, g.getAttack());
            assertEquals(15, g.getDefense());
            assertEquals(25, g.getSpeed());
        });

        r.run("wolfStats", () -> {
            Wolf w = new Wolf();
            assertEquals("Wolf", w.getName());
            assertEquals(40, w.getHp());
            assertEquals(45, w.getAttack());
            assertEquals(5, w.getDefense());
            assertEquals(35, w.getSpeed());
        });

        r.run("goblinOnlyKnowsBasicAttack", () -> {
            List<Action> actions = new Goblin().getAvailableActions();
            assertEquals(1, actions.size());
            assertTrue(actions.get(0) instanceof BasicAttackAction);
        });

        r.run("wolfOnlyKnowsBasicAttack", () -> {
            List<Action> actions = new Wolf().getAvailableActions();
            assertEquals(1, actions.size());
            assertTrue(actions.get(0) instanceof BasicAttackAction);
        });

        r.run("goblinIsACombatant", () -> {
            Combatant c = new Goblin();
            assertTrue(c instanceof Enemy);
            assertFalse(c.isDefeated());
        });
    }
}
