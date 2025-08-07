package com.example.ChatApp.Repositories;

import com.example.ChatApp.entities.Room;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface RoomRepo extends MongoRepository<Room,String> {
    Room findByRoomId(String roomId);
}
