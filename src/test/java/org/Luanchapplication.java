import org.main;

import java.net.MalformedURLException;

public static class LuanchApplication {
    public void launch() throws MalformedURLException {

        System.out.println("App Launched succesfully");
    }
}
    void main(String[] args) throws MalformedURLException, InterruptedException {
        main cd = new main();
        cd.setup();
        LuanchApplication DC = new LuanchApplication();
        DC.launch();
        cd.tests();
        System.out.println("Test passed");


    }