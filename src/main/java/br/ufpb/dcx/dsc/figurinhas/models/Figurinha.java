package br.ufpb.dcx.dsc.figurinhas.models;

public class Figurinha {

    private String playerName;
    private String countryName;
    private Long countryId;
    private Long id;

    private static Long IdSequenceCounter = 0L;

    public Figurinha() {
    }

    public Figurinha(Long countryId, String playerName, String countryName){
        this.playerName = playerName;
        this.countryName = countryName;
        this.countryId = countryId;
        this.id = Figurinha.IdSequenceCounter++;
    }


    public String getPlayerName() {
        return playerName;
    }

    public String getCountryName() {
        return countryName;
    }

    public Long getCountryId() {
        return countryId;
    }

    public Long getId() {
        return id;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public void setCountryName(String countryName) {
        this.countryName = countryName;
    }

    public void setCountryId(Long countryId) {
        this.countryId = countryId;
    }
}
