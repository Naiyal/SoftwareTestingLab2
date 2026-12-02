package com.lab.util;

import java.nio.file.*; 
import java.io.*;

public class CsvExporter { 
    public static void export(MathFunction f,Path path,double start,double end,double step,
        double eps)throws IOException{
            if(!Double.isFinite(step)||step<=0||!Double.isFinite(start)||
            !Double.isFinite(end)||end<start||(end-start)/step>1000000)
            throw new IllegalArgumentException(); Files.createDirectories
            (path.toAbsolutePath().getParent());try(var w=Files.newBufferedWriter(path))
            {w.write("X,Result\n");for(long i=0;i<=(end-start)/step;i++)
                {double x=start+i*step;w.write(x+","+f.calculate(x,eps)+"\n");}}}}