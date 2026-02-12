package enemy;

public class Dementor extends Enemy {
    
    public Dementor() {
        super("Dementor", 80, 20);
    }
    
    @Override
    public String getWeakness() {
        return "Expecto Patronum";
    }
    
    @Override
    public void describe() {
        System.out.println("👻 Un Dementor flota amenazadoramente...");
        System.out.println("   Absorbe toda la felicidad del ambiente.");
        System.out.println("   Débil contra: " + getWeakness());
    }
}