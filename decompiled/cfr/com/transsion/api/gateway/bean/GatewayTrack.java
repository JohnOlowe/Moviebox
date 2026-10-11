/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.bean;

import java.io.Serializable;
import org.json.JSONObject;

public class GatewayTrack
implements Serializable {
    public static final int SAVE_FLAG_NONE = 255;
    public static final int SAVE_FLAG_TO_DB = 1;
    public static final int SAVE_FLAG_TO_FILE;
    private String eventName;
    private int flag;
    private boolean hasSent = false;
    private JSONObject jsonData;
    private long tid;
    private int trackFlag;

    public String getEventName() {
        return this.eventName;
    }

    public int getFlag() {
        return this.flag;
    }

    public JSONObject getJsonData() {
        return this.jsonData;
    }

    public long getTid() {
        return this.tid;
    }

    public int getTrackFlag() {
        return this.trackFlag;
    }

    public boolean isHasSent() {
        return this.hasSent;
    }

    public void setEventName(String string2) {
        this.eventName = string2;
    }

    public void setFlag(int n8) {
        this.flag = n8;
    }

    public void setHasSent(boolean bl) {
        this.hasSent = bl;
    }

    public void setJson(JSONObject jSONObject) {
        this.jsonData = jSONObject;
    }

    public void setTid(long l8) {
        this.tid = l8;
    }

    public void setTrackFlag(int n8) {
        this.trackFlag = n8;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("tid = ");
        long l8 = this.tid;
        stringBuilder.append(l8);
        stringBuilder.append(",event = ");
        String string2 = this.jsonData.toString();
        stringBuilder.append(string2);
        return stringBuilder.toString();
    }
}

