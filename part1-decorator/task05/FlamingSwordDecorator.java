public class FlamingSwordDecorator extends CombatantDecorator {
    public FlamingSwordDecorator(Combatant wrapped) {
        super(wrapped);
    }

    @Override
    public String getName() {
        return wrapped.getName() + " + Flaming Sword";
    }

    @Override
    public int getAttackPower() {
        return wrapped.getAttackPower() + 30;
    }

    @Override
    public Combatant dispelTemporaryBuffs() {
        return new FlamingSwordDecorator(wrapped.dispelTemporaryBuffs());
    }
}