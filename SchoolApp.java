public class SchoolApp {
    public static void main(String[] args) {
        Teacher t = new Teacher(1, "Gagan", 20000, "English", 9000);
        System.out.println("Teacher Annual Salary: " + t.calculateAnnualSalary());
        Staff s = new Staff(2, "Rajib", 0, 8, 1000);
        System.out.println("Staff Salary: " + s.calculateSalary());
        System.out.println("College Name: " + Person.collegeName);
    }
}