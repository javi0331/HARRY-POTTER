package spell;

public class Expelliarmus implements SpellBehavior {
    
    @Override
    public void castSpell() {
        System.out.println("⚡ ¡Expelliarmus!");
        System.out.println("   → Desarmando al enemigo...");
    }
    
    @Override
    public String getSpellName() {
        return "Expelliarmus";
    }
    
    @Override
    public int getDamage() {
        return 25;
    }
}