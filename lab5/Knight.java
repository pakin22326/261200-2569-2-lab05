public class Knight extends AbstractCharacter {

    private boolean shieldBlocking;

    /**
     * Creates a Knight character with default attributes.
     *
     * requires: name != null
     *
     * effects: Initializes a Knight with 150 HP,
     *          20 attack power, 20 STR, 5 INT,
     *          10 AGI, and 10 movement speed.
     *          Initializes shieldBlocking to false.
     */
    public Knight(String name) {
        super(name, 150, 20, 20, 5, 10,10);
    }

    /**
     * Makes the Knight attack a target using a sword.
     *
     * requires: target != null
     *
     * effects: Calls swordAttack(target) to attack the target.
     *          The target takes damage based on the Knight's
     *          attackPower and STR.
     */
    @Override
    public void attack(Character target) {
        swordAttack(target);
    }

    /**
     * Attacks a target using the Knight's sword.
     *
     * requires: target != null
     *
     * effects: Calculates damage using attackPower + STR.
     *          Reduces the target's HP by the calculated damage.
     *          Prints the attack information.
     */
    private void swordAttack(Character target) {
        int damage = attackPower + str;

        System.out.println(
                name + " swings sword for " + damage + " damage!");

        target.takeDamage(damage);
    }

    /**
     * Uses the Knight's shield blocking skill.
     *
     * effects: Calls shieldBlock() to activate shield blocking.
     *          The target parameter is not used.
     */
    @Override
    public void useSkill(Character target) {
        shieldBlock();
    }

    /**
     * Activates the Knight's shield blocking ability.
     *
     * effects: Sets shieldBlocking to true.
     *          Prints a message indicating that the Knight
     *          raises the shield.
     */
    private void shieldBlock() {
        shieldBlocking = true;
        System.out.println(name + " raises shield!");
    }

    /**
     * Reduces the Knight's HP when taking damage.
     *
     * requires: amount >= 0
     *
     * effects: If shieldBlocking is true,
     *          reduces incoming damage by half
     *          and sets shieldBlocking to false.
     *
     *          Passes the final damage amount to
     *          the superclass takeDamage() method.
     *          Prints damage information and current HP.
     */
    @Override
    public void takeDamage(int amount) {

        if (shieldBlocking) {
            amount = amount / 2;
            shieldBlocking = false;

            System.out.println(name + " blocks the attack! Damage reduced.");
        }

        super.takeDamage(amount);
    }
}