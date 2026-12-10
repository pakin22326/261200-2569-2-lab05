public interface Accessory {
    /**
     * Returns the name of the accessory.
     */
    String getName();

    /**
     * Applies the accessory's effects to a character.
     *
     * requires: character != null
     *
     * effects: Applies the accessory's bonuses to the character.
     */
    void applyEffect(Character character);

    /**
     * Removes the accessory's effects from a character.
     *
     * requires: character != null
     *
     * effects: Reverses the accessory's bonuses on the character.
     */
    void removeEffect(Character character);
}