public class Main {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        Student student =
                new Student(1, "Sushma", 21);

        dao.insertStudent(student);

        dao.updateStudent(1, "Sushma Pusala", 22);
    }
}