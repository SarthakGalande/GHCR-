import java.util.Scanner;
import java.sql.SQLException;
public class Main {
    private static String read(Scanner s,String prompt) {
        System.out.print(prompt); return s.nextLine();
    }
    public static void main(String[] args) throws SQLException {
        DBConnection.initialize();
        try(Scanner s=new Scanner(System.in)) {
            while(true) {
                System.out.println("\n===== STUDENT MANAGEMENT =====\n1. Insert\n2. Display\n3. Search\n4. Update\n5. Delete\n6. Exit");
                System.out.print("Enter choice: ");
                if(!s.hasNextLine()) return;
                try {
                    int choice=Integer.parseInt(s.nextLine());
                    switch(choice) {
                        case 1,4 -> {
                            int id=Integer.parseInt(read(s,"ID: "));
                            String name=read(s,"Name: ");
                            int age=Integer.parseInt(read(s,"Age: "));
                            String dept=read(s,"Department: ");
                            if(choice==1) Student.insert(id,name,age,dept);
                            else Student.update(id,name,age,dept);
                        }
                        case 2 -> Student.display();
                        case 3 -> Student.search(Integer.parseInt(read(s,"ID: ")));
                        case 5 -> Student.delete(Integer.parseInt(read(s,"ID: ")));
                        case 6 -> { return; }
                        default -> System.out.println("Invalid choice.");
                    }
                } catch(SQLException | NumberFormatException e) {
                    System.out.println("Error: "+e.getMessage());
                } catch(java.util.NoSuchElementException e) { return; }
            }
        }
    }
}
