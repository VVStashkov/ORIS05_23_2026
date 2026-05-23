package ru.kpfu.itis.group400.stashkov.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.kpfu.itis.group400.stashkov.security.UserDetailsImpl;
import ru.kpfu.itis.group400.stashkov.service.ChatService;
import ru.kpfu.itis.group400.stashkov.service.UserService;

@Controller
@RequiredArgsConstructor
public class ChatController {
    private final ChatService chatService;
    private final UserService userService;

    @GetMapping("/chat")
    public String chatPage(Model model, @AuthenticationPrincipal UserDetailsImpl currentUser) {
        model.addAttribute("currentUser", currentUser);
        model.addAttribute("messages", chatService.getLast50Messages());
        return "chat";
    }

    @GetMapping("/chat/public")
    public String publicHistory(Model model) {
        model.addAttribute("messages", chatService.getLast50Messages());
        return "public_chat";
    }

    @GetMapping("/chat/my")
    public String myMessages(Model model, @AuthenticationPrincipal UserDetailsImpl currentUser) {
        var user = userService.findByUsername(currentUser.getUsername());
        model.addAttribute("messages", chatService.getMessageEntitiesByUser(user));
        model.addAttribute("currentUser", currentUser);
        return "my_messages";
    }

    @PostMapping("/chat/{id}/delete")
    public String deleteOwnMessage(@PathVariable Long id,
                                   @AuthenticationPrincipal UserDetailsImpl currentUser) {
        var user = userService.findByUsername(currentUser.getUsername());
        try {
            chatService.deleteMessage(id, user, false);
        } catch (SecurityException e) {
        }
        return "redirect:/chat/my";
    }

}