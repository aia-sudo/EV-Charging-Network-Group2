package ev;

public class ChargingStation {

        private String stationId;
        private String name;
        private String location;

        public ChargingStation(String stationId, String name, String location) {
            this.stationId = stationId;
            this.name = name;
            this.location = location;
        }

        public String getStationId() {
            return stationId;
        }

        public String getName() {
            return name;
        }

        public String getLocation() {
            return location;
        }

        public void setName(String name) {
            this.name = name;
        }

        public void setLocation(String location) {
            this.location = location;
        }
    }


