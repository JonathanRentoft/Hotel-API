package app.dao;

import app.config.HibernateConfig;
import app.model.Hotel;
import app.model.Room;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.TypedQuery;
import java.util.List;

public class HotelDAO implements IHotelDAO {
    private EntityManagerFactory emf = HibernateConfig.getEntityManagerFactory();

    @Override
    public List<Hotel> getAllHotels() {
        try (EntityManager em = emf.createEntityManager()) {
            TypedQuery<Hotel> query = em.createQuery("SELECT h FROM Hotel h", Hotel.class);
            return query.getResultList();
        }
    }

    @Override
    public Hotel getHotelById(int id) {
        try (EntityManager em = emf.createEntityManager()) {
            return em.find(Hotel.class, id);
        }
    }

    @Override
    public Hotel createHotel(Hotel hotel) {
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            em.persist(hotel);
            em.getTransaction().commit();
            return hotel;
        }
    }

    @Override
    public Hotel updateHotel(Hotel hotel) {
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            Hotel updatedHotel = em.merge(hotel);
            em.getTransaction().commit();
            return updatedHotel;
        }
    }

    @Override
    public void deleteHotel(int id) {
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            Hotel hotel = em.find(Hotel.class, id);
            if (hotel != null) {
                em.remove(hotel);
            }
            em.getTransaction().commit();
        }
    }

    @Override
    public Room addRoomToHotel(int hotelId, Room room) {
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            Hotel hotel = em.find(Hotel.class, hotelId);
            if (hotel != null) {
                hotel.addRoom(room);
                em.merge(hotel);
            }
            em.getTransaction().commit();
            return room;
        }
    }

    @Override
    public List<Room> getRoomsForHotel(int hotelId) {
        try (EntityManager em = emf.createEntityManager()) {
            TypedQuery<Room> query = em.createQuery("SELECT r FROM Room r WHERE r.hotel.id = :hotelId", Room.class);
            query.setParameter("hotelId", hotelId);
            return query.getResultList();
        }
    }
}
