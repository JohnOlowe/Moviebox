/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.ehatna;

import java.io.Serializable;
import org.json.JSONObject;

public class athena
implements Serializable {
    public long a;
    public long b;
    public String c;

    public athena(long l8, long l9, String string2) {
        this.a = l8;
        this.b = l9;
        this.c = string2;
    }

    public athena(String string2) {
        long l8;
        JSONObject jSONObject = new JSONObject(string2);
        this.a = l8 = jSONObject.getLong("serverTime");
        this.b = l8 = jSONObject.getLong("elapsedRealtime");
        this.c = string2 = jSONObject.getString("bootId");
    }
}

