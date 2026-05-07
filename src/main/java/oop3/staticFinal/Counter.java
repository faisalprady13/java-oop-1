package oop3.staticFinal;

public class Counter {
    static int totalCount = 0;
    int instanceCount = 0;

    static void incrementTotalCount() {
        totalCount += 1;
    }

    void incrementInstanceCount() {
        instanceCount += 1;
    }

    @Override
    public String toString() {
        String result = String.format("totalCount: %s\ninstanceCount: %s", totalCount, instanceCount);

        return result;
    }
}
