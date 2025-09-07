/**
 * Copyright 2018 bejson.com
 */
package com.lcworld.haiwainet.ui.nearby.bean;

import java.util.List;

/**
 * Auto-generated: 2018-06-05 15:12:21
 *
 * @author bejson.com (i@bejson.com)
 * @website http://www.bejson.com/java2pojo/
 */
public class EventContent {

    private int status;
    private String message;
    private List<Points> points;
    private List<Events> events;

    public void setStatus(int status) {
        this.status = status;
    }

    public int getStatus() {
        return status;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setPoints(List<Points> points) {
        this.points = points;
    }

    public List<Points> getPoints() {
        return points;
    }

    public void setEvents(List<Events> events) {
        this.events = events;
    }

    public List<Events> getEvents() {
        return events;
    }

}