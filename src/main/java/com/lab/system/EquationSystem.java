package com.lab.system;
import com.lab.util.MathFunction;


public class EquationSystem implements MathFunction {
private final MathFunction sin;
private final MathFunction cos;
private final MathFunction tan;
private final MathFunction cot;
private final MathFunction sec;
private final MathFunction csc;
private final MathFunction ln;
private final MathFunction log2;
private final MathFunction log3;
private final MathFunction log5;



 public EquationSystem(
    MathFunction sin, 
    MathFunction cos, 
    MathFunction tan, 
    MathFunction cot, 
    MathFunction sec, 
    MathFunction csc, 
    MathFunction ln, 
    MathFunction log2, 
    MathFunction log3, 
    MathFunction log5
)
{
    this.sin=sin;this.cos=cos;this.tan=tan;this.cot=cot;this.sec=sec;this.csc=csc;this.ln=ln;
    this.log2=log2;this.log3=log3;this.log5=log5;}
 
    public double calculate(double x,double eps){
        if(x<=0){
            double s=sin.calculate(x,eps), 
            c=cos.calculate(x,eps), 
            t=tan.calculate(x,eps), 
            q=cot.calculate(x,eps), 
            e=sec.calculate(x,eps), 
            z=csc.calculate(x,eps); 
            double a=((((t+s)-z)*(e*s)-(s/s))*q*c)/z; 
            return (Math.pow(a,3)+s-Math.pow(z-((e+q)+c),2))/z-Math.pow((s/((q/z)-q))*t,3); 
        } double l=ln.calculate(x,eps), 
        b=log2.calculate(x,eps), 
        d=log3.calculate(x,eps), 
        f=log5.calculate(x,eps); 
        return (((l*d)/b)-b)+d-Math.pow(Math.pow(f,2),3);}

}
