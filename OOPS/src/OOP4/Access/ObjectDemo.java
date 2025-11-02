package OOP4.Access;

public class ObjectDemo {
    int num;
    float val;
    public ObjectDemo(int num, float val) {
        this.num = num;
        this.val = val;
    }
    // already covered these two

    @Override
    public String toString() {
        return super.toString();
    }

    @Override
    protected void finalize() throws Throwable {
        super.finalize();
    }


    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        return this.num == ((ObjectDemo)obj).num;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public static void main(String[] args) {
//        ObjectDemo obj = new ObjectDemo(34);
//        ObjectDemo obj2 = new ObjectDemo(34);
        //ObjectDemo obj2 = obj;

        ObjectDemo obj1 = new ObjectDemo(34, 56.8f);
        ObjectDemo obj2 = new ObjectDemo(34, 78.9f);

        if(obj1 == obj2){
            System.out.println("Obj1 is equal to Obj2");
        }

        if(obj1.equals(obj2)){
            System.out.println("Obj1 is equal to Obj2");
        }
        System.out.println(obj1.getClass().getName());
//        System.out.println(obj.hashCode());
//        System.out.println(obj2.hashCode());

    }
}
