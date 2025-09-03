package com.lkt.tunnelFire.common.event;
/**
 * 货位被占用事件
 */
public class LocationInuseEvent {

    private Integer locationId;


    public LocationInuseEvent(Integer locationId) {
        this.locationId = locationId;
    }

    public Integer getLocationId() {
        return locationId;
    }
}
