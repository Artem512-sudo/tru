package com.sibsutis.devices;

import com.sibsutis.Printable;

public abstract class Device implements Printable {
    protected int id;
    protected int price;
    protected String ip;

    public Device(int id, int price, String ip) {
        this.id = id;
        this.price = price;
        this.ip = ip;

    }

    public int getId() {
        return id;
    }

    public int getPrice() {
        return price;
    }

    public String getIp() {
        return ip;
    }

    public abstract String getDeviceType();

    @Override
    public String print() {
        return "Device{id = " + id + ", price =" + price + ", ip =" + ip + ", type=" + getDeviceType() + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Device device = (Device) o;
        return id == device.id && price == device.price && (ip != null ? ip.equals(device.ip) : device.ip == null);

    }

    @Override
    public int hashCode() {
        int result = id;
        result = 31 * result + price;
        result = 31 * result + (ip != null ? ip.hashCode() : 0);
        return result;
    }
}
