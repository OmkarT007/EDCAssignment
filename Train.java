final class Train {
    enum TrainType { PASSENGER, FREIGHT }

    final String name;
    final TrainType type;
    final int dest;

    int section;          // -1 means exited
    Integer lastSection;  // previous section (for anti-oscillation)

    Train(String name, TrainType type, int start, int dest) {
        this.name = name;
        this.type = type;
        this.section = start;
        this.dest = dest;
        this.lastSection = null;
    }

    boolean exited() { return section < 0; }
}