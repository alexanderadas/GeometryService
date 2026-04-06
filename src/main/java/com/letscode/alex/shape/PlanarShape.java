package com.letscode.alex.shape;

import com.letscode.alex.exception.IllegalDimensionException;

import java.time.LocalDate;

public abstract class PlanarShape {
    private final LocalDate createdDate;
    private final int dim1;
    private final int dim2;
    private final ShapeType shapeType;

    public abstract static class ShaperBuilder {
        private int dim1;
        private int dim2;

        protected void dim1(int dim1) {
            if (dim1 <= 0) {
                throw new IllegalDimensionException();
            }
            this.dim1 = dim1;
        }

        protected void dim2(int dim2) {
            if (dim2 <= 0) {
                throw new IllegalDimensionException();
            }
            this.dim2 = dim2;
        }
        public abstract PlanarShape build();

        protected int getDim1() {
            return dim1;
        }

        protected int getDim2() {
            return dim2;
        }
    }

    protected PlanarShape(int dim1, int dim2, ShapeType shapeType) {
        this.shapeType = shapeType;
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

    public ShapeType getShapeType() {
        return shapeType;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

}
