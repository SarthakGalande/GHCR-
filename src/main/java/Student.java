import java.sql.*;
public class Student {
    private static void change(String sql, Object... values) throws SQLException {
        try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            for (int i=0; i<values.length; i++) p.setObject(i+1, values[i]);
            System.out.println(p.executeUpdate() + " row(s) affected.");
        }
    }
    public static void insert(int id,String name,int age,String dept) throws SQLException {
        change("INSERT INTO student (id,name,age,department) VALUES (?,?,?,?)",id,name,age,dept);
    }
    public static void update(int id,String name,int age,String dept) throws SQLException {
        change("UPDATE student SET name=?,age=?,department=? WHERE id=?",name,age,dept,id);
    }
    public static void delete(int id) throws SQLException {
        change("DELETE FROM student WHERE id=?",id);
    }
    public static void display() throws SQLException { query(null); }
    public static void search(int id) throws SQLException { query(id); }
    private static void query(Integer id) throws SQLException {
        String sql = id == null ? "SELECT * FROM student ORDER BY id" : "SELECT * FROM student WHERE id=?";
        try (Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement(sql)) {
            if(id!=null) p.setInt(1,id);
            try(ResultSet r=p.executeQuery()) {
                System.out.printf("%-5s %-20s %-5s %-15s%n","ID","NAME","AGE","DEPARTMENT");
                boolean found=false;
                while(r.next()) {
                    found=true;
                    System.out.printf("%-5d %-20s %-5d %-15s%n",r.getInt("id"),r.getString("name"),r.getInt("age"),r.getString("department"));
                }
                if(!found) System.out.println("No records found.");
            }
        }
    }
}
