import java.util.Scanner;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

class Student{
    //Student Details
    private String id;
    private String name;
    private String gender;
    private String branch;

    //Constructor 
    Student(String id, String name, String gender, String branch) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.branch = branch;
    }

    //Setter
    public void setName(String name ) { this.name = name;}
    public void setGender(String gender ) { this.gender = gender;}
    public void setBranch(String branch ) { this.branch = branch;}

    //All Displays all details
    public void printDetails() {
        System.out.println("Student ID: " + this.id + "\nName: " + this.name + "\nGender: " + this.gender + "\nBranch: " + this.branch);
    }

}

public class StudentManagement{
    public static void main(String[] args){
        boolean exit = false;
        String id;

        //Creating Scanner object to read user input
        Scanner sc = new Scanner(System.in);

        //Creating ArrayList Object to store student object
        ArrayList<Student> studentsData = new ArrayList<Student>();

        //Creating HashMap object to map student ID with their respective student object
        HashMap<String, Integer> studentIds = new HashMap<>();

        //Menu
        do {
            System.out.print("\nWelcom To Student Management System\n\n**** MENU ****\n1.Add Student\n2.Display all\n3.Search Student\n4.Update Student\n5.Delete Student\n6.Exit\nEnter your option: ");
            //Reading user option
            int option = sc.nextInt();

            switch(option) {
            //Add Student
                case 1:
                    //cleaning the buffer
                    sc.nextLine();
                    //Reading Student Deatils
                    //Student Name
                    System.out.print("\nEnter following details\nStudent name: ");
                    String name = sc.nextLine();
                    //Student Gender
                    System.out.print("Gender: ");
                    String gender = sc.nextLine();
                    //Student Branch
                    System.out.print("Branch: ");
                    String branch = sc.nextLine();
                    
                    boolean idExists = false;

                    do {
                        System.out.print("Give a Id: ");
                        id = sc.nextLine();

                        if(studentIds.containsKey(id)) {
                            idExists = true;
                            System.out.println("ID already Exit, Choose another");
                        } else {
                            idExists = false;

                            //Creating  Student Object
                            Student student = new Student(id, name, gender, branch);

                            //Adding student in the ArrayList
                            studentsData.add(student);

                            //Storing student details with their id in HashMap 
                            studentIds.put(id, studentsData.size() - 1);

                            System.out.println("\nBelow details submitted successfully!");
                            student.printDetails();
                        }
 
                    } while (idExists);

                    break;

                //Display all student details
                case 2:
                    //Traversing Student list
                    if (studentsData.size() > 0) {
                        //Creating iterator object
                        Iterator<Student> iterStudentsList = studentsData.iterator();

                        System.out.println("\n*** Student Details ***");

                        //Displaying each student data
                        while (iterStudentsList.hasNext()) {
                            iterStudentsList.next().printDetails();
                            System.out.println("");
                        }
                    } else {
                        System.out.println("No data to display");
                    }

                    //Making wait until any key pressed
                    System.out.println("Press 'Enter' to  continue...");
                    sc.nextLine(); //Cleaning buffer
                    sc.nextLine(); //wait util any key pressed

                    break;

                //Search Student;
                case 3:
                    //Checking data avalibale
                    if (studentsData.size() > 0) {
                        sc.nextLine(); //cleaning buffer

                        System.out.print("\nEnter the Student ID: ");
                        //Checking id exits
                        id = sc.nextLine();
                        if(studentIds.containsKey(id)) {
                            studentsData.get(studentIds.get(id)).printDetails();

                        } else {
                            System.out.println("\nGiven ID does not exits\nDo you want me to list the Id's?\n1.Yes\n2.No");

                            if ( sc.nextLine().equals("1")) {
                                System.out.println(studentIds.keySet());
                            }

                        }
                    } else {
                        System.out.println("\nThere is No Data to Search");
                    }

                    //Making wait until any key pressed
                    System.out.println("Press 'Enter' to  continue...");
                    sc.nextLine(); //wait util any key pressed

                    break;
                //Update Student
                case 4:
                    sc.nextLine(); //cleaning buffer
                    System.out.print("Enter Student Id: ");
                    id = sc.nextLine();
                    if(studentIds.containsKey(id)) {
                        Integer index = studentIds.get(id);
                        Student student = studentsData.get(index);
                        //update name
                        System.out.print("Enter following details\nName: ");
                        student.setName(sc.nextLine());
                        //update gender
                        System.out.print("Gender: ");
                        student.setGender(sc.nextLine());
                        //update branch
                        System.out.print("Branch: ");
                        student.setBranch(sc.nextLine());

                        //repalce with new student object
                        studentsData.set(index, student);

                        System.out.println("Student data updated successfully");
                    } else {
                        System.out.println("Student not avaliable");
                    }

                    //Making wait until any key pressed
                    System.out.println("Press 'Enter' to  continue...");
                    sc.nextLine(); //wait util any key pressed

                    break;
                //Delelte Student
                case 5:
                    sc.nextLine(); //cleaning buffer
                    System.out.print("Enter Student id: ");
                    id = sc.nextLine();

                    if(studentIds.containsKey(id)){
                        Integer index = studentIds.get(id);
                        studentIds.remove(id);
                        studentsData.remove(index);
                        System.out.println("Student successfully delelted");
                    } else {
                        System.out.println("\nStudent not avaliable");
                    }

                     //Making wait until any key pressed
                    System.out.println("Press 'Enter' to  continue...");
                    sc.nextLine(); //wait util any key pressed
                    break;
                //Exit Application 
                case 6:
                    exit = true;
                    break;

                default:
                    System.out.println("Invalide Option, Please try again!");
                    break;
            
            }

        } while(!exit);
        sc.close();
    }
}