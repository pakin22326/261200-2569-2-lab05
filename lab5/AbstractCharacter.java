import java.util.ArrayList;
import java.util.List;

public abstract class AbstractCharacter implements Character {

    protected String name;
    protected int hp;
    protected int maxHp;
    protected int attackPower;

    protected int str;
    protected int intel;
    protected int agi;
    protected int movementSpeed;

    protected List<Accessory> accessories = new ArrayList<>();

    /**
     * Creates a new character with the specified attributes.
     *
     * requires: name != null
     *           hp >= 0
     *           attackPower >= 0
     *           str >= 0
     *           intel >= 0
     *           agi >= 0
     *           movementSpeed >= 0
     *
     * effects: Creates a character with the given attributes.
     *          maxHp is initialized to the same value as hp.
     *          The accessory list is initialized as empty.
     */
    public AbstractCharacter(String name, int hp, int attackPower, int str, int intel, int agi, int movementSpeed) {
        this.name = name;
        this.hp = hp;
        this.maxHp = hp;
        this.attackPower = attackPower;
        this.str = str;
        this.intel = intel;
        this.agi = agi;
        this.movementSpeed = movementSpeed;
    }

    /**
     * Reduces the character's HP when taking damage.
     *
     * requires: amount >= 0
     *
     * effects: modify  hp
     *
     * effects: hp is decreased by amount.
     *          hp cannot be less than 0.
     *          Prints the damage received and current HP.
     */
    @Override
    public void takeDamage(int amount) {
        hp -= amount;
        if (hp < 0) {
            hp = 0;
        }
        System.out.println(name + " takes " + amount + " damage!");
        System.out.println(name + " HP: " + hp + "/" + maxHp);
    }

    /**
     * Attacks the target character.
     *
     * requires: target != null and target is a valid character.
     *           target is a valid character.
     *
     * effects: modify  hp
     * effects: Deals damage equal to the attackPower
     *          of this character to the target.
     *          Prints the attack information.
     */
    @Override
    public void attack(Character target) {
        int damage = attackPower;
        System.out.println(name + " attacks for " + damage + " damage!");
        target.takeDamage(damage);
    }

    /**
     * Equips an accessory to the character.
     *
     * requires: accessory != null
     *
     * effects: Adds the accessory to the accessory list.
     *          Applies the accessory's effects to the character.
     *          Prints the name of the equipped accessory.
     */
    @Override
    public void equip(Accessory accessory) {
        accessories.add(accessory);
        accessory.applyEffect(this);
        System.out.println(name + " equipped " + accessory.getName());
    }

    /**
     * Unequips an accessory from the character.
     *
     * requires: accessory != null
     *
     * effects: If the accessory is equipped,
     *          removes it from the accessory list
     *          and reverses its effects on the character.
     *          If the accessory is not equipped,
     *          the character remains unchanged.
     */
    @Override
    public void unequip(Accessory accessory) {
        if (accessories.remove(accessory)) {
            accessory.removeEffect(this);
        }
    }

    /**
     * Displays the character's current status.
     *
     * effects: Prints the character's name, HP, attack power,
     *          STR, INT, AGI, and movement speed.
     *          Does not modify the character's attributes.
     */
    @Override
    public void getStatus() {
        System.out.println("===== " + name + " =====");
        System.out.println("HP: " + hp + "/" + maxHp);
        System.out.println("Attack: " + attackPower);
        System.out.println("STR: " + str);
        System.out.println("INT: " + intel);
        System.out.println("AGI: " + agi);
        System.out.println("MovementSpeed: " + movementSpeed);
    }

    /**
     * Increases the character's STR.
     *
     * requires: amount >= 0
     *
     * effects: modify str
     * effects: Increases str by amount.
     */
    public void increaseSTR(int amount) {
        str += amount;
    }

    /**
     * Decreases the character's STR.
     *
     * requires: amount >= 0
     *
     * effects: modify str
     * effects: Decreases str by amount.
     */
    public void decreaseSTR(int amount) {
        str -= amount;
    }

    /**
     * Increases the character's INT.
     *
     * requires: amount >= 0
     *
     * effects: modify int
     * effects: Increases intel by amount.
     */
    public void increaseINT(int amount) {
        intel += amount;
    }

    /**
     * Decreases the character's INT.
     *
     * requires: amount >= 0
     *
     * effects: modify int
     * effects: Decreases intel by amount.
     */
    public void decreaseINT(int amount) {
        intel -= amount;
    }

    /**
     * Increases the character's AGI.
     *
     * requires: amount >= 0
     *
     * effects: modify agi
     * effects: Increases agi by amount.
     */
    public void increaseAGI(int amount) {
        agi += amount;
    }

    /**
     * Decreases the character's AGI.
     *
     * requires: amount >= 0
     *
     * effects: modify agi
     * effects: Decreases agi by amount.
     */
    public void decreaseAGI(int amount) {
        agi -= amount;
    }

    /**
     * Increases the character's movement speed.
     *
     * requires: amount >= 0
     *
     * effects: modify movementSpeed
     * effects: Increases movementSpeed by amount.
     */
    public void increaseMovementSpeed(int amount) {
        movementSpeed += amount;
    }

    /**
     * Decreases the character's movement speed.
     *
     * requires: amount >= 0
     *
     * effects: modify movementSpeed
     * effects: Decreases movementSpeed by amount.
     */
    public void decreaseMovementSpeed(int amount) {
        movementSpeed -= amount;
    }
}