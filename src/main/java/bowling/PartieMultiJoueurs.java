package bowling;

import java.util.ArrayList;
import java.util.List;

public class PartieMultiJoueurs implements IPartieMultiJoueurs {

	private final List<String> noms = new ArrayList<>();
	private final List<PartieMonoJoueur> parties = new ArrayList<>();
	private int indiceJoueurCourant = 0;

	/**
	 * {@inheritDoc}
	 */
	@Override
	public String demarreNouvellePartie(String[] nomsDesJoueurs) throws IllegalArgumentException {
		if (nomsDesJoueurs == null || nomsDesJoueurs.length == 0) {
			throw new IllegalArgumentException("Il faut au moins un joueur");
		}
		noms.clear();
		parties.clear();
		indiceJoueurCourant = 0;
		for (String nom : nomsDesJoueurs) {
			noms.add(nom);
			parties.add(new PartieMonoJoueur());
		}
		return messageProchainTir();
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public String enregistreLancer(int nombreDeQuillesAbattues) throws IllegalStateException {
		if (parties.isEmpty()) {
			throw new IllegalStateException("La partie n'est pas démarrée");
		}
		if (estTerminee()) {
			throw new IllegalStateException("La partie est terminée");
		}
		PartieMonoJoueur partieDuJoueur = parties.get(indiceJoueurCourant);
		boolean memeJoueurRejoue = partieDuJoueur.enregistreLancer(nombreDeQuillesAbattues);
		if (!memeJoueurRejoue) {
			indiceJoueurCourant = (indiceJoueurCourant + 1) % parties.size();
		}
		return messageProchainTir();
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public int scorePour(String nomDuJoueur) throws IllegalArgumentException {
		int indice = noms.indexOf(nomDuJoueur);
		if (indice < 0) {
			throw new IllegalArgumentException("Joueur inconnu");
		}
		return parties.get(indice).score();
	}

	
	private boolean estTerminee() {
		return parties.get(indiceJoueurCourant).estTerminee();
	}

	/**
	 * @return le message qui indique qui doit jouer, ou "Partie terminée"
	 */
	private String messageProchainTir() {
		if (estTerminee()) {
			return "Partie terminée";
		}
		PartieMonoJoueur partieDuJoueur = parties.get(indiceJoueurCourant);
		return "Prochain tir : joueur " + noms.get(indiceJoueurCourant)
				+ ", tour n° " + partieDuJoueur.numeroTourCourant()
				+ ", boule n° " + partieDuJoueur.numeroProchainLancer();
	}
}