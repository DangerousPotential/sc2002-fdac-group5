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

public class PotionTest {

    private static BattleEngine engine(Warrior w) {
        ArrayList<Player> ps = new ArrayList<>();
        ps.add(w);
        ArrayList<Enemy> es = new ArrayList<>(Arrays.asList((Enemy) new Goblin()));
        return new BattleEngine(ps, es, new ArrayList<Enemy>(),
                new FakeGameUI(), new SpeedBasedTurnOrderStrategy());
    }

    public static void runAll(TestRunner r) {
        r.run("healsExactly100", () -> {
            Warrior w = new Warrior();
            w.takeDamage(150);
            assertEquals(110, w.getHp());
            new Potion().use(w, w, engine(w));
            assertEquals(210, w.getHp());
        });

        r.run("healCapsAtMaxHp", () -> {
            Warrior w = new Warrior();
            w.takeDamage(30); // hp now 230
            new Potion().use(w, w, engine(w));
            assertEquals(260, w.getHp());
        });

        r.run("nameAndDescription", () -> {
            Potion p = new Potion();
            assertEquals("Potion", p.getName());
            assertNotNull(p.getDescription());
        });
    }
}
