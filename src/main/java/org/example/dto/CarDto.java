package org.example.dto;

import org.example.enums.StateE;

public class CarDto {
    private Integer id;
    private String brand;
    private String model;
    private Double price;
    private Double mileage;
    private StateE state;
    private String accident;

//    public CarDto(int id, String brand, String model, double price, double mileage, StateE state, String accident) {
//        this.id = id;
//        this.brand = brand;
//        this.model = model;
//        this.price = price;
//        this.mileage = mileage;
//        this.state = state;
//        this.accident = accident;
//    }

    private CarDto() {}

    public int getId() {return id;}
    public String getBrand() {return brand;}
    public String getModel() {return model;}
    public double getPrice() {return price;}
    public double getMileage() {return mileage;}
    public StateE getState() {return state;}
    public String getAccident() {return accident;}

    public void setId(Integer id) {this.id = id;}
    public void setBrand(String brand) {this.brand = brand;}
    public void setModel(String model) {this.model = model;}
    public void setPrice(Double price) {this.price = price;}
    public void setMileage(Double mileage) {this.mileage = mileage;}
    public void setState(StateE state) {this.state = state;}
    public void setAccident(String accident) {this.accident = accident;}

    /**
     * Builder 패턴
     * @return CarBuilder
     */
    public static CarBuilder builder() {return new CarBuilder();}

    static public class CarBuilder {
        private Integer id;
        private String brand;
        private String model;
        private Double price;
        private Double mileage;
        private StateE state;
        private String accident;

        public CarBuilder id(Integer id) {this.id = id; return this;}
        public CarBuilder brand(String brand) {this.brand = brand; return this;}
        public CarBuilder model(String model) {this.model = model; return this;}
        public CarBuilder price(Double price) {this.price = price; return this;}
        public CarBuilder mileage(Double mileage) {this.mileage = mileage; return this;}
        public CarBuilder state(StateE state) {this.state = state; return this;}
        public CarBuilder accident(String accident) {this.accident = accident; return this;}
        public CarDto build() {
            CarDto carDto = new CarDto();
            carDto.id = this.id;
            carDto.brand = this.brand;
            carDto.model = this.model;
            carDto.price = this.price;
            carDto.mileage = this.mileage;
            carDto.state = this.state;
            carDto.accident = this.accident;
            return carDto;
        }
    }

    @Override
    public String toString() {
        return "CarDto{" +
                "id=" + id +
                ", brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", price=" + price +
                ", state=" + state +
                ", accident='" + accident + '\'' +
                '}';
    }
}


class CarDtoTest {
    public static void main(String[] args) {
        var car1 = CarDto.builder()
                .id(1)
                .build();

        var car2 = CarDto.builder()
                .id(2)
                .brand("BMW")
                .model("i3")
                .price(100000.0)
                .mileage(10000.0)
                .state(StateE.SOLD)
                .accident("no")
                .build();


        var car3 = CarDto.builder()
                .brand("BMW")
                .model("i3")
                .price(10000000.0)
                .build();

        System.out.println(car1);
        System.out.println(car2);
        System.out.println(car3);
    }
}