package com.randa.structuralpatterns;

import com.randa.structuralpatterns.adapter.AdapterDemo;
import com.randa.structuralpatterns.bridge.BridgeDemo;
import com.randa.structuralpatterns.composite.CompositeDemo;
import com.randa.structuralpatterns.decorator.DecoratorDemo;
import com.randa.structuralpatterns.facade.FacadeDemo;
import com.randa.structuralpatterns.flyweight.FlyweightDemo;
import com.randa.structuralpatterns.proxy.ProxyDemo;

/**
 * Runs all seven Gang of Four structural design pattern demonstrations.
 */
public final class Main {

    private Main() {
    }

    public static void main(String[] args) {
        System.out.println("STRUCTURAL DESIGN PATTERNS - JAVA DEMONSTRATION");

        runDemo("1. ADAPTER", AdapterDemo::run);
        runDemo("2. BRIDGE", BridgeDemo::run);
        runDemo("3. COMPOSITE", CompositeDemo::run);
        runDemo("4. DECORATOR", DecoratorDemo::run);
        runDemo("5. FACADE", FacadeDemo::run);
        runDemo("6. FLYWEIGHT", FlyweightDemo::run);
        runDemo("7. PROXY", ProxyDemo::run);

        System.out.println("\nAll structural pattern demonstrations completed successfully.");
    }

    private static void runDemo(String title, Runnable demonstration) {
        System.out.println("\n==================================================");
        System.out.println(title);
        System.out.println("==================================================");
        demonstration.run();
    }
}

