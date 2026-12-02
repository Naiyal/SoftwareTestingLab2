
package com.lab.logarithm;

import com.lab.util.MathFunction;

public class Ln implements MathFunction {

    public Ln() {
    }

    @Override
    public double calculate(double x, double eps) {

        if (!Double.isFinite(x)
                || x <= 0
                || !Double.isFinite(eps)
                || eps <= 0) {
            return Double.NaN;
        }

        int k = 0;

        while (x > 2) {
            x /= 2;
            k++;
        }

        while (x < 1) {
            x *= 2;
            k--;
        }

        return series(x, eps / (Math.abs(k) + 1))
                + k * series(2, eps / (Math.abs(k) + 1));
    }

    private double series(double x, double eps) {

        double z = (x - 1) / (x + 1);
        double t = z;
        double s = z;

        int n = 1;

        while (true) {

            t *= z * z;

            double a = t / (2 * n + 1);
            s += a;

            if (Math.abs(a) * 2 <= eps / 2) {
                break;
            }

            n++;
        }

        return 2 * s;
    }
}
