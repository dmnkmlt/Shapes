public abstract class Shape {

    private String name;

    public abstract double getCircumference();

    public abstract double getArea();

    public Shape(String name){
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString(){
        return this.name;
    }
}
