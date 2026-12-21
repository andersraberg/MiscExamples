package se.anders_raberg.properties_test;

import java.nio.file.Path;

public class Dummy {
    public static void main(String[] args) {

        String path1 = "../workspace";
        String path2 = "/home/anders/tjipp";

        Path prefix = Path.of("/home/anders/git/");

        System.out.println(prefix.resolve(path1));
        System.out.println(prefix.resolve(path2));

        System.out.println(prefix.resolve(path1).normalize());
        System.out.println(prefix.resolve(path2).normalize());
    }
}
