package arena.items;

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

public class SmokeBombTest {

    public static void runAll(TestRunner r) {
        r.run("applyingSmokeBombAddsEffect", () -> {
            Warrior w = new Warrior();
            ArrayList<Player> ps = new ArrayList<>();
            ps.add(w);
            ArrayList<Enemy> es = new ArrayList<>(Arrays.asList((Enemy) new Goblin()));
            BattleEngine engine = new BattleEngine(ps, es, new ArrayList<Enemy>(),
                    new FakeGameUI(), new SpeedBasedTurnOrderStrategy());

            new SmokeBomb().use(w, w, engine);
            assertTrue(w.hasEffect("SmokeBomb"));
            assertEquals(2, w.getEffect("SmokeBomb").getRemainingTurns());
        });

        r.run("name", () -> {
            assertEquals("Smoke Bomb", new SmokeBomb().getName());
        });
    }
}
