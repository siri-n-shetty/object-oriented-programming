class Employee {
    private String name;
    private String dept;

    // Constructor with only name
    public Employee(String name) {
        this.name = name;
        this.dept = "Not Assigned"; // Default department
    }

    // Constructor with name and department
    public Employee(String name, String dept) {
        this.name = name;
        this.dept = dept;
    }

    public String toString() {
        return name + " - " + dept;
    }
}

class Manager extends Employee {
    private List<Employee> teamMembers = new ArrayList<>();

    public Manager(String name, String dept) {
        super(name, dept);
    }

    public void addTeamMember(Employee e) {
        teamMembers.add(e);
    }

    public void showDetails() {
        System.out.println(this); // Manager's details
        for (Employee e : teamMembers) {
            System.out.println(e); // Team members' details
        }
    }
}

