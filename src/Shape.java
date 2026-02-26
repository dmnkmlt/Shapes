public abstract class Shape implements Comparable<Shape> {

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

    @Override
    public int compareTo(Shape compareShape){
        double area = this.getArea();
        double compareArea = compareShape.getArea();

        int retval;

        if(area > compareArea) {
            retval = 1;
        } else if (area == compareArea) {
            retval = 0;
        } else {
            retval = -1;
        }

        return retval;
    };
}
