package service;

import dao.DBConnection;
import org.mindrot.jbcrypt.BCrypt;
import java.sql.*;
import java.time.DayOfWeek;
import java.time.LocalDate;

public class DemoDataService {
    public void seedIfConfigured() {
        String email=System.getenv("DEMO_EMAIL"),password=System.getenv("DEMO_PASSWORD");
        if(email==null||email.isBlank()||password==null||password.length()<8)return;
        String name=System.getenv().getOrDefault("DEMO_NAME","WeekPulse Demo");
        try(Connection conn=DBConnection.getConnection()){
            try(PreparedStatement exists=conn.prepareStatement("SELECT 1 FROM users WHERE email=?")){exists.setString(1,email.toLowerCase());if(exists.executeQuery().next())return;}
            conn.setAutoCommit(false);
            try{
                int userId=insert(conn,"INSERT INTO users(name,email,password_hash) VALUES(?,?,?)",name,email.toLowerCase(),BCrypt.hashpw(password,BCrypt.gensalt(12)));
                LocalDate start=LocalDate.now().with(DayOfWeek.MONDAY),end=start.plusDays(6);
                int planId=insert(conn,"INSERT INTO weekly_plans(user_id,week_start,week_end,total_hours) VALUES(?,?,?,?)",userId,start.toString(),end.toString(),18);
                int algorithms=insert(conn,"INSERT INTO subjects(plan_id,name,total_hours) VALUES(?,?,?)",planId,"Algorithms",8);
                int systems=insert(conn,"INSERT INTO subjects(plan_id,name,total_hours) VALUES(?,?,?)",planId,"Computer Networks",6);
                int project=insert(conn,"INSERT INTO subjects(plan_id,name,total_hours) VALUES(?,?,?)",planId,"Portfolio Project",4);
                task(conn,algorithms,"Solve two dynamic programming problems",2,start.toString(),true);
                task(conn,algorithms,"Review graph traversal notes",2,start.plusDays(1).toString(),false);
                task(conn,systems,"Map the TCP handshake",1,start.plusDays(2).toString(),true);
                task(conn,systems,"Complete subnetting practice",2,start.plusDays(3).toString(),false);
                task(conn,project,"Polish the project case study",2,start.plusDays(4).toString(),false);
                conn.commit();System.out.println("WeekPulse demo account seeded for "+email);
            }catch(Exception e){conn.rollback();throw e;}
        }catch(Exception e){throw new RuntimeException("Could not seed demo data",e);}
    }
    private int insert(Connection conn,String sql,Object... values)throws Exception{try(PreparedStatement ps=conn.prepareStatement(sql)){for(int i=0;i<values.length;i++)ps.setObject(i+1,values[i]);ps.executeUpdate();}try(Statement s=conn.createStatement();ResultSet rs=s.executeQuery("SELECT last_insert_rowid()")){return rs.getInt(1);}}
    private void task(Connection conn,int subject,String name,int hours,String due,boolean completed)throws Exception{try(PreparedStatement ps=conn.prepareStatement("INSERT INTO subtopics(subject_id,name,estimated_hours,due_date,completed) VALUES(?,?,?,?,?)")){ps.setInt(1,subject);ps.setString(2,name);ps.setInt(3,hours);ps.setString(4,due);ps.setBoolean(5,completed);ps.executeUpdate();}}
}
