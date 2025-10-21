public class Car {
    String brand;
    int year;
    double price;
    Car(String brand, int year, double price) {
        this.brand = brand;
        this.year = year;
        this.price = price;
    }


    public void discout(double precent){
        setPrice(getPrice()*(100-precent)/100);
    }

    public String getDetails(){
        return "Brand: "+brand+"\nYear: "+year+"\nPrice: "+price;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
