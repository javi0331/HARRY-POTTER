package spell;

public class WingardiumLeviosa implements SpellBehavior {
    
    @Override
    public void castSpell() {
        System.out.println("✨ ¡Wingardium Leviosa!");
        System.out.println("   → Objetos levitando golpean al enemigo...");
    }
    
    @Override
    public String getSpellName() {
        return "Wingardium Leviosa";
    }
    
    @Override
    public int getDamage() {
        return 20;
    }
}