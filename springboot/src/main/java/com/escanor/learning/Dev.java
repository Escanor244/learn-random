package com.escanor.learning;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Dev {
    @Autowired
    private Desktop desktop;

    public void now_show(){
        desktop.show();
    }
}
