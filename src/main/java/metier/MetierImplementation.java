package metier;

import dao.IDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service("metier")
public class MetierImplementation implements IMetier {
    //  Loose coupling  ✅
    // Loose coupling means a class depends on an abstraction (interface),
    // not on a concrete implementation.

    private IDao dao;
    public MetierImplementation(@Qualifier("dao2") IDao dao) {
        this.dao = dao;
    }

    // used to inject into the dao variable an object
    // of a class that implements the IDao interface

    public void setDao(IDao dao) {
        this.dao = dao;
    }

    @Override
    public double calculate() {
        double temperature1 = dao.getData();
        double temperature2;
        temperature2 = temperature1 + 23;
        return temperature2;
    }
}
