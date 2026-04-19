package arena.actions;

import static arena.support.TestRunner.*;

import arena.engine.BattleEngine;
import arena.engine.SpeedBasedTurnOrderStrategy;
import arena.entities.Enemy;
import arena.entities.Goblin;
import arena.entities.Player;
import arena.entities.Warrior;
import arena.items.Item;
import arena.items.Potion;
import arena.support.FakeGameUI;
import arena.support.TestRunner;

import java.util.ArrayList;
import java.util.Arrays;

public class UseItemActionTest {

    public static void runAll(TestRunner r) {
        r.run("itemRemovedFromInventoryAfterUse", () -> {
            Warrior w = new Warrior();
            Potion p = new Potion();
            w.addItem(p);
            assertEquals(1, w.getInventory().size());

            ArrayList<Player> ps = new ArrayList<>();
            ps.add(w);
            ArrayList<Enemy> es = new ArrayList<>(Arrays.asList((Enemy) new Goblin()));
            BattleEngine engine = new BattleEngine(ps, es, new ArrayList<Enemy>(),
                    new FakeGameUI(), new SpeedBasedTurnOrderStrategy());

            new UseItemAction(p).execute(w, w, engine);
            assertTrue(w.getInventory().isEmpty());
        });

        r.run("getItemExposesWrappedItem", () -> {
            Item i = new Potion();
            UseItemAction ua = new UseItemAction(i);
            assertSame(i, ua.getItem());
            assertTrue(ua.getName().contains(i.getName()));
        });
    }
}
