package personnages;

public class Yakuza extends Humain {
	
	private String clan ;
	private int reputation = 4;
	
	public Yakuza(String nom, String boissonFavorite, int argent, String Clan) {
		super(nom, boissonFavorite, argent);
		this.clan = clan;
	}
	
	public void extorquer(Commercant victime) {
		parler("Tiens, tiens, ne serait-ce pas un faible marchand qui passe par là ?");
		parler(victime.getNom() + ", si tu tiens à la vie donne moi ta bourse !");
		int argentVole= victime.seFaireExtorquer();
		gagnerArgent(argentVole);
		reputation++;
		
		parler("J'ai piqué les " + argentVole + "de "+ victime.getNom() +", ce qui me fait"
				+ getArgent() +" dans ma poche. Hi ! Hi ! ");
		
	}
	public int getReputation() {
		return reputation;
	}

	public int perdre() {
		int argentPerdu = getArgent();
		perdreArgent(argentPerdu);
		reputation--;
		parler("J'ai perdu mon duel et mes " + argentPerdu + " sous, snif... J'ai déshonoré le clan de " + clan + ".");
		return argentPerdu;
	}

	public void gagner(int gain) {
		gagnerArgent(gain);
		reputation++;
		parler("Ce ronin pensait vraiment battre " + getNom() + " du clan de " + clan + " ? Je l'ai dépouillé de ses " + gain + " sous.");
	}
}
