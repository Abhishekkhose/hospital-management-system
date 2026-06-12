package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Room;
import com.example.demo.service.RoomService;

@RestController
@RequestMapping("/rooms")
public class RoomController {
	
	@Autowired
    private RoomService service;

    @PostMapping
    public Room addRoom(@RequestBody Room room) { return service.saveRoom(room); }

    @GetMapping
    public List<Room> findAllRooms() { return service.getAllRooms(); }

    @GetMapping("/{id}")
    public Room findRoomById(@PathVariable Long id) { return service.getRoomById(id); }

    @PutMapping("/{id}")
    public Room updateRoom(@PathVariable Long id, @RequestBody Room room) { return service.updateRoom(id, room); }

    @DeleteMapping("/{id}")
    public String deleteRoom(@PathVariable Long id) { return service.deleteRoom(id); }

}
