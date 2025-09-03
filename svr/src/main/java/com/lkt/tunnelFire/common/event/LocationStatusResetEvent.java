package com.lkt.tunnelFire.common.event;
/**
 * 货位被占用事件
 */
public class LocationStatusResetEvent {

    private Integer locationId;


    public LocationStatusResetEvent(Integer locationId) {
        this.locationId = locationId;
    }

    public Integer getLocationId() {
        return locationId;
    }
}
