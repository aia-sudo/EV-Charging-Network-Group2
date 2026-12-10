package ev;

import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {

        ChargingStationManager stationManager =
                new ChargingStationManager();

        ChargingPointManager pointManager =
                new ChargingPointManager(stationManager);

        StationPriceManager priceManager =
                new StationPriceManager(stationManager);

        CustomerManager customerManager =
                new CustomerManager();

        PrepaidAccountManager accountManager =
                new PrepaidAccountManager(customerManager);

        System.out.println("========================================");
        System.out.println("EV CHARGING NETWORK - GROUP 2");
        System.out.println("MVP PART 1");
        System.out.println("========================================");

        String[] cities = {
                "Vienna",
                "Graz",
                "Linz",
                "Salzburg",
                "Innsbruck",
                "Klagenfurt",
                "St. Poelten",
                "Eisenstadt",
                "Bregenz",
                "Wiener Neustadt"
        };

        int[] pointCounts = {
                2, 3, 4, 5, 2, 3, 4, 5, 2, 3
        };

        int totalPoints = 0;

        for (int i = 0; i < cities.length; i++) {

            String stationId =
                    String.format("S%03d", i + 1);

            stationManager.createStation(
                    new ChargingStation(
                            stationId,
                            cities[i] + " Station",
                            cities[i]
                    )
            );

            for (int j = 1; j <= pointCounts[i]; j++) {

                String pointId = stationId + "-P" + j;

                String type =
                        (j % 2 == 0) ? "DC" : "AC";

                ChargingPoint point =
                        new ChargingPoint(pointId, type);

                point.setStatus("available");

                pointManager.createChargingPoint(
                        stationId, point
                );

                totalPoints++;
            }

            priceManager.updateStationPrices(
                    stationId,
                    new BigDecimal("0.30"),
                    new BigDecimal("0.50"),
                    new BigDecimal("0.05"),
                    new BigDecimal("0.10")
            );
        }

        pointManager.updateChargingPointStatus(
                "S001-P1", "occupied"
        );

        pointManager.updateChargingPointStatus(
                "S002-P2", "out of order"
        );

        priceManager.updateStationPrices(
                "S002",
                new BigDecimal("0.35"),
                new BigDecimal("0.60"),
                new BigDecimal("0.08"),
                new BigDecimal("0.15")
        );

        System.out.println();
        System.out.println("1. CHARGING NETWORK");
        System.out.println("----------------------------------------");

        for (ChargingStation station :
                stationManager.getAllStations()) {

            String stationId = station.getStationId();

            System.out.println();
            System.out.println(
                    stationId + " | " +
                            station.getName() + " | " +
                            station.getLocation()
            );

            int availablePoints = 0;

            for (ChargingPoint point :
                    pointManager.getChargingPoints(stationId)) {

                System.out.println(
                        "  " + point.getPointId() +
                                " | " + point.getType() +
                                " | " + point.getStatus()
                );

                if ("available".equals(point.getStatus())) {
                    availablePoints++;
                }
            }

            System.out.println(
                    "  Available points: " + availablePoints
            );

            System.out.println(
                    "  Station status: " +
                            (availablePoints > 0
                                    ? "available" : "unavailable")
            );
        }

        System.out.println();
        System.out.println("2. STATION PRICES");
        System.out.println("----------------------------------------");

        for (ChargingStation station :
                stationManager.getAllStations()) {

            StationPrice price =
                    priceManager.getStationPrice(
                            station.getStationId()
                    );

            System.out.println();
            System.out.println(station.getName());

            System.out.println(
                    "  AC energy: " +
                            price.getAcEnergyPrice() + " EUR/kWh"
            );

            System.out.println(
                    "  DC energy: " +
                            price.getDcEnergyPrice() + " EUR/kWh"
            );

            System.out.println(
                    "  AC parking: " +
                            price.getAcParkingPrice() + " EUR/min"
            );

            System.out.println(
                    "  DC parking: " +
                            price.getDcParkingPrice() + " EUR/min"
            );
        }

        customerManager.registerCustomer(
                new Customer(
                        "C001", "Anna", "Bauer",
                        "anna@example.com"
                )
        );

        customerManager.registerCustomer(
                new Customer(
                        "C002", "Thomas", "Weber",
                        "thomas@example.com"
                )
        );

        customerManager.registerCustomer(
                new Customer(
                        "C003", "Sarah", "Wagner",
                        "sarah@example.com"
                )
        );

        customerManager.registerCustomer(
                new Customer(
                        "C004", "Michael", "Fischer",
                        "michael@example.com"
                )
        );

        customerManager.registerCustomer(
                new Customer(
                        "C005", "Laura", "Berger",
                        "laura@example.com"
                )
        );

        for (Customer customer :
                customerManager.getAllCustomers()) {

            accountManager.createAccount(
                    customer.getCustomerId()
            );
        }

        accountManager.topUp(
                "C001", new BigDecimal("25.00")
        );

        accountManager.topUp(
                "C001", new BigDecimal("25.00")
        );

        accountManager.topUp(
                "C002", new BigDecimal("75.00")
        );

        accountManager.topUp(
                "C003", new BigDecimal("25.00")
        );

        accountManager.topUp(
                "C004", new BigDecimal("100.00")
        );

        System.out.println();
        System.out.println("3. CUSTOMER ACCOUNTS");
        System.out.println("----------------------------------------");

        BigDecimal totalBalance = BigDecimal.ZERO;

        for (Customer customer :
                customerManager.getAllCustomers()) {

            String customerId = customer.getCustomerId();

            BigDecimal balance =
                    accountManager.getBalance(customerId);

            System.out.println();
            System.out.println(
                    customerId + " | " +
                            customer.getFirstName() + " " +
                            customer.getLastName()
            );

            System.out.println(
                    "  Email: " + customer.getEmail()
            );

            System.out.println(
                    "  Prepaid balance: " + balance + " EUR"
            );

            System.out.println(
                    "  Top-up history: " +
                            accountManager.getTopUpHistory(customerId)
            );

            totalBalance = totalBalance.add(balance);
        }

        System.out.println();
        System.out.println("========================================");
        System.out.println("NETWORK SUMMARY");
        System.out.println("========================================");

        System.out.println(
                "Total charging stations: " +
                        stationManager.getAllStations().size()
        );

        System.out.println(
                "Total charging points: " + totalPoints
        );

        System.out.println(
                "Total registered customers: " +
                        customerManager.getAllCustomers().size()
        );

        System.out.println(
                "Total prepaid balance: " +
                        totalBalance + " EUR"
        );

        System.out.println("========================================");
        System.out.println("MVP PART 1 DEMONSTRATION COMPLETED");
        System.out.println("========================================");
    }
}