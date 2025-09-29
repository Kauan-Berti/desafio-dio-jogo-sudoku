package br.com.dio.model;

public class Space {
    //Attributes
    private Integer actual;
    private final int expected;
    private final boolean fixed;

    //Constructor
    public Space(final int expected,final boolean fixed) {
        this.expected = expected;
        this.fixed = fixed;
        if (fixed) {
            actual = expected;
        }
    }

    //Getters and Setters
    public Integer getActual() {
        return actual;
    }

    public void setActual(final Integer actual) {
        if (fixed) return;
        this.actual = actual;
    }

    public int getExpected() {
        return expected;
    }

    public boolean isFixed() {
        return fixed;
    }

    //Methods
    public void clearSpace() {
        setActual(null);
    }
}
