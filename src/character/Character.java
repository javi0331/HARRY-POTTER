package character;

import spell.SpellBehavior;
import enemy.Enemy;

public abstract class Character {
    
    protected String name;
    protected SpellBehavior spellBehavior;
    protected int health;
    protected int maxHealth;
    
    public Character(String name, int maxHealth) {
        this.name = name;
        this.maxHealth = maxHealth;
        this.health = maxHealth;
    }
    
    public abstract void display();
    
    public boolean performSpell(Enemy target, double effectiveness) {
        if (spellBehavior == null) {
            System.out.println(name + " no tiene hechizo asignado.");
            return false;
        }
        
        System.out.println("\n" + name + " lanza su hechizo:");
        spellBehavior.castSpell();
        
        double random = Math.random();
        
        if (random <= effectiveness) {
            int damage = spellBehavior.getDamage();
            target.takeDamage(damage);
            System.out.println("💥 ¡Impacto exitoso! Daño: " + damage + " HP");
            return true;
        } else {
            System.out.println("❌ El hechizo falló...");
            return false;
        }
    }
    
    public void setSpellBehavior(SpellBehavior spellBehavior) {
        this.spellBehavior = spellBehavior;
    }
    
    public void takeDamage(int damage) {
        health -= damage;
        if (health < 0) health = 0;
        System.out.println("💔 " + name + " recibe " + damage + " de daño. HP: " + health + "/" + maxHealth);
    }
    
    public void heal(int amount) {
        health += amount;
        if (health > maxHealth) health = maxHealth;
        System.out.println("💚 " + name + " recupera " + amount + " HP. HP: " + health + "/" + maxHealth);
    }
    
    public boolean isAlive() {
        return health > 0;
    }
    
    public String getName() {
        return name;
    }
    
    public int getHealth() {
        return health;
    }
    
    public int getMaxHealth() {
        return maxHealth;
    }
    
    public SpellBehavior getSpellBehavior() {
        return spellBehavior;
    }
    
    public void displayHealthBar() {
        int barLength = 20;
        int filledBars = (int) ((double) health / maxHealth * barLength);
        
        System.out.print(name + " [");
        for (int i = 0; i < barLength; i++) {
            if (i < filledBars) {
                System.out.print("█");
            } else {
                System.out.print("░");
            }
        }
        System.out.println("] " + health + "/" + maxHealth + " HP");
    }
}