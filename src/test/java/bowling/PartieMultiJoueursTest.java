package bowling;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PartieMultiJoueursTest {

	private PartieMultiJoueurs partie;

	@BeforeEach
	void setUp() {
		partie = new PartieMultiJoueurs();
	}

	private void lancerPlusieurs(int n, int quilles) {
		for (int i = 0; i < n; i++) {
			partie.enregistreLancer(quilles);
		}
	}

	@Test
	void demarrageAvecTableauNull() {
		assertThrows(IllegalArgumentException.class, () -> partie.demarreNouvellePartie(null));
	}

	@Test
	void demarrageAvecTableauVide() {
		assertThrows(IllegalArgumentException.class, () -> partie.demarreNouvellePartie(new String[0]));
	}

	@Test
	void demarrageDonneLePremierJoueur() {
		String message = partie.demarreNouvellePartie(new String[] { "Pierre", "Paul" });
		assertEquals("Prochain tir : joueur Pierre, tour n° 1, boule n° 1", message);
	}

	@Test
	void lancerAvantLeDemarrage() {
		assertThrows(IllegalStateException.class, () -> partie.enregistreLancer(5));
	}

	@Test
	void exempleDeLEnonce() {
		partie.demarreNouvellePartie(new String[] { "Pierre", "Paul" });
		assertEquals("Prochain tir : joueur Pierre, tour n° 1, boule n° 2", partie.enregistreLancer(5));
		assertEquals("Prochain tir : joueur Paul, tour n° 1, boule n° 1", partie.enregistreLancer(3));
		assertEquals("Prochain tir : joueur Pierre, tour n° 2, boule n° 1", partie.enregistreLancer(10));
		assertEquals("Prochain tir : joueur Pierre, tour n° 2, boule n° 2", partie.enregistreLancer(7));
		assertEquals("Prochain tir : joueur Paul, tour n° 2, boule n° 1", partie.enregistreLancer(3));
		assertEquals(18, partie.scorePour("Pierre"));
		assertEquals(10, partie.scorePour("Paul"));
	}

	@Test
	void scoreJoueurInconnu() {
		partie.demarreNouvellePartie(new String[] { "Pierre", "Paul" });
		IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
				() -> partie.scorePour("Jacques"));
		assertEquals("Joueur inconnu", exception.getMessage());
	}

	@Test
	void scoreAvantLeDemarrage() {
		assertThrows(IllegalArgumentException.class, () -> partie.scorePour("Pierre"));
	}

	@Test
	void unSeulJoueurRejoueApresChaqueTour() {
		partie.demarreNouvellePartie(new String[] { "Seul" });
		assertEquals("Prochain tir : joueur Seul, tour n° 1, boule n° 2", partie.enregistreLancer(2));
		assertEquals("Prochain tir : joueur Seul, tour n° 2, boule n° 1", partie.enregistreLancer(3));
	}

	@Test
	void unStrikeDonneLaMainAuJoueurSuivant() {
		partie.demarreNouvellePartie(new String[] { "A", "B", "C" });
		assertEquals("Prochain tir : joueur B, tour n° 1, boule n° 1", partie.enregistreLancer(10));
		assertEquals("Prochain tir : joueur C, tour n° 1, boule n° 1", partie.enregistreLancer(10));
		assertEquals("Prochain tir : joueur A, tour n° 2, boule n° 1", partie.enregistreLancer(10));
	}

	@Test
	void partieTermineeApresTousLesLancers() {
		partie.demarreNouvellePartie(new String[] { "Pierre", "Paul" });
		lancerPlusieurs(39, 0); // 2 joueurs x 20 lancers, moins le dernier
		assertEquals("Partie terminée", partie.enregistreLancer(0));
		assertEquals(0, partie.scorePour("Pierre"));
		assertEquals(0, partie.scorePour("Paul"));
	}

	@Test
	void lancerApresLaFinDeLaPartie() {
		partie.demarreNouvellePartie(new String[] { "Pierre", "Paul" });
		lancerPlusieurs(40, 0);
		assertThrows(IllegalStateException.class, () -> partie.enregistreLancer(0));
	}

	@Test
	void partieParfaitePourDeuxJoueurs() {
		partie.demarreNouvellePartie(new String[] { "Pierre", "Paul" });
		lancerPlusieurs(24, 10); // 12 strikes chacun
		assertEquals(300, partie.scorePour("Pierre"));
		assertEquals(300, partie.scorePour("Paul"));
	}

	@Test
	void nouvellePartieRemetToutAZero() {
		partie.demarreNouvellePartie(new String[] { "Pierre", "Paul" });
		lancerPlusieurs(5, 4);
		String message = partie.demarreNouvellePartie(new String[] { "Marie" });
		assertEquals("Prochain tir : joueur Marie, tour n° 1, boule n° 1", message);
		assertEquals(0, partie.scorePour("Marie"));
		assertThrows(IllegalArgumentException.class, () -> partie.scorePour("Pierre"));
	}
}