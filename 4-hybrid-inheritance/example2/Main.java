// base class Engineer
class Engineer{
    String name;

    Engineer(String name){
        this.name = name;
    }

    void work(){
        System.out.println(name + " is an enginner!");
    }
}

interface SoftwareEngineer{
    void code();
}

interface CivilEngineer{
    void design();
}

interface ElectricalEngineer{
    void wire();
}

class MultiSkilledEngineer extends Engineer implements SoftwareEngineer, CivilEngineer, ElectricalEngineer{
    String programmingLanguage;

    MultiSkilledEngineer(String name, String programmingLanguage){
        super(name);   // Calls the base class (Engineer) constructor
        this.programmingLanguage = programmingLanguage;
    }

    public void code(){
        System.out.println(name + " is coding in " + programmingLanguage);
    }

    public void design(){
        System.out.println(name + " is also a Civil Engineer!");
    }

    public void wire(){
        System.out.println(name + " is also an Electrical Engineer!");
    }
}

public class Main {
    public static void main(String[] args) {
        MultiSkilledEngineer eng = new MultiSkilledEngineer("Ram", "Java");

        eng.work();
        eng.code();
        eng.design();
        eng.wire();
    }
}