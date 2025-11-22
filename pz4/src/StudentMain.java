public class StudentMain {

    public static void main(String[] args) {

        StudentArray students = new StudentArray(5);

        students.insert(1, "Король", "Іван", "Олегович",
                "12.03.2005", "м. Київ", "0981112233",
                "ФІТ", 3, "3-3");

        students.insert(2, "Шевченко", "Микита", "Валерійович",
                "05.11.2007", "м. Чернігів", "0993258599",
                "ФКІТ", 2, "2-6");

        students.insert(3, "Андрушко", "Данило", "Ігорович",
                "11.04.2008", "м. Харків", "0877183446",
                "КН", 1, "1-4б");

        students.insert(4, "Мельник", "Вілена", "Петрівна",
                "02.05.2004", "м. Бровори", "0667783456",
                "ФТФ", 4, "4-4б");

        students.display();
    }
}