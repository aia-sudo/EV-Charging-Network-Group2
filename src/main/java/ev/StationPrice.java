package ev;

import java.math.BigDecimal;

public class StationPrice {

    private final String stationId;

    private BigDecimal acEnergyPrice;
    private BigDecimal dcEnergyPrice;
    private BigDecimal acParkingPrice;
    private BigDecimal dcParkingPrice;

    public StationPrice(String stationId) {
        this.stationId = stationId;
        this.acEnergyPrice = BigDecimal.ZERO;
        this.dcEnergyPrice = BigDecimal.ZERO;
        this.acParkingPrice = BigDecimal.ZERO;
        this.dcParkingPrice = BigDecimal.ZERO;
    }

    public String getStationId() {
        return stationId;
    }

    public BigDecimal getAcEnergyPrice() {
        return acEnergyPrice;
    }

    public BigDecimal getDcEnergyPrice() {
        return dcEnergyPrice;
    }

    public BigDecimal getAcParkingPrice() {
        return acParkingPrice;
    }

    public BigDecimal getDcParkingPrice() {
        return dcParkingPrice;
    }

    public void setAcEnergyPrice(BigDecimal price) {
        this.acEnergyPrice = price;
    }

    public void setDcEnergyPrice(BigDecimal price) {
        this.dcEnergyPrice = price;
    }

    public void setAcParkingPrice(BigDecimal price) {
        this.acParkingPrice = price;
    }

    public void setDcParkingPrice(BigDecimal price) {
        this.dcParkingPrice = price;
    }
}