package com.randa.structuralpatterns.facade;

/**
 * Facade gives the client one simple operation over several booking
 * subsystems.
 */
public final class FacadeDemo {

    private FacadeDemo() {
    }

    private static final class FlightService {
        private String reserve(String destination) {
            String reservation = "FL-204-" + destination.substring(0, 3).toUpperCase();
            System.out.println("Flight reserved: " + reservation);
            return reservation;
        }
    }

    private static final class HotelService {
        private String reserve(String destination, int nights) {
            String reservation = "HT-" + nights + "N-" + destination.substring(0, 3).toUpperCase();
            System.out.println("Hotel reserved: " + reservation);
            return reservation;
        }
    }

    private static final class PaymentService {
        private void pay(double amount) {
            System.out.printf("Payment approved: EUR %.2f%n", amount);
        }
    }

    /** Facade. */
    private static final class TravelBookingFacade {
        private final FlightService flights = new FlightService();
        private final HotelService hotels = new HotelService();
        private final PaymentService payments = new PaymentService();

        private void bookTrip(String destination, int nights) {
            System.out.printf("Booking one trip to %s for %d nights...%n", destination, nights);
            flights.reserve(destination);
            hotels.reserve(destination, nights);
            payments.pay(180.0 + nights * 65.0);
            System.out.println("Trip booking completed through one facade operation.");
        }
    }

    public static void run() {
        TravelBookingFacade booking = new TravelBookingFacade();
        booking.bookTrip("Rome", 3);
        System.out.println("Result: subsystem complexity is hidden from the client.");
    }
}

