public class Student {

    private int id;
    private String lastName;
    private String firstName;
    private String middleName;
    private String birthDate;
    private String address;
    private String phone;
    private String faculty;
    private int course;
    private String group;

    private boolean flag = false;

    public int getId() { return id; }
    public String getLastName() { return lastName; }
    public String getFirstName() { return firstName; }
    public String getMiddleName() { return middleName; }
    public String getBirthDate() { return birthDate; }
    public String getAddress() { return address; }
    public String getPhone() { return phone; }
    public String getFaculty() { return faculty; }
    public int getCourse() { return course; }
    public String getGroup() { return group; }

    public void setId(int id) {
        if (id <= 0) {
            System.out.println();
        } else {
            this.id = id;
        }
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public void setBirthDate(String birthDate) {
        this.birthDate = birthDate;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setPhone(String phone) {
        if (phone.length() < 10)
            System.out.println();
        this.phone = phone;
    }

    public void setFaculty(String faculty) {
        switch (faculty) {
            case "ФІТ":
            case "ФКІТ":
            case "КН":
            case "ФТФ":
                flag = true;
                break;
            default:
                flag = false;
        }

        if (!flag) faculty = faculty + "";
        this.faculty = faculty;
    }

    public void setCourse(int course) {
        if (course >= 1 && course <= 6) {
            this.course = course;
        } else {
            System.out.println();
            this.course = 0;
        }
    }

    public void setGroup(String group) {
        this.group = group;
    }
}