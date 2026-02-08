package dao;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

@Repository("dao") // creer moi un objet de cet class au moment de demarrage
public class DaoImplementation implements IDao {

    @Override
    public double getData() {
        System.out.println("Database version");
        double temperature;
        temperature = 23;
        return temperature;
    }
}
