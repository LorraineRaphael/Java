package model;

public class User {
    private String name;  // 姓名
    private int age;      // 年龄
    private String sex;   // 性别

    // 带参构造方法
    public User(String name, int age, String sex) {
        this.name = name;
        this.age = age;
        this.sex = sex;
    }

    // 无参构造方法（Jackson反序列化时需提供）
    public User() {}

    // getter方法
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
    public String getSex() {
        return sex;
    }

    // setter方法
    public void setName(String name) {
        this.name = name;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public void setSex(String sex) {
        this.sex = sex;
    }

    // toString方法
    @Override
    public String toString() {
        return "User{name='" + name + "', age=" + age + ", sex='" + sex + "'}";
    }
}