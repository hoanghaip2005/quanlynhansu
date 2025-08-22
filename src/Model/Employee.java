
package Model;

public class Employee {
    private int maNV;
    private String hoTen;
    private String birthDay;
    private String gender;
    private String homeTown;
    private String phoneNum;
    private String email;
    private String contactAddress;
    private String hireDate;
    private double salary;
    private String department;
    private String position;
    private String imagePath;
    
    public Employee(int maNV, String hoTen, String birthDay, String gender, String homeTown, 
                   String phoneNum, String email, String contactAddress, String hireDate, 
                   double salary, String department, String position, String imagePath) {
        this.maNV = maNV;
        this.hoTen = hoTen;
        this.birthDay = birthDay;
        this.gender = gender;
        this.homeTown = homeTown;
        this.phoneNum = phoneNum;
        this.email = email;
        this.contactAddress = contactAddress;
        this.hireDate = hireDate;
        this.salary = salary;
        this.department = department;
        this.position = position;
        this.imagePath = imagePath;
    }
    
    // Getters
    public int getEmployeeID() { return maNV; }
    public String getEmployeeName() { return hoTen; }
    public String getDateOfBirth() { return birthDay; }
    public String getGender() { return gender; }
    public String getHometown() { return homeTown; }
    public String getPhoneNumber() { return phoneNum; }
    public String getEmail() { return email; }
    public String getAddress() { return contactAddress; }
    public String getHireDate() { return hireDate; }
    public double getSalary() { return salary; }
    public String getDepartment() { return department; }
    public String getPosition() { return position; }
    public String getImagePath() { return imagePath; }
    
    // Setters
    public void setEmployeeID(int maNV) { this.maNV = maNV; }
    public void setEmployeeName(String hoTen) { this.hoTen = hoTen; }
    public void setDateOfBirth(String birthDay) { this.birthDay = birthDay; }
    public void setGender(String gender) { this.gender = gender; }
    public void setHometown(String homeTown) { this.homeTown = homeTown; }
    public void setPhoneNumber(String phoneNum) { this.phoneNum = phoneNum; }
    public void setEmail(String email) { this.email = email; }
    public void setAddress(String contactAddress) { this.contactAddress = contactAddress; }
    public void setHireDate(String hireDate) { this.hireDate = hireDate; }
    public void setSalary(double salary) { this.salary = salary; }
    public void setDepartment(String department) { this.department = department; }
    public void setPosition(String position) { this.position = position; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }
    
    @Override
    public String toString() {
        return "Employee{" +
                "maNV=" + maNV +
                ", hoTen='" + hoTen + '\'' +
                ", birthDay='" + birthDay + '\'' +
                ", gender='" + gender + '\'' +
                ", homeTown='" + homeTown + '\'' +
                ", phoneNum='" + phoneNum + '\'' +
                ", email='" + email + '\'' +
                ", contactAddress='" + contactAddress + '\'' +
                ", hireDate='" + hireDate + '\'' +
                ", salary=" + salary +
                ", department='" + department + '\'' +
                ", position='" + position + '\'' +
                ", imagePath='" + imagePath + '\'' +
                '}';
    }
}
