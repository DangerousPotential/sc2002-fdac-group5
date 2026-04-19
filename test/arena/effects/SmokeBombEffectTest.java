package arena.effects;

import static arena.support.TestRunner.*;

import arena.entities.Warrior;
import arena.support.TestRunner;

public class SmokeBombEffectTest {

    public static void runAll(TestRunner r) {
        r.run("lastsForGivenTurns", () -> {
            SmokeBombEffect sb = new SmokeBombEffect(2);
            assertEquals(2, sb.getRemainingTurns());
            sb.tick(new Warrior());
            assertEquals(1, sb.getRemainingTurns());
            sb.tick(new Warrior());
            assertEquals(0, sb.getRemainingTurns());
        });

        r.run("doesNotChangeStats", () -> {
            Warrior w = new Warrior();
            int beforeDef = w.getDefense();
            int beforeAtk = w.getAttack();
            SmokeBombEffect sb = new SmokeBombEffect(2);
            sb.applyEffect(w);
            assertEquals(beforeDef, w.getDefense());
            assertEquals(beforeAtk, w.getAttack());
            sb.removeEffect(w);
            assertEquals(beforeDef, w.getDefense());
        });

        r.run("nameIsSmokeBomb", () -> {
            assertEquals("SmokeBomb", new SmokeBombEffect(1).getName());
        });
    }
}
