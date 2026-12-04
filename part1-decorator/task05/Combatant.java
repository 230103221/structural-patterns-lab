public interface Combatant {
    String getName();
    int getAttackPower();
    int getDefenseRating();
    default Combatant dispelTemporaryBuffs() {
        return this;
    }
}