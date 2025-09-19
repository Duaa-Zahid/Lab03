public class Main {
	public static void main (String [] args ) {
		
		Student s1 = new Student ("Duaa" , "Female" , "11-07-05" , "Johar Town Lahore" ) ;
		Student s2 = new Student ("Iram" , "Female" , "18-02-05" , "Dream Gardens Lahore" ) ;
		Student s3 = new Student ("Ali" , "Male" , "08-11-05" , "DHA Lahore" ) ;
		Student s4 = new Student () ;
		Student s5 = new Student ("Duaa" , "Female" , "11-07-05" , "Johar Town Lahore" ) ;
		
		System.out.println (s1) ;
		System.out.println (s2) ;
		System.out.println (s3) ;
		System.out.println (s4) ;
		System.out.println (s5) ;
		
		System.out.println (s5.equals(s1)) ;
		
		
	}
}