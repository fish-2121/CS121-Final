import java.util.*;
import java.io.*;

class Game {
  Scanner scanner = new Scanner(System.in);
  Random rand = new Random();
  Player player;
  ArrayList<Enemy> enemyList = new ArrayList<Enemy>();

  public static void main(String[] args) {
    Game game = new Game();

    // game.createDatabase();
    // for (Enemy enemy : game.enemyList) {
    //   System.out.println(enemy.getName());
    // }

    game.loadDatabase();
    game.start();
  }

  public Game() {
    
  }

  public void createPlayer() {
    String nameInput;
    System.out.println("enter name for your character:");
    boolean keepGoing = true;
    while (keepGoing) {
      nameInput = scanner.nextLine();
      if (nameInput.length() < 1) {
        System.out.println("invalid input");
      } else {
        player = new Player(nameInput, 10, 10, 1, 0, false);
        keepGoing = false;
      }
    }
  }

  public void createTempPlayer() {
    player = new Player("temp", 10, 10, 2, 0, false);
  }

  public void loadPlayer() {
    try {
        FileInputStream fIn = new FileInputStream("playerSave.dat");
        ObjectInputStream obIn = new ObjectInputStream(fIn);
        player = (Player)obIn.readObject();
    } catch (Exception e){
        System.out.println(e.getMessage());
    }
  }
  
  public void savePlayer() {
    try {
        FileOutputStream fo = new FileOutputStream("playerSave.dat");
        ObjectOutputStream obOut = new ObjectOutputStream(fo);
        obOut.writeObject(player);
    } catch (Exception e) {
        System.out.println(e.getMessage());
    }
  }
  
  public void start() {
    loadDatabase();

    System.out.println("\nWELCOME TO MONSTER SLAYER");
    
    boolean keepGoing = true;
    while (keepGoing) {
      System.out.println(printMainMenu());

      String input = scanner.nextLine();

      if (input.equals("0")) {
        keepGoing = false;
      } else if (input.equals("1")) {
        try {
          File file = new File("playerSave.dat");
          if (file.createNewFile()) {
            System.out.println("creating new player");
            createPlayer();
          } else {
            loadPlayer();
          }
        } catch (Exception e) {
          System.out.println(e);
        }

        playerMenu();
      } else {
        System.out.println("Invalid input");
      }
    }
  }
  
  public boolean startFight() {
    Enemy enemy = enemyList.get(rand.nextInt(enemyList.size()));
    boolean keepGoing = true;
    boolean isAlive = true;

    while (keepGoing) {
      player.setBlocking(false);
      System.out.println(printFightingMenu());
      
      String input = scanner.nextLine();

      if (input.equals("0")) {
        int i = rand.nextInt(2);
        if (i == 0) {
          keepGoing = false;
          System.out.println("you successfully run away");
        } else {
          System.out.println("you fail to run away!");
          enemy.dealDamage(player);
        }
      } else if (input.equals("1")) {
        player.dealDamage(enemy);
        if (enemy.getHealth() <= 0) {
          keepGoing = false;
          player.setGold(player.getGold() + ((enemy.getHealthMax() + enemy.getDamage()) / 2));
        } else {
          enemy.dealDamage(player);
        }
      } else if (input.equals("2")) {
        player.setBlocking(true);
        enemy.dealDamage(player);
      } else if (input.equals("3")) {
        System.out.println(player.printStats());
      } else if (input.equals("4")) {
        System.out.println(enemy.printStats());
      } else {
        System.out.println("Invalid input");
      }

      if (player.getHealth() <= 0) {
        keepGoing = false;
        isAlive = false;
      }
    }
    return isAlive;
  }
  
  public void playerMenu() {
    boolean keepGoing = true;

    while (keepGoing) {
      System.out.println(printPlayerMenu());

      String input = scanner.nextLine();

      if (input.equals("0")) {
        savePlayer();
        keepGoing = false;
      } else if (input.equals("1")) {
        System.out.println("you are under attack!");
        if (!startFight()) {
          System.out.println("YOU DIED");
          System.out.println("WELCOME TO MONSTER SLAYER");
          keepGoing = false;
        }
      } else if (input.equals("2")) {
        System.out.println(player.printStats());
      } else if (input.equals("3")) {
        if (player.canHeal == true) {
          player.heal();
          System.out.println("you heal your wounds");
        } else {
          System.out.println("no healing");
        }
      } else if (input.equals("4")) {
        startShop();
      } else {
        System.out.println("Invalid input");
      }
    }
  }

  public void startShop() {
    int healingCost = 5;

    boolean keepGoing = true;

    System.out.println("welcome to the shop!");

    while(keepGoing) {
      System.out.println(printShopMenu());

      String input = scanner.nextLine();
      if (input.equals("0")) {
        keepGoing = false;
      } else if (input.equals("1")) {
        if (player.getGold() >= healingCost) {
          if (!player.getCanHeal()) {
            player.setCanHeal(true);
            player.setGold(player.getGold() - healingCost);
            System.out.println("you buy healing supplies for " + healingCost + " gold");
          } else {
            System.out.println("you already have that!");
          }
        } else {
          System.out.println("not enough gold!");
        }
      } else {
        System.out.println("Invalid input");
      }
    }
  }

  public String printMainMenu() {
    return "\n0) quit\n1) start game";
  }

  public String printPlayerMenu() {
    return "\n0) save and quit\n1) continue\n2) status\n3) heal\n4) shop";
  }
  
  public String printFightingMenu() {
    return "\n0) run away\n1) attack\n2) block\n3) inspect self\n4) inspect monster";
  }

  public String printShopMenu() {
    return "\n0) leave\n1) healing supplies - 5 gold\nyour gold: " + player.getGold();
  }

  public void createDatabase() {
    ArrayList<Enemy> enemies = new ArrayList<Enemy>();

    enemies.add(new Enemy("goblin", 3, 3, 2));
    enemies.add(new Enemy("slime", 5, 5, 1));
    enemies.add(new Enemy("bandit", 5, 5, 2));
    enemies.add(new Enemy("skeleton", 3, 3, 3));
    enemies.add(new Enemy("troll", 5, 5, 2));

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

  public void loadDatabase() {
    try {
        FileInputStream fIn = new FileInputStream("enemyDatabase.dat");
        ObjectInputStream obIn = new ObjectInputStream(fIn);
        enemyList = (ArrayList<Enemy>)obIn.readObject();
    } catch (Exception e){
        System.out.println(e.getMessage());
    }
  }
}