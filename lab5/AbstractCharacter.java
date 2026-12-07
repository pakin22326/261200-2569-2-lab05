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

    @Override
    public void takeDamage(int amount) {
        hp -= amount;
        if (hp < 0) {
            hp = 0;
        }
        System.out.println(name + " takes " + amount + " damage!");
        System.out.println(name + " HP: " + hp + "/" + maxHp);
    }

    @Override
    public void attack(Character target) {
        int damage = attackPower;
        System.out.println(name + " attacks for " + damage + " damage!");
        target.takeDamage(damage);
    }

    @Override
    public void equip(Accessory accessory) {

        accessories.add(accessory);

        str += accessory.getStrBonus();
        intel += accessory.getIntBonus();
        agi += accessory.getAgiBonus();
        movementSpeed += accessory.getMovementSpeedBonus();

        System.out.println(name + " equipped " + accessory.getName());
    }

    @Override
    public void unequip(Accessory accessory) {

        if (accessories.remove(accessory)) {

            str -= accessory.getStrBonus();
            intel -= accessory.getIntBonus();
            agi -= accessory.getAgiBonus();
            movementSpeed -= accessory.getMovementSpeedBonus();

            System.out.println(name + " unequipped " + accessory.getName());
        }
    }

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

}