package app.dao;



import app.model.Hotel;
import app.model.Room;

import java.util.List;

public interface IHotelDAO {
    List<Hotel> getAllHotels();
    Hotel getHotelById(int id);
    Hotel createHotel(Hotel hotel);
    Hotel updateHotel(Hotel hotel);
    void deleteHotel(int id);
    Room addRoomToHotel(int hotelId, Room room);
    List<Room> getRoomsForHotel(int hotelId);
}