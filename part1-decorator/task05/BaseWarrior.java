public class BaseWarrior implements Combatant {
    private final String name;
    private final int baseAttack;
    private final int baseDefense;

    public BaseWarrior(String name, int baseAttack, int baseDefense) {
        this.name = name;
        this.baseAttack = baseAttack;
        this.baseDefense = baseDefense;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getAttackPower() {
        return baseAttack;
    }

    @Override
    public int getDefenseRating() {
        return baseDefense;
    }
}