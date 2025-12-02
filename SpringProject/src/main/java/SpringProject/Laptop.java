package SpringProject;
public class Laptop {
    private int marks=90;
    public int getMarks(){
        return  marks;
    }
    public void setMarks(int marks){
        this.marks=marks;
    }
    public void laptop1(){
        System.out.println("laptop called..");
        System.out.println(marks);
    }
}
