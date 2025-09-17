package org.example.dao;

import org.example.dao.interfaces.IUserDao;
import org.example.dto.UserDto;
import org.example.util.DBUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDao implements IUserDao {

    @Override
    public List<UserDto> findAll(){
        String sql = "Select * from usrt_t";
        try(Connection conn = DBUtil.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            var rs = ps.executeQuery();

            return resultToList(rs);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<UserDto> findByPhoneNum(String phoneNum){
        String sql = "Select * from usrt_t where phone_num = ?";
        try(Connection conn = DBUtil.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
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
    public List<UserDto> findByName(String name){
        String sql = "Select * from usrt_t where name = ?";
        try(Connection conn = DBUtil.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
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
    public UserDto findById(int id){
        String sql = "Select * from usrt_t where user_id = ?";
        try(Connection conn = DBUtil.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            var rs = ps.executeQuery();

            if (rs.next()) {
                return resultToDto(rs);
            }
            return null;

        }catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int save(UserDto dto){
        String sql = "Insert into usrt_t (name, phone_num) values (?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
            ps.setString(1, dto.getName());
            ps.setString(2, dto.getPhoneNume());

            return DBUtil.checkResult(ps.executeUpdate(), ps);
        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int update(UserDto dto){
        String sql = "Update usrt_t set name = ?, phone_num = ? where user_id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setString(1, dto.getName());
            ps.setString(2, dto.getPhoneNume());
            ps.setInt(3, dto.getId());

            return DBUtil.checkResult(ps.executeUpdate(), dto.getId());
        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int delete(int userId){
        String sql = "Delete from usrt_t where user_id = ?";
        try ( Connection conn = DBUtil.getConnection();
              PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1, userId);
            return DBUtil.checkResult(ps.executeUpdate(), userId);
        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    private List<UserDto> resultToList(ResultSet rs) throws SQLException {
        List<UserDto> list = new ArrayList<>();
        while (rs.next()) {
            list.add(resultToDto(rs));
        }
        return list;
    }

    private UserDto resultToDto(ResultSet rs) throws SQLException {
        Integer id = rs.getInt("user_id");
        String name = rs.getString("name");
        String phoneNum = rs.getString("phone_num");
        return UserDto.builder().id(id).name(name).phoneNum(phoneNum).build();
    }
}

class T{
    public static void main(String[] args) {
        var user = new UserDao();
        UserDto dto = UserDto.builder()
                .id(6)
                .name("김봉식")
                .phoneNum("010-1234-5678")
                .build();
        System.out.println(user.update(dto));
    }
}
