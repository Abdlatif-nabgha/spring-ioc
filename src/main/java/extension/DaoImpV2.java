package extension;

import dao.IDao;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service("dao2")
public class DaoImpV2 implements IDao {

    @Override
    public double getData() {
        System.out.println("DaoImpV2 web service version");
        return 11;
    }
}
