package arena.actions;

import static arena.support.TestRunner.*;

import arena.engine.BattleEngine;
import arena.engine.SpeedBasedTurnOrderStrategy;
import arena.entities.Enemy;
import arena.entities.Goblin;
import arena.entities.Player;
import arena.entities.Warrior;
import arena.support.FakeGameUI;
import arena.support.TestRunner;

import java.util.ArrayList;
import java.util.Arrays;

public class DefendActionTest {

    private static BattleEngine makeEngine(Warrior w) {
        ArrayList<Player> p = new ArrayList<>();
        p.add(w);
        ArrayList<Enemy> e = new ArrayList<>(Arrays.asList((Enemy) new Goblin()));
        return new BattleEngine(p, e, new ArrayList<Enemy>(),
                new FakeGameUI(), new SpeedBasedTurnOrderStrategy());
    }

    public static void runAll(TestRunner r) {
        r.run("defendBoostsDefenseBy10", () -> {
            Warrior w = new Warrior();
            int baseDef = w.getDefense();
            new DefendAction().execute(w, w, makeEngine(w));
            assertEquals(baseDef + 10, w.getDefense());
            assertTrue(w.hasEffect("Defend"));
        });

        r.run("defendLastsForTwoTurns", () -> {
            Warrior w = new Warrior();
            new DefendAction().execute(w, w, makeEngine(w));

            w.tickEffects();           // turn 1 -> still active
            assertTrue(w.hasEffect("Defend"));

            w.tickEffects();           // turn 2 -> expires
            assertFalse(w.hasEffect("Defend"));
            assertEquals(20, w.getDefense());
        });

        r.run("actionName", () -> {
            assertEquals("Defend", new DefendAction().getName());
        });
    }
}
