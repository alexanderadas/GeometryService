package com.letscode.alex.shape;

import com.letscode.alex.annotation.ValidatingShape;

import java.time.LocalDate;

@ValidatingShape
public abstract class PlanarShape {
    private final LocalDate createdDate;
    protected int dim1;
    protected int dim2;
    private final ShapeType shapeType;

    protected PlanarShape(ShapeType shapeType) {
        this.shapeType = shapeType;
        this.createdDate = LocalDate.now();
    }

    protected PlanarShape(int dim1, int dim2, ShapeType shapeType) {
        this(shapeType);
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
