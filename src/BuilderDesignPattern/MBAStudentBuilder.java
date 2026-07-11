package BuilderDesignPattern;

import java.util.ArrayList;
import java.util.List;

public class MBAStudentBuilder extends StudentBuilder{
    @Override
    public StudentBuilder setSubjects() {
        List<String> mbaSubjects = new ArrayList<>();
        mbaSubjects.add("Maths");
        mbaSubjects.add("Statistics");
        mbaSubjects.add("Accounting");
        mbaSubjects.add("Economics");
        mbaSubjects.add("Management");
        this.subjects = mbaSubjects;
        return this;

    }
}
