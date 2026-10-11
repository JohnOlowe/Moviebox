package com.transsion.push.bean;

import fm.a;

/* compiled from: source */
public class TrackerResponse {
    @a(name = "data")
    public TrackerConfig config;
    public String message;
    public int status;

    public String toString() {
        return "TrackerResponse{status=" + this.status + ", message='" + this.message + '\'' + ", config=" + this.config + '}';
    }
}
