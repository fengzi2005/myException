import java.util.Scanner;

public class Test1 {
    public static void main(String[] args) {
        //异常类综合练习
        //输入学生信息 名字长度3到10 年龄要在18-28
        Student student = new Student();
        while(true) {
            try {
                System.out.println("请输入学生年龄");
                Scanner sc = new Scanner(System.in);
                student.setAge(Integer.parseInt(sc.nextLine()));
                System.out.println("请输入学生姓名");
                student.setName(sc.nextLine());
                System.out.println(student);
                break;
            } catch (NumberFormatException e) {
                System.out.println("年龄应为数字");
            } catch (AgeOutOfBoundException e) {
                e.printStackTrace();
            } catch (NameFormatException e) {
                e.printStackTrace();
            }
        }


    }


}
