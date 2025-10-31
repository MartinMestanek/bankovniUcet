package czmestanek.sps;

public class BankvoniUcet {

    private final String cisloUctu;
    private String jmenoMajitele;
    private double stavUctu;

    public BankvoniUcet(String cisloUctu, String jmenoMajitele, double stavUctu) {
        this.cisloUctu = cisloUctu;
        this.jmenoMajitele = jmenoMajitele;
        this.stavUctu = stavUctu;
    }

    public void vypisInfo(){
        System.out.println("Číslo účtu: " + cisloUctu);
        System.out.println("Jméno majitele: " + jmenoMajitele);
        System.out.println("stav Účtu: " + stavUctu);
    }
}