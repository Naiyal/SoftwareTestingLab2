package com.lab.logarithm;
import com.lab.util.MathFunction;

public class Log5 implements MathFunction {

private final MathFunction ln;

public Log5(MathFunction ln){
    this.ln=ln;
}
 public double calculate(double x,double eps){
    return ln.calculate(x,eps)/ln.calculate(5.0,eps);
}

}
