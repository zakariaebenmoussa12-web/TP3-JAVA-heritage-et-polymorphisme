package pack;
public class TestParking {
public static void main(String[] args) {
Vehicule[] v = new Vehicule[4];
v[0] = new Voiture("AA-123-BB", "Renault", 5);
v[1] = new Voiture("CC-456-DD", "Peugeot", 3);
v[2] = new Moto("EE-789-FF", "Yamaha", true);
v[3] = new Camion("GG-000-HH", "Mercedes", 18.5);
for (Vehicule vehicule : v) {
System.out.println("---");
vehicule.afficher();
vehicule.stationner();
System.out.println();
}
for (Vehicule vehicule : v) {
if (vehicule instanceof Voiture) {
vehicule.afficher();
vehicule.stationner();
System.out.println();
}
}
Vehicule x = new Moto("11C22", "Yamaha", true);
Voiture v1 = (Voiture) x;
System.out.println("Downcasting réussi !");
} 
}
