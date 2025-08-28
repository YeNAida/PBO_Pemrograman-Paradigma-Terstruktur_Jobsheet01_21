public class Botol_22 {
    public static int diskon(int harga){
                int hargaAkhir = harga - (harga * 10 / 100);
                return hargaAkhir;
        }
        public static int saranPengisianBotol(int Volume){
            int VolumeAkhir = Volume - (Volume * 10/100);
            return VolumeAkhir;
        }
    public static void main(String[] args) {
        String Merk_01, Merk_02, Merk_03, Merk_04,Merk_05,Merk_06,Merk_07,Merk_08,Merk_09,Merk_10;
        int Harga_01, Harga_02, Harga_03, Harga_04,Harga_05,Harga_06,Harga_07,Harga_08,Harga_09,Harga_10;
        int Volume_01, Volume_02, Volume_03, Volume_04,Volume_05,Volume_06,Volume_07,Volume_08,Volume_09,Volume_10;

        Merk_01 = "Aqua"; Harga_01 = 30000; Volume_01 = 600;
        Merk_02 = "Le Minerale"; Harga_02 = 40000; Volume_02 = 600;
        Merk_03 = "Cleo"; Harga_03 = 35000; Volume_03 = 600;
        Merk_04 = "Club"; Harga_04 = 25000; Volume_04 = 600;
        Merk_05 = "Ades"; Harga_05 = 45000; Volume_05 = 600;
        Merk_06 = "Equil"; Harga_06 = 50000; Volume_06 = 600;
        Merk_07 = "VIT"; Harga_07 = 30000; Volume_07 = 600;
        Merk_08 = "Nestle"; Harga_08 = 40000; Volume_08 = 600;
        Merk_09 = "Pristine"; Harga_09 = 35000; Volume_09 = 600;
        Merk_10 = "Amidis"; Harga_10 = 25000; Volume_10 = 600;

        System.out.println("=====================================");
        System.out.println("DATA BOTOL MINERAL");
        System.out.println("=====================================");
        System.out.println("Diskon 10% untuk setiap pembelian botol mineral");
        System.out.println("=====================================");

        System.out.println("Merk \t\t\t: " + Merk_01);
        System.out.println("Harga \t\t\t: "+ Harga_01);
        System.out.println("Harga diskon \t\t: "+ diskon(Harga_01));
        System.out.println("Volume \t\t\t: "+ Volume_01+"ml");
        System.out.println("Saran Pengisian Botol \t: " + saranPengisianBotol(Volume_01)+"ml");
        System.out.println("=====================================");
        System.out.println("Merk \t\t\t: " + Merk_02);
        System.out.println("Harga \t\t\t: " + Harga_02);
        System.out.println("Harga diskon \t\t: " + diskon(Harga_02));
        System.out.println("Volume \t\t\t: "+ Volume_02+"ml");
        System.out.println("Saran Pengisian Botol \t: " + saranPengisianBotol(Volume_02)+"ml");
        System.out.println("=====================================");
        System.out.println("Merk \t\t\t: " + Merk_03);
        System.out.println("Harga \t\t\t: " + Harga_03);
        System.out.println("Harga diskon \t\t: " + diskon(Harga_03));
        System.out.println("Volume \t\t\t: "+ Volume_03+"ml");
        System.out.println("Saran Pengisian Botol \t: " + saranPengisianBotol(Volume_03)+"ml");
        System.out.println("=====================================");
        System.out.println("Merk \t\t\t: " + Merk_04);
        System.out.println("Harga \t\t\t: " + Harga_04);
        System.out.println("Harga diskon \t\t: " + diskon(Harga_04));
        System.out.println("Volume \t\t\t: "+ Volume_04+"ml");
        System.out.println("Saran Pengisian Botol \t: " + saranPengisianBotol(Volume_04)+"ml");
        System.out.println("=====================================");  
        System.out.println("Merk \t\t\t: " + Merk_05);
        System.out.println("Harga \t\t\t: " + Harga_05);
        System.out.println("Harga diskon \t\t: " + diskon(Harga_05));
        System.out.println("voulem \t\t\t: "+ Volume_05+"ml");
        System.out.println("Saran Pengisian Botol \t: " + saranPengisianBotol(Volume_05)+"ml");
        System.out.println("=====================================");
        System.out.println("Merk \t\t\t: " + Merk_06);
        System.out.println("Harga \t\t\t: " + Harga_06);
        System.out.println("Harga diskon \t\t: " + diskon(Harga_06));
        System.out.println("Volume \t\t\t: "+ Volume_06+"ml");      
        System.out.println("Saran Pengisian Botol \t: " + saranPengisianBotol(Volume_06)+"ml");
        System.out.println("=====================================");
        System.out.println("Merk \t\t\t: " + Merk_07);
        System.out.println("Harga \t\t\t: " + Harga_07);
        System.out.println("Harga diskon \t\t: " + diskon(Harga_07));
        System.out.println("Volume \t\t\t: "+ Volume_07+"ml");
        System.out.println("Saran Pengisian Botol \t: " + saranPengisianBotol(Volume_07)+"ml");
        System.out.println("=====================================");
        System.out.println("Merk \t\t\t: " + Merk_08);
        System.out.println("Harga \t\t\t: " + Harga_08);
        System.out.println("Harga diskon \t\t: " + diskon(Harga_08));
        System.out.println("Volume \t\t\t: "+ Volume_08+"ml");
        System.out.println("Saran Pengisian Botol \t: " + saranPengisianBotol(Volume_08)+"ml");
        System.out.println("=====================================");
        System.out.println("Merk \t\t\t: " + Merk_09);
        System.out.println("Harga \t\t\t: " + Harga_09);
        System.out.println("Harga diskon \t\t: " + diskon(Harga_09));
        System.out.println("Volume \t\t\t: "+ Volume_09+"ml");
        System.out.println("Saran Pengisian Botol \t: " + saranPengisianBotol(Volume_09)+"ml");
        System.out.println("=====================================");
        System.out.println("Merk \t\t\t: " + Merk_10);
        System.out.println("Harga \t\t\t: " + Harga_10);
        System.out.println("Harga diskon \t\t: " + diskon(Harga_10));
        System.out.println("Volume \t\t\t: "+ Volume_10+"ml");
        System.out.println("Saran Pengisian Botol \t: " + saranPengisianBotol(Volume_10)+"ml");
        System.out.println("=====================================");
    }
}