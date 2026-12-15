
package tp1;

public class TP1 {

    public static void main(String[] args) {

        Personne personne1 = new Personne("Dupont", "Jean", 2004);
        
        Personne personne2 = new Personne("Marie", 2003);

        Personne personne3 = new Personne();
        
        personne1.afficherInfos();
        personne2.afficherInfos();
        personne3.afficherInfos();

        personne1.mange("Sandwich");
        personne2.mange("Pizza");
        personne3.mange("Pates");

        System.out.println(personne1.calculerAge());

        System.out.println(personne1.getNom());
        System.out.println(personne1.getPrenom());

        personne1.setNom("Martin");
        personne1.setPrenom("Paul");
        personne1.setanNaissance(2010);

        personne1.afficherInfos();
        
        System.out.println(personne1.isBissextile(2024));
        System.out.println(personne1.isBissextile(2025));
        System.out.println(personne1.isBissextile(2000));
        System.out.println(personne1.isBissextile(1900));
        
        personne1.afficherNombresPremiers(2024);
        personne1.afficherNombresPremiers(1900);
        
        Personne personne4 = new Personne("anna", "anna", 2002);

        System.out.println("Nom : " + personne4.isPalindrome(personne4.getNom()));

        System.out.println("Prénom : " + personne4.isPalindrome(personne4.getPrenom()));

        System.out.println("Année : " + personne4.isPalindrome(String.valueOf(personne4.getanNaissance())));

    }
    
    
}
