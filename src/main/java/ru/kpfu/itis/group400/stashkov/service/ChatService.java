package ru.kpfu.itis.group400.stashkov.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.kpfu.itis.group400.stashkov.dto.MessageDto;
import ru.kpfu.itis.group400.stashkov.model.ChatMessage;
import ru.kpfu.itis.group400.stashkov.model.User;
import ru.kpfu.itis.group400.stashkov.repository.ChatMessageRepository;
import ru.kpfu.itis.group400.stashkov.service.mapper.MessageMapper;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ChatService {

    private final ChatMessageRepository messageRepository;
    private final MessageMapper messageMapper;

    @Transactional
    public ChatMessage saveMessage(String content, User author) {
        ChatMessage msg = new ChatMessage();
        msg.setContent(content);
        msg.setAuthor(author);
        return messageRepository.save(msg);
    }

    public List<MessageDto> getLast50Messages() {
        return messageRepository.findTop50ByOrderBySentAtDesc().stream()
                .map(messageMapper::toDto)
                .collect(Collectors.toList());
    }

    public List<MessageDto> getMessagesByUser(User user) {
        return messageRepository.findByAuthor(user).stream()
                .map(messageMapper::toDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public void deleteMessage(Long id, User currentUser, boolean isAdmin) {
        ChatMessage message = messageRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Message not found"));
        if (!isAdmin && !message.getAuthor().getId().equals(currentUser.getId())) {
            throw new SecurityException("You can delete only your own messages");
        }
        messageRepository.delete(message);
    }
    public List<ChatMessage> getMessageEntitiesByUser(User user) {
        return messageRepository.findByAuthor(user);
    }
}