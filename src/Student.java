public class Student {
    String name;
    int age;

    public Student(int age, String name) {
        this.age = age;
        this.name = name;
    }

    public Student() {
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {

        if (age >= 18 && age <=28){
            this.age = age;
        }else {
            throw new AgeOutOfBoundException(age + "年龄超出范围");
        }

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name.length() >= 3 && name.length() <= 10) {
            this.name = name;
        }else {
            throw new NameFormatException(name + "名字格式不符");
        }

    }

    @Override
    public String toString() {
        return "Student{" +
                "age=" + age +
                ", name='" + name + '\'' +
                '}';
    }
}
