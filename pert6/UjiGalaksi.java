//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

public class UjiGalaksi {
    public static void main(String[] var0) {
        PesawatTempur var1 = new PesawatTempur("Astra-Fury", 2, 8);
        KapalEksplorasi var2 = new KapalEksplorasi("Voyager X", 10, 4);
        System.out.println("=== UJI SISTEM KENDARAAN GALAKSI ===");
        System.out.println("\n--- PESAWAT TEMPUR ---");
        var1.aktifkanMesin();
        var1.jelajah(10);
        var1.jelajah(30);
        var1.tembakRudal(3);
        var1.tampilStatus();
        System.out.println("\n\n--- KAPAL EKSPLORASI ---");
        var2.aktifkanMesin();
        var2.jelajah(15);
        var2.scanPlanet("Kepler-442b");
        var2.tampilStatus();
        System.out.println();
    }
}
