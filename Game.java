import java.util.*;
import java.io.*;

class Game {
  Scanner scanner = new Scanner(System.in);
  Player player;

  public static void main(String[] args) {
    // Game game = new Game();
    // game.createTempPlayer();
    // game.start();

    Game game = new Game();
    game.createDatabase();
  }

  public Game() {
    
  }

  public void createPlayer() {
    
  }

  public void createTempPlayer() {
    player = new Player("temp", 10, 10, 2, 0, false);
  }

  public void loadPlayer() {
    
  }
  
  public void savePlayer() {
    
  }
  
  public void start() {
    System.out.println("WELCOME TO MONSTER SLAYER");
    
    boolean keepGoing = true;
    while (keepGoing) {
      System.out.println(printMainMenu());

      String input = scanner.nextLine();

      if (input.equals("0")) {
        keepGoing = false;
      } else if (input.equals("1")) {
        playerMenu();
      }
    }
  }
  
  public void startFight() {
    
  }
  
  public String printMainMenu() {
    return "0) quit\n1) start game";
  }
  
  public void playerMenu() {
    boolean keepGoing = true;

    while (keepGoing) {
      System.out.println(printPlayerMenu());

      String input = scanner.nextLine();

      if (input.equals("0")) {
        keepGoing = false;
      } else if (input.equals("1")) {
        System.out.println("WIP");
      } else if (input.equals("2")) {
        System.out.println(player.status());
      } else if (input.equals("3")) {
        if (player.canHeal == true) {
          player.heal();
        } else {
          System.out.println("no healing");
        }
      } else if (input.equals("4")) {
        System.out.println("WIP");
      } else if (input.equals("5")) {
        System.out.println("WIP");
      } else {
        System.out.println("Invalid input");
      }
    }
  }

  public String printPlayerMenu() {
    return "0) save and quit\n1) continue\n2) status\n3) heal\n4) shop\n5) check monsters";
  }
  
  public String printFightingMenu() {
    return "0) run away\n1) attack\n2) block\n3) inspect monster";
  }

  public String shopMenu() {
    return "WIP";
  }

  public void createDatabase() {
        ArrayList<Enemy> enemies = new ArrayList<Enemy>();

        for (int i = 0; i < 10; i++) {
            enemies.add(new Enemy("goblin", 3, 3, 1));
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
