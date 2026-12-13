package com.example;

public final class App {
    private App() {}

    public static String greeting(String name) {
        if (name == null || name.isBlank()) {
            return "Hello, world!";
        }
        return "Hello, " + name.trim() + "!";
    }

    public static void main(String[] args) {
        String name = args.length == 0 ? "world" : String.join(" ", args);
        System.out.println(greeting(name));
    }
}
