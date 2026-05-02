package klu.hibernate_crud;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        
        Configuration config = new Configuration();
        config.configure("hibernate.cfg.xml");
        SessionFactory factory = config.buildSessionFactory();
        Session session = factory.openSession(); 
        Transaction tx = session.beginTransaction();
        
        //Insert or Create
       /* Employee e = new Employee();
        e.setId(5);
        e.setFn("Bhavishya");
        e.setLn("Bellani");
        e.setSal(13.5);
        session.save(e);
        tx.commit();
        System.out.println("Record inserted successfully");
        
        //Retrieve
        Employee e1 =session.find(Employee.class, 1);
        System.out.println("Record retrieved successfully"+" "+e1.sal);
        //update
        Employee e2 =session.find(Employee.class, 2);
        e2.setSal(2000);
        session.save(e2);
        Transaction tnx =session.beginTransaction();
        tnx.commit();
        System.out.println("record updated");
        */
        /*
          3. Write HQL queries to retrieve all Employees sorted by fn:
          a. Ascending order
          b. Descending order
          */
        //a. Ascending order
        String hqlasc ="FROM Employee e ORDER BY e.fn ASC";//Desc
        List<Employee>  employeeasc =session.createQuery(hqlasc , Employee.class).list();
        for(Employee emp :employeeasc)
        {
         System.out.println(emp.getId()+" "+emp.getFn()+" "+emp.getLn()+" "+emp.getSal());
        }
        System.out.println("\n");
        // b. Descending order
        String hqldesc ="FROM Employee e ORDER BY e.fn Desc";//Desc
        List<Employee>  employeedesc =session.createQuery(hqldesc , Employee.class).list();
        for(Employee emp :employeedesc)
        {
         System.out.println(emp.getId()+" "+emp.getFn()+" "+emp.getLn()+" "+emp.getSal());
        }
        System.out.println("\n");
                /*
                4. Write an HQL query to sort employees by branch (highest first).
                */
                String hqlsort="FROM Employee e ORDER BY e.sal Desc";
                List<Employee>  employeesalary =session.createQuery(hqlsort , Employee.class).list();
                for(Employee emp :employeesalary)
                {
                 
                 System.out.println(emp.getId()+" "+emp.getFn()+" "+emp.getLn()+" "+emp.getSal());
                }
                
                session.close();
                
            }
        }
        