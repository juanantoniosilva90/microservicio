package com.example.demo.controller;


import com.example.demo.model.Message;

@RestController
@RequestMapping("/api/hello")
public class HelloController {

    // Endpoint GET -> retorna un saludo
    public String sayHello() {
        return "Hola desde el endpoint GET";
    }

    // Endpoint POST -> recibe un objeto y lo retorna
    public Message createMessage(Message message) {
        return message;
    }
}
