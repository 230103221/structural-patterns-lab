public class TemporaryShieldSpell extends CombatantDecorator {
    public TemporaryShieldSpell(Combatant wrapped) {
        super(wrapped);
    }

    @Override
    public String getName() {
        return wrapped.getName() + " [Temp Shield Buff]";
    }

    @Override
    public int getDefenseRating() {
        return wrapped.getDefenseRating() + 25;
    }

    @Override
    public Combatant dispelTemporaryBuffs() {
        return wrapped.dispelTemporaryBuffs();
    }
}