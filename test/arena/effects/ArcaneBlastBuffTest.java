package arena.effects;

import static arena.support.TestRunner.*;

import arena.entities.Wizard;
import arena.support.TestRunner;

public class ArcaneBlastBuffTest {

    public static void runAll(TestRunner r) {
        r.run("addsAttackBonus", () -> {
            Wizard wiz = new Wizard();
            int before = wiz.getAttack();
            new ArcaneBlastBuff(10).applyEffect(wiz);
            assertEquals(before + 10, wiz.getAttack());
        });

        r.run("tickNeverExpiresBuff", () -> {
            ArcaneBlastBuff buff = new ArcaneBlastBuff(10);
            // per spec buff lasts until end of level; tick should not reduce it
            for (int i = 0; i < 100; i++) buff.tick(new Wizard());
            assertTrue(buff.getRemainingTurns() > 0);
        });

        r.run("stacksAcrossMultipleKills", () -> {
            Wizard wiz = new Wizard();
            new ArcaneBlastBuff(10).applyEffect(wiz);
            new ArcaneBlastBuff(10).applyEffect(wiz);
            assertEquals(70, wiz.getAttack());
        });

        r.run("name", () -> {
            assertEquals("ArcaneBlastBuff", new ArcaneBlastBuff(10).getName());
        });
    }
}
