public class Rectangle extends Shape{
    double H;
    double W;
    Rectangle(double h,double w){
        H=h;
        W=w;
    }

    public double getW() {
        return W;
    }

    public void setW(double w) {
        W = w;
    }

    public double getH() {
        return H;
    }

    public void setH(double h) {
        H = h;
    }

    @Override
    public double getArea() {
        return getW()*getH();
    }
}
