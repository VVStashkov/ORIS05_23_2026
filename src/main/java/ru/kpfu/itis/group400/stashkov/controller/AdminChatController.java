package ru.kpfu.itis.group400.stashkov.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import ru.kpfu.itis.group400.stashkov.dto.MessageDto;
import ru.kpfu.itis.group400.stashkov.repository.ChatMessageRepository;
import ru.kpfu.itis.group400.stashkov.service.ChatService;
import ru.kpfu.itis.group400.stashkov.service.mapper.MessageMapper;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminChatController {

    private final ChatMessageRepository messageRepository;
    private final ChatService chatService;
    private final MessageMapper messageMapper;

    @GetMapping("/messages")
    public List<MessageDto> getAllMessages() {
        return messageRepository.findAll().stream()
                .map(messageMapper::toDto)
                .collect(Collectors.toList());
    }

    @DeleteMapping("/messages/{id}")
    public ResponseEntity<?> deleteMessage(@PathVariable Long id) {
        try {
            chatService.deleteMessage(id, null, true);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}