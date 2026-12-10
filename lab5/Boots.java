public class Boots implements Accessory {

    private String name;

    private int agiBonus;
    private int speedBonus;

    /**
     * Creates new boots with the specified name and bonuses.
     *
     * requires: name != null
     *           agiBonus >= 0
     *           speedBonus >= 0
     *
     * effects: Initializes the boots with the given name,
     *          AGI bonus, and movement speed bonus.
     */
    public Boots(String name, int agiBonus, int speedBonus) {
        this.name = name;
        this.agiBonus = agiBonus;
        this.speedBonus = speedBonus;
    }

    /**
     * Returns the name of the boots.
     */
    @Override
    public String getName() {

        return name;
    }

    /**
     * Applies the boots' effects to a character.
     *
     * requires: character is an instance of AbstractCharacter.
     *
     * effects: Increases the character's AGI by agiBonus.
     *          Increases the character's movement speed by speedBonus.
     *          Prints the applied effects.
     */
    @Override
    public void applyEffect(Character character) {

        AbstractCharacter c = (AbstractCharacter) character;

        c.increaseAGI(agiBonus);
        c.increaseMovementSpeed(speedBonus);

        System.out.println(name + " increases AGI by " + agiBonus + " and Movement Speed by " + speedBonus);
    }

    /**
     * Removes the boots' effects from a character.
     *
     * requires: character is an instance of AbstractCharacter.
     *
     * effects: Decreases the character's AGI by agiBonus.
     *          Decreases the character's movement speed by speedBonus.
     *          Prints a message indicating that the effects are removed.
     */
    @Override
    public void removeEffect(Character character) {

        AbstractCharacter c = (AbstractCharacter) character;

        c.decreaseAGI(agiBonus);
        c.decreaseMovementSpeed(speedBonus);

        System.out.println(name + " effect removed.");
    }
}