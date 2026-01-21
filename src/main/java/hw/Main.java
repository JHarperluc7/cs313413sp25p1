package hw;

import java.util.Arrays;

public class Main {
// Project 1 setup test

  public static void main(final String[] args) {
    System.out.println("args = " + Arrays.asList(args));
    final var instance = new HelloWorld();
    System.out.println(instance.getMessage());
    System.out.println(instance.getYear());
    System.out.println("bye for now");
  }
}
