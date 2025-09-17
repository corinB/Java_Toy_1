package org.example.dto;

public class UserDto {
    private Integer id;
    private String name;
    private String phoneNum;
    private UserDto() {}

    public Integer getId() {return id;}
    public void setId(Integer id) {this.id = id;}
    public String getName() {return name;}
    public void setName(String name) {this.name = name;}
    public String getPhoneNume() {return phoneNum;}
    public void setPhoneNume(String phoneNum) {this.phoneNum = phoneNum;}
    public static UserBuilder builder() {return new UserBuilder();}

    static public class UserBuilder {
        private Integer id;
        private String name;
        private String phoneNum;

        public UserBuilder id(Integer id) {this.id = id; return this;}
        public UserBuilder name(String name) {this.name = name; return this;}
        public UserBuilder phoneNum(String phoneNum) {this.phoneNum = phoneNum; return this;}
        public UserDto build() {UserDto userDto = new UserDto();
            userDto.id = this.id;
            userDto.name = this.name;
            userDto.phoneNum = this.phoneNum;
            return userDto;
        }
    }

    @Override
    public String toString() {
        return "UserDto{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", phoneNum='" + phoneNum + '\'' +
                '}';
    }
}

