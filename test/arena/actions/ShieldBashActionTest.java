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

public class ShieldBashActionTest {

    private static BattleEngine makeEngine(Warrior w, Goblin g) {
        ArrayList<Player> ps = new ArrayList<>();
        ps.add(w);
        ArrayList<Enemy> es = new ArrayList<>(Arrays.asList((Enemy) g));
        return new BattleEngine(ps, es, new ArrayList<Enemy>(),
                new FakeGameUI(), new SpeedBasedTurnOrderStrategy());
    }

    public static void runAll(TestRunner r) {
        r.run("setsCooldownToThree", () -> {
            Warrior w = new Warrior();
            Goblin g = new Goblin();
            new ShieldBashAction().execute(w, g, makeEngine(w, g));
            assertEquals(3, w.getSkillCooldown());
        });

        r.run("dealsDamageAndStunsTarget", () -> {
            Warrior w = new Warrior();
            Goblin g = new Goblin();
            new ShieldBashAction().execute(w, g, makeEngine(w, g));
            // 40 - 15 = 25 -> 55 - 25 = 30
            assertEquals(30, g.getHp());
            assertTrue(g.hasEffect("Stun"));
        });

        r.run("noStunWhenTargetKilled", () -> {
            Warrior w = new Warrior();
            Goblin g = new Goblin();
            g.takeDamage(54); // 1 HP left
            new ShieldBashAction().execute(w, g, makeEngine(w, g));
            assertTrue(g.isDefeated());
            assertFalse(g.hasEffect("Stun"));
        });
    }
}
