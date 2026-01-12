class StudentBase {
    String name;
    
    public StudentBase(String name) {
        this.name = name;
    }

    public void calculateResult() {
        System.out.println("Calculating result for " + name + " (Generic Student)...");
    }
}

class Undergraduate extends StudentBase {
    public Undergraduate(String name) {
        super(name);
    }

    @Override
    public void calculateResult() {
        System.out.println("Result for " + name + ": Undergraduate pass criteria is 40%.");
    }
}

class Postgraduate extends StudentBase {
    public Postgraduate(String name) {
        super(name);
    }

    @Override
    public void calculateResult() {
        System.out.println("Result for " + name + ": Postgraduate pass criteria is 50%.");
    }
}

public class Question12 {
    public static void main(String[] args) {
        StudentBase s1 = new Undergraduate("John");
        StudentBase s2 = new Postgraduate("Jane");

        s1.calculateResult();
        s2.calculateResult();
    }
}