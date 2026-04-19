package arena.engine.weather;

import arena.entities.Combatant;
import arena.engine.BattleEngine;
import java.util.List;

public class HealingBreezeWeather implements WeatherStrategy {
    @Override
    public void applyEffect(List<Combatant> combatants, BattleEngine engine) {
        boolean effectTriggered = false;
        for (Combatant c : combatants) {
            if (!c.isDefeated()) {
                c.heal(5); // Opposite of AcidRain (Heal More...)
                effectTriggered = true;
            }
        }
        if (effectTriggered) {
            engine.logMessage("A gentle healing breeze blows... Everyone recovers 5 HP.");
        }
    }

    @Override
    public String getName() {
        return "Healing Breeze";
    }
}
