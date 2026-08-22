package com.randa.structuralpatterns.decorator;

/**
 * Decorator adds responsibilities to a Coffee object at runtime without
 * changing the original class.
 */
public final class DecoratorDemo {

    private DecoratorDemo() {
    }

    private interface Coffee {
        String description();

        double cost();
    }

    /** Concrete component. */
    private static final class Espresso implements Coffee {
        @Override
        public String description() {
            return "Espresso";
        }

        @Override
        public double cost() {
            return 2.00;
        }
    }

    /** Base decorator. */
    private abstract static class CoffeeDecorator implements Coffee {
        protected final Coffee coffee;

        protected CoffeeDecorator(Coffee coffee) {
            this.coffee = coffee;
        }
    }

    private static final class MilkDecorator extends CoffeeDecorator {
        private MilkDecorator(Coffee coffee) {
            super(coffee);
        }

        @Override
        public String description() {
            return coffee.description() + ", milk";
        }

        @Override
        public double cost() {
            return coffee.cost() + 0.50;
        }
    }

    private static final class CaramelDecorator extends CoffeeDecorator {
        private CaramelDecorator(Coffee coffee) {
            super(coffee);
        }

        @Override
        public String description() {
            return coffee.description() + ", caramel";
        }

        @Override
        public double cost() {
            return coffee.cost() + 0.70;
        }
    }

    public static void run() {
        Coffee basicCoffee = new Espresso();
        Coffee customizedCoffee = new CaramelDecorator(new MilkDecorator(basicCoffee));

        System.out.printf("Basic: %s = EUR %.2f%n", basicCoffee.description(), basicCoffee.cost());
        System.out.printf("Decorated: %s = EUR %.2f%n",
                customizedCoffee.description(), customizedCoffee.cost());
        System.out.println("Result: behavior was added by wrapping the object, not modifying it.");
    }
}

