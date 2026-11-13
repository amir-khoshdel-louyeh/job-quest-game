package model.player;

import java.util.Objects;

import utils.GameBalance;
import utils.ProgressMath;
import utils.Require;

// Tracks health and energy and keeps them within limits.
// Used by model.player.Player (sole owner); read via Player/PlayerController.

final class Vitals {
    private static final int MAX_HEALTH = GameBalance.MAX_HEALTH;
    private static final int MAX_ENERGY = GameBalance.MAX_ENERGY;

    private int health = 100;
    private int energy = 100000;

    // ----- Construction -----
    Vitals() {
    }

    // ----- Getter -----
    int getHealth() {
        return health;
    }

    int getEnergy() {
        return energy;
    }

    int getHealthPercentage() {
        return ProgressMath.percent(health, MAX_HEALTH);
    }

    int getEnergyPercentage() {
        return ProgressMath.percent(energy, MAX_ENERGY);
    }

    // ----- Setter -----
    private void setHealth(int newHealth) {
        if (newHealth < 0) {
            newHealth = 0;
        }
        if (newHealth > MAX_HEALTH) {
            newHealth = MAX_HEALTH;
        }
        this.health = newHealth;
    }

    private void setEnergy(int newEnergy) {
        if (newEnergy < 0) {
            newEnergy = 0;
        }
        if (newEnergy > MAX_ENERGY) {
            newEnergy = MAX_ENERGY;
        }
        this.energy = newEnergy;
    }

    // ----- Commands -----
    boolean gainHealth(int amount) {
        Require.notNegative(amount, "amount");
        if (amount > 0) {
            setHealth(health + amount);
            return true;
        }
        return false;
    }

    boolean loseHealth(int amount) {
        Require.notNegative(amount, "amount");
        if (amount > 0) {
            setHealth(health - amount);
            return true;
        }
        return false;
    }

    boolean gainEnergy(int amount) {
        Require.notNegative(amount, "amount");
        if (amount > 0) {
            setEnergy(energy + amount);
            return true;
        }
        return false;
    }

    boolean loseEnergy(int amount) {
        Require.notNegative(amount, "amount");
        if (amount > 0) {
            setEnergy(energy - amount);
            return true;
        }
        return false;
    }

    void restoreFull() {
        setHealth(MAX_HEALTH);
        setEnergy(MAX_ENERGY);
    }

    // ----- Object overrides -----
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Vitals other = (Vitals) obj;
        return health == other.health && energy == other.energy;
    }

    @Override
    public int hashCode() {
        return Objects.hash(health, energy);
    }

    @Override
    public String toString() {
        return "Vitals [health " + health + "/" + MAX_HEALTH
                + ", energy " + energy + "/" + MAX_ENERGY + "]";
    }
}
