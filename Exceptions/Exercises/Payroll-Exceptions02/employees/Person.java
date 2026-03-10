package employees;

public abstract class Person {
  private String firstName;
  private String lastName;
 
  public Person() {
  }

  public Person(String firstName, String lastName) {
    setFirstName(firstName);
    setLastName(lastName);
  }

  public String getFirstName() { return firstName; }

  public void setFirstName(String firstName) {
    this.firstName = firstName;
  }

  public String getLastName() { return lastName; }

  public void setLastName(String lastName) {
    this.lastName = lastName;
  }
  
  // Added this method to fix error in Employee
  public String getFullName() {
      return firstName + " " + lastName;
  }
}
