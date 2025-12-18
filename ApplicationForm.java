import java.util.Iterator;

public class ApplicationForm {
	HashSet<Candidates> candidates = new HashSet<>();
	int applicantNum = 1;
	
	
	public void addCandidate(Candidates c) {
		
		candidates.add(c);
	}
	public boolean removeCandidate(String mail) {
		Iterator<Candidates> itr = candidates.iterator();
		while(itr.hasNext()) {
			Candidates c = itr.next();
			if(c.mailId.equals(mail)) {
				itr.remove();
				return true; 
			}
		}
		return false;
	}
	
	public Candidates searchCandidate(String mail) {
		Iterator<Candidates> itr = candidates.iterator();
		while(itr.hasNext()) {
			Candidates c = itr.next();
			if(c.mailId.equals(mail)) {
				return c; 
			}
		}
		return null;
	}
	
	public boolean displayAll() {
		if(candidates.size()==0) {
			System.out.println("----- No candidates -----");
			return false;
		}
		Iterator<Candidates> itr = candidates.iterator();
		while(itr.hasNext()) {
			Candidates c = itr.next();
			System.out.println(c); 
		}
		return true;
	}
	
	public void acceptedCandidates() {
		int count =0;
		Iterator<Candidates> itr = candidates.iterator();
		while(itr.hasNext()) {
			Candidates c = itr.next();
			if(c.status.equals("Approved")) {
				System.out.println(c);
				count++;
			}	 
		}
		if(count==0) {
			System.out.println("----- No accepted candidates -----");
		}
	}
	
	public boolean pendingCandidates() {
		int count =0;
		Iterator<Candidates> itr = candidates.iterator();
		while(itr.hasNext()) {
			Candidates c = itr.next();
			if(c.status.equals("Pending")) {
				System.out.println(c);
				count++;
				 
			}
		}
		if(count==0) {
			System.out.println("----- No pending candidates -----");
			return false;
		}
		return true;
	}
	
}

