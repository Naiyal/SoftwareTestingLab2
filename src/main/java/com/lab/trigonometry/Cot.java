package com.lab.trigonometry;

import com.lab.util.MathFunction;

public class Cot implements MathFunction {

private final MathFunction sin;
private final MathFunction cos;

public Cot(MathFunction sin, MathFunction cos){
    this.sin=sin;this.cos=cos;
}
public double calculate(double x,double eps){
    return divide(cos.calculate(x,eps),sin.calculate(x,eps));
}
private double divide(double a,double b){
    return Math.abs(b)<1e-14?Double.NaN:a/b;
}
}
