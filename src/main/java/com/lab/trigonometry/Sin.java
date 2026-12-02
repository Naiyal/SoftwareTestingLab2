
package com.lab.trigonometry;

import com.lab.util.MathFunction;

public class Sin implements MathFunction {

    public Sin() {
    }

    @Override
    public double calculate(double x, double eps) {

        if (!Double.isFinite(x)
                || !Double.isFinite(eps)
                || eps <= 0) {
            return Double.NaN;
        }

        x = Math.IEEEremainder(x, 2 * Math.PI);

        double t = x;
        double s = x;
        int n = 1;

        while (true) {

            t *= -x * x / (2.0 * n * (2 * n + 1));
            s += t;

            if (Math.abs(t) <= eps) {
                break;
            }

            n++;
        }

        return s;
    }
}
