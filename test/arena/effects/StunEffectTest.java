package arena.effects;

import static arena.support.TestRunner.*;

import arena.entities.Goblin;
import arena.support.TestRunner;

public class StunEffectTest {

    public static void runAll(TestRunner r) {
        r.run("tickCountsDown", () -> {
            StunEffect s = new StunEffect(2);
            assertEquals(2, s.getRemainingTurns());
            s.tick(new Goblin());
            assertEquals(1, s.getRemainingTurns());
            s.tick(new Goblin());
            assertEquals(0, s.getRemainingTurns());
        });

        r.run("tickClampsAtZero", () -> {
            StunEffect s = new StunEffect(0);
            s.tick(new Goblin());
            assertEquals(0, s.getRemainingTurns());
        });

        r.run("stunDoesNotModifyStats", () -> {
            Goblin g = new Goblin();
            int atk = g.getAttack();
            int def = g.getDefense();
            StunEffect s = new StunEffect(2);
            s.applyEffect(g);
            assertEquals(atk, g.getAttack());
            assertEquals(def, g.getDefense());
            s.removeEffect(g);
            assertEquals(atk, g.getAttack());
            assertEquals(def, g.getDefense());
        });

        r.run("name", () -> {
            assertEquals("Stun", new StunEffect(2).getName());
        });
    }
}
