package studentCRUD;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Students {
	@Id
	private int id;
	private String name;
	private String branch;
	
	
	public String getName() {
		return name;
	}
	public String getBranch() {
		return branch;
	}
	public int getId() {
		return id;
	}
	/*public char getGrade() {
		return grade;
	}*/
	public void setName(String name) {
		this.name = name;
	}
	public void setBranch(String branch) {
		this.branch = branch;
	}
	/*public void setGrade(char grade) {
		this.grade = grade;
	}*/
	
	public void setId(int id) {
		this.id = id;
	}
}
