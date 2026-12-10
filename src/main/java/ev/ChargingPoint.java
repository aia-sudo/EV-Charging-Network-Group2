package ev;

public class ChargingPoint {

    private final String pointId;
    private final String type;
    private String status;

    public ChargingPoint(String pointId, String type) {

        if (!"AC".equals(type) && !"DC".equals(type)) {
            throw new IllegalArgumentException(
                    "Invalid charging point type");
        }

        this.pointId = pointId;
        this.type = type;
        this.status = "available";
    }

    public String getPointId() {
        return pointId;
    }

    public String getType() {
        return type;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {

        if (!"available".equals(status)
                && !"occupied".equals(status)
                && !"out of order".equals(status)) {

            throw new IllegalArgumentException(
                    "Invalid charging point status");
        }

        this.status = status;
    }
}
