package arena.entities;

import static arena.support.TestRunner.*;

import java.util.ArrayList;
import java.util.List;

import arena.actions.Action;
import arena.actions.BasicAttackAction;
import arena.effects.DefendEffect;
import arena.effects.StunEffect;
import arena.support.TestRunner;

public class CombatantTest {

    // Concrete subclass just so we can instantiate the abstract base
    static class Dummy extends Combatant {
        Dummy(int hp, int atk, int def, int spd) {
            super("dummy", hp, atk, def, spd);
        }
        @Override
        public List<Action> getAvailableActions() {
            List<Action> list = new ArrayList<>();
            list.add(new BasicAttackAction());
            return list;
        }
    }

    public static void runAll(TestRunner r) {
        r.run("initialState", () -> {
            Dummy d = new Dummy(100, 30, 10, 20);
            assertEquals(100, d.getHp());
            assertEquals(100, d.getMaxHp());
            assertEquals(30, d.getAttack());
            assertEquals(10, d.getDefense());
            assertEquals(20, d.getSpeed());
            assertFalse(d.isDefeated());
        });

        r.run("damageReducesHp", () -> {
            Dummy d = new Dummy(100, 30, 10, 20);
            d.takeDamage(25);
            assertEquals(75, d.getHp());
        });

        r.run("hpCannotGoBelowZero", () -> {
            Dummy d = new Dummy(50, 10, 5, 10);
            d.takeDamage(9999);
            assertEquals(0, d.getHp());
            assertTrue(d.isDefeated());
        });

        r.run("negativeDamageIgnored", () -> {
            Dummy d = new Dummy(80, 10, 5, 10);
            d.takeDamage(-30);
            assertEquals(80, d.getHp());
        });

        r.run("healCapsAtMaxHp", () -> {
            Dummy d = new Dummy(100, 10, 5, 10);
            d.takeDamage(40);
            d.heal(999);
            assertEquals(100, d.getHp());
        });

        r.run("healAddsHp", () -> {
            Dummy d = new Dummy(100, 10, 5, 10);
            d.takeDamage(60);
            d.heal(20);
            assertEquals(60, d.getHp());
        });

        r.run("addEffect_thenHasEffect", () -> {
            Dummy d = new Dummy(50, 10, 5, 10);
            d.addEffect(new StunEffect(2));
            assertTrue(d.hasEffect("Stun"));
            assertNotNull(d.getEffect("Stun"));
        });

        r.run("tickRemovesExpiredEffect", () -> {
            Dummy d = new Dummy(50, 10, 5, 10);
            d.addEffect(new StunEffect(1));
            d.tickEffects(); // 1 -> 0 -> removed
            assertFalse(d.hasEffect("Stun"));
        });

        r.run("tickKeepsEffectStillRunning", () -> {
            Dummy d = new Dummy(50, 10, 5, 10);
            d.addEffect(new StunEffect(2));
            d.tickEffects();
            assertTrue(d.hasEffect("Stun"));
        });

        r.run("removeEffectDirectly", () -> {
            Dummy d = new Dummy(50, 10, 5, 10);
            DefendEffect e = new DefendEffect(2);
            d.addEffect(e);
            assertEquals(15, d.getDefense()); // 5 + 10
            d.removeEffect(e);
            assertEquals(5, d.getDefense());
            assertFalse(d.hasEffect("Defend"));
        });

        r.run("cooldownTicksDown", () -> {
            Dummy d = new Dummy(50, 10, 5, 10);
            d.setSkillCooldown(2);
            d.decreaseCooldown();
            assertEquals(1, d.getSkillCooldown());
            d.decreaseCooldown();
            d.decreaseCooldown(); // should clamp
            assertEquals(0, d.getSkillCooldown());
        });

        r.run("attackDefenseMutatorsKeepBase", () -> {
            Dummy d = new Dummy(50, 10, 5, 10);
            d.setAttack(99);
            d.setDefense(42);
            assertEquals(99, d.getAttack());
            assertEquals(42, d.getDefense());
            assertEquals(10, d.getBaseAttack());
            assertEquals(5, d.getBaseDefense());
        });

        r.run("missingEffectLookupSafe", () -> {
            Dummy d = new Dummy(50, 10, 5, 10);
            assertFalse(d.hasEffect("Stun"));
            assertNull(d.getEffect("Stun"));
        });
    }
}
