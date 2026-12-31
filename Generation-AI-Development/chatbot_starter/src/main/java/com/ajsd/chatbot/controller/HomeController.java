package com.ajsd.chatbot.controller;

import com.ajsd.chatbot.model.ConversationContext;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;

@Controller
public class HomeController {

    @GetMapping("/") // or @RequestMapping(value = "/", method = RequestMethod.GET)
    public String home(HttpSession session, Model model) {
        // Bind the conversation stored in the session to the template on first render
        ConversationContext context = (ConversationContext) session.getAttribute("conversationContext");
        model.addAttribute("conversation",
                context != null ? context.getConversation() : new ArrayList<>());
        return "index";
    }

}
