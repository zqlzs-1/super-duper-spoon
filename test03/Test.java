package test03;

import java.util.ArrayList;
import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        ArrayList list=new ArrayList();
        while (true) {
            System.out.println("1.展示书籍");
            System.out.println("2.上新书籍");
            System.out.println("3.下架书籍");
            System.out.println("4.退出应用");
            Scanner sc = new Scanner(System.in);
            System.out.println("请录入你想要执行的功能的序号");

            int choice = sc.nextInt();
            if (choice == 1) {


                System.out.println("马头牛逼-------1.展示书籍");
                for(int i = 0;i <= list.size()-1;i++){

                   book b=(book) (list.get(i));
                    System.out.println(b.getBno()+"---"+b.getBname()+"---"+b.getbAuthor() );
                }


            }
            if (choice == 2) {
                System.out.println("马头牛逼-------2.上新书籍");
                System.out.println("请录入书籍编号:");
                int bno = sc.nextInt();
                System.out.println("请录入书籍名字");
                String bname = sc.next();
                System.out.println("请录入书籍作者");
                String bAuthor = sc.next();
                book b = new book();
                b.setBno(bno);
                b.setBname(bname);
                b.setbAuthor(bAuthor);

                list.add(b);
            }
            if (choice == 3) {
                System.out.println("马头牛逼-------3.下架书籍");
                System.out.println("请录入你要下架的书籍的编号:");
                int de1No = sc.nextInt();
                for (int i=0;i<= list.size()-1;i++){
                    book b = (book) (list.get(i));
                    if (b.getBno()==de1No){
                        list.remove(b);
                        System.out.println("书籍下架成功" );
                        break;
                    }
                }
            }
            if (choice == 4) {
                System.out.println("马头牛逼-------4.退出应用");
                break;
            }
        }
    }
}