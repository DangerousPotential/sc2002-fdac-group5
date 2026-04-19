package arena;

import arena.actions.ArcaneBlastActionTest;
import arena.actions.BasicAttackActionTest;
import arena.actions.DefendActionTest;
import arena.actions.ShieldBashActionTest;
import arena.actions.UseItemActionTest;
import arena.effects.ArcaneBlastBuffTest;
import arena.effects.DefendEffectTest;
import arena.effects.SmokeBombEffectTest;
import arena.effects.StunEffectTest;
import arena.engine.BattleEngineTest;
import arena.engine.SpeedBasedTurnOrderStrategyTest;
import arena.entities.CombatantTest;
import arena.entities.EnemyTest;
import arena.entities.WarriorTest;
import arena.entities.WizardTest;
import arena.items.PotionTest;
import arena.items.PowerStoneTest;
import arena.items.SmokeBombTest;
import arena.support.TestRunner;

public class AllTests {

    public static void main(String[] args) {
        TestRunner r = new TestRunner();

        runClass(r, "CombatantTest",                      () -> CombatantTest.runAll(r));
        runClass(r, "WarriorTest",                        () -> WarriorTest.runAll(r));
        runClass(r, "WizardTest",                         () -> WizardTest.runAll(r));
        runClass(r, "EnemyTest",                          () -> EnemyTest.runAll(r));

        runClass(r, "BasicAttackActionTest",              () -> BasicAttackActionTest.runAll(r));
        runClass(r, "DefendActionTest",                   () -> DefendActionTest.runAll(r));
        runClass(r, "ShieldBashActionTest",               () -> ShieldBashActionTest.runAll(r));
        runClass(r, "ArcaneBlastActionTest",              () -> ArcaneBlastActionTest.runAll(r));
        runClass(r, "UseItemActionTest",                  () -> UseItemActionTest.runAll(r));

        runClass(r, "StunEffectTest",                     () -> StunEffectTest.runAll(r));
        runClass(r, "DefendEffectTest",                   () -> DefendEffectTest.runAll(r));
        runClass(r, "SmokeBombEffectTest",                () -> SmokeBombEffectTest.runAll(r));
        runClass(r, "ArcaneBlastBuffTest",                () -> ArcaneBlastBuffTest.runAll(r));

        runClass(r, "PotionTest",                         () -> PotionTest.runAll(r));
        runClass(r, "PowerStoneTest",                     () -> PowerStoneTest.runAll(r));
        runClass(r, "SmokeBombTest",                      () -> SmokeBombTest.runAll(r));

        runClass(r, "SpeedBasedTurnOrderStrategyTest",    () -> SpeedBasedTurnOrderStrategyTest.runAll(r));
        runClass(r, "BattleEngineTest",                   () -> BattleEngineTest.runAll(r));

        System.out.println("\n=====================================");
        System.out.println("Summary: " + r.passed() + " passed, " + r.failed() + " failed");
        System.out.println("=====================================");

        if (r.failed() > 0) {
            System.out.println("\nFailures:");
            for (String f : r.failures()) {
                System.out.println("  - " + f);
            }
            System.exit(1);
        }
    }

    private static void runClass(TestRunner r, String name, Runnable block) {
        r.startClass(name);
        block.run();
    }
}
