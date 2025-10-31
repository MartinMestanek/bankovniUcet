package czmestanek.sps;

public class Main {
    public static void main(String[] args) {

        System.out.println("Projekt se třídou BankovniUcet v2");
        System.out.println("------------------------------------");
        BankvoniUcet bankvoniUcet = new BankvoniUcet( "127-2566771/0100", "Jan Novák", 0);
        bankvoniUcet.vypisInfo();
    }
}