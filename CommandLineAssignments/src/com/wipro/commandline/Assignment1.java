package com.wipro.commandline;

public class Assignment1 {

    public static void main(String[] args) {

        if (args.length != 2) {
            System.out.println("Please pass two arguments");
            return;
        }

        System.out.println(args[0] + " Technologies " + args[1]);

    }

}