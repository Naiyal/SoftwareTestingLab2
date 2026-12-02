package com.lab.logarithm;
import com.lab.util.MathFunction;

public class Log3 implements MathFunction {

private final MathFunction ln;

public Log3(MathFunction ln){this.ln=ln;}

public double calculate(double x,double eps){
    return ln.calculate(x,eps)/ln.calculate(3.0,eps);
}

}
