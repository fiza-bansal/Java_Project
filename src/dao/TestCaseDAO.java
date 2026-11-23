package dao;
import model.TestCase;
import java.sql.*;
import java.util.*;
public class TestCaseDAO {
    public List<TestCase> findByProblem(int problemId)throws SQLException{
        List<TestCase> list=new ArrayList<>();
        try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("SELECT * FROM test_cases WHERE problem_id=? ORDER BY test_case_id")){
            p.setInt(1,problemId);try(ResultSet r=p.executeQuery()){while(r.next())list.add(new TestCase(r.getInt("test_case_id"),problemId,r.getString("input_data"),r.getString("expected_output"),r.getBoolean("is_sample")));}
        }return list;
    }
}
