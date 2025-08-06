package br.ufpb.dcx.dsc.figurinhas.models;

import jakarta.persistence.*;

@Entity
@Table
public class Figurinha {


    private String playerName;
    private String countryName;
    private Long countryId;
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    public Figurinha() {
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
