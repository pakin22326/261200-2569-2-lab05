public class Knight extends AbstractCharacter {

    private boolean shieldBlocking;

    public Knight(String name) {
        super(name, 150, 20, 20, 5, 10,10);
    }

    @Override
    public void attack(Character target) {
        swordAttack(target);
    }

    private void swordAttack(Character target) {
        int damage = attackPower + str;

        System.out.println(
                name + " swings sword for " + damage + " damage!"
        );

        target.takeDamage(damage);
    }

    @Override
    public void useSkill(Character target) {
        shieldBlock();
    }

    private void shieldBlock() {
        shieldBlocking = true;
        System.out.println(name + " raises shield!");
    }

    @Override
    public void takeDamage(int amount) {

        if (shieldBlocking) {
            amount = amount / 2;
            shieldBlocking = false;

            System.out.println(
                    name + " blocks the attack! Damage reduced."
            );
        }

        super.takeDamage(amount);
    }
}