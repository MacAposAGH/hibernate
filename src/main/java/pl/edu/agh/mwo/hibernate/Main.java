package pl.edu.agh.mwo.hibernate;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.annotations.NamedQuery;
import org.hibernate.annotations.NamedQueries;
import org.hibernate.query.Query;

import java.util.List;
import java.util.Objects;
import java.util.Set;

public class Main {

    Session session;

    public static void main(String[] args) {
        Main main = new Main();
//        main.addNewData();
        main.printSchools();
        main.close();
    }

    public Main() {
        session = HibernateUtil.getSessionFactory().openSession();
    }

    public void close() {
        session.close();
        HibernateUtil.shutdown();
    }

    private void addNewData() {
        School school = new School("school1", "address1",
                Set.of(new SchoolClass("class1", 2025, 2026,
                                Set.of(new Student("studentName1", "studentName1", 123456789),
                                        new Student("studentName2", "studentName2", 123456789)
                                )
                        ),
                        new SchoolClass("class2", 2025, 2026,
                                Set.of(new Student("studentName3", "studentName4", 123456789),
                                        new Student("studentName4", "studentName4", 123456789)
                                )
                        )
                )
        );

        Transaction transaction = session.beginTransaction();
        session.save(school);
        transaction.commit();
    }



//    String hql = """
//    select o
//    from Order o
//    join o.customer c
//    where c.country = :country
//""";



    private void printSchools() {
        Query<School> query = session.createQuery("from School", School.class);
        List<School> schools = query.list();

        System.out.println("### Schools");
        for (School school : schools) {
            System.out.println(school);
            System.out.println("\t### SchoolClasses");
            for (SchoolClass schoolClass : school.getSchoolClasses()) {
                System.out.println("\t" + schoolClass);
                Set<Student> students = schoolClass.getStudents();
                if (students.isEmpty()) {
                    System.out.println("\t\t### No students");
                    continue;
                }
                System.out.println("\t\t### Students");
                for (Student student : students) {
                    System.out.println("\t\t" + student);
                }
            }
        }
    }
}
