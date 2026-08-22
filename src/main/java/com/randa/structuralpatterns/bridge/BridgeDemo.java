package com.randa.structuralpatterns.bridge;

/**
 * Bridge separates the Alert abstraction from the MessageChannel
 * implementation, so both hierarchies can vary independently.
 */
public final class BridgeDemo {

    private BridgeDemo() {
    }

    /** Implementation side of the bridge. */
    private interface MessageChannel {
        void send(String recipient, String message);
    }

    private static final class EmailChannel implements MessageChannel {
        @Override
        public void send(String recipient, String message) {
            System.out.printf("EMAIL to %s: %s%n", recipient, message);
        }
    }

    private static final class SmsChannel implements MessageChannel {
        @Override
        public void send(String recipient, String message) {
            System.out.printf("SMS to %s: %s%n", recipient, message);
        }
    }

    /** Abstraction side of the bridge. */
    private abstract static class Alert {
        protected final MessageChannel channel;

        protected Alert(MessageChannel channel) {
            this.channel = channel;
        }

        public abstract void notify(String recipient, String message);
    }

    private static final class StandardAlert extends Alert {
        private StandardAlert(MessageChannel channel) {
            super(channel);
        }

        @Override
        public void notify(String recipient, String message) {
            channel.send(recipient, "[INFO] " + message);
        }
    }

    private static final class UrgentAlert extends Alert {
        private UrgentAlert(MessageChannel channel) {
            super(channel);
        }

        @Override
        public void notify(String recipient, String message) {
            channel.send(recipient, "[URGENT] " + message.toUpperCase());
        }
    }

    public static void run() {
        Alert emailInformation = new StandardAlert(new EmailChannel());
        Alert urgentSms = new UrgentAlert(new SmsChannel());

        emailInformation.notify("student@university.edu", "Assignment was uploaded");
        urgentSms.notify("+40-700-000-000", "Submission deadline is near");
        System.out.println("Result: alert type and delivery channel changed independently.");
    }
}

