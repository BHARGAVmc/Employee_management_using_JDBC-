package Libraries;
import java.sql.*;
import java.util.*;
public class Employee {
    Scanner sc =new Scanner(System.in);
    void addEmp(Connection con){
        try{
        String q="insert into employee values(?,?,?,?,?)";
        PreparedStatement pt=con.prepareStatement(q);
        System.out.println("enetr id :");
        pt.setInt(1,sc.nextInt());
        System.out.println("enetr name :");
        pt.setString(2,sc.next());
        System.out.println("enetr role :");
        pt.setString(3,sc.next());
        System.out.println("enetr date(yyyy-mm-dd) :");
        pt.setString(4,sc.next());
        System.out.println("enetr salary :");
        pt.setInt(5,sc.nextInt());
        if(pt.execute()==false){
            System.out.println("inserted successfully");
        }
      }catch(Exception e){
        e.printStackTrace();
      }
    }
    void display(Connection con){
        try{
            Statement st=con.createStatement();
            String q="select * from employee";
            ResultSet b=st.executeQuery(q);
            while(b.next()){
                System.out.println(b.getInt(1)+" "+b.getString(2)+" "+b.getString(3)+
            " "+b.getDate(4)+" "+b.getInt(5));
            }
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    void update(Connection con){
         try{
        String q="update employee set salary=? where id=?";
        PreparedStatement pt=con.prepareStatement(q);
        System.out.println("enetr salary :");
        pt.setInt(1,sc.nextInt());
        System.out.println("enetr id :");
        pt.setInt(2,sc.nextInt());
        if(pt.execute()==false){
            System.out.println("Updated successfully");
        }
      }catch(Exception e){
        e.printStackTrace();
      }
    }
    void delete(Connection con){
         try{
        System.out.println("enetr id :");
        int id=sc.nextInt();
        String q="delete from employee where id="+id;
        Statement st=con.createStatement();
        if(st.execute(q)==false){
            System.out.println("deleted successfully");
        }
      }catch(Exception e){
        e.printStackTrace();
      }
    }
    void column(Connection con){
        try{
            System.out.println("enetr column name :");
            String col=sc.next();
            Statement st=con.createStatement();
            String q="select e."+col+" from employee e";
            ResultSet b=st.executeQuery(q);
            while(b.next()){
                System.out.println(b.getString(1));
            }
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    public static void main(String[] args){
        Employee ee=new Employee();
        String url="jdbc:mysql://localhost:3306/mit";
         try{
            Connection con=DriverManager.getConnection(url,"root","Mc@667619");
            System.out.println("connected");
            while(true){
            System.out.println("enetr 1 for addEmp");
            System.out.println("enetr 2 for emp details");
            System.out.println("enetr 3 for update salary");
            System.out.println("enetr 4 for emp delete");
            System.out.println("enetr 5 for column details");
            System.out.println("enter option :");
            int n=ee.sc.nextInt();
            if(n==1){
            ee.addEmp(con);    
            }else if(n==2){
            ee.display(con);    
            }else if(n==3){
            ee.update(con);    
            }else if(n==4){
            ee.delete(con);    
            }else if(n==5){
            ee.column(con);    
            }else{
                System.out.print("option not matched");
                break;
            }
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        
        
    }
}
