package org.example.dao;

import org.example.dao.interfaces.IEmployeeDao;
import org.example.dto.EmployeeDto;
import org.example.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDao implements IEmployeeDao {

    @Override
    public List<EmployeeDto> findAll(){
        String sql = "Select * from employee_t";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)){

            var rs = ps.executeQuery();

            return resultToList(rs);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<EmployeeDto> findByPhoneNum(String phoneNum){
        String sql = "Select * from employee_t where phone_num = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setString(1, phoneNum);

            var rs = ps.executeQuery();
            return resultToList(rs);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public List<EmployeeDto> findByName(String name){
        String sql = "Select * from employee_t where name = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setString(1, name);

            var rs = ps.executeQuery();
            return resultToList(rs);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public EmployeeDto findById(int id){
        String sql = "Select * from employee_t where employee_id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1, id);

            var rs = ps.executeQuery();
            if (rs.next()) {
                return resultToDto(rs);
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int save(EmployeeDto dto){
        String sql = "Insert into employee_t (name, phone_num) values (?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){

            ps.setString(1, dto.getName());
            ps.setString(2, dto.getPhoneNum());

            return DBUtil.checkResult(ps.executeUpdate(), ps);
        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int update(EmployeeDto dto){
        String sql = "Update employee_t set name = ?, phone_num = ? where employee_id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setString(1, dto.getName());
            ps.setString(2, dto.getPhoneNum());
            ps.setInt(3, dto.getId());

            return DBUtil.checkResult(ps.executeUpdate(), dto.getId());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int delete(int id){
        String sql = "Delete from employee_t where employee_id = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1, id);

            return DBUtil.checkResult(ps.executeUpdate(), id);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

    }

    private List<EmployeeDto> resultToList(ResultSet rs) throws SQLException {
        List<EmployeeDto> list = new ArrayList<>();
        while (rs.next()) {
            list.add(resultToDto(rs));
        }
        return list;
    }

    public EmployeeDto resultToDto(ResultSet rs) throws SQLException{
        Integer id = rs.getInt("employee_id");
        String name = rs.getString("name");
        String phoneNum = rs.getString("phone_num");

        return EmployeeDto.builder().id(id).name(name).phoneNum(phoneNum).build();
    }
}

//class EmpT{
//    public static void main(String[] args) {
//        var emp = new EmployeeDao();
//
//        for(int i = 0; i < 10; i++){
//            EmployeeDto dto = EmployeeDto.builder()
//                    .name("emp" + i)
//                    .phoneNum("010-5678-" +"111"+i)
//                    .build();
//            System.out.println(emp.save(dto));
//        }
//        emp.findAll().forEach(System.out::println);
//    }
//}
