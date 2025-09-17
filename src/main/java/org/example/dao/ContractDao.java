package org.example.dao;

import org.example.dao.interfaces.IContractDao;
import org.example.dto.CarDto;
import org.example.dto.ContractDto;
import org.example.dto.EmployeeDto;
import org.example.dto.UserDto;
import org.example.util.DBUtil;

import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ContractDao implements IContractDao {
    private DateTimeFormatter fm = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    public List<ContractDto> findAll(){
        String sql = "Select * from contract_t";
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
    public List<ContractDto> findByUser(UserDto user){
        String sql = "Select * from contract_t where user_id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1, user.getId());
            var rs = ps.executeQuery();

            return resultToList(rs);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<ContractDto> findByEmployee(EmployeeDto employee){
        String sql = "Select * from contract_t where employee_id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1, employee.getId());

            var rs = ps.executeQuery();
            return resultToList(rs);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<ContractDto> findByYear(String year){
        String sql = "Select * from contract_t where year(create_at) = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, year);

            var rs = ps.executeQuery();
            return resultToList(rs);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<ContractDto> findByYearMonth(String yearMonth){
        String sql = "Select * from contract_t where year(create_at) = ? and month(create_at) = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)){

            var parts = yearMonth.split("-");
            ps.setInt(1, Integer.parseInt(parts[0]));  // year
            ps.setInt(2, Integer.parseInt(parts[1]));  // month

            var rs = ps.executeQuery();
            return resultToList(rs);

        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }


    @Override
    public List<ContractDto> findByYearMonthDay(String yearMonthDay){
        String sql = "Select * from contract_t where year(create_at) = ? and month(create_at) = ? and day(create_at) = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)){

            var yearMonthDaySplit = yearMonthDay.split("-");
            ps.setString(1, yearMonthDaySplit[0]);
            ps.setString(2, yearMonthDaySplit[1]);
            ps.setString(3, yearMonthDaySplit[2]);
            var rs = ps.executeQuery();

            return resultToList(rs);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ContractDto findById(int id){
        String sql = "Select * from contract_t where contract_id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1, id);
            var rs = ps.executeQuery();

            if (rs.next()){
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
    public ContractDto findByCar(CarDto car){
        String sql = "Select * from contract_t where car_id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1, car.getId());
            var rs = ps.executeQuery();

            if (rs.next()){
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
    public int save(ContractDto dto){
        String sql = "Insert into contract_t (user_id, car_id, employee_id, create_at) values (?, ?, ?, ?)";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){

            ps.setInt(1, dto.getUserId());
            ps.setInt(2, dto.getCarId());
            ps.setInt(3, dto.getEmployeeId());
            ps.setString(4, dto.getCreatedAt().format(fm));

            return DBUtil.checkResult(ps.executeUpdate(), ps);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public int update(ContractDto dto){
        String sql = "Update contract_t set user_id = ?, employee_id = ? where contract_id = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1, dto.getUserId());
            ps.setInt(2,dto.getEmployeeId());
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
        String sql = "Delete from contract_t where contract_id = ?";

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


    private List<ContractDto> resultToList(ResultSet rs) throws SQLException {
        List<ContractDto> list = new ArrayList<>();
        while (rs.next()) {
            list.add(resultToDto(rs));
        }
        return list;
    }

    private ContractDto resultToDto(ResultSet rs) throws SQLException {
        Integer id = rs.getInt("contract_id");
        Integer userId = rs.getInt("user_id");
        Integer carId = rs.getInt("car_id");
        Integer employeeId = rs.getInt("employee_id");
        LocalDateTime create_at = LocalDateTime.parse(rs.getString("create_at"), fm);
        return ContractDto.builder().id(id).userId(userId).carId(carId).employeeId(employeeId).createdAt(create_at).build();
    }
}

//class TestContractDao {
//    public static void main(String[] args) {
//        List<Integer> userIds = List.of(4,5,6,7,8,9,10);
//        List<Integer> employeeIds = List.of(1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20);
//        //1,2,3
//        List<Integer> carIds = List.of(1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20);
//
//        var contractDao = new ContractDao();
//
////        ContractDto contractDto1 = ContractDto.builder()
////                .userId(4).employeeId(1)
////                .carId(1).createdAt(LocalDateTime.now().plusYears(-1)).build();
//
////        System.out.println(contractDao.save(contractDto1));
////        System.out.println(contractDto1);
//
////        ContractDto contractDto2 = ContractDto.builder()
////                .userId(4)
////                .carId(2)
////                .employeeId(2)
////                .createdAt(LocalDateTime.now())
////                .build();
////
////        ContractDto contractDto3 = ContractDto.builder()
////                .userId(4)
////                .carId(3)
////                .employeeId(1)
////                .createdAt(LocalDateTime.now())
////                .build();
////
////        System.out.println(contractDao.save(contractDto2));
////        System.out.println(contractDao.save(contractDto3));
////
////        System.out.println(dto);
////
////        var all = contractDao.findAll();
////        all.forEach(System.out::println);
////
////        System.out.println("byYearMonthDay");
////        var byYearMonthDay = contractDao.findByYearMonthDay("2025-09-17");
////        byYearMonthDay.forEach(System.out::println);
////        System.out.println("---------\n");
////
////
////        System.out.println("byYearMonth");
////        var byYearMonth = contractDao.findByYearMonth("2025-09");
////        byYearMonth.forEach(System.out::println);
////        System.out.println("---------\n");
////
////        System.out.println("byYear");
////        var byYear = contractDao.findByYear("2024");
////        byYear.forEach(System.out::println);
////        System.out.println("---------\n");
////
////        UserDto userDto = UserDto.builder().id(4).build();
////
////        EmployeeDto employeeDto = EmployeeDto.builder().id(1).build();
////
////        CarDto carDto = CarDto.builder().id(1).build();
////
////        System.out.println(contractDao.findByUser(userDto));
////        System.out.println(contractDao.findByEmployee(employeeDto));
////        System.out.println(contractDao.findByCar(carDto));
//    }
//}
