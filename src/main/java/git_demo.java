import java.io.Console;

class my_class {
    my_class(){
        System.out.println("develop branch");
        System.out.println("not fetch!");
    }
}

class feature_01{
    feature_01(){
        System.out.println("feature_01");
        System.out.println("fetch_01");
        System.out.println("not fetch!");
    }
}
public class git_demo {
    public static void main(String[] args) {
        my_class v = new my_class();
        feature_01 f01 = new feature_01();
        System.out.println("Hello!");
    }
}
