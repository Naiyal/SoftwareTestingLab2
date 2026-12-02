package com.lab.trigonometry;

import com.lab.util.MathFunction;

public class Cos implements MathFunction {

private final MathFunction sin;

 public Cos(MathFunction sin){
    this.sin=sin;
}
 public double calculate(double x,double eps){
    return sin.calculate(x+Math.PI/2,eps);
}

}
