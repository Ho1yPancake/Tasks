public class Point{
    static int count = 0;
    double x;
    double y;

    Point(){
        x = 0;
        y = 0;
        count++;
    }

    Point(double x, double y){
        this.x = x;
        this.y = y;
        count++;
    }

    static public int getCount(){
        return count;
    }

    public double distanceTo(Point other){
        double dx = other.x - this.x;
        double dy = other.y - this.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    @Override
    public String toString() {
        return "(" + x + "; " + y + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Point other)) return false;
        return this.x == other.x && this.y == other.y;
    }
}