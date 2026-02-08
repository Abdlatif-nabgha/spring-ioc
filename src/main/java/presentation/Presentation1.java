package presentation;

import dao.IDao;
import extension.DaoImpV2;
import metier.MetierImplementation;

/**
 * @auther abdlatif-nabgha
 **/
public class Presentation1 {
    public static void main(String[] args) {
        IDao dao = new DaoImpV2();
        MetierImplementation metier = new MetierImplementation(dao); // via constructor
        //metier.setDao(dao); // injection via setter
        System.out.println(metier.calculate());
    }
}
