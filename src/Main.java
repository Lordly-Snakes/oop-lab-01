//TIP Чтобы <b>запустить</b> код, нажмите <shortcut actionId="Run"/> или
// нажмите на значок <icon src="AllIcons.Actions.Execute"/> в поле.

import java.util.ArrayList;
import java.util.Scanner;

class Point{
    public Point(int x,int y){
        this.x = x;
        this.y = y;
    }
    public int x;
    public int y;
}

abstract class Movable {
    protected String name;

    public String getName(){
        return name;
    }

    void move(Point p1,Point p2){
        System.out.printf("%nГерой перемещается из точки (%d;%d) в точку (%d:%d)%n",p1.x,p1.y,p2.x,p2.y);
    }
}

class MoveBasic extends Movable {
    public MoveBasic(){
        name = "Обычная ходьба";
    }


    @Override
    public void move(Point p1, Point p2) {
        super.move(p1,p2);
        System.out.print("Пешком");
    }
}


class MoveOnHorse extends Movable {
    public MoveOnHorse(){
        name = "Конный способ";
    }
    @Override
    public void move(Point p1, Point p2) {
        super.move(p1,p2);
        System.out.print("на лошади");
    }
}

class MoveFly extends Movable {
    public MoveFly(){
        name = "Полёт на ковре самолете";
    }

    @Override
    public void move(Point p1, Point p2) {
        super.move(p1,p2);
        System.out.print("с помощью полета");
    }
}

class Hero{
    private Movable _moveStrategy;
    public  Hero(Movable moveStrategy){
        setMoveStrategy(moveStrategy);
    }

    public  Hero(){
        setMoveStrategy(new MoveBasic());
    }

    public void setMoveStrategy(Movable moveStrategy){
        _moveStrategy = moveStrategy;
    }

    public void move(Point p1, Point p2){
        _moveStrategy.move(p1,p2);
    }
}

class Program{

    static int getNumber(Scanner scanner){
        int res;
        while (true){
            try{
                String lineUser = scanner.nextLine();
                res = Integer.parseInt(lineUser);
                break;
            }catch (Exception e){
                System.out.println("Введите число пожалуйста");
            }
        }
        return res;
    }


    static void main() {

        Hero alladin = new Hero();
        ArrayList<Movable> variants = new ArrayList<>();

        variants.add(new MoveFly());
        variants.add(new MoveBasic());
        variants.add(new MoveOnHorse());

        while(true){
            System.out.println("Выберите вид движения, 0 выход из программы");
            int c =0;
            for(var MoveVar : variants){
                c++;
                System.out.println(c+" "+MoveVar.getName());
            }
            Scanner scanner = new Scanner(System.in);




            int index = getNumber(scanner);

            if(index==0)
                return;
            if(index > 0 && index <= variants.size()){
                alladin.setMoveStrategy(variants.get(index-1));
            }else{
                System.out.println("Такого варианта нет");
                continue;
            }

            System.out.println("Введите координаты откуда");
            System.out.println("x1");
            int x1 = getNumber(scanner);
            System.out.println("y1");
            int y1 = getNumber(scanner);
            System.out.println("x2");
            int x2 = getNumber(scanner);
            System.out.println("y2");
            int y2 = getNumber(scanner);
            Point p1 = new Point(x1,y1);
            Point p2 = new Point(x2,y2);

            alladin.move(p1,p2);
            System.out.println();
        }















    }
}



