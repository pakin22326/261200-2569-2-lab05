public class Ring implements Accessory {

    private String name;
    private int strBonus;
    private int intBonus;

    public Ring(String name, int strBonus, int intBonus) {
        this.name = name;
        this.strBonus = strBonus;
        this.intBonus = intBonus;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getStrBonus() {
        return strBonus;
    }

    @Override
    public int getIntBonus() {
        return intBonus;
    }

    @Override
    public int getAgiBonus() {
        return 0;
    }

    @Override
    public int getMovementSpeedBonus() {
        return 0;
    }
}