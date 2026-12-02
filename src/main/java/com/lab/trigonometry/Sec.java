package com.lab.trigonometry;

import com.lab.util.MathFunction;

public class Sec implements MathFunction {

private final MathFunction cos;

public Sec(MathFunction cos){this.cos=cos;}
 public double calculate(double x,double eps){
    return divide(1,cos.calculate(x,eps));}
private double divide(double a,double b){
    return Math.abs(b)<1e-14?Double.NaN:a/b;}
}
