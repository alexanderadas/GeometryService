package com.letscode.alex.shape;

import java.time.LocalDate;

public abstract class PlainShape {
    private LocalDate createdDate;
    private final int dim1;
    private final int dim2;

    protected PlainShape(int dim1, int dim2) {
        createdDate = LocalDate.now();
        this.dim1 = dim1;
        this.dim2 = dim2;
    }

    public int getDim1() {
        return dim1;
    }

    public int getDim2() {
        return dim2;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }
}
