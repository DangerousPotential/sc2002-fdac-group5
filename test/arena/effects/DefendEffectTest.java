package arena.effects;

import static arena.support.TestRunner.*;

import arena.entities.Warrior;
import arena.support.TestRunner;

public class DefendEffectTest {

    public static void runAll(TestRunner r) {
        r.run("applyIncreasesDefenseBy10", () -> {
            Warrior w = new Warrior();
            new DefendEffect(2).applyEffect(w);
            assertEquals(30, w.getDefense());
        });

        r.run("removeRevertsDefense", () -> {
            Warrior w = new Warrior();
            DefendEffect d = new DefendEffect(2);
            d.applyEffect(w);
            d.removeEffect(w);
            assertEquals(20, w.getDefense());
        });

        r.run("tickCountsDown", () -> {
            DefendEffect d = new DefendEffect(2);
            d.tick(new Warrior());
            assertEquals(1, d.getRemainingTurns());
            d.tick(new Warrior());
            assertEquals(0, d.getRemainingTurns());
            // should not go negative
            d.tick(new Warrior());
            assertEquals(0, d.getRemainingTurns());
        });

        r.run("name", () -> {
            assertEquals("Defend", new DefendEffect(2).getName());
        });
    }
}
