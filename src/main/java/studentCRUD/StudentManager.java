package studentCRUD;

import java.util.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.SessionFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
public class StudentManager {

	public static void main(String[] args) {
		
		Configuration cfg = new Configuration();
		cfg.addAnnotatedClass(studentCRUD.Students.class);
		cfg.configure("hibernate.cfg.xml");
		SessionFactory factory = cfg.buildSessionFactory();
		Session session = factory.openSession();
		Transaction tr = null;
		boolean ans = true;
		Scanner sc = new Scanner(System.in);
		while(ans) {
			System.out.println("choose one of the following option:\n1.Add Student\n2.Update student\n3.View student\n4.Delete student\n5.exit");
			System.out.flush();
			int option = 0;
			try {
				option = sc.nextInt();
			}catch(InputMismatchException e) {
				System.out.println("please enter valid Option");
				
			}
			sc.nextLine();
			switch(option) {
			case 1:
				tr = session.beginTransaction();
		        Students s1 = new Students();
		        System.out.println("Enter Your Name:");
		        s1.setName(sc.nextLine());
		        System.out.println("Enter Your Id:");
		        int id = 0;
				try {
					 id = sc.nextInt();
			        Students existed = session.find(Students.class, id);
			        if(existed!=null) {
			        	System.out.println("The id you've entered is already existed please enter new one...");  
			      		id = sc.nextInt();
			        	s1.setId(id);	
			        	sc.nextLine();
				        System.out.println("Enter Your Branch:");
				        s1.setBranch(sc.nextLine());
				        session.persist(s1);
				        tr.commit();  
			        }
			        else {
			        	s1.setId(id);	
			        	sc.nextLine();
				        System.out.println("Enter Your Branch:");
				        s1.setBranch(sc.nextLine());
				        session.persist(s1);
				        tr.commit(); 
			        }
			        
			        System.out.println("Student details recorded successfully\n");
				}catch(InputMismatchException e) {
					System.out.println("Please Enter valid Id");
					sc.nextLine();
	        		id = sc.nextInt();
				}
		        break;
			case 2:
				try {
				tr = session.beginTransaction();
				System.out.println("choose what you want to update \n1.Name\n2.Id\n3.Branch");
				int op = sc.nextInt();
				System.out.println("enter the row no of the student..");
				int row = sc.nextInt();
				sc.nextLine();
				Students s2 = session.find(Students.class, row);
				if(op==1) {
					System.out.println("Enter your new name");
					String newName = sc.nextLine();
					enterName(newName,session,s2,tr);
					
					
				}else if(op==2) {
					System.out.println("enter your new Student Id");
					int nId = 0;
					try {
						nId = sc.nextInt();
						
					}catch(InputMismatchException e) {
						System.out.println("Please Enter Valid Id");
						nId = sc.nextInt();
					}
					enterId(nId,session,s2,tr);
				}
				else if(op==3) {
					System.out.println("Enter your new branch\n");
					String newBranch = sc.nextLine();
					enterBranch(newBranch,session,s2,tr);
				}
				else System.out.println("Choose Valid Option");
				}catch(Exception e) {
					tr.rollback();
				}
				
				break;
			case 3:
				tr = session.beginTransaction();
				CriteriaBuilder cb = session.getCriteriaBuilder();
				CriteriaQuery cq = cb.createQuery(Students.class);
				Root<Students> root = cq.from(Students.class);
				cq.select(root);
				List<Students> students = session.createQuery(cq).getResultList();
				System.out.printf("%-12s|%-2s|%-7s|\n", "Name", "ID", "Branch");
				for(Students s:students) {
					
					System.out.printf("%-12s|%-2d|%-7s|\n",s.getName(),s.getId(),s.getBranch());
				}
				tr.commit();
				break;
			case 4:
				try {
					tr = session.beginTransaction();
					System.out.println("Enter the id of the record");
					int row = sc.nextInt();
					Students s2 = session.find(Students.class, row);
					session.remove(s2);
				}catch(Exception e) {
					tr.rollback();
				}
				System.out.println("Your record has been removed succesfully\n");
				break;
			case 5:
				ans = false;
				break;
			default:
				System.out.println("Choose valid option");
			}
			
		}
	sc.close();
		

	}
	public static void enterName(String newName,Session session,Students s2,Transaction tr) {
		s2.setName(newName);
		session.persist(s2);
		tr.commit();
		System.out.println("Succesfully updated Student Name\n");
	}
	public static void enterId(int id,Session session,Students s2,Transaction tr) {
		s2.setId(id);
		session.persist(s2);
		tr.commit();
		System.out.println("Succesfully updated Student Id\n");
	}
	public static void enterBranch(String newBranch,Session session,Students s2,Transaction tr) {
		s2.setBranch(newBranch);
		session.persist(s2);
		tr.commit();
		System.out.println("Succesfully updated Student Branch\n");
	}

}
