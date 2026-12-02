package com.lab.integration;

import com.lab.App;
import com.lab.util.*;
import com.lab.trigonometry.*;
import com.lab.logarithm.*;
import java.nio.file.*;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;

class AdditionalTest {
    private static final double EPS = 1e-13;
    @TempDir Path temp;

    @ParameterizedTest
    @ValueSource(doubles = {Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY})
    void nonFiniteArguments(double x) {
        assertTrue(Double.isNaN(new Sin().calculate(x, EPS)));
        assertTrue(Double.isNaN(new Ln().calculate(x, EPS)));
    }

    @ParameterizedTest
    @ValueSource(doubles = {0, -1, Double.NaN, Double.POSITIVE_INFINITY})
    void invalidPrecision(double eps) {
        assertTrue(Double.isNaN(new Sin().calculate(1, eps)));
        assertTrue(Double.isNaN(new Ln().calculate(1, eps)));
    }

    @ParameterizedTest
    @ValueSource(doubles = {0, -1, -10})
    void invalidLogDomain(double x) {
        for (MathFunction f : List.of(new Ln(), new Log2(new Ln()), new Log3(new Ln()), new Log5(new Ln())))
            assertTrue(Double.isNaN(f.calculate(x, EPS)));
    }

    @Test void singularities() {
        MathFunction zero = (x, eps) -> 0;
        MathFunction one = (x, eps) -> 1;
        assertTrue(Double.isNaN(new Tan(one, zero).calculate(1, EPS)));
        assertTrue(Double.isNaN(new Cot(zero, one).calculate(1, EPS)));
        assertTrue(Double.isNaN(new Sec(zero).calculate(1, EPS)));
        assertTrue(Double.isNaN(new Csc(zero).calculate(1, EPS)));
    }

    @ParameterizedTest
    @ValueSource(doubles = {-0.7, 0.7, 2.1})
    void periodicity(double x) {
        for (String name : List.of("Sin", "Cos", "Tan", "Cot", "Sec", "Csc")) {
            MathFunction f = IntegrationTest.build(name, 4);
            double period = name.equals("Tan") || name.equals("Cot") ? Math.PI : 2*Math.PI;
            assertEquals(f.calculate(x, EPS), f.calculate(x+period, EPS), 1e-9, name);
        }
    }

    @Test void csvContent() throws Exception {
        Path path = temp.resolve("nested/test.csv");
        new CsvExporter();
        CsvExporter.export((x, eps) -> x*x, path, 0, 1, 0.5, EPS);
        assertEquals(List.of("X,Result", "0.0,0.0", "0.5,0.25", "1.0,1.0"), Files.readAllLines(path));
    }

    @Test void invalidCsvRanges() {
        double[][] cases = {{0,1,Double.NaN},{0,1,0},{0,1,-1},{Double.NaN,1,1},{0,Double.POSITIVE_INFINITY,1},{2,1,1},{0,1000001,1}};
        for (double[] c : cases)
            assertThrows(IllegalArgumentException.class, () -> CsvExporter.export((x,e)->x,temp.resolve("bad.csv"),c[0],c[1],c[2],EPS));
    }

    @Test void appExportsAllModules() throws Exception {
        new App();
        App.main(new String[]{"0.5"});
        App.main(new String[0]);
        for (String name : IntegrationTest.ORDER) {
            Path file = Path.of("csv",name+".csv");
            assertTrue(Files.exists(file), name);
            assertEquals("X,Result", Files.readAllLines(file).getFirst());
        }
    }
}
