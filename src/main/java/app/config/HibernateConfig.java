package app.config;


import app.model.Hotel;
import app.model.Room;
import jakarta.persistence.EntityManagerFactory;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;

import java.util.Properties;

public class HibernateConfig {
    private static EntityManagerFactory emf;

    public static EntityManagerFactory getEntityManagerFactory() {
        if (emf == null) {
            Configuration configuration = new Configuration();
            Properties props = new Properties();
            // Tilpas til din PostgreSQL-opsætning
            props.put("hibernate.connection.url", "jdbc:postgresql://localhost:5432/hotel");
            props.put("hibernate.connection.username", "postgres");
            props.put("hibernate.connection.password", "postgres");
            props.put("hibernate.show_sql", "true");
            props.put("hibernate.hbm2ddl.auto", "update"); // 'update' eller 'create'
            props.put("hibernate.dialect", "org.hibernate.dialect.PostgreSQLDialect");

            configuration.setProperties(props);

            // Tilføj entity-klasser
            configuration.addAnnotatedClass(Hotel.class);
            configuration.addAnnotatedClass(Room.class);

            ServiceRegistry serviceRegistry = new StandardServiceRegistryBuilder().applySettings(configuration.getProperties()).build();
            SessionFactory sf = configuration.buildSessionFactory(serviceRegistry);
            emf = sf.unwrap(EntityManagerFactory.class);
        }
        return emf;
    }
}