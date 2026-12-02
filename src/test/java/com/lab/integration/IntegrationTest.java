package com.lab.integration;

import com.lab.util.*; 
import com.lab.trigonometry.*; 
import com.lab.logarithm.*; 
import com.lab.system.*;
import java.nio.file.*; 
import java.util.*; 
import java.io.*; 
import org.junit.jupiter.params.ParameterizedTest; 
import org.junit.jupiter.params.provider.*; 
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyDouble;
import static org.mockito.Mockito.*;

class IntegrationTest {

 static final double EPS=1e-13;
 static final List<String> ORDER=List.of(
    "EquationSystem",
    "Tan","Cot","Sec","Csc",
    "Log2","Log3","Log5",
    "Cos","Sin","Ln");

 static Map<Double,Double> table(String n){ return read(n,"tables"); }
 static Map<Double,Double> selected(String n){ return read(n,"selected"); }
 static Map<Double,Double> read(String n,String folder){
    Map<Double,Double> map=new LinkedHashMap<>();
    try(var r=new BufferedReader(new InputStreamReader(Objects.requireNonNull(IntegrationTest.class.getResourceAsStream("/"+folder+"/"+n+".csv")))))
    {
        for(String line;(line=r.readLine())!=null;){String[] a=line.split(",");
    map.put(Double.parseDouble(a[0]),Double.parseDouble(a[1]));}}catch(IOException e){
        throw new UncheckedIOException(e);
    }return map;
}
 static int level(String n){ return switch(n){
 case "EquationSystem" -> 1;
 case "Tan","Cot","Sec","Log2","Log3","Log5" -> 2;
 case "Cos","Csc","Ln" -> 3;
 case "Sin" -> 4;
 default -> throw new IllegalArgumentException(n);
 }; }
 static MathFunction build(String n,int stage){
    if(level(n)>stage){
    var mock=mock(MathFunction.class);var values=table(n);
    when(mock.calculate(anyDouble(),anyDouble())).thenAnswer(a->{double x=a.getArgument(0);
        Double v=values.get(x);if(v==null)throw new IllegalArgumentException(n+" missing reference: "+x);return v;});
        return mock;
    }return switch(n){
        //كيف منربط الكلاسات
case "Sin" -> new Sin();
case "Ln" -> new Ln();
case "Cos" -> new Cos(build("Sin",stage));
case "Tan" -> new Tan(build("Sin",stage),build("Cos",stage));
case "Cot" -> new Cot(build("Sin",stage),build("Cos",stage));
case "Sec" -> new Sec(build("Cos",stage));
case "Csc" -> new Csc(build("Sin",stage));
case "Log2" -> new Log2(build("Ln",stage));
case "Log3" -> new Log3(build("Ln",stage));
case "Log5" -> new Log5(build("Ln",stage));
case "EquationSystem" -> new EquationSystem(build("Sin",stage),build("Cos",stage),build("Tan",stage),build("Cot",stage),build("Sec",stage),build("Csc",stage),build("Ln",stage),build("Log2",stage),build("Log3",stage),build("Log5",stage)); default -> throw new IllegalArgumentException(n);
};}

 static void check(double expected,double actual,String message){
 if(Double.isNaN(expected)) assertTrue(Double.isNaN(actual),message);
 else assertEquals(expected,actual,Math.max(1e-7,Math.abs(expected)*1e-7),message);
 }
 @ParameterizedTest
 @ValueSource(ints={1,2,3,4})
 void stages(int stage) throws IOException {
     var f = build("EquationSystem", stage);
     Path directory = Path.of("target", "integration-csv");
     Files.createDirectories(directory);
     Path output = directory.resolve(String.format(Locale.ROOT, "stage-%02d.csv", stage));
     try (var writer = Files.newBufferedWriter(output)) {
         writer.write("X,Result,Expected\n");
         for (var entry : new TreeMap<>(selected("EquationSystem")).entrySet()) {
             double x = entry.getKey();
             double expected = entry.getValue();
             double actual = f.calculate(x, EPS);
             check(expected,actual,"stage="+stage+" x="+x);
             writer.write(x + "," + actual + "," + expected + "\n");
         }
     }
 }
}
