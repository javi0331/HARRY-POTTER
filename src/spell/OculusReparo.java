package spell;

public class OculusReparo implements SpellBehavior {
    
    @Override
    public void castSpell() {
        System.out.println("🔧 ¡Oculus Reparo!");
        System.out.println("   → Este hechizo no es efectivo en combate...");
    }
    
    @Override
    public String getSpellName() {
        return "Oculus Reparo";
    }
    
    @Override
    public int getDamage() {
        return 0;
    }
}