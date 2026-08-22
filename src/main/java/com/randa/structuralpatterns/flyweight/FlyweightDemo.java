package com.randa.structuralpatterns.flyweight;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Flyweight shares intrinsic tree style data and keeps coordinates as
 * extrinsic state supplied by each tree instance.
 */
public final class FlyweightDemo {

    private FlyweightDemo() {
    }

    /** Flyweight containing shared intrinsic state. */
    private record TreeType(String name, String color, String texture) {
        private void draw(int x, int y) {
            System.out.printf("Draw %-5s tree at (%d,%d), color=%s, texture=%s%n",
                    name, x, y, color, texture);
        }
    }

    private static final class TreeTypeFactory {
        private final Map<String, TreeType> cache = new HashMap<>();

        private TreeType getTreeType(String name, String color, String texture) {
            String key = name + '|' + color + '|' + texture;
            return cache.computeIfAbsent(key, ignored -> new TreeType(name, color, texture));
        }

        private int createdTypeCount() {
            return cache.size();
        }
    }

    /** Context containing unique extrinsic state. */
    private record Tree(int x, int y, TreeType type) {
        private void draw() {
            type.draw(x, y);
        }
    }

    private static final class Forest {
        private final TreeTypeFactory factory = new TreeTypeFactory();
        private final List<Tree> trees = new ArrayList<>();

        private void plantTree(int x, int y, String name, String color, String texture) {
            TreeType sharedType = factory.getTreeType(name, color, texture);
            trees.add(new Tree(x, y, sharedType));
        }

        private void draw() {
            trees.forEach(Tree::draw);
        }
    }

    public static void run() {
        Forest forest = new Forest();
        forest.plantTree(10, 20, "Oak", "green", "rough");
        forest.plantTree(35, 45, "Oak", "green", "rough");
        forest.plantTree(60, 25, "Pine", "dark green", "scaly");
        forest.plantTree(80, 70, "Oak", "green", "rough");

        forest.draw();
        System.out.printf("Tree objects: %d; shared TreeType objects: %d%n",
                forest.trees.size(), forest.factory.createdTypeCount());
        System.out.println("Result: repeated intrinsic state is shared to reduce memory use.");
    }
}

