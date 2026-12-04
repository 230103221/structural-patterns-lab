public class SteelArmorDecorator extends CombatantDecorator {
    public SteelArmorDecorator(Combatant wrapped) {
        super(wrapped);
    }

    @Override
    public String getName() {
        return wrapped.getName() + " + Steel Armor";
    }

    @Override
    public int getDefenseRating() {
        return wrapped.getDefenseRating() + 20;
    }

    @Override
    public Combatant dispelTemporaryBuffs() {
        return new SteelArmorDecorator(wrapped.dispelTemporaryBuffs());
    }
}