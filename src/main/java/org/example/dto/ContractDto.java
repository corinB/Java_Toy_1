package org.example.dto;

import java.time.LocalDateTime;

public class ContractDto {
    private Integer id;
    private Integer userId;
    private Integer employeeId;
    private Integer carId;
    private LocalDateTime createdAt;

    private ContractDto() {}

    public Integer getId() {return id;}
    public Integer getUserId() {return userId;}
    public Integer getEmployeeId() {return employeeId;}
    public Integer getCarId() {return carId;}
    public LocalDateTime getCreatedAt() {return createdAt;}

    public void setId(Integer id) {this.id = id;}
    public void setUserId(Integer userId) {this.userId = userId;}
    public void setEmployeeId(Integer employeeId) {this.employeeId = employeeId;}
    public void setCarId(Integer carId) {this.carId = carId;}
    public void setCreatedAt(LocalDateTime createdAt) {this.createdAt = createdAt;}

    public static ContractDtoBuilder builder() {return new ContractDtoBuilder();}

    public static class  ContractDtoBuilder {
        private Integer id;
        private Integer userId;
        private Integer employeeId;
        private Integer carId;
        private LocalDateTime createdAt;

        public ContractDtoBuilder id(Integer id) {this.id = id; return this;}
        public ContractDtoBuilder userId(Integer userId) {this.userId = userId; return this;}
        public ContractDtoBuilder employeeId(Integer employeeId) {this.employeeId = employeeId; return this;}
        public ContractDtoBuilder carId(Integer carId) {this.carId = carId; return this;}
        public ContractDtoBuilder createdAt(LocalDateTime createdAt) {this.createdAt = createdAt; return this;}
        public ContractDto build() {
            ContractDto dto = new ContractDto();
            dto.id = this.id;
            dto.userId = this.userId;
            dto.employeeId = this.employeeId;
            dto.carId = this.carId;
            dto.createdAt = this.createdAt;
            return dto;
        }
    }

    @Override
    public String toString() {
        return "ContractDto{" +
                "id=" + id +
                ", userId=" + userId +
                ", employeeId=" + employeeId +
                ", carId=" + carId +
                ", createdAt=" + createdAt +
                '}';
    }
}
