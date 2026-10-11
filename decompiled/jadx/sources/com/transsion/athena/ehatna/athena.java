package com.transsion.athena.ehatna;

import java.io.Serializable;
import org.json.JSONObject;

/* compiled from: source */
public class athena implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    public long f52014a;

    /* renamed from: b  reason: collision with root package name */
    public long f52015b;

    /* renamed from: c  reason: collision with root package name */
    public String f52016c;

    public athena(long j11, long j12, String str) {
        this.f52014a = j11;
        this.f52015b = j12;
        this.f52016c = str;
    }

    public athena(String str) throws Exception {
        JSONObject jSONObject = new JSONObject(str);
        this.f52014a = jSONObject.getLong("serverTime");
        this.f52015b = jSONObject.getLong("elapsedRealtime");
        this.f52016c = jSONObject.getString("bootId");
    }
}
