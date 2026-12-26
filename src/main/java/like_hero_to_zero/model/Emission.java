package like_hero_to_zero.model;

import jakarta.persistence.*;

@Entity
public class Emission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer jahr;

    @Column(nullable = false)
    private Double co2InKt;

    @ManyToOne(optional = false)
    @JoinColumn(name = "land_id", nullable = false)
    private Land land;

    public Emission() {
    }

    public Emission(Integer jahr, Double co2InKt, Land land) {
        this.jahr = jahr;
        this.co2InKt = co2InKt;
        this.land = land;
    }

    public Long getId() {
        return id;
    }

    public Integer getJahr() {
        return jahr;
    }

    public void setJahr(Integer jahr) {
        this.jahr = jahr;
    }

    public Double getCo2InKt() {
        return co2InKt;
    }

    public void setCo2InKt(Double co2InKt) {
        this.co2InKt = co2InKt;
    }

    public Land getLand() {
        return land;
    }

    public void setLand(Land land) {
        this.land = land;
    }
}