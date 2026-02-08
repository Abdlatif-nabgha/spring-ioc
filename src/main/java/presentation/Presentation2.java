package presentation;

import dao.IDao;
import metier.IMetier;

import java.io.File;
import java.io.FileNotFoundException;
import java.lang.reflect.Method;
import java.util.Scanner;

/**
 * @auther abdlatif-nabgha
 **/
public class Presentation2 {
    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(new File("config.txt"))) {
            // IDao dao = new IDaoImpV1();
            String daoClassName = scanner.nextLine(); // charger la nom de la class en memoire
            Class cDao = Class.forName(daoClassName);
            IDao dao = (IDao) cDao.getConstructor().newInstance();

            // MetierImplementation metier = new MetierImplementation(dao);
            String metierClassName = scanner.nextLine();
            Class cMetier = Class.forName(metierClassName);
            IMetier metier = (IMetier) cMetier.getConstructor().newInstance();

            // metier.setDao(dao);
            Method setData = cMetier.getDeclaredMethod("setData", String.class);
            setData.setAccessible(true); // if method private it will be invoke
            setData.invoke(metier, dao);
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }
}
