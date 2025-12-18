import java.util.Objects;

enum Gender{
	MALE,FEMALE;
}

public class Candidates {
//	int applicantNo;
	String name;
	String dob;
	String mailId;
	String qualification;
	Gender gender;
	String status;
	
	Candidates(String name,String dob,Gender gender,String mailId,String qualification){
		this.name = name;
		this.dob = dob;
		this.gender = gender;
		this.mailId = mailId;
		this.qualification = qualification;
		status = "Pending";
	}
	
	public String toString() {
		return "Name='" + name + "| DOB=" + dob +", Email: " + mailId+"| Qualification: " + qualification + " | Gender: " + gender;
	}
	public int hashCode(){
	    return Objects.hash(mailId);
	}
	
	public boolean equals(Object o) {
        Candidates can = (Candidates) o;
		return mailId.equals(can.mailId);
	}
}
