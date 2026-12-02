public class Day92 {
    public static void main(String[] args) {
        double n  = 7.45;

        System.out.println("Ceil : "  + Math.ceil(n));
        System.out.println("Floor : "  + Math.floor(n));
        System.out.println("Round : "  + Math.round(n));


        int ceilN = (int) Math.ceil(n);
        int floorN = (int) Math.floor(n);
        double roundN = Math.round(n);
        System.out.println("\nCeil to int : " + ceilN);
        System.out.println("floor to int : " + floorN);
        System.out.println("round to double : " + roundN);


    }
}
