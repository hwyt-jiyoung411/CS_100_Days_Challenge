package the_basics;

public class Variables {
    public static void main(String[] args) {

        //Variable Initialization
        //DataType VariableName AssignmentOperator  Value EndOperator
        String faceBookPageName = "CodeWall Technologies";
        int followerCount = 49000;

        System.out.println(faceBookPageName);
        System.out.println(faceBookPageName);

        //modify
        faceBookPageName = "CodeWall Technologies EDU";
        System.out.println(faceBookPageName);
        System.out.println(faceBookPageName);

        faceBookPageName = faceBookPageName + " Myanmar";
        System.out.println(faceBookPageName);

        System.out.println(followerCount);

        followerCount = 50000;
        System.out.println(followerCount);
        followerCount = followerCount + 1000;
        System.out.println(followerCount);

        //Variable Declaration
        String themeColor;

        var name = "Mg Mg";
        var count = 70000;

        // var color; (wrong)
    }
}
