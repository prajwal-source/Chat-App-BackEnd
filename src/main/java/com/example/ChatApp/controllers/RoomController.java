package com.example.ChatApp.controllers;

import com.example.ChatApp.Repositories.RoomRepo;
import com.example.ChatApp.entities.Message;
import com.example.ChatApp.entities.Room;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.MessagingAdviceBean;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
@CrossOrigin("*")
@RequestMapping("/api/v1/rooms")
public class RoomController {
    private RoomRepo roomRepo;
    public RoomController(RoomRepo roomRepo){
        this.roomRepo=roomRepo;
    }
    //create room
    @PostMapping
    public ResponseEntity<?> createRoom(@RequestBody String roomId){

        roomId=roomId.trim();

        if(roomRepo.findByRoomId(roomId)!=null){
            return  ResponseEntity.badRequest().body("Room Already Exist");
        }

        Room room= new Room();

        room.setRoomId(roomId);

        Room  saveRoom=roomRepo.save(room);

        return ResponseEntity.status(HttpStatus.CREATED).body(room);

    }
    // Test Get all room

//     @GetMapping ("/get")
//     public List<Room> getAllRooms(){
//        List<Room> res=roomRepo.findAll();
//        return res;
//     }

    // Get Room

    @GetMapping ("/{roomId}")
    public ResponseEntity<?> getRoom(@PathVariable String roomId){
        roomId=roomId.trim();
        Room room=roomRepo.findByRoomId(roomId);
        if (room==null){
            return ResponseEntity.badRequest().body("Room Not Found...");
        }
        else{
            return ResponseEntity.ok(room);
        }
    }

// to get message
@CrossOrigin(origins = "http://localhost:5173")
    @GetMapping("/{roomId}/messages")
    public ResponseEntity<List<Message>> getMessage(
            @PathVariable String roomId,
            @RequestParam(value = "page", defaultValue = "0", required = false) int page,
            @RequestParam(value = "size", defaultValue = "20", required = false) int size) {

        roomId = roomId.trim();
        Room room = roomRepo.findByRoomId(roomId);

        if (room == null) {
            return ResponseEntity.badRequest().build();
        }

        List<Message> messages = room.getMessage();
        int total = messages.size();

        // Calculate pagination from the end of the list
        int start = Math.max(0, total - (page + 1) * size);
        int end = Math.min(total, start + size);

        // Edge case: if start >= end, return empty
        if (start >= end) {
            return ResponseEntity.ok(Collections.emptyList());
        }

        List<Message> paginatedMessages = messages.subList(start, end);
        return ResponseEntity.ok(paginatedMessages);
    }


}
