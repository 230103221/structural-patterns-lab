public class Main {
    private static void printStats(String stage, Combatant hero) {
        System.out.printf("[%s] %s | ATK: %d | DEF: %d%n",
                stage, hero.getName(), hero.getAttackPower(), hero.getDefenseRating());
    }

    public static void main(String[] args) {
        Combatant warrior = new BaseWarrior("Aragorn", 15, 10);
        printStats("Base", warrior);

        warrior = new SteelArmorDecorator(warrior);
        warrior = new TemporaryShieldSpell(warrior);
        warrior = new FlamingSwordDecorator(warrior);
        printStats("Equipped + Buffed", warrior);

        warrior = warrior.dispelTemporaryBuffs();
        printStats("Buff Expired", warrior);
    }
}