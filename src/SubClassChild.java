public class SubClassChild extends SubClass{
    String section="A";
    String college="ABES Engineering College";
    String name= "Shashank ";

    public SubClassChild(){
        super();

        System.out.println("SubClass Constructor");
    }
    @Override
    public String display(){
        return super.display()+"Section:"+section+"college"+college;


    }


}
