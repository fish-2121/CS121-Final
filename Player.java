import java.util.*;
import java.io.*;
import java.io.Serializable;

class Player extends Character implements Serializable {
    int gold;
    boolean canHeal;
    boolean isBlocking;

    ArrayList<Enemy> enemyList = new ArrayList<Enemy>();
    Enemy enemy;

    public static void main(String[] args) {
        Player player = new Player();
        player.fillEnemyList();

        for (Enemy enemy : enemyList) {
            
        }
    }

    public Player() {
        name = "name";
        health = 10;
        healthMax = 10;
        damage = 1;
        gold = 0;
        canHeal = false;
        isBlocking = false;
    }

    public Player(String name, int health, int healthMax, int damage, int gold, boolean canHeal) {
        this.name = name;
        this.health = health;
        this.healthMax = healthMax;
        this.damage = damage;
        this.gold = gold;
        this.canHeal = canHeal;
        isBlocking = false;
    }

    public int getGold() {
        return gold;
    }

    public void setGold(int gold) {
        this.gold = gold;
    }
    
    public boolean getBlocking() {
        return isBlocking;
    }
    
    public void setBlocking(boolean tf) {
        isBlocking = tf;
    }
    
    public boolean getCanHeal() {
        return canHeal;
    }
    
    public void setCanHeal(boolean tf) {
        canHeal = tf;
    }
    
    public void heal() {
        health += 5;
        if (health > healthMax) {
            health = healthMax;
        }
    }

    public String status() {
        return "name: " + name + "\nhealth: " + health + "/" + healthMax + "\ndamage: " + damage + "\ngold: " + gold + "\ncanHeal: " + canHeal;
    }

    public void fillEnemyList() {
        ArrayList<Enemy> database = new ArrayList<Enemy>();
        
        try {
            FileInputStream fIn = new FileInputStream("enemyDatabase.dat");
            ObjectInputStream obIn = new ObjectInputStream(fIn);
            database = (ArrayList<Enemy>)obIn.readObject();
            int randomNum;

            for (int i = 0; i < 5; i++) {
                randomNum = (int)(Math.random() * (database.size() + 1));
                enemyList.add(database.get(randomNum));
                database.remove(randomNum);
            }
        } catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}
