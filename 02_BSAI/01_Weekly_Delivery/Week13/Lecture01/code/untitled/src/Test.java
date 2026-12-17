public class Test {
    private Test(){

        System.out.println("This is diffirentr class");
    }


    public static Test createTest(){
        return new Test();
    }

}
