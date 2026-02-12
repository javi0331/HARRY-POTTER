package enemy;

import character.Character;

public abstract class Enemy {
    
    protected String name;
    protected int health;
    protected int maxHealth;
    protected int attackPower;
    
    public Enemy(String name, int maxHealth, int attackPower) {
        this.name = name;
        this.maxHealth = maxHealth;
        this.health = maxHealth;
        this.attackPower = attackPower;
    }
    
    public abstract String getWeakness();
    public abstract void describe();
    
    public void attack(Character target) {
        System.out.println("\n🔥 " + name + " ataca a " + target.getName() + "!");
        target.takeDamage(attackPower);
    }
    
    public void takeDamage(int damage) {
        health -= damage;
        if (health < 0) health = 0;
        System.out.println("🩸 " + name + " recibe " + damage + " de daño. HP: " + health + "/" + maxHealth);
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