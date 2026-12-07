public interface Character {
    void attack(Character target);
    void takeDamage(int amount);

    void useSkill(Character target);

    void equip(Accessory accessory);
    void unequip(Accessory accessory);

    void getStatus();
}