public class StudentArray {

    private Student[] arr;
    private int nElems;

    public StudentArray(int max) {
        arr = new Student[max];
        nElems = 0;
    }

    public void insert(int id, String ln, String fn, String mn,
                       String bdate, String addr, String phone,
                       String fac, int course, String group) {

        if (nElems < arr.length) {
            arr[nElems] = new Student();

            arr[nElems].setId(id);
            arr[nElems].setLastName(ln);
            arr[nElems].setFirstName(fn);
            arr[nElems].setMiddleName(mn);
            arr[nElems].setBirthDate(bdate);
            arr[nElems].setAddress(addr);
            arr[nElems].setPhone(phone);
            arr[nElems].setFaculty(fac);
            arr[nElems].setCourse(course);
            arr[nElems].setGroup(group);

            nElems++;
        } else {
            System.out.println("Масив заповнений!");
        }
    }

    public void display() {
        for (int i = 0; i < nElems; i++) {
            System.out.println("ID: " + arr[i].getId());
            System.out.println("ПІБ: " +
                    arr[i].getLastName() + " " +
                    arr[i].getFirstName() + " " +
                    arr[i].getMiddleName());
            System.out.println("Дата народж.: " + arr[i].getBirthDate());
            System.out.println("Адреса: " + arr[i].getAddress());
            System.out.println("Телефон: " + arr[i].getPhone());
            System.out.println("Факультет: " + arr[i].getFaculty());
            System.out.println("Курс: " + arr[i].getCourse());
            System.out.println("Група: " + arr[i].getGroup());
            System.out.println("----------------------------------");
        }
    }
}