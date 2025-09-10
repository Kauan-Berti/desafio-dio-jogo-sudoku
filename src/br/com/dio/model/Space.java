package br.com.dio.model;

public class Space {
    //Attributes
    private Integer actual;
    private final int expectec;
    private final boolean fixed;

    //Constructor
    public Space(final int expectec,final boolean fixed) {
        this.expectec = expectec;
        this.fixed = fixed;
        if (fixed) {
            actual = expectec;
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
        return expectec;
    }

    public boolean isFixed() {
        return fixed;
    }

    //Methods
    public void clearSpace() {
        setActual(null);
    }
}
