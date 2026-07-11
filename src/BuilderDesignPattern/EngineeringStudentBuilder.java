package BuilderDesignPattern;

import java.util.ArrayList;
import java.util.List;

public class EngineeringStudentBuilder extends StudentBuilder {

    //Engineering specific methods
    @Override
    public StudentBuilder setSubjects() {
        List<String> engSubjects = new ArrayList<>();
        engSubjects.add("Operating systems");
        engSubjects.add("Data structures and algorithms");
        engSubjects.add("Computer networks");
        engSubjects.add("Database management systems");
        this.subjects = engSubjects;
        return this;
    }
}
