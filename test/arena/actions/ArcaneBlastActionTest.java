package arena.actions;

import static arena.support.TestRunner.*;

import arena.engine.BattleEngine;
import arena.engine.SpeedBasedTurnOrderStrategy;
import arena.entities.Enemy;
import arena.entities.Goblin;
import arena.entities.Player;
import arena.entities.Wizard;
import arena.entities.Wolf;
import arena.support.FakeGameUI;
import arena.support.TestRunner;

import java.util.ArrayList;
import java.util.Arrays;

public class ArcaneBlastActionTest {

    public static void runAll(TestRunner r) {
        r.run("hitsEveryAliveEnemyOnce", () -> {
            Wizard wiz = new Wizard();
            Goblin g1 = new Goblin();
            Goblin g2 = new Goblin();

            ArrayList<Player> ps = new ArrayList<>();
            ps.add(wiz);
            ArrayList<Enemy> es = new ArrayList<>(Arrays.asList((Enemy) g1, (Enemy) g2));
            BattleEngine engine = new BattleEngine(ps, es, new ArrayList<Enemy>(),
                    new FakeGameUI(), new SpeedBasedTurnOrderStrategy());

            new ArcaneBlastAction().execute(wiz, g1, engine);
            // Wizard ATK 50 - Goblin DEF 15 = 35
            assertEquals(20, g1.getHp());
            assertEquals(20, g2.getHp());
        });

        r.run("killingEnemyGrantsPermanentAtkBuff", () -> {
            Wizard wiz = new Wizard();
            Wolf wolf = new Wolf();       // HP 40, DEF 5
            Goblin goblin = new Goblin(); // HP 55, DEF 15

            ArrayList<Player> ps = new ArrayList<>();
            ps.add(wiz);
            ArrayList<Enemy> es = new ArrayList<>(Arrays.asList((Enemy) wolf, (Enemy) goblin));
            BattleEngine engine = new BattleEngine(ps, es, new ArrayList<Enemy>(),
                    new FakeGameUI(), new SpeedBasedTurnOrderStrategy());

            new ArcaneBlastAction().execute(wiz, wolf, engine);
            assertTrue(wolf.isDefeated());
            assertEquals(60, wiz.getAttack());
            assertTrue(wiz.hasEffect("ArcaneBlastBuff"));
        });

        r.run("putsSkillOnCooldown", () -> {
            Wizard wiz = new Wizard();
            Goblin g = new Goblin();

            ArrayList<Player> ps = new ArrayList<>();
            ps.add(wiz);
            ArrayList<Enemy> es = new ArrayList<>(Arrays.asList((Enemy) g));
            BattleEngine engine = new BattleEngine(ps, es, new ArrayList<Enemy>(),
                    new FakeGameUI(), new SpeedBasedTurnOrderStrategy());

            new ArcaneBlastAction().execute(wiz, g, engine);
            assertEquals(3, wiz.getSkillCooldown());
        });
    }
}
