package BuilderDesignPattern;

public class Client {
    public static void main(String[] args) {
        System.out.println("-----Builder Design Pattern-----");

        //create Director objects
        StudentRegistrationDirector enggStudentRegistrationDirector = new StudentRegistrationDirector
                (new EngineeringStudentBuilder());
        StudentRegistrationDirector mbaStudentRegistrationDirector = new StudentRegistrationDirector
                (new EngineeringStudentBuilder());

        Student engStudent = enggStudentRegistrationDirector.registerStudent();
        Student mbaStudent = mbaStudentRegistrationDirector.registerStudent();

        System.out.println(engStudent.toString());
        System.out.println(mbaStudent.toString());

    }
}
