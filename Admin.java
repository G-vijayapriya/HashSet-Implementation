
public class Admin {
	String name;
	String password;
	
	Admin(String name,String password){
		this.name = name;
		this.password = password;
	}
	public String toString() {
		return "Name: "+name;
	}
}
