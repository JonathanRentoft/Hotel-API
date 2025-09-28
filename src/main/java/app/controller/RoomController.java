package app.controller;

import app.dao.HotelDAO;
import app.dao.IHotelDAO;
import app.dto.RoomDTO;
import app.model.Hotel;
import app.model.Room;
import io.javalin.http.Context;
import io.javalin.http.NotFoundResponse;

public class RoomController {
    private IHotelDAO hotelDAO = new HotelDAO();

    public void createRoom(Context ctx) {
        int hotelId = Integer.parseInt(ctx.pathParam("hotelId"));
        Hotel hotel = hotelDAO.getHotelById(hotelId);
        if (hotel == null) {
            throw new NotFoundResponse("Hotel not found");
        }

        RoomDTO roomDTO = ctx.bodyAsClass(RoomDTO.class);
        Room newRoom = new Room(roomDTO.getNumber(), roomDTO.getPrice());
        hotelDAO.addRoomToHotel(hotelId, newRoom);

        ctx.status(201).json(new RoomDTO(newRoom));
    }

    public void updateRoom(Context ctx) {
        int hotelId = Integer.parseInt(ctx.pathParam("hotelId"));
        int roomId = Integer.parseInt(ctx.pathParam("roomId"));
        Hotel hotel = hotelDAO.getHotelById(hotelId);
        if (hotel == null) {
            throw new NotFoundResponse("Hotel not found");
        }

        Room roomToUpdate = hotel.getRooms()
                .stream()
                .filter(r -> r.getId().equals(roomId))
                .findFirst()
                .orElseThrow(() -> new NotFoundResponse("Room not found"));

        RoomDTO roomDTO = ctx.bodyAsClass(RoomDTO.class);
        roomToUpdate.setNumber(roomDTO.getNumber());
        roomToUpdate.setPrice(roomDTO.getPrice());

        hotelDAO.updateHotel(hotel); // merge hotel to update rooms
        ctx.json(new RoomDTO(roomToUpdate));
    }

    public void deleteRoom(Context ctx) {
        int hotelId = Integer.parseInt(ctx.pathParam("hotelId"));
        int roomId = Integer.parseInt(ctx.pathParam("roomId"));
        Hotel hotel = hotelDAO.getHotelById(hotelId);
        if (hotel == null) {
            throw new NotFoundResponse("Hotel not found");
        }

        Room roomToRemove = hotel.getRooms()
                .stream()
                .filter(r -> r.getId().equals(roomId))
                .findFirst()
                .orElseThrow(() -> new NotFoundResponse("Room not found"));

        hotel.getRooms().remove(roomToRemove);
        hotelDAO.updateHotel(hotel);
        ctx.status(204);
    }
}
