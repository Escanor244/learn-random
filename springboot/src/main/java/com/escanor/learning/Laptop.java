package com.escanor.learning;

import org.springframework.stereotype.Component;

@Component
class Laptop implements Desktop{

    public void show(){
        System.out.println("This is a laptop");
    }
}
