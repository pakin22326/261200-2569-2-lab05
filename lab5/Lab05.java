public class Lab05 {

    public static void main(String[] args) {

        // Create RPG characters
        Wizard wizard = new Wizard("Gandalf");
        Knight knight = new Knight("Arthur");

        // Create accessories
        Ring magicRing = new Ring("Magic Ring", 5, 10);
        Boots speedBoots = new Boots("Swift Boots", 3, 5);


        System.out.println("===== INITIAL STATUS =====");
        wizard.getStatus();
        knight.getStatus();



        System.out.println("\n===== EQUIP ACCESSORIES =====");

        wizard.equip(magicRing);
        knight.equip(speedBoots);


        System.out.println("\n===== STATUS AFTER EQUIPPING =====");
        wizard.getStatus();
        knight.getStatus();


        System.out.println("\n===== COMBAT =====");

        // Wizard attacks Knight
        wizard.attack(knight);

        // Knight uses Shield Block
        knight.useSkill(knight);

        // Wizard attacks Knight again
        wizard.attack(knight);

        // Knight attacks Wizard
        knight.attack(wizard);

        // Wizard uses Fire Spell
        wizard.useSkill(knight);


        System.out.println("\n===== STATUS AFTER COMBAT =====");
        wizard.getStatus();
        knight.getStatus();

        System.out.println("\n===== WIZARD RE SP =====");
        wizard.recoverSP();

        System.out.println("\n===== UNEQUIP ACCESSORIES =====");

        wizard.unequip(magicRing);
        knight.unequip(speedBoots);


        System.out.println("\n===== FINAL STATUS =====");
        wizard.getStatus();
        knight.getStatus();
    }
}