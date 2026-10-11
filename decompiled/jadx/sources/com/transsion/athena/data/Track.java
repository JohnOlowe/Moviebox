package com.transsion.athena.data;

import androidx.annotation.NonNull;
import org.json.JSONObject;

/* compiled from: source */
public class Track {
    public static final int SAVE_FLAG_NONE = -1;
    public static final int SAVE_FLAG_TO_DB = 1;
    public static final int SAVE_FLAG_TO_FILE = 0;

    /* renamed from: a  reason: collision with root package name */
    private String f51952a;

    /* renamed from: b  reason: collision with root package name */
    private JSONObject f51953b;

    /* renamed from: c  reason: collision with root package name */
    private JSONObject f51954c;

    /* renamed from: d  reason: collision with root package name */
    private long f51955d;

    /* renamed from: e  reason: collision with root package name */
    private int f51956e;

    /* renamed from: f  reason: collision with root package name */
    private long f51957f;

    /* renamed from: g  reason: collision with root package name */
    private long f51958g;

    /* renamed from: h  reason: collision with root package name */
    private String f51959h;

    /* renamed from: i  reason: collision with root package name */
    private TrackData f51960i;

    public String getBootId() {
        return this.f51959h;
    }

    public String getEventName() {
        return this.f51952a;
    }

    public JSONObject getJsonData() {
        return this.f51953b;
    }

    public JSONObject getOriginJsonData() {
        return this.f51954c;
    }

    public long getTid() {
        return this.f51955d;
    }

    public TrackData getTrackData() {
        return this.f51960i;
    }

    public long getTrackErTs() {
        return this.f51958g;
    }

    public int getTrackFlag() {
        return this.f51956e;
    }

    public long getTrackTs() {
        return this.f51957f;
    }

    public void setBootId(String str) {
        this.f51959h = str;
    }

    public void setEventName(String str) {
        this.f51952a = str;
    }

    public void setJsonData(JSONObject jSONObject) {
        this.f51953b = jSONObject;
    }

    public void setOriginJsonData(JSONObject jSONObject) {
        this.f51954c = jSONObject;
    }

    public void setTid(long j11) {
        this.f51955d = j11;
    }

    public void setTrackData(TrackData trackData) {
        this.f51960i = trackData;
    }

    public void setTrackErTs(long j11) {
        this.f51958g = j11;
    }

    public void setTrackFlag(int i11) {
        this.f51956e = i11;
    }

    public void setTrackTs(long j11) {
        this.f51957f = j11;
    }

    @NonNull
    public String toString() {
        return "tid = " + this.f51955d + ",event = " + this.f51953b.toString();
    }
}
