public class Wizard extends AbstractCharacter {

    private int sp;
    private int maxSP;

    /**
     * Creates a Wizard character with default attributes.
     *
     * requires: name != null
     *
     * effects: Initializes a Wizard with 100 HP,
     *          10 attack power, 5 STR, 25 INT,
     *          10 AGI, and 10 movement speed.
     *          Initializes SP and maxSP to 100.
     */
    public Wizard(String name) {
        super(name, 100, 10, 5, 25, 10,10);

        sp = 100;
        maxSP = 100;
    }

    /**
     * Casts a Fire Spell at the target.
     *
     * requires: target != null
     *
     * effects: If SP is at least 20,
     *          deals damage equal to the Wizard's INT to the target
     *          and decreases SP by 20.
     *
     *          If SP is less than 20,
     *          does not attack and prints a message
     *          indicating insufficient SP.
     */
    private void castSpell(Character target) {

        int damage = intel;

        if (sp >= 20) {
            System.out.println(name + " casts Fire Spell for " + damage + " damage!");
            target.takeDamage(damage);
            sp -= 20;
        } else {
            System.out.println(name + " does not have SP!");
        }
    }

    /**
     * Uses the Wizard's skill to cast a Fire Spell.
     *
     * requires: target != null
     *
     * effects: Calls castSpell(target) to attack the target.
     *          SP is decreased by 20 if the Wizard has enough SP.
     */
    @Override
    public void useSkill(Character target) {
        castSpell(target);
    }

    /**
     * Recovers the Wizard's SP.
     *
     * effects: Increases SP by 50.
     *          SP cannot exceed maxSP.
     *          Prints a message indicating SP recovery.
     */
    public void recoverSP() {
        sp += 50;
        if (sp > maxSP) {
            sp = maxSP;
        }
        System.out.println(name + " recovered " + 50 + " SP.");
    }

    /**
     * Displays the Wizard's current status.
     *
     * effects: Displays the character's attributes,
     *          current SP, and maxSP.
     *          Does not modify any character data.
     */
    @Override
    public void getStatus() {
        super.getStatus();
        System.out.println("SP: " + sp + "/" + maxSP);
    }
}