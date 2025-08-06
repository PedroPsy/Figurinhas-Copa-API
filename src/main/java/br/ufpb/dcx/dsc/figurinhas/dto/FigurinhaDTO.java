package br.ufpb.dcx.dsc.figurinhas.dto;

public class FigurinhaDTO {

    private String playerName;
    private String countryName;
    private Long countryId;
    private Long id;

    public FigurinhaDTO() {}

    public FigurinhaDTO(String playerName, Long countryId,  String countryName, Long id) {
        this.playerName = playerName;
        this.countryId = countryId;
        this.countryName = countryName;
        this.id = id;
    }

    public FigurinhaDTO(String playerName, Long countryId,  String countryName) {
        this.playerName = playerName;
        this.countryId = countryId;
        this.countryName = countryName;
    }

    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public String getCountryName() {
        return countryName;
    }

    public void setCountryName(String countryName) {
        this.countryName = countryName;
    }

    public Long getCountryId() {
        return countryId;
    }

    public void setCountryId(Long countryId) {
        this.countryId = countryId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "FigurinhaDTO{" +
                "playerName='" + playerName + '\'' +
                ", countryName='" + countryName + '\'' +
                ", countryId=" + countryId +
                ", id=" + id +
                '}';
    }
}
