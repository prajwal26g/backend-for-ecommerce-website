package com.codewithmosh.store.controllers;

import org.apache.logging.log4j.message.Message;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController//Essentially building an api
public class MessageController
{
    @RequestMapping("/hello")
    public Message sayHello()
    {
        return new Message("Hello World");
    }
}
