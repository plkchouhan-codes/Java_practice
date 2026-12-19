package MyOwnCodePractice;
import java.util.*;
public class tcs {

        static class Point{
            double x,y;
            Point(double x,double y){
                this.x = Math.round(x*100.0)/100.0;
                this.y=Math.round(y*100.0)/100.0;
            }

            public boolean equals(Object o)
            {
                if(this==o) return true;
                if(!(o instanceof Point))return false;
                Point p= (Point) o;
                return Math.abs(p.x - x)< 1e-5 && Math.abs(p.y-y)< 1e-5;
            }

            public int hashCode(){
                return Objects.hash(Math.round(x*100),Math.round(y*100));
            }
        }
        static class Line{
            double x1,y1,x2,y2;
            Line(double x1, double y1, double x2, double y2){
                this.x1=x1;
                this.y1 = y1;
                this.x2= x2;
                this.y2 = y2;
            }
            double lenght(){
                return Math.hypot(x2 - x1, y2 - y1);
            }}
        public static void main(String[] args){
            Scanner sc =new Scanner(System.in);
            if(!sc.hasNextInt()) return;
            int n = sc.nextInt();
            List<Line> lines= new ArrayList<>();
            for(int i =0;i<n;i++){
                lines.add(new Line(sc.nextDouble(), sc.nextDouble(), sc.nextDouble(), sc.nextDouble()));
            }
            Map<Point, List<Point>> graph = new HashMap<>();
            List<Point> allPoints = new ArrayList<>();
            System.out.println("Abandoned");
        }
    }