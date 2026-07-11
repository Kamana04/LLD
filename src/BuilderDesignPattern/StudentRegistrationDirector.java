package BuilderDesignPattern;

// Step 5: Director class for common student registration processes
public class StudentRegistrationDirector {

    StudentBuilder studentBuilder;

    StudentRegistrationDirector(StudentBuilder studentBuilder) {
        this.studentBuilder = studentBuilder;
    }

    public Student registerStudent() {
        if (studentBuilder instanceof EngineeringStudentBuilder) {
            return createEngineeringStudents();
        } else if (studentBuilder instanceof MBAStudentBuilder) {
            return createMBAStudents();
        }
        return null;
    }

    private Student createEngineeringStudents() {
        return studentBuilder.setRollNumber(01)
                .setAge(22)
                .setName("John")
                .setFatherName("Paul")
                .setMotherName("Jane")
                .setBranch("Computer Science and Engineering")
                .setSubjects() // Engineering-specific method
                .build();

    }

    private Student createMBAStudents() {
        return studentBuilder.setRollNumber(02)
                .setAge(24)
                .setName("Sarah")
                .setFatherName("Gabriel")
                .setMotherName("Taylor")
                .setBranch("Business Administration")
                .setSubjects() // MBA-specific method
                .setMobileNumber("9876543210")
                .setEmailId("sarahgabriel@iitb.com")
                .build();

    }
}
