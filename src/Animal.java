abstract class Animal {
    private final String name;
    private long order; // track when it came in

    public Animal(String name) {
        this.name = name;
    }

    public void setOrder(long order) { this.order = order; }
    public long getOrder() { return order; }
    public String getName() { return name; }

    // force subclasses to tell us type
    public abstract String getType();

    @Override
    public String toString() {
        return getType() + "(" + name + ", order=" + order + ")";
    }
}
