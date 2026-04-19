package arena.engine;

import static arena.support.TestRunner.*;

import arena.actions.BasicAttackAction;
import arena.actions.ShieldBashAction;
import arena.entities.Enemy;
import arena.entities.Goblin;
import arena.entities.Player;
import arena.entities.Warrior;
import arena.entities.Wolf;
import arena.support.FakeGameUI;
import arena.support.TestRunner;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BattleEngineTest {

    public static void runAll(TestRunner r) {
        r.run("warriorBeatsSingleGoblin", () -> {
            Warrior w = new Warrior();
            Goblin g = new Goblin();

            FakeGameUI ui = new FakeGameUI();
            for (int i = 0; i < 10; i++) ui.queueAction(BasicAttackAction.class);

            List<Player> players = new ArrayList<>();
            players.add(w);
            List<Enemy> enemies = new ArrayList<>(Arrays.asList((Enemy) g));
            BattleEngine engine = new BattleEngine(players, enemies,
                    new ArrayList<Enemy>(), ui, new SpeedBasedTurnOrderStrategy());

            engine.startBattle();

            assertTrue(engine.getPlayerWin());
            assertTrue(g.isDefeated());
            assertFalse(w.isDefeated());
            assertTrue(engine.getRounds() > 0);
        });

        r.run("backupEnemiesSpawnAfterInitialWaveIsDefeated", () -> {
            Warrior w = new Warrior();
            Goblin initial = new Goblin();
            Goblin backup = new Goblin();

            FakeGameUI ui = new FakeGameUI();
            for (int i = 0; i < 20; i++) ui.queueAction(BasicAttackAction.class);

            List<Player> players = new ArrayList<>();
            players.add(w);
            List<Enemy> initialList = new ArrayList<>(Arrays.asList((Enemy) initial));
            List<Enemy> backupList  = new ArrayList<>(Arrays.asList((Enemy) backup));

            BattleEngine engine = new BattleEngine(players, initialList, backupList,
                    ui, new SpeedBasedTurnOrderStrategy());

            engine.startBattle();

            assertTrue(engine.getPlayerWin());
            assertTrue(initial.isDefeated());
            assertTrue(backup.isDefeated());
            assertTrue(backupList.isEmpty());
        });

        r.run("playerLosesWhenHpReachesZero", () -> {
            Warrior w = new Warrior();
            w.takeDamage(259); // 1 HP left

            FakeGameUI ui = new FakeGameUI();
            for (int i = 0; i < 5; i++) ui.queueAction(BasicAttackAction.class);

            List<Player> players = new ArrayList<>();
            players.add(w);
            List<Enemy> enemies = new ArrayList<>(Arrays.asList(
                    (Enemy) new Wolf(), (Enemy) new Wolf()));
            BattleEngine engine = new BattleEngine(players, enemies,
                    new ArrayList<Enemy>(), ui, new SpeedBasedTurnOrderStrategy());

            engine.startBattle();

            assertFalse(engine.getPlayerWin());
            assertTrue(w.isDefeated());
        });

        r.run("stunnedCombatantSkipsTurn", () -> {
            Warrior w = new Warrior();
            Goblin g = new Goblin();

            FakeGameUI ui = new FakeGameUI();
            ui.queueAction(ShieldBashAction.class);                       // round 1
            for (int i = 0; i < 10; i++) ui.queueAction(BasicAttackAction.class);

            List<Player> players = new ArrayList<>();
            players.add(w);
            List<Enemy> enemies = new ArrayList<>(Arrays.asList((Enemy) g));
            BattleEngine engine = new BattleEngine(players, enemies,
                    new ArrayList<Enemy>(), ui, new SpeedBasedTurnOrderStrategy());

            engine.startBattle();

            assertTrue(engine.getPlayerWin());

            boolean sawSkip = false;
            for (String line : ui.log) {
                if (line.contains("STUNNED") && line.contains("skips")) {
                    sawSkip = true;
                    break;
                }
            }
            assertTrue("expected a stun-skip log line during battle", sawSkip);
        });

        r.run("aliveHelpersReturnOnlyAliveOnes", () -> {
            Warrior w = new Warrior();
            Goblin alive = new Goblin();
            Goblin dead = new Goblin();
            dead.takeDamage(999);

            List<Player> players = new ArrayList<>();
            players.add(w);
            List<Enemy> enemies = new ArrayList<>(Arrays.asList((Enemy) alive, (Enemy) dead));
            BattleEngine engine = new BattleEngine(players, enemies,
                    new ArrayList<Enemy>(), new FakeGameUI(),
                    new SpeedBasedTurnOrderStrategy());

            assertEquals(1, engine.getAliveEnemies().size());
            assertEquals(1, engine.getAlivePlayers().size());
        });
    }
}
