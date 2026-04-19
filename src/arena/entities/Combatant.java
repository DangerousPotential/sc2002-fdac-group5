package arena.entities;

import arena.effects.StatusEffect;
import arena.actions.Action;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;

public abstract class Combatant {
    private String name;
    private int hp;
    private int maxHp;
    private int baseAttack;
    private int currentAttack;
    private int baseDefense;
    private int currentDefense;
    private int speed;
    
    private List<StatusEffect> activeEffects;
    private int skillCooldown;

    public Combatant(String name, int maxHp, int attack, int defense, int speed) {
        this.name = name;
        this.maxHp = maxHp;
        this.hp = maxHp;
        this.baseAttack = attack;
        this.currentAttack = attack;
        this.baseDefense = defense;
        this.currentDefense = defense;
        this.speed = speed;
        this.activeEffects = new ArrayList<>();
        this.skillCooldown = 0;
    }
    // Getters and Setters...
    public String getName() { return name; }
    public int getHp() { return hp; }
    public int getMaxHp() { return maxHp; }
    public int getAttack() { return currentAttack; }
    public void setAttack(int attack) { this.currentAttack = attack; }
    public int getBaseAttack() { return baseAttack; }
    public int getDefense() { return currentDefense; }
    public void setDefense(int defense) { this.currentDefense = defense; }
    public int getBaseDefense() { return baseDefense; }
    public int getSpeed() { return speed; }

    public int getSkillCooldown() { return skillCooldown; }
    public void setSkillCooldown(int cooldown) { this.skillCooldown = cooldown; }
    public void decreaseCooldown() { 
        if (skillCooldown > 0) {
            skillCooldown--; // call after turn
        }
    }

    public boolean isDefeated() {
        return hp <= 0; // easy check for death
    }

    public void takeDamage(int amount) {
        if (amount < 0) amount = 0;
        this.hp -= amount;
        if (this.hp < 0) this.hp = 0; // prevent -ve health
    }

    public void heal(int amount) {
        this.hp += amount;
        if (this.hp > maxHp) this.hp = maxHp; // prevent overheal
    }

    public void addEffect(StatusEffect effect) {
        activeEffects.add(effect);
        effect.applyEffect(this);
    }

    public void removeEffect(StatusEffect effect) {
        effect.removeEffect(this);
        activeEffects.remove(effect);
    }

    public void tickEffects() {
        Iterator<StatusEffect> iterator = activeEffects.iterator(); // loop and modify
        while (iterator.hasNext()) {
            StatusEffect effect = iterator.next();
            effect.tick(this);
            if (effect.getRemainingTurns() <= 0) {
                effect.removeEffect(this);
                iterator.remove();
            }
        }
    }
    
    public boolean hasEffect(String effectName) {
        for (StatusEffect effect : activeEffects) {
            if (effect.getName().equals(effectName)) { // check by the name (bool)
                return true;
            }
        }
        return false;
    }

    public StatusEffect getEffect(String effectName) {
        for (StatusEffect effect : activeEffects) {
            if (effect.getName().equals(effectName)) { 
                return effect;
            }
        }
        return null;
    }

    public boolean canAct() {
        for (StatusEffect effect : activeEffects) {
            if (!effect.canAct()) return false; // Stun...
        }
        return true;
    }

    public String getIncapacitatedMessage() {
        for (StatusEffect effect : activeEffects) {
            if (!effect.canAct()) return effect.getSkippedTurnMessage(this); 
        }
        return "";
    }

    public abstract List<Action> getAvailableActions();
}
