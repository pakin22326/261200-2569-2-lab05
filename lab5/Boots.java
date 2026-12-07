public class Boots implements Accessory {

    private String name;

    private int agiBonus;
    private int speedBonus;

    public Boots(
            String name,
            int agiBonus,
            int speedBonus
    ) {
        this.name = name;
        this.agiBonus = agiBonus;
        this.speedBonus = speedBonus;
    }

    @Override
    public String getName() {

        return name;
    }

    @Override
    public void applyEffect(Character character) {

        AbstractCharacter c = (AbstractCharacter) character;

        c.increaseAGI(agiBonus);
        c.increaseMovementSpeed(speedBonus);

        System.out.println(name + " increases AGI by " + agiBonus + " and Movement Speed by " + speedBonus);
    }

    @Override
    public void removeEffect(Character character) {

        AbstractCharacter c = (AbstractCharacter) character;

        c.decreaseAGI(agiBonus);
        c.decreaseMovementSpeed(speedBonus);

        System.out.println(name + " effect removed.");
    }
}