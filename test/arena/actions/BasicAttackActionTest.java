package arena.actions;

import static arena.support.TestRunner.*;

import arena.effects.SmokeBombEffect;
import arena.engine.BattleEngine;
import arena.engine.SpeedBasedTurnOrderStrategy;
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

public class BasicAttackActionTest {

    private static BattleEngine makeEngine(Warrior w, Goblin g) {
        List<Player> players = new ArrayList<>();
        players.add(w);
        List<Enemy> enemies = new ArrayList<>(Arrays.asList((Enemy) g));
        return new BattleEngine(players, enemies, new ArrayList<Enemy>(),
                new FakeGameUI(), new SpeedBasedTurnOrderStrategy());
    }

    public static void runAll(TestRunner r) {
        r.run("attackDealsAttackMinusDefense", () -> {
            Warrior w = new Warrior();
            Goblin g = new Goblin();
            BattleEngine e = makeEngine(w, g);
            new BasicAttackAction().execute(w, g, e);
            // Warrior 40 - Goblin 15 = 25
            assertEquals(30, g.getHp());
        });

        r.run("damageFloorsAtZero", () -> {
            Warrior w = new Warrior();
            Goblin g = new Goblin();
            BattleEngine e = makeEngine(w, g);
            Wolf weak = new Wolf();
            weak.setDefense(9999);
            new BasicAttackAction().execute(g, weak, e);
            assertEquals(40, weak.getHp());
        });

        r.run("enemyAttackIsNullifiedBySmokeBomb", () -> {
            Warrior w = new Warrior();
            Goblin g = new Goblin();
            BattleEngine e = makeEngine(w, g);
            w.addEffect(new SmokeBombEffect(2));
            int before = w.getHp();
            new BasicAttackAction().execute(g, w, e);
            assertEquals(before, w.getHp());
        });

        r.run("playerAttackIgnoresSmokeBombOnItself", () -> {
            Warrior w = new Warrior();
            Goblin g = new Goblin();
            BattleEngine e = makeEngine(w, g);
            w.addEffect(new SmokeBombEffect(2));
            new BasicAttackAction().execute(w, g, e);
            assertEquals(30, g.getHp());
        });

        r.run("actionNameIsBasicAttack", () -> {
            assertEquals("Basic Attack", new BasicAttackAction().getName());
        });
    }
}
