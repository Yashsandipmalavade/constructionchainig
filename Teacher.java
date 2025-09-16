public class Teacher extends Teacher1{
    int a;
    int b;
    public Teacher(int a, int b,int c, int d){
        super(8,9);
        //super() this will by default call by jvm 
        //and refer to parent class constructor
        //in this case it will call parent1
        //but parent1 is have only parametrized constructor so we have to give super with parameters
        this.a=a;
        this.b=b;
        // this.c=c; c=8 and d=9 take from parent class and if we declare here it will change the value
        // this.d=d;
//tyr to clone on github

    }
    public Teacher(){
        this(5,5,4,5);//this is always first line in constrctor
        //super() this will by default call by jvm 
        //and refer to parent class constructor
        //this will refer to current class another constructor
    }
}