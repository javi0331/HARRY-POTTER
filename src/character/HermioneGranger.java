package character;

import spell.WingardiumLeviosa;

public class HermioneGranger extends Character {
    
    public HermioneGranger() {
        super("Hermione Granger", 95);
        this.spellBehavior = new WingardiumLeviosa();
    }
    
    @Override
    public void display() {
        System.out.println("╔════════════════════════════════════════════╗");
        System.out.println("║  🧙‍♀️  HERMIONE GRANGER                     ║");
        System.out.println("║  La más brillante                         ║");
        System.out.println("║  Especialidad: Versátil                   ║");
        System.out.println("║  HP: " + health + "/" + maxHealth + "                                   ║");
        System.out.println("╚════════════════════════════════════════════╝");
    }
}