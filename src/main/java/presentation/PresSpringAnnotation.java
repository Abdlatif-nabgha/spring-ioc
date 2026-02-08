package presentation;

import metier.IMetier;
import metier.MetierImplementation;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * @auther abdlatif-nabgha
 **/
public class PresSpringAnnotation {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext("dao", "extension", "metier");
        IMetier metier = context.getBean(IMetier.class);
        System.out.println(metier.calculate());
    }
}
