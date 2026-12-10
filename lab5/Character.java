public interface Character {
    /**
     * Attacks the target character.
     *
     * requires: target != null
     *
     * effects: Deals damage to the target character.
     */
    void attack(Character target);

    /**
     * Reduces the character's HP when taking damage.
     *
     * requires: amount >= 0
     *
     * effects: Reduces the character's HP by the given amount.
     */
    void takeDamage(int amount);

    /**
     * Uses a skill on the target character.
     *
     * effects: Performs the character's special skill.
     */
    void useSkill(Character target);

    /**
     * Equips an accessory to the character.
     *
     * requires: accessory != null
     *
     * effects: Adds the accessory to the character
     *          and applies its effects.
     */
    void equip(Accessory accessory);

    /**
     * Removes an accessory from the character.
     *
     * requires: accessory != null
     *
     * effects: Removes the accessory from the character
     *          and reverses its effects.
     */
    void unequip(Accessory accessory);

    /**
     * Displays the character's current status.
     *
     * effects: Displays the character's current attributes.
     */
    void getStatus();
}