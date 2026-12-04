public abstract class CombatantDecorator implements Combatant {
    protected final Combatant wrapped;

    public CombatantDecorator(Combatant wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public String getName() {
        return wrapped.getName();
    }

    @Override
    public int getAttackPower() {
        return wrapped.getAttackPower();
    }

    @Override
    public int getDefenseRating() {
        return wrapped.getDefenseRating();
    }
}