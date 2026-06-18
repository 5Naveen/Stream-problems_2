import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class Employee {

    int id;
    String name;
    String department;
    double salary;
    int age;
    String gender;

    public Employee(int id, String name, String department, double salary, int age, String gender) {
        this.name = name;
        this.id = id;
        this.department = department;
        this.salary = salary;
        this.age = age;
        this.gender = gender;

    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", salary=" + salary +
                ", age=" + age +
                ", gender='" + gender + '\'' +
                '}';
    }

    public static void main(String[] args) {

        List<Employee> employees = List.of(
                new Employee(1, "Naveen", "IT", 75000, 28, "Male"),
                new Employee(2, "Anita", "HR", 50000, 32, "Female"),
                new Employee(3, "Rahul", "IT", 90000, 30, "Male"),
                new Employee(4, "Priya", "Finance", 60000, 26, "Female"),
                new Employee(5, "Kiran", "IT", 85000, 35, "Male"),
                new Employee(6, "Sara", "HR", 52000, 29, "Female")
        );


        System.out.println("------------------------Employee with salary greater than 70000------------------------------------------"+"\n");


        ///// Employe with salary greater than 70000


        employees.stream()
                .filter(e->e.getSalary()>70000)
                .forEach(System.out::println);

        System.out.println("---------------------------------------------------------------------------------------------");

        ////// Name of All employees

        employees.stream()
                .map(Employee::getName)
                .forEach(System.out::println);
        System.out.println("---------------------------------------------------------------------------------------------");

        /////// sorting employees by salary
        employees.stream()
                .sorted(Comparator.comparing(Employee::getSalary))
                .forEach(System.out::println);
        System.out.println("---------------------------------------------------------------------------------------------");
        ///// sorting employees byn salary in decesnding

        employees.stream()
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .forEach(System.out::println);
        System.out.println("---------------------------------------------------------------------------------------------");

        ///// Highest Salary
        Employee employeeMaxSalary = employees.stream()
                .max(Comparator.comparing(Employee::getSalary))
                .get();
        System.out.println(employeeMaxSalary);

        Employee highestSalary =employees.stream()
                        .sorted(Comparator.comparing(Employee::getSalary).reversed())
                                .findFirst()
                                        .get();
        System.out.println(highestSalary);


        System.out.println("---------------------------------------------------------------------------------------------");

        ///// Lowest salary

        Employee lowestSalary=employees.stream()
                .sorted(Comparator.comparing(Employee::getSalary))
                .findFirst().get();
        System.out.println(lowestSalary);

        Employee lowestSalary2=employees.stream()
                .min(Comparator.comparing(Employee::getSalary))
                .get();
        System.out.println(lowestSalary2);
        System.out.println("---------------------------------------------------------------------------------------------");
        ///// Second Highest Salary

        Employee secondHighest =employees.stream()
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .skip(1)
                .findFirst()
                .get();
        System.out.println(secondHighest);

        System.out.println("---------------------------------------------------------------------------------------------");

        //// Count Employees In each Department

        Map<String,Long> Count=employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,Collectors.counting()));
        System.out.println(Count);
        System.out.println("---------------------------------------------------------------------------------------------");

        //// Average Salary

        double avgSalary=employees.stream()
                .collect(Collectors.averagingDouble(Employee::getSalary));
        System.out.println(avgSalary);
        System.out.println("---------------------------------------------------------------------------------------------");

        ///// Employees By Department

        Map<String,List<Employee>> employeeByDepartment=employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,Collectors.toList()));
        System.out.println(employeeByDepartment);
        System.out.println("---------------------------------------------------------------------------------------------");

        ///// Total Salaries of all employees

        double total=employees.stream()
                .map(Employee::getSalary)
                .reduce(0.0,Double::sum);
        System.out.println(total);
        System.out.println("---------------------------------------------------------------------------------------------");

        //// Employeee Older than 30

        employees.stream()
                .filter(e->e.getAge()>=30)
                .forEach(System.out::println);
        System.out.println("---------------------------------------------------------------------------------------------");
        ///// Name of employees in It Departent

        employees.stream()
                .filter(e->e.getDepartment().equals("IT"))
                .map(Employee::getName)
                .forEach(System.out::println);

        System.out.println("---------------------------------------------------------------------------------------------");

        //// partioning employees by age

        Map<Boolean,List<Employee>>employeePartitioning=employees.stream()
                .collect(Collectors.partitioningBy(e->e.getAge()>30));
        System.out.println(employeePartitioning);
        System.out.println("---------------------------------------------------------------------------------------------");


        ///// department with Highest number of employees

        String key = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .get()
                .getKey();
        System.out.println(key);
        System.out.println("---------------------------------------------------------------------------------------------");
        ///// Employees Names alphabetically

        employees.stream()
                .sorted(Comparator.comparing(Employee::getName))
                .forEach(System.out::println);
        System.out.println("---------------------------------------------------------------------------------------------");

        ///// checking salary is greater than 100000

        boolean salaryMatch = employees.stream()
                .anyMatch(e -> e.getSalary() > 100000);
        System.out.println(salaryMatch);
        System.out.println("---------------------------------------------------------------------------------------------");
        ///// Cjecking employees  age is greater than 25

        boolean AgeMatch = employees.stream()
                .allMatch(e -> e.getAge() > 25);
        System.out.println(AgeMatch);
        System.out.println("---------------------------------------------------------------------------------------------");

        /// find first employee from Hr

        employees.stream()
                .filter(e->e.getDepartment()=="HR")
                .findFirst()
                .ifPresent(System.out::println);
        System.out.println("---------------------------------------------------------------------------------------------");

        //// List of unique Departments

        employees.stream()
                .map(Employee::getDepartment)
                .distinct()
                .forEach(System.out::println);

        System.out.println("---------------------------------------------------------------------------------------------");

        /////   Third Highest Salry

        Employee thirdHighestSal = employees
                .stream()
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .skip(2)
                .findFirst()
                .get();
        System.out.println(thirdHighestSal);

        System.out.println("---------------------------------------------------------------------------------------------");

        ///// second lowest salary

        Employee secondLowestSal=employees.stream()
                .sorted(Comparator.comparing(Employee::getSalary))
                .skip(1)
                .findFirst()
                        .orElse(null);
        System.out.println(secondLowestSal);

        System.out.println("---------------------------------------------------------------------------------------------");

        //// Higest Salary in Each department

        Map<String, Optional<Employee>>emp=employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,Collectors.maxBy(Comparator.comparing(Employee::getSalary))));
        System.out.println(emp);
        System.out.println("---------------------------------------------------------------------------------------------");

        //// Average salary by Department

        Map<String, Double> collect = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)));
        System.out.println(collect);

        System.out.println("---------------------------------------------------------------------------------------------");

        ///// Count Male and Female Employees

        Map<String, Long> maleAndFemale = employees
                .stream()
                .collect(Collectors.groupingBy(Employee::getGender, Collectors.counting()));
        System.out.println(maleAndFemale);
        System.out.println("---------------------------------------------------------------------------------------------");
        //////  EMployee Names By department

        Map<String, List<String>> employeeNamesByDep = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.mapping(Employee::getName, Collectors.toList())));
        System.out.println(employeeNamesByDep);
        System.out.println("---------------------------------------------------------------------------------------------");
        ////   Increasing salary by 10% for It employess

        List<Employee> salaryIncrease = employees.stream()
                .map(e -> e.getDepartment() == "IT" ? new Employee(e.getId(), e.getName(), e.getGender(),
                        e.getSalary() * 1.10, e.getAge(), e.getDepartment()) : e)
                .toList();
        System.out.println(salaryIncrease);
        System.out.println("---------------------------------------------------------------------------------------------");
        //// Employee Name sarte with P

        employees.stream()
                .filter(e->e.getName().startsWith("P"))
                .forEach(System.out::println);

        System.out.println("---------------------------------------------------------------------------------------------");

        ///// Oldest Employeee

        Employee oldestEmployee = employees.stream()
                .max(Comparator.comparing(Employee::getAge))
                .get();
        System.out.println(oldestEmployee);

        Employee oldestEmployee2 = employees.stream()
                .sorted(Comparator.comparing(Employee::getAge).reversed())
                .findFirst()
                .get();
        System.out.println(oldestEmployee2);



    }
}
