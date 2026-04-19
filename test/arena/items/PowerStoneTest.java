package arena.items;

import static arena.support.TestRunner.*;

import arena.engine.BattleEngine;
import arena.engine.SpeedBasedTurnOrderStrategy;
import arena.entities.Enemy;
import arena.entities.Goblin;
import arena.entities.Player;
import arena.entities.Warrior;
import arena.entities.Wizard;
import arena.entities.Wolf;
import arena.support.FakeGameUI;
import arena.support.TestRunner;

import java.util.ArrayList;
import java.util.Arrays;

public class PowerStoneTest {

    public static void runAll(TestRunner r) {
        r.run("warriorPowerStoneTriggersShieldBashWithoutCooldown", () -> {
            Warrior w = new Warrior();
            Goblin g = new Goblin();

            ArrayList<Player> ps = new ArrayList<>();
            ps.add(w);
            ArrayList<Enemy> es = new ArrayList<>(Arrays.asList((Enemy) g));
            BattleEngine engine = new BattleEngine(ps, es, new ArrayList<Enemy>(),
                    new FakeGameUI(), new SpeedBasedTurnOrderStrategy());

            new PowerStone().use(w, g, engine);

            assertEquals(30, g.getHp()); // 55 - (40-15)
            assertTrue(g.hasEffect("Stun"));
            assertEquals(0, w.getSkillCooldown());
        });

        r.run("warriorPowerStonePreservesExistingCooldown", () -> {
            Warrior w = new Warrior();
            w.setSkillCooldown(2);
            Goblin g = new Goblin();

            ArrayList<Player> ps = new ArrayList<>();
            ps.add(w);
            ArrayList<Enemy> es = new ArrayList<>(Arrays.asList((Enemy) g));
            BattleEngine engine = new BattleEngine(ps, es, new ArrayList<Enemy>(),
                    new FakeGameUI(), new SpeedBasedTurnOrderStrategy());

            new PowerStone().use(w, g, engine);
            assertEquals(2, w.getSkillCooldown());
        });

        r.run("wizardPowerStoneTriggersArcaneBlast", () -> {
            Wizard wiz = new Wizard();
            Wolf wolf = new Wolf();
            Goblin goblin = new Goblin();

            ArrayList<Player> ps = new ArrayList<>();
            ps.add(wiz);
            ArrayList<Enemy> es = new ArrayList<>(Arrays.asList((Enemy) wolf, (Enemy) goblin));
            BattleEngine engine = new BattleEngine(ps, es, new ArrayList<Enemy>(),
                    new FakeGameUI(), new SpeedBasedTurnOrderStrategy());

            new PowerStone().use(wiz, wolf, engine);

            assertTrue(wolf.isDefeated());
            assertEquals(60, wiz.getAttack());
            assertTrue(goblin.getHp() < 55);
            assertEquals(0, wiz.getSkillCooldown());
        });

        r.run("descriptionAndName", () -> {
            PowerStone ps = new PowerStone();
            assertEquals("Power Stone", ps.getName());
            assertNotNull(ps.getDescription());
        });
    }
}
