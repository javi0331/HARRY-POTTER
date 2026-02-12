package enemy;

public class DeathEater extends Enemy {
    
    public DeathEater() {
        super("Mortífago", 70, 15);
    }
    
    @Override
    public String getWeakness() {
        return "Expelliarmus";
    }
    
    @Override
    public void describe() {
        System.out.println("💀 ¡Un Mortífago con máscara aparece!");
        System.out.println("   Empuña su varita con intención asesina.");
        System.out.println("   Débil contra: " + getWeakness());
    }
}