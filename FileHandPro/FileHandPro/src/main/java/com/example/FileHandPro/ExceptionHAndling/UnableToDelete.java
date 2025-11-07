package com.example.FileHandPro.ExceptionHAndling;

import org.aspectj.bridge.IMessage;

public class UnableToDelete extends RuntimeException{
   public  UnableToDelete(String mesage){
        super(mesage);
    }
}
