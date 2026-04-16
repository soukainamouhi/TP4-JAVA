package tp4;

public class TestBanque {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Compte[] comptes = new Compte[4];

        comptes[0] = new CompteCourant("C1", "Ali", 1000, 500);
        comptes[1] = new CompteEpargne("C2", "Sara", 2000, 0.05);
        comptes[2] = new ComptePremium("C3", "Omar", 3000, 1000);
        comptes[3] = new CompteCourant("C4", "Lina", 500, 200);

        // Parcours
        for (Compte c : comptes) {
            c.deposer(100);
            c.retirer(200);
            c.afficher();
            System.out.println("------------------");
        }

        // 6. Filtrage
        System.out.println("Comptes Epargne :");
        for (Compte c : comptes) {
            if (c instanceof CompteEpargne) {
                c.afficher();
            }
        }
    }

	}


