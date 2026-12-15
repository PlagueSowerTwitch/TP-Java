
package tp1;
import java.time.LocalDate;


public class Personne {
  private String nom;
  private String prenom;
  private int anNaissance;
  
  private static int nbPersonnes = 0;
  
  public Personne(String nom, String prenom, int anNaissance){
      this.nom = nom;
      this.prenom = prenom;
      this.anNaissance = anNaissance;
      
      nbPersonnes++;
      afficherNbPers();
  }
  
  
  public Personne(String prenom, int anNaissance) {
        this.nom = "Inconnu";
        this.prenom = prenom;
        this.anNaissance = anNaissance;
    }
  
  public Personne(){
        this.nom = "Potter";
        this.prenom = "Harry";
        this.anNaissance = 1980;
    }
  
  //Getters
  
  public String getNom(){
      return nom;
  }
  
  public String getPrenom(){
      return prenom;
  }
  
  public int getanNaissance(){
      return anNaissance;
  }
  
  //Setters
  
  public void setNom(String nom) {
        this.nom = nom;
  }
  
  public void setPrenom(String prenom) {
        this.prenom = prenom;
  }
  
  public void setanNaissance(int anNaissance) {
        this.anNaissance = anNaissance;
  }
  
  // Partie 2 : Suite 
  public int calculerAge(){
      int AnNaissance = LocalDate.now().getYear();
      return AnNaissance - anNaissance;
   }
  
  public void afficherInfos() {
      System.out.println("Nom: " + nom);
      System.out.println("Prénom: " + prenom);
      System.out.println("Âge: " + calculerAge());
  }
  
  public void mange(String carac){
     System.out.println(nom +" "+prenom+ " mange un/une "+carac);
  }
  
  public static void afficherNbPers() {
    System.out.println("Nombre de personnes créées : " + nbPersonnes);
  }
  
  // Partie 3 : Pour Aller plus loin
  public boolean isBissextile(int anNaissance){
      if ((anNaissance % 4 == 0 && anNaissance % 100 != 0) || anNaissance % 400 == 0){
          return true ;
      }else{
          return false ;
      }
  }
  
  public void afficherNombresPremiers(int anNaissance) {

    System.out.println("Nombres premiers jusqu'à " + anNaissance + " :");

    for (int i = 2; i <= anNaissance; i++) {

        boolean premier = true;

        for (int j = 2; j < i; j++) {

            if (i % j == 0) {
                premier = false;
                break;
            }
        }

        if (premier) {
            System.out.print(i + " ");
        }
    }

    System.out.println();
  }
  
  public boolean isPalindrome(String mot) {

    mot = mot.toLowerCase().replaceAll("\\s+", "");

    String inverse = new StringBuilder(mot).reverse().toString();

    return mot.equals(inverse);
  }
  
} 