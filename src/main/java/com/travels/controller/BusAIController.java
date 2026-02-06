//package com.travels.controller;
//
//import org.springframework.ai.ollama.OllamaChatClient;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import com.travels.repository.TravelsRepository;
//
//@CrossOrigin("*")
//@RestController
//@RequestMapping("/ai")
//public class BusAIController {
//	
//	@Autowired
//	TravelsRepository repository;
//
//    private final OllamaChatClient chatClient;
//
//    public BusAIController(OllamaChatClient chatClient) {
//        this.chatClient = chatClient;
//    }
//
//    @GetMapping("/ask")
//    public String askAI(@RequestParam String question) {
//
//        String prompt = "You are an AI assistant for a bus management system. Answer clearly.\n\n"
//                + question;
//
//        return chatClient.call(prompt);
//    }
//}


package com.travels.controller;

import java.util.List;

import org.springframework.ai.ollama.OllamaChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.travels.entity.Travels;
import com.travels.repository.TravelsRepository;

@CrossOrigin("*")
@RestController
@RequestMapping("/ai")
public class BusAIController {

    @Autowired
    TravelsRepository repository;

    private final OllamaChatClient chatClient;

    public BusAIController(OllamaChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @GetMapping("/ask")
    public String askAI(@RequestParam String question) {

        // 👉 Fetch all buses from DB
        List<Travels> buses = (List<Travels>) repository.findAll();

        StringBuilder busData = new StringBuilder();

        for (Travels bus : buses) {
            busData.append("Bus Name: ").append(bus.getBusname())
                   .append(", Rating: ").append(bus.getRating())
                   .append(", Bus Number: ").append(bus.getBusno())
                   .append(", From: ").append(bus.getFrom())
                   .append(", To: ").append(bus.getTo())
                   .append("\n");
        }

        // 👉 Send DB data + user question to AI
        String prompt = """
        You are a smart AI assistant for a bus management system.

        Here is bus information from database:
        """ + busData + """

        Now answer the user question clearly and shortly:
        """ + question;

        return chatClient.call(prompt);
    }
}
