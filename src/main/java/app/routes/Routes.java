package app.routes;

import app.controller.HotelController;
import app.controller.RoomController;
import io.javalin.Javalin;

public class Routes {
    public static void registerRoutes(Javalin app) {
        HotelController hotelController = new HotelController();
        RoomController roomController = new RoomController();

        // Hotel routes
        app.get("/hotel", hotelController::getAllHotels);
        app.post("/hotel", hotelController::createHotel);
        app.get("/hotel/{id}", hotelController::getHotelById);
        app.put("/hotel/{id}", hotelController::updateHotel);
        app.delete("/hotel/{id}", hotelController::deleteHotel);
        app.get("/hotel/{id}/rooms", hotelController::getRoomsForHotel);

        // Room routes (nested under hotel)
        app.post("/hotel/{hotelId}/room", roomController::createRoom);
        app.put("/hotel/{hotelId}/room/{roomId}", roomController::updateRoom);
        app.delete("/hotel/{hotelId}/room/{roomId}", roomController::deleteRoom);
    }
}
