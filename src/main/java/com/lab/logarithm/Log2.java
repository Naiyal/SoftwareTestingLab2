package com.lab.logarithm;
import com.lab.util.MathFunction;

public class Log2 implements MathFunction {
private final MathFunction ln;

public Log2(MathFunction ln){this.ln=ln;}
public double calculate(double x,double eps){
    return ln.calculate(x,eps)/ln.calculate(2.0,eps);
}

}
