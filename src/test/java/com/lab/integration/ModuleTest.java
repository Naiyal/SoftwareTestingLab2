package com.lab.integration;

import org.junit.jupiter.params.ParameterizedTest; 
import org.junit.jupiter.params.provider.ValueSource; 
import static org.junit.jupiter.api.Assertions.*;

class ModuleTest { 
    @ParameterizedTest 
    @ValueSource(strings=
        {"Sin","Ln","Cos","Tan","Cot","Sec","Csc","Log2","Log3","Log5","EquationSystem"}) 
        void referenceValues(String n){
            var f=IntegrationTest.build(n,4);
            IntegrationTest.selected(n).forEach((x,y)->IntegrationTest.check(y,f.calculate(x,1e-13),n+" x="+x));
        } 
    }