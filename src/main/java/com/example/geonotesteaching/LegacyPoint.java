package com.example.geonotesteaching;

public class LegacyPoint {
    private double lat;
    private double lon;
    
    public LegacyPoint(double lat, double lon) {
        this.lat = lat;
        this.lon = lon;
    }

    public double getLat() {
        return lat;
    }

    public double getLon() {
        return lon;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        long temp;
        temp = Double.doubleToLongBits(lat);
        result = prime * result + (int) (temp ^ (temp >>> 32));
        temp = Double.doubleToLongBits(lon);
        result = prime * result + (int) (temp ^ (temp >>> 32));
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        LegacyPoint other = (LegacyPoint) obj;
        if (Double.doubleToLongBits(lat) != Double.doubleToLongBits(other.lat))
            return false;
        if (Double.doubleToLongBits(lon) != Double.doubleToLongBits(other.lon))
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "LegacyPoint [lat=" + lat + ", lon=" + lon + "]";
    }

    /* 
     * Esta clase tiene mas coódigo visual comparada con GeoPoint al tener que implementar todo manualmente.
     * En cambio en GeoPoint al usar record todo se crea automaticamente de forma interna y el código queda
     * mas límpio visualmente. La ventaja que tiene es que puedes modificar el constructor a tu gusto y decidir que getter
     * o setters usar en la clase.
     */
}
