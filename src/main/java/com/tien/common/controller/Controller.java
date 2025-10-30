package com.tien.common.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
    @GetMapping("/hello")
    public String helloWorld() {
        return Thread.currentThread().getName(); //mỗi một request thì sẽ có một threads
        //ThreadLocal: lưu trữ từng context cho thread
    }
}
