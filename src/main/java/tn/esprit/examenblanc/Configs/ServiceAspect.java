package tn.esprit.examenblanc.Configs;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ServiceAspect {

    /**
     * Q4 : Affiche "Exécution Réussie !" après chaque méthode dont
     *      le nom commence par "ajouter" dans la couche service.
     */
    @After("execution(* tn.esprit.examenblanc.Services.Imp..ajouter*(..))")
    public void afficherExecutionReussie(JoinPoint joinPoint) {
        System.out.println("Exécution Réussie !");
    }
}
