import java.util.*;
import java.io.Serializable;

abstract class Character implements Serializable {
    String name;
    int health;
    int healthMax;
    int damage;

    public void dealDamage(Character target) {
        target.takeDamage(damage);
        System.out.println(name + " deals " + damage + " damage to " + target.getName());
    }

    public void takeDamage(int amount) {
        health -= amount;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getHealthMax() {
        return healthMax;
    }

    public void setHealthMax(int health) {
        healthMax = health;
    }

    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public String printStats() {
        return "name: " + name + "\nhealth: " + health + "/" + healthMax + "\ndamage: " + damage;
    }
}