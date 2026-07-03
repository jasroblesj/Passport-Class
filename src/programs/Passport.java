package programs;

/**
 * This class represents a person's passport. It has three instance variables
 * representing the first, last and middle name (all are String variables). A
 * character instance variable representing a separator (to be used for
 * formatting purposes) is also part of the class. In addition, the class has a
 * StringBuffer instance variable that represents the passport stamps the person
 * has received.
 * 
 * For this class you need to define and use a private method called
 * validateAndFormat that takes a character as a parameter.
 * 
 * The class will keep track of the number of instances created by using a
 * private static field called objectCount.
 * 
 * @author CS
 *
 */
public class Passport {
	//instance variables
	private String firstname;
	private String middlename;
	private String lastname;
	private char separator = ',';
	private StringBuffer stamps = new StringBuffer();
	private static int objectCount = 0;

	public Passport(String firstname, String middlename, String lastname) {
		//custom constructor
		this.lastname = validateAndFormat(lastname);
		this.firstname = validateAndFormat(firstname);
		if (middlename == null || middlename.equals("")) {
			this.middlename = "";
		} else {
			this.middlename = validateAndFormat(middlename);
		}
		
		objectCount++;
	}

	public String toString() {
		//prints out name as a String
		if (middlename == null || middlename.isBlank()) //if no middle name
			return lastname + separator + firstname;
		return lastname + separator + firstname + separator + middlename;
		//if there is a last name
	}

	public Passport(String firstname, String lastname) { 
		//custom constructor with no middle name
		this(firstname, "", lastname); //middle name is blank
	}

	public Passport() { //default constructor
		this("SAMPLEFIRSTNAME", "SAMPLEMIDDLENAME", "SAMPLELASTNAME");
	}

	public Passport(Passport passport) {
		this(passport.firstname, passport.middlename, passport.lastname);
	}

	public Passport addStamp(String stamp) { //adds stamps of each location
		if(!stamp.isBlank()) //if a stamp exists (stamp is not empty)
			this.stamps.append(stamp); //actually adds stamp to StringBuffer
		return this; 
	}

	public StringBuffer getStamps() { //returns the location entered as a stamp
		StringBuffer printStamps = new StringBuffer(stamps.toString());
		return printStamps; //actually returns the stamps
	}

	public char getSeparator() {
		return separator; //returns the separator set
	}

	public boolean setSeparator(char separator) {
		//sets separator to given character
		if (this.separator == separator) { //checks instance/memory
			return true;
		} else if (separator == '@' || Character.isSpaceChar(separator) 
				|| Character.isLetter(separator)) { 
			//checks for invalid characters
			return false;
		} else {
			this.separator = separator; //sets separator once it is valid
			return true;
		}
	}

	public boolean equals(Object obj) {
		if (obj == this) { //checks if same instance/memory
			return true;
		}
		if (obj == null || getClass() != obj.getClass()) { 
			return false;
		}
		Passport other = (Passport) obj;
		if(this.lastname.equals(other.lastname)){ 
			//if last name is equal, check first
			if (this.firstname.equals(other.firstname)){
				//if first name is equal, check middle
				if(this.middlename.equals(other.middlename)){
					//finally if middle name is equal too, return true
					return true;
				}
			}
		}
		return false; //if any are false
	}

	public int compareTo(Passport passport) {
		//compares names if names are valid
		if (this == passport) { //checks instance/memory
	        return 0;
	    }
		if (lastname.compareTo(passport.lastname) != 0){
			return lastname.compareTo(passport.lastname);
		}
		if (firstname.compareTo(passport.firstname) != 0){
			return firstname.compareTo(passport.firstname);
		}
		return middlename.compareTo(passport.middlename);
	}

	public static int getNumberOfPassportObjects() {
		//returns amount of passport objects made
		return objectCount;
	}

	public static void resetNumberOfPassportObjects() {
		//sets objects number to 0 to reset
		objectCount = 0;
	}

	public static Passport normalize(Passport passport, boolean uppercase) {
		if (passport == null) {
			return null;
		}
		
		Passport passport1 = new Passport();
		
		if (uppercase) { //if uppercase is true, make the names uppercase
			passport1.firstname = passport.firstname.toUpperCase();
			passport1.middlename = passport.middlename.toUpperCase();
			passport1.lastname = passport.lastname.toUpperCase();
		} else { //if uppercase is false, make the names lowercase
			passport1.firstname = passport.firstname.toLowerCase();
			passport1.middlename = passport.middlename.toLowerCase();
			passport1.lastname = passport.lastname.toLowerCase();
		}
		
		passport1.setSeparator(passport.separator); 
		//keep the separator for this Passport
		return passport1;
	}

	public boolean changeLastname(String lastname) {
		//returns true if last name is valid according to validateAndFormat
		//aka returns true if last name is changed
		if(!lastname.isBlank()) {
			this.lastname = validateAndFormat(lastname);
			return true;
		}
		return false; //returns false if last name is not changed

	}

	/*
	 * This method will generate and return a formatted string in lowercase with the
	 * first character in uppercase. The parameter is valid if it is not null and it
	 * is not blank according to the string method isBlank(). If the parameter is
	 * invalid, the method will return null and perform no further processing. If
	 * the parameter is valid, spaces surrounding the parameter will be removed, the
	 * string will be converted to lowercase, and the first character of the string
	 * (after spaces have been removed) will be in upper case. The following methods
	 * can be helpful during the implementation of this method:
	 * Character.toUpperCase, and the string methods charAt and substring.
	 * 
	 * You can test this method by initially defining it public; once you have
	 * tested it, make it private.
	 * 
	 */
	private static String validateAndFormat(String name) {
		if (name != null && !name.isBlank()) { //checks that name is valid
			name = name.trim();
			return name.substring(0,1).toUpperCase() 
					+ name.substring(1).toLowerCase();
			//makes first letter uppercase and the rest lowercase
		} else {
			return null; //name is null which should return null
		}
		//checks that its not empty, have something other than character, etc
		//write JUnit test to check not valid works
		//return true when last name is valid
		//doesn't need to check char
		//change to public to test it
	}
}