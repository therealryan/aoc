package dev.flowty.aoc.y26.d07;

record XY(double x, double y) {
    static XY delta(XY a, XY b) {
        return new XY(b.x() - a.x(), b.y() - a.y());
    }

    XY scale(double s) {
        return new XY(s * x(), s * y());
    }

    XY add(XY xy) {
        return new XY(x() + xy.x(), y() + xy.y());
    }

    double length() {
        return Math.sqrt(x() * x() + y() * y());
    }

    @Override
    public String toString() {
        return x + "," + y;
    }

    String rounded() {
        return (Math.round(x())) + "," + (Math.round(y()));
    }
}
