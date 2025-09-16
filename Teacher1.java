public class Teacher1{
    int c;
    int d;
    public Teacher1(int c, int d){
        //here jvm will add super()
        //and here object class is parent class of all class so super will call it
        //and object class dont have any in constructor so no any return
        this.c=c;
        this.d=d;
    }

}