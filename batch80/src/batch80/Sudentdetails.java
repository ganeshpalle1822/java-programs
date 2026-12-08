package batch80;


public class Sudentdetails {
	static String collegeNAME="narayana juniour clg";
	static String prinsipalNAME ="ramdaskaram.chandhGandhi";
	int studentID;
    String studentNAME;
	String courseNAME;
	int studentMARKS;
	void display() {
		System.out.println("college name of studet="+Sudentdetails.collegeNAME);
		System.out.println("college name of studet="+Sudentdetails.prinsipalNAME);
		System.out.println("id of an student="+studentID);
        System.out.println("name of the student="+studentNAME);  
      	System.out.println("name of the course="+courseNAME); 
	    System.out.println("marks of a student="+studentMARKS);
		
	}
	public static void main(String[] args) {
	
	Sudentdetails ragu=new Sudentdetails();
	ragu.studentID=1234;
	ragu.studentNAME="ragunandhan";
	ragu.courseNAME="jfs";
	ragu.studentMARKS=70;
	//disply all student details
	ragu.display();
	
	//display college details
	studentdetails.display;

	

	}

}
