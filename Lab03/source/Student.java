public class Student {
	public static int count = 0 ;
	private String studentId = "SP25-BCS-";
	private String name ;
	private String gender ;
	private String dateOfBirth ;
	private String address ;
	
	public Student () {
		this.studentId = "" + ++count ;
		name = "unknown";
		gender =  "unknown" ;
		dateOfBirth = "unknown";
		address= "unknown" ;
	}
	
	public Student (String name , String gender, String dateOfBirth , String address ) {
		this.studentId = "" + ++count ;
		setName(name) ;
		setGender (gender);
		setDateOfBirth(dateOfBirth) ;
		setAddress(address) ;
	}
	
	public Student (String id , String name , String gender, String dateOfBirth , String address ) {
		this.studentId = id ;
		setName(name) ;
		setGender (gender);
		setDateOfBirth(dateOfBirth) ;
		setAddress(address) ;
	}
	//copy constructor
	public Student (Student s ) {
		this.studentId =s.studentId ;
		this.name = s.name ;
		this.gender = s.gender ;
		this.dateOfBirth = s.dateOfBirth ;
		this.address = address ;
	}
	
	public void setName (String name ) {
		if (name!=null && name.matches ("[a-zA-Z ]+") ) {
			this.name = name ;
		} else {
			this.name = "unknown" ;
		    System.out.println ("Invalid input.") ;
		}
	}
	
	public String getName () {
		return name ;
	}
	
	public void setGender (String gender) {
		if (gender!=null && gender.matches ("[a-zA-Z ]+") ) {
			this.gender = gender ;
		} else {
			this.gender = "unknown" ;
		    System.out.println ("Invalid input.") ;
		}
	}
	
	public String getGender () {
		return gender ;
	}
	
	public void setDateOfBirth (String dateOfBirth	) {
		if (dateOfBirth!=null) {
			this.dateOfBirth = dateOfBirth ;
		} else {
			this.dateOfBirth = "unknown" ;
		    System.out.println ("Invalid input.") ;
		}
	}
	
	public String getDateOfBirth () {
		return dateOfBirth ;
	}
	
	public void setAddress (String address) {
		if (address!=null ) {
			this.address = address ;
		} else {
			this.address = "unknown" ;
		    System.out.println ("Invalid input.") ;
		}
	}
	
	public String getAddress () {
		return address ;
	}
	
	public String getId () { 
		return studentId + "" + count  ;
	}
	
	@Override
	public boolean equals (Object o) {
		if (o==null ) 
			return false ;
		if (o instanceof Student) {
			Student s = (Student) o ;
			if ( this.studentId.equals(s.studentId) && this.name.equals(s.name) && this.gender.equals(s.gender)
				&& this.dateOfBirth.equals(s.dateOfBirth) && this.address.equals(s.address) ) 
			return true ;
		}
		return false ;
	}
			
			
	@Override
	public String toString () {
		String a = String.format ("%10s %10s %10s %10s %10s" , studentId , name , gender , dateOfBirth , gender ) ;
		return a ;
	}
}
	
	
	
	
	