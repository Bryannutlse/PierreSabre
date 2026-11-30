package personnages;

public class Ronin extends Humain {

	public Ronin(String nom, String boissonFavorite, int argent) {
		super(nom, boissonFavorite, argent);
	}
	
	private int honneur = 1;
	
	public void donner(Commercant beneficiaire) {
		int argentDonner = getArgent() / 10;
		parler(beneficiaire.getNom() + " prend ces "+ argentDonner + " sous");
		perdreArgent(argentDonner);
		beneficiaire.recevoir(argentDonner);
		
	}
	
	public void provoquer(Yakuza adversaire) {
		int force = honneur * 2;
		parler("Je t'ai retrouvé vermine, tu vas payer pour ce que tu as fait à ce pauvre marchand!");
		if (force >= adversaire.getReputation()) {
			parler("Je t'ai eu petit yakusa!");
			int gain = adversaire.perdre();
			gagnerArgent(gain);
			honneur++;
		} else {
			honneur--;
			int argentPerdu = getArgent();
			perdreArgent(argentPerdu);
			parler("J'ai perdu contre ce yakuza, mon honneur et ma bourse ont en pris un coup.");
			adversaire.gagner(argentPerdu);
		}
	}

}
