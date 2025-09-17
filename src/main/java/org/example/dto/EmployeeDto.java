package org.example.dto;

public class EmployeeDto {
    private Integer id;
    private String name;
    private String phoneNum;

    public Integer getId() {return id;}
    public String getName() {return name;}
    public String getPhoneNum() {return phoneNum;}

    public void setId(Integer id) {this.id = id;}
    public void setName(String name) {this.name = name;}
    public void setPhoneNum(String phoneNum) {this.phoneNum = phoneNum;}

    public static EmployeeDtoBuilder builder() {return new EmployeeDtoBuilder();}

    private EmployeeDto() {}

    static public class  EmployeeDtoBuilder {
        private Integer id;
        private String name;
        private String phoneNum;

        public EmployeeDtoBuilder id(Integer id) {this.id = id; return this;}
        public EmployeeDtoBuilder name(String name) {this.name = name; return this;}
        public EmployeeDtoBuilder phoneNum(String phoneNum) {this.phoneNum = phoneNum; return this;}
        public EmployeeDto build() {
            EmployeeDto dto = new EmployeeDto();
            dto.id = this.id;
            dto.name = this.name;
            dto.phoneNum = this.phoneNum;
            return dto;
        }
    }

    @Override
    public String toString() {
        return "EmployeeDto{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", phoneNum='" + phoneNum + '\'' +
                '}';
    }
}
