package game;

import character.Character;
import character.HarryPotter;
import character.RonWeasley;
import character.HermioneGranger;
import enemy.Enemy;
import enemy.Dementor;
import enemy.DeathEater;
import spell.ExpectoPatronum;
import spell.Expelliarmus;
import spell.WingardiumLeviosa;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GameEngine {
    
    private Scanner scanner;
    private List<Character> party;
    private int battleCount;
    
    public GameEngine() {
        scanner = new Scanner(System.in);
        party = new ArrayList<>();
        battleCount = 0;
    }
    
    public void startGame() {
        printTitle();
        initializeParty();
        presentCharacters();
        
        System.out.println("\n📜 La aventura comienza...");
        esperarEnter();
        
        printScenario("BATALLA 1: ENCUENTRO CON DEMENTORES");
        System.out.println("¡Dementores aparecen en el bosque prohibido!");
        List<Enemy> dementors = new ArrayList<>();
        dementors.add(new Dementor());
        dementors.add(new Dementor());
        
        if (!battle(dementors)) {
            gameOver();
            return;
        }
        
        healParty(30);
        esperarEnter();
        
        printScenario("BATALLA 2: EMBOSCADA DE MORTÍFAGOS");
        System.out.println("¡Mortífagos bloquean el camino!");
        List<Enemy> deathEaters = new ArrayList<>();
        deathEaters.add(new DeathEater());
        deathEaters.add(new DeathEater());
        
        if (!battle(deathEaters)) {
            gameOver();
            return;
        }
        
        healParty(30);
        esperarEnter();
        
        printScenario("BATALLA FINAL: ATAQUE COORDINADO");
        System.out.println("¡Dementores Y Mortífagos atacan juntos!");
        List<Enemy> finalBattle = new ArrayList<>();
        finalBattle.add(new Dementor());
        finalBattle.add(new DeathEater());
        finalBattle.add(new Dementor());
        
        if (!battle(finalBattle)) {
            gameOver();
            return;
        }
        
        victory();
    }
    
    private void initializeParty() {
        party.add(new HarryPotter());
        party.add(new RonWeasley());
        party.add(new HermioneGranger());
    }
    
    private void presentCharacters() {
        System.out.println("\n📜 TU EQUIPO:\n");
        for (Character character : party) {
            character.display();
            System.out.println();
        }
    }
    
    private boolean battle(List<Enemy> enemies) {
        battleCount++;
        
        System.out.println("\n⚔️  ¡COMBATE INICIADO! ⚔️\n");
        
        System.out.println("🎯 ENEMIGOS:");
        for (Enemy enemy : enemies) {
            enemy.describe();
            enemy.displayHealthBar();
            System.out.println();
        }
        
        esperarEnter();
        
        while (true) {
            List<Enemy> aliveEnemies = getAliveEnemies(enemies);
            if (aliveEnemies.isEmpty()) {
                System.out.println("\n🏆 ¡Todos los enemigos han sido derrotados!");
                return true;
            }
            
            List<Character> aliveCharacters = getAliveCharacters();
            if (aliveCharacters.isEmpty()) {
                return false;
            }
            
            System.out.println("\n" + "═".repeat(60));
            System.out.println("🎮 TURNO DEL JUGADOR");
            System.out.println("═".repeat(60));
            
            displayBattleStatus(aliveCharacters, aliveEnemies);
            
            for (Character character : aliveCharacters) {
                if (getAliveEnemies(enemies).isEmpty()) break;
                
                playerTurn(character, aliveEnemies);
                
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            
            if (getAliveEnemies(enemies).isEmpty()) {
                System.out.println("\n🏆 ¡Todos los enemigos han sido derrotados!");
                return true;
            }
            
            System.out.println("\n" + "═".repeat(60));
            System.out.println("👹 TURNO DE LOS ENEMIGOS");
            System.out.println("═".repeat(60));
            
            for (Enemy enemy : aliveEnemies) {
                if (getAliveCharacters().isEmpty()) break;
                
                enemyTurn(enemy, getAliveCharacters());
                
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            
            if (getAliveCharacters().isEmpty()) {
                return false;
            }
            
            esperarEnter();
        }
    }
    
    private void playerTurn(Character character, List<Enemy> enemies) {
        System.out.println("\n┌─ Turno de " + character.getName() + " ─┐");
        character.displayHealthBar();
        
        System.out.println("\n¿Qué deseas hacer?");
        System.out.println("1. Atacar");
        System.out.println("2. Cambiar hechizo");
        System.out.println("3. Ver info de enemigos");
        
        int choice = getValidInput(1, 3);
        
        switch (choice) {
            case 1:
                performAttack(character, enemies);
                break;
            case 2:
                changeSpell(character);
                performAttack(character, enemies);
                break;
            case 3:
                showEnemyInfo(enemies);
                performAttack(character, enemies);
                break;
        }
    }
    
    private void performAttack(Character character, List<Enemy> enemies) {
        System.out.println("\n🎯 Selecciona un objetivo:");
        for (int i = 0; i < enemies.size(); i++) {
            if (enemies.get(i).isAlive()) {
                System.out.println((i + 1) + ". " + enemies.get(i).getName() + 
                                 " (" + enemies.get(i).getHealth() + " HP)");
            }
        }
        
        int targetIndex = getValidInput(1, enemies.size()) - 1;
        Enemy target = enemies.get(targetIndex);
        
        double effectiveness = calculateEffectiveness(character, target);
        
        System.out.println("\n📊 Efectividad estimada: " + (int)(effectiveness * 100) + "%");
        
        character.performSpell(target, effectiveness);
        
        if (!target.isAlive()) {
            System.out.println("💀 " + target.getName() + " ha sido derrotado!");
        }
    }
    
    private void changeSpell(Character character) {
        System.out.println("\n📚 Selecciona un hechizo:");
        System.out.println("1. Expecto Patronum (Mejor vs Dementores)");
        System.out.println("2. Expelliarmus (Mejor vs Mortífagos)");
        System.out.println("3. Wingardium Leviosa (Balanceado)");
        System.out.println("4. Mantener hechizo actual");
        
        int choice = getValidInput(1, 4);
        
        switch (choice) {
            case 1:
                character.setSpellBehavior(new ExpectoPatronum());
                System.out.println("✨ " + character.getName() + " ahora usa Expecto Patronum");
                break;
            case 2:
                character.setSpellBehavior(new Expelliarmus());
                System.out.println("✨ " + character.getName() + " ahora usa Expelliarmus");
                break;
            case 3:
                character.setSpellBehavior(new WingardiumLeviosa());
                System.out.println("✨ " + character.getName() + " ahora usa Wingardium Leviosa");
                break;
            case 4:
                System.out.println("↩️  Manteniendo hechizo actual");
                break;
        }
    }
    
    private double calculateEffectiveness(Character character, Enemy enemy) {
        String spellName = character.getSpellBehavior().getSpellName();
        String weakness = enemy.getWeakness();
        
        if (spellName.equals(weakness)) {
            if (character instanceof HarryPotter && spellName.equals("Expecto Patronum")) {
                return 1.0;
            }
            if (character instanceof RonWeasley && spellName.equals("Expelliarmus")) {
                return 1.0;
            }
            return 0.8;
        }
        
        return 0.5;
    }
    
    private void enemyTurn(Enemy enemy, List<Character> characters) {
        Character target = characters.get((int)(Math.random() * characters.size()));
        enemy.attack(target);
        
        if (!target.isAlive()) {
            System.out.println("☠️  " + target.getName() + " ha caído en batalla...");
        }
    }
    
    private void displayBattleStatus(List<Character> characters, List<Enemy> enemies) {
        System.out.println("\n📊 ESTADO DE LA BATALLA:\n");
        
        System.out.println("👥 TU EQUIPO:");
        for (Character c : characters) {
            c.displayHealthBar();
        }
        
        System.out.println("\n👹 ENEMIGOS:");
        for (Enemy e : enemies) {
            e.displayHealthBar();
        }
        System.out.println();
    }
    
    private void showEnemyInfo(List<Enemy> enemies) {
        System.out.println("\n📖 INFORMACIÓN DE ENEMIGOS:\n");
        for (Enemy enemy : enemies) {
            if (enemy.isAlive()) {
                enemy.describe();
                System.out.println();
            }
        }
    }
    
    private List<Enemy> getAliveEnemies(List<Enemy> enemies) {
        List<Enemy> alive = new ArrayList<>();
        for (Enemy e : enemies) {
            if (e.isAlive()) alive.add(e);
        }
        return alive;
    }
    
    private List<Character> getAliveCharacters() {
        List<Character> alive = new ArrayList<>();
        for (Character c : party) {
            if (c.isAlive()) alive.add(c);
        }
        return alive;
    }
    
    private void healParty(int amount) {
        System.out.println("\n✨ El equipo descansa y recupera energía...");
        for (Character c : party) {
            if (c.isAlive()) {
                c.heal(amount);
            }
        }
    }
    
    private int getValidInput(int min, int max) {
        while (true) {
            try {
                System.out.print("▶ Opción: ");
                int choice = Integer.parseInt(scanner.nextLine());
                if (choice >= min && choice <= max) {
                    return choice;
                }
                System.out.println("❌ Opción inválida. Intenta de nuevo.");
            } catch (NumberFormatException e) {
                System.out.println("❌ Por favor ingresa un número.");
            }
        }
    }
    
    private void gameOver() {
        System.out.println("\n" + "═".repeat(60));
        System.out.println("💀 GAME OVER 💀");
        System.out.println("═".repeat(60));
        System.out.println("\nEl equipo ha sido derrotado...");
        System.out.println("Pero la esperanza nunca muere en el mundo mágico.");
    }
    
    private void victory() {
        System.out.println("\n" + "═".repeat(60));
        System.out.println("🏆 ¡VICTORIA! 🏆");
        System.out.println("═".repeat(60));
        System.out.println("\n¡El equipo ha salvado el día!");
        System.out.println("Harry, Ron y Hermione han demostrado su valentía.");
        System.out.println("\n✨ Patrón Strategy implementado exitosamente ✨");
        System.out.println("\nGracias por jugar!");
    }
    
    private void printTitle() {
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║                                                          ║");
        System.out.println("║     ⚡ VIDEOJUEGO DE HARRY POTTER ⚡                      ║");
        System.out.println("║                                                          ║");
        System.out.println("║          Sistema de Combate por Turnos                  ║");
        System.out.println("║          Patrón Strategy - Versión Interactiva          ║");
        System.out.println("║                                                          ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
    }
    
    private void printScenario(String title) {
        System.out.println("\n" + "═".repeat(60));
        System.out.println("🎬 " + title);
        System.out.println("═".repeat(60));
    }
    
    private void esperarEnter() {
        System.out.println("\n[Presiona ENTER para continuar...]");
        scanner.nextLine();
    }
}