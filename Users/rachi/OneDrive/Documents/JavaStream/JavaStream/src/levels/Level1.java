package levels;

import models.Teacher;
import utils.Data;

import java.util.List;

public class Level1 {

    public static void main(String[] args) {
        List<Teacher> teachers = Data.employees();

        /*
         * TO DO 1: Afficher tous les enseignants
         */
        teachers.stream().forEach(t -> System.out.println(t));

        /*
         * TO DO 2: Afficher les enseignants dont le nom commence par la lettre n
         */
        teachers.stream().filter(t -> t.getName().toLowerCase().startsWith("n")).forEach(t ->System.out.println(t));

        /*
         * TO DO 3: Afficher les enseignants dont le nom commence par la lettre n et le salaire > 100000
         */
        teachers.stream().filter(t ->t.getName().toLowerCase().startsWith("n")).filter(t->t.getSalary()>100000).forEach(t ->System.out.println(t));

        /*
         * TO DO 4: Afficher les enseignants JAVA triés par salaire (éliminer les redondances)
         */
        teachers.stream().filter(t ->t.getSubject().equals(models.Subject.JAVA)).distinct().sorted((t1,t2)-> Integer.compare(t1.getSalary(), t2.getSalary())).forEach(t->System.out.println(t));

        /*
         * TO DO 5: Afficher les noms des enseignants dont le salaire > 60000 avec 2 manières différentes
         */

        /* First Way */
        teachers.stream().filter(t->t.getSalary()>60000).forEach(t->System.out.println(t.getName()));
        /* Second Way */

        teachers.stream().filter(t->t.getSalary()>60000).map(t->t.getName()).forEach(name->System.out.println(name));
        /*
         * TO DO 6:  Ajouter 200 Dt pour les enseignants dont le nom commence par m et afficher celui qui a le salaire le plus élevé
         */
        teachers.stream().filter(t -> t.getName().toLowerCase().startsWith("m")).peek(t -> t.setSalary(t.getSalary() + 200)).max((t1, t2) -> Integer.compare(t1.getSalary(), t2.getSalary())).ifPresent(t -> System.out.println(t));


    }
}
