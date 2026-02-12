package spell;

public class ExpectoPatronum implements SpellBehavior {
    
    @Override
    public void castSpell() {
        System.out.println("🦌 ¡Expecto Patronum!");
        System.out.println("   → Un guardián plateado embiste al enemigo...");
    }
    
    @Override
    public String getSpellName() {
        return "Expecto Patronum";
    }
    
    @Override
    public int getDamage() {
        return 30;
    }
}