package character;

import spell.ExpectoPatronum;

public class HarryPotter extends Character {
    
    public HarryPotter() {
        super("Harry Potter", 100);
        this.spellBehavior = new ExpectoPatronum();
    }
    
    @Override
    public void display() {
        System.out.println("╔════════════════════════════════════════════╗");
        System.out.println("║  🧙‍♂️  HARRY POTTER                         ║");
        System.out.println("║  El Niño Que Sobrevivió                   ║");
        System.out.println("║  Especialidad: Expecto Patronum           ║");
        System.out.println("║  HP: " + health + "/" + maxHealth + "                                   ║");
        System.out.println("╚════════════════════════════════════════════╝");
    }
}