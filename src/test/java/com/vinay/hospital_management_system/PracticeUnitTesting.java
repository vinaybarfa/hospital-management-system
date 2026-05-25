package com.vinay.hospital_management_system;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class PracticeUnitTesting {

    @Test
    public void operationOnNumber(){
        assertEquals(3,2,1);
    }
}
