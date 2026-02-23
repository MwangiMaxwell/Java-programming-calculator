public abstract class ArithmeticOp implements Operation {
    private final String sign;

    public ArithmeticOp(String sign) {
        this.sign = sign;
    }

    public String symbol() {
        return sign;
    }

    protected abstract long doMath(long x, long y);

    @Override
    public long calculate(long a, long b) {
        return doMath(a, b);
    }
}