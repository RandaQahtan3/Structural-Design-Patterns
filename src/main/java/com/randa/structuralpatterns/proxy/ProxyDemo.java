package com.randa.structuralpatterns.proxy;

import java.util.Set;

/**
 * Proxy controls access to a real confidential document while preserving the
 * same interface as the real object.
 */
public final class ProxyDemo {

    private ProxyDemo() {
    }

    private interface Document {
        void display(String username);
    }

    /** Real subject. */
    private static final class ConfidentialDocument implements Document {
        private final String fileName;

        private ConfidentialDocument(String fileName) {
            this.fileName = fileName;
            System.out.println("Loading confidential file from storage: " + fileName);
        }

        @Override
        public void display(String username) {
            System.out.printf("Displaying %s for %s%n", fileName, username);
        }
    }

    /** Protection and lazy-loading proxy. */
    private static final class DocumentProxy implements Document {
        private final String fileName;
        private final Set<String> authorizedUsers;
        private ConfidentialDocument realDocument;

        private DocumentProxy(String fileName, Set<String> authorizedUsers) {
            this.fileName = fileName;
            this.authorizedUsers = Set.copyOf(authorizedUsers);
        }

        @Override
        public void display(String username) {
            if (!authorizedUsers.contains(username)) {
                System.out.printf("Access denied for %s%n", username);
                return;
            }

            if (realDocument == null) {
                realDocument = new ConfidentialDocument(fileName);
            }
            System.out.printf("Proxy audit: authorized access by %s%n", username);
            realDocument.display(username);
        }
    }

    public static void run() {
        Document document = new DocumentProxy(
                "exam-results.pdf",
                Set.of("professor", "administrator"));

        System.out.println("The real document is not loaded when the proxy is created.");
        document.display("guest");
        document.display("professor");
        System.out.println("Result: the proxy adds access control, auditing, and lazy loading.");
    }
}

