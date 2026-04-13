package com.letscode.alex.shape;

import com.letscode.alex.annotation.ValidatingShape;

import java.time.LocalDate;

@ValidatingShape
public abstract class PlanarShape {
    private final LocalDate createdDate;
    private final int dim1;
    private final int dim2;
    private final ShapeType shapeType;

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
