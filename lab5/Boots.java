public class Boots implements Accessory {

    private String name;
    private int agiBonus;
    private int movementSpeedBonus;

    public Boots(String name, int agiBonus, int movementSpeedBonus) {
        this.name = name;
        this.agiBonus = agiBonus;
        this.movementSpeedBonus = movementSpeedBonus;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getStrBonus() {
        return 0;
    }

    @Override
    public int getIntBonus() {
        return 0;
    }

    @Override
    public int getAgiBonus() {
        return agiBonus;
    }

    @Override
    public int getMovementSpeedBonus() {
        return movementSpeedBonus;
    }
}