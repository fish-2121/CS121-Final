import java.util.*;
import java.io.*;
import java.io.Serializable;

class Enemy extends Character implements Serializable {
    public static void main(String[] args) {
        Enemy enemy = new Enemy();
        enemy.createDatabase();
    }

    public void createDatabase() {
        ArrayList<Enemy> enemies = new ArrayList<Enemy>();

        for (int i = 0; i < 10; i++) {
            enemies.add(new Enemy());
        }

        saveDatabase(enemies);
    }

    public void saveDatabase(ArrayList<Enemy> list) {
        try {
            FileOutputStream fo = new FileOutputStream("enemyDatabase.dat");
            ObjectOutputStream obOut = new ObjectOutputStream(fo);
            obOut.writeObject(list);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}