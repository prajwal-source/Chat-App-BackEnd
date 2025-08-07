package com.example.ChatApp.controllers;

import com.example.ChatApp.Repositories.RoomRepo;
import com.example.ChatApp.entities.Message;
import com.example.ChatApp.entities.Room;
import com.example.ChatApp.payLoad.MessageRequest;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@CrossOrigin("http://localhost:5173")
public class ChatController {
    private RoomRepo roomRepo;
    public ChatController(RoomRepo roomRepo){
        this.roomRepo=roomRepo;
    }
    // /app/sendMessage
    @MessageMapping("/sendMessage/{roomId}")
    @SendTo("/topic/room/{roomId}")
    public Message sendMessage(@DestinationVariable String roomId,
                               @RequestBody MessageRequest request){
        Room room=roomRepo.findByRoomId(request.getRoomId());
        Message message= new Message();
        message.setContent(request.getContent());
        message.setSender(request.getSender());
        message.setTimeStamp(LocalDateTime.now());
        if(room!=null){
            room.getMessage().add(message);
            roomRepo.save(room);
        }
        else {
            throw new RuntimeException("Room Not Found ");
        }
        return message;
    }

}
