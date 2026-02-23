public enum NumberBase {
    HEX(16, "HEX"),
    DEC(10, "DEC"),
    OCT(8,  "OCT"),
    BIN(2,  "BIN");

    private final int base;
    private final String text;

    NumberBase(int base, String text) {
        this.base = base;
        this.text = text;
    }

    public int radix() { return base; }
    public String label() { return text; }
}