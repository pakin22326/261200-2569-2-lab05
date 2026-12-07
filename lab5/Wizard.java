public class Wizard extends AbstractCharacter {

    private int sp;
    private int maxSP;

    public Wizard(String name) {
        super(name, 100, 10, 5, 25, 10,10);

        sp = 100;
        maxSP = 100;
    }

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

    @Override
    public void useSkill(Character target) {
        castSpell(target);
    }

    public void recoverSP() {
        sp += 50;
        if (sp > maxSP) {
            sp = maxSP;
        }
        System.out.println(name + " recovered " + 50 + " SP.");
    }

    @Override
    public void getStatus() {
        super.getStatus();
        System.out.println("SP: " + sp + "/" + maxSP);
    }
}