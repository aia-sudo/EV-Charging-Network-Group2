package ev;

public class Main {

    public static void main(String[] args) {

        ChargingStationManager manager =
                new ChargingStationManager();

        manager.createStation(new ChargingStation(
                "S001", "Vienna Station", "Vienna"));

        manager.createStation(new ChargingStation(
                "S002", "Graz Station", "Graz"));

        manager.createStation(new ChargingStation(
                "S003", "Linz Station", "Linz"));

        System.out.println("EV Charging Network - Group 2");
        System.out.println("Available charging stations:");
        System.out.println("--------------------------------");

        for (ChargingStation station : manager.getAllStations()) {
            System.out.println(
                    station.getStationId() + " | " +
                            station.getName() + " | " +
                            station.getLocation()
            );
        }

        System.out.println("--------------------------------");
        System.out.println("Total stations: " +
                manager.getAllStations().size());
    }
}
