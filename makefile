run: Game.class
	java Game

Game.class: Player.class Enemy.class
	javac -g Game.java

Player.class: Player.java Character.class
	javac -g Player.java

Enemy.class: Enemy.java Character.class
	javac -g Enemy.java

Character.class: Character.java
	javac -g Character.java

clean:
	rm *.class