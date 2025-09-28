package app.controller;

import app.dao.HotelDAO;
import app.dao.IHotelDAO;
import app.dto.HotelDTO;
import app.dto.RoomDTO;
import app.model.Hotel;
import app.model.Room;
import io.javalin.http.Context;
import io.javalin.http.NotFoundResponse;

import java.util.List;
import java.util.stream.Collectors;

public class HotelController {
    private IHotelDAO hotelDAO = new HotelDAO();

    public void getAllHotels(Context ctx) {
        List<Hotel> hotels = hotelDAO.getAllHotels();
        List<HotelDTO> hotelDTOs = hotels.stream()
                .map(hotel -> new HotelDTO(hotel.getId(), hotel.getName(), hotel.getAddress()))
                .collect(Collectors.toList());
        ctx.json(hotelDTOs);
    }

    public void getHotelById(Context ctx) {
        int id = Integer.parseInt(ctx.pathParam("id"));
        Hotel hotel = hotelDAO.getHotelById(id);
        if (hotel == null) {
            throw new NotFoundResponse("Hotel not found");
        }
        ctx.json(new HotelDTO(hotel));
    }

    public void createHotel(Context ctx) {
        HotelDTO hotelDTO = ctx.bodyAsClass(HotelDTO.class);
        Hotel newHotel = new Hotel(hotelDTO.getName(), hotelDTO.getAddress());
        Hotel createdHotel = hotelDAO.createHotel(newHotel);
        ctx.status(201).json(new HotelDTO(createdHotel));
    }

    public void updateHotel(Context ctx) {
        int id = Integer.parseInt(ctx.pathParam("id"));
        HotelDTO hotelDTO = ctx.bodyAsClass(HotelDTO.class);
        Hotel hotelToUpdate = hotelDAO.getHotelById(id);
        if (hotelToUpdate == null) {
            throw new NotFoundResponse("Hotel not found");
        }
        hotelToUpdate.setName(hotelDTO.getName());
        hotelToUpdate.setAddress(hotelDTO.getAddress());
        Hotel updatedHotel = hotelDAO.updateHotel(hotelToUpdate);
        ctx.json(new HotelDTO(updatedHotel));
    }

    public void deleteHotel(Context ctx) {
        int id = Integer.parseInt(ctx.pathParam("id"));
        Hotel hotelToDelete = hotelDAO.getHotelById(id);
        if (hotelToDelete == null) {
            throw new NotFoundResponse("Hotel not found");
        }
        hotelDAO.deleteHotel(id);
        ctx.status(204); // No Content
    }

    public void getRoomsForHotel(Context ctx){
        int id = Integer.parseInt(ctx.pathParam("id"));
        List<Room> rooms = hotelDAO.getRoomsForHotel(id);
        List<RoomDTO> roomDTOs = rooms.stream().map(RoomDTO::new).collect(Collectors.toList());
        ctx.json(roomDTOs);
    }
}
