public final class SmokeTest {
    public static void main(String[] args) {
        Inventory inventory = new Inventory(); inventory.add("I1", "Resistor", 10);
        assert inventory.adjust("I1", -3).quantity() == 7;
        try { inventory.adjust("I1", -8); throw new AssertionError("negative quantity accepted"); }
        catch (IllegalArgumentException expected) { }
    }
}
