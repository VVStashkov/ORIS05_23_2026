package ru.kpfu.itis.group400.stashkov.handler;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import ru.kpfu.itis.group400.stashkov.dto.MessageDto;
import ru.kpfu.itis.group400.stashkov.model.User;
import ru.kpfu.itis.group400.stashkov.service.ChatService;
import ru.kpfu.itis.group400.stashkov.service.UserService;

import java.security.Principal;

@Controller
@RequiredArgsConstructor
@Slf4j
public class ChatMessageHandler {

    private final ChatService chatService;
    private final UserService userService;

    @MessageMapping("/send")
    @SendTo("/topic/messages")
    public MessageDto sendMessage(@Payload String content, Principal principal) {
        if (principal == null) {
            throw new RuntimeException("Not authenticated");
        }
        User author = userService.findByUsername(principal.getName());
        var saved = chatService.saveMessage(content, author);
        return new MessageDto(saved.getContent(), author.getUsername(), saved.getSentAt());
    }
}