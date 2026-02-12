package character;

import spell.Expelliarmus;

public class RonWeasley extends Character {
    
    public RonWeasley() {
        super("Ron Weasley", 90);
        this.spellBehavior = new Expelliarmus();
    }
    
    @Override
    public void display() {
        System.out.println("╔════════════════════════════════════════════╗");
        System.out.println("║  🧙‍♂️  RON WEASLEY                          ║");
        System.out.println("║  Leal compañero                           ║");
        System.out.println("║  Especialidad: Expelliarmus               ║");
        System.out.println("║  HP: " + health + "/" + maxHealth + "                                    ║");
        System.out.println("╚════════════════════════════════════════════╝");
    }
}