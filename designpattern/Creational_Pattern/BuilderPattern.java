package designpattern.Creational_Pattern;

class Student{
  private String name;
  private int age;
  private String city;
  
  private Student(Builder builder){
    this.name=builder.name;
    this.age=builder.age;
    this.city=builder.city;
  }

  static class Builder{
    private String name;
    private int age;
    private String city;

    public Builder setName(String name){
      this.name=name;
      return this;
    }
    public Builder setAge(int age){
      this.age=age;
      return this;
    }
    public Builder setCity(String city){
      this.city=city;
      return this;
    }
    public Student build(){
      return new Student(this);
    }
  }
  @Override 
  public String toString(){
    return name+" "+age+" "+city;
  }
}

public class BuilderPattern{
  public static void main(String[] args) {
    Student student=new Student.Builder().setName("harsh").setAge(21).setCity("Bhopal").build();
    System.out.println(student);
  }
}