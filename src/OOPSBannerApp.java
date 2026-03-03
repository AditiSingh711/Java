/**
 * OOPSBannerApp UC3 – ASCII Banner using String.join()
 *
 * Refactored version of UC2 using String.join()
 * instead of string concatenation.
 *
 * @author Radish
 * @version 3.0
 */

public class OOPSBannerApp {

    public static void main(String[] args) {

        System.out.println(String.join("",
                " *****    ",
                " *****    ",
                " *****    ",
                " ***** "));

        System.out.println(String.join("",
                "*     *  ",
                "*     *  ",
                "*     *  ",
                "*      "));

        System.out.println(String.join("",
                "*     *  ",
                "*     *  ",
                "*     *  ",
                "*      "));

        System.out.println(String.join("",
                "*     *  ",
                "*     *  ",
                " *****   ",
                " ***** "));

        System.out.println(String.join("",
                "*     *  ",
                "*     *  ",
                "*        ",
                "     *"));

        System.out.println(String.join("",
                "*     *  ",
                "*     *  ",
                "*        ",
                "     *"));

        System.out.println(String.join("",
                " *****    ",
                " *****   ",
                "*        ",
                " ***** "));

    }
}