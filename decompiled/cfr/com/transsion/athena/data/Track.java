/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.data;

import com.transsion.athena.data.TrackData;
import org.json.JSONObject;

public class Track {
    public static final int SAVE_FLAG_NONE = 255;
    public static final int SAVE_FLAG_TO_DB = 1;
    public static final int SAVE_FLAG_TO_FILE;
    private String a;
    private JSONObject b;
    private JSONObject c;
    private long d;
    private int e;
    private long f;
    private long g;
    private String h;
    private TrackData i;

    public String getBootId() {
        return this.h;
    }

    public String getEventName() {
        return this.a;
    }

    public JSONObject getJsonData() {
        return this.b;
    }

    public JSONObject getOriginJsonData() {
        return this.c;
    }

    public long getTid() {
        return this.d;
    }

    public TrackData getTrackData() {
        return this.i;
    }

    public long getTrackErTs() {
        return this.g;
    }

    public int getTrackFlag() {
        return this.e;
    }

    public long getTrackTs() {
        return this.f;
    }

    public void setBootId(String string2) {
        this.h = string2;
    }

    public void setEventName(String string2) {
        this.a = string2;
    }

    public void setJsonData(JSONObject jSONObject) {
        this.b = jSONObject;
    }

    public void setOriginJsonData(JSONObject jSONObject) {
        this.c = jSONObject;
    }

    public void setTid(long l8) {
        this.d = l8;
    }

    public void setTrackData(TrackData trackData) {
        this.i = trackData;
    }

    public void setTrackErTs(long l8) {
        this.g = l8;
    }

    public void setTrackFlag(int n8) {
        this.e = n8;
    }

    public void setTrackTs(long l8) {
        this.f = l8;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("tid = ");
        long l8 = this.d;
        stringBuilder.append(l8);
        stringBuilder.append(",event = ");
        String string2 = this.b.toString();
        stringBuilder.append(string2);
        return stringBuilder.toString();
    }
}

