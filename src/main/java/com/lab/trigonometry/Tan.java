package com.lab.trigonometry;

import com.lab.util.MathFunction;

public class Tan implements MathFunction {

private final MathFunction sin;
private final MathFunction cos;

 public Tan(MathFunction sin, MathFunction cos){this.sin=sin;this.cos=cos;

 }
 public double calculate(double x,double eps)

 {
    return divide(sin.calculate(x,eps),cos.calculate(x,eps));

 }
private double divide(double a,double b){return Math.abs(b)<1e-14?Double.NaN:a/b;

}
}
