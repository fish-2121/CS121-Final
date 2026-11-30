import java.util.*;
import java.io.*;
import java.io.Serializable;

class Enemy extends Character implements Serializable {
    public Enemy() {
        name = "enemy";
        health = 5;
        healthMax = 5;
        damage = 1;
    }

    public Enemy(String name, int health, int healthMax, int damage) {
        this.name = name;
        this.health = health;
        this.healthMax = healthMax;
        this.damage = damage;
    }
}