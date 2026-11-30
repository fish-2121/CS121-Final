run: Game.class
	java Game

Game.class: Player.class
	javac -g Game.java

Player.class: Player.java Enemy.class Character.class
	javac -g Player.java

Enemy.class: Enemy.java Character.class
	javac -g Enemy.java

Character.class: Character.java
	javac -g Character.java

runPlayer: Player.class Character.class
	java Player

runEnemy: Enemy.class Character.class
	java Enemy

clean:
	rm *.class

cleanData:
	rm *.dat

cleanDatabase:
	rm enemyDatabase.dat