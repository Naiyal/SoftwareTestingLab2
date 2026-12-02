package com.lab.trigonometry;

import com.lab.util.MathFunction;

public class Csc implements MathFunction {
private final MathFunction sin;

public Csc(MathFunction sin){
    this.sin=sin;
}
public double calculate(double x,double eps){
    return divide(1,sin.calculate(x,eps));
}
private double divide(double a,double b){
    return Math.abs(b)<1e-14?Double.NaN:a/b;
}
}
