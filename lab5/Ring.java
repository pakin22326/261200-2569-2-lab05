public class Ring implements Accessory {

    private String name;

    private int strBonus;
    private int intBonus;

    /**
     * Creates new boots with the specified name and bonuses.
     *
     * requires: name != null
     *           strBonus >= 0
     *           intBonus >= 0
     *
     * effects: Initializes the Ring with the given name,
     *          STR bonus, and INT bonus.
     */
    public Ring(String name, int strBonus, int intBonus) {
        this.name = name;
        this.strBonus = strBonus;
        this.intBonus = intBonus;
    }

    /**
     * Returns the name of the boots.
     */
    @Override
    public String getName() {

        return name;
    }

    /**
     * Applies the Ring' effects to a character.
     *
     * requires: character is an instance of AbstractCharacter.
     *
     * effects: Increases the character's STR by agiBonus.
     *          Increases the character's INT by speedBonus.
     *          Prints the applied effects.
     */
    @Override
    public void applyEffect(Character character) {

        AbstractCharacter c = (AbstractCharacter) character;

        c.increaseSTR(strBonus);
        c.increaseINT(intBonus);

        System.out.println(name + " increases STR by " + strBonus + " and INT by " + intBonus);
    }

    /**
     * Removes the Ring' effects from a character.
     *
     * requires: character is an instance of AbstractCharacter.
     *
     * effects: Decreases the character's STR by agiBonus.
     *          Decreases the character's INT by speedBonus.
     *          Prints a message indicating that the effects are removed.
     */
    @Override
    public void removeEffect(Character character) {

        AbstractCharacter c = (AbstractCharacter) character;
        c.decreaseSTR(strBonus);
        c.decreaseINT(intBonus);
        System.out.println(name + " effect removed.");
    }
}