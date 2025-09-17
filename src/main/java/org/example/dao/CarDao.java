package org.example.dao;

import org.example.dao.interfaces.ICarDao;
import org.example.dto.CarDto;
import org.example.enums.StateE;
import org.example.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CarDao implements ICarDao {

    @Override
    public int save(CarDto dto){
        String sql = "INSERT INTO car_t (brand, model, price, state, accident, mileage) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
            ps.setString(1, dto.getBrand());
            ps.setString(2, dto.getModel());
            ps.setDouble(3, dto.getPrice());
            ps.setString(4, dto.getState().getEnglishName());
            ps.setString(5, dto.getAccident());
            ps.setDouble(6, dto.getMileage());

            return DBUtil.checkResult(ps.executeUpdate(), ps);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int update(CarDto dto){
        String sql = "UPDATE car_t SET brand = ?, model = ?, price = ?, mileage = ?, state = ?, accident = ? WHERE car_id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, dto.getBrand());
            ps.setString(2, dto.getModel());
            ps.setDouble(3, dto.getPrice());
            ps.setDouble(4, dto.getMileage());
            ps.setString(5, dto.getState().getEnglishName());
            ps.setString(6, dto.getAccident());
            ps.setInt(7, dto.getId());

            return DBUtil.checkResult(ps.executeUpdate(), dto.getId());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int delete(int id){
        String sql = "DELETE FROM car_t WHERE car_id = ?";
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

    @Override
    public CarDto findById(int id){
        String sql = "SELECT * FROM car_t WHERE car_id = ?";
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
    public List<CarDto> findAll(){
        String sql = "SELECT * FROM car_t";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)){
            var rs = ps.executeQuery();
            List<CarDto> list = resultToList(rs);
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<CarDto> findByState(StateE state){
        String sql = "SELECT * FROM car_t WHERE state = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, state.getEnglishName());
            var rs = ps.executeQuery();
            List<CarDto> list = resultToList(rs);
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<CarDto> findByBrand(String brand){
        String sql = "SELECT * FROM car_t WHERE brand = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, brand);

            var rs = ps.executeQuery();
            List<CarDto> list = resultToList(rs);

            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    private List<CarDto> resultToList(ResultSet rs) throws SQLException {
        List<CarDto> list = new ArrayList<>();
        while (rs.next()) {
            list.add(resultToDto(rs));
        }
        return list;
    }

    private CarDto resultToDto(ResultSet rs) throws SQLException {
        Integer id = rs.getInt("car_id");
        String brand = rs.getString("brand");
        String model = rs.getString("model");
        Double price = rs.getDouble("price");
        Double mileage = rs.getDouble("mileage");
        String state = rs.getString("state");
        String accident = rs.getString("accident");
        return CarDto.builder()
                .id(id).brand(brand).model(model)
                .price(price).mileage(mileage)
                .state(StateE.getByName(state))
                .accident(accident).build();
    }

}