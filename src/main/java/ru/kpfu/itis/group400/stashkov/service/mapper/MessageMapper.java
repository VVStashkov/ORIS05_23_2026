package ru.kpfu.itis.group400.stashkov.service.mapper;

import org.springframework.stereotype.Service;
import ru.kpfu.itis.group400.stashkov.dto.MessageDto;
import ru.kpfu.itis.group400.stashkov.model.ChatMessage;

@Service
public class MessageMapper {

    public MessageDto  toDto(ChatMessage m) {
        return new MessageDto(m.getContent(), m.getAuthor().getUsername(), m.getSentAt());

    }

}
