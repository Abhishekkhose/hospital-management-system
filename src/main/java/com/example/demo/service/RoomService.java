package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Room;
import com.example.demo.repository.RoomRepository;

@Service
public class RoomService {

	@Autowired
    private RoomRepository repository;

    public Room saveRoom(Room room) { return repository.save(room); }
    public List<Room> getAllRooms() { return repository.findAll(); }
    public Room getRoomById(Long id) { return repository.findById(id).orElse(null); }

    public Room updateRoom(Long id, Room details) {
        Room existing = repository.findById(id).orElse(null);
        if (existing != null) {
            existing.setRoomNumber(details.getRoomNumber());
            existing.setRoomType(details.getRoomType());
            existing.setOccupied(details.isOccupied());
            return repository.save(existing);
        }
        return null;
    }

    public String deleteRoom(Long id) {
        repository.deleteById(id);
        return "Room deleted ! " + id;
    }
}
