
class Arrays1 {
    void demoarray() {
        int ages[] = new int[3];
        String[] name = new String[3];
        float[] weight = new float[3];
        ages[0] = 12;
        ages[1] = 21;
        ages[2] = 32;
        weight[0] = 31.9f;
        weight[1] = 33.25f;
        name[0] = "harry";
        name[1] = "harsh";
        name[2] = "him";
        System.out.println(ages[0]);
        System.out.println(ages[3]);
        System.out.println(name[2]);


    }
}
public class Main{
    public static void Main(String[] args) {
        Arrays1 obj=new Arrays1();
        obj.demoarray();
    }
}
