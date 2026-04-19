package arena.engine.weather;

import arena.entities.Combatant;
import arena.engine.BattleEngine;
import java.util.List;

public class AcidRainWeather implements WeatherStrategy {
    @Override
    public void applyEffect(List<Combatant> combatants, BattleEngine engine) {
        boolean effectTriggered = false;
        for (Combatant c : combatants) { // Loop through all and decrease their HP
            if (!c.isDefeated()) {
                c.takeDamage(3);
                effectTriggered = true;
            }
        }
        if (effectTriggered) {
            engine.logMessage("The acid rain sizzles! Everyone takes 3 damage.");
        }
    }

    @Override
    public String getName() {
        return "Acid Rain";
    }
}
