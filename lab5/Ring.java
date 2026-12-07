public class Ring implements Accessory {

    private String name;

    private int strBonus;
    private int intBonus;

    public Ring(
            String name,
            int strBonus,
            int intBonus
    ) {
        this.name = name;
        this.strBonus = strBonus;
        this.intBonus = intBonus;
    }

    @Override
    public String getName() {

        return name;
    }

    @Override
    public void applyEffect(Character character) {

        AbstractCharacter c = (AbstractCharacter) character;

        c.increaseSTR(strBonus);
        c.increaseINT(intBonus);

        System.out.println(name + " increases STR by " + strBonus + " and INT by " + intBonus);
    }

    @Override
    public void removeEffect(Character character) {

        AbstractCharacter c = (AbstractCharacter) character;
        c.decreaseSTR(strBonus);
        c.decreaseINT(intBonus);
        System.out.println(name + " effect removed.");
    }
}