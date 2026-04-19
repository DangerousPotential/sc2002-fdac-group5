package arena.engine;

import static arena.support.TestRunner.*;

import arena.entities.Combatant;
import arena.entities.Goblin;
import arena.entities.Warrior;
import arena.entities.Wolf;
import arena.support.TestRunner;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SpeedBasedTurnOrderStrategyTest {

    public static void runAll(TestRunner r) {
        r.run("fasterGoesFirst", () -> {
            Wolf wolf = new Wolf();         // SPD 35
            Warrior warr = new Warrior();   // SPD 30
            Goblin gob = new Goblin();      // SPD 25

            List<Combatant> list = new ArrayList<>(Arrays.asList(gob, warr, wolf));
            new SpeedBasedTurnOrderStrategy().sortTurnOrder(list);

            assertSame(wolf, list.get(0));
            assertSame(warr, list.get(1));
            assertSame(gob, list.get(2));
        });

        r.run("singleElementUnchanged", () -> {
            Warrior w = new Warrior();
            List<Combatant> list = new ArrayList<>();
            list.add(w);
            new SpeedBasedTurnOrderStrategy().sortTurnOrder(list);
            assertEquals(1, list.size());
            assertSame(w, list.get(0));
        });

        r.run("emptyListDoesNotThrow", () -> {
            List<Combatant> empty = new ArrayList<>();
            new SpeedBasedTurnOrderStrategy().sortTurnOrder(empty);
            assertTrue(empty.isEmpty());
        });
    }
}
