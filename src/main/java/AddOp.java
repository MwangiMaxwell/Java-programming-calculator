public class AddOp extends ArithmeticOp {
    public AddOp() {
        super("+");
    }

    @Override
    protected long doMath(long x, long y) {
        return x + y;
    }
}