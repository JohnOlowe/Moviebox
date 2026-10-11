/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.jsbridge;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import com.transsion.athena.config.data.model.ehanat;
import com.transsion.athena.data.athena;
import com.transsion.athena.ehatna.aethna;
import com.transsion.athena.taaneh.anehat;
import com.transsion.athena.taaneh.ehatna;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
import yi.a;

public class AthenaJsInterface {
    private final Context a;

    public AthenaJsInterface(Context context) {
        this.a = context;
    }

    public String getAccountId() {
        return ehanat.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public String getAppIds() {
        try {
            JSONArray jSONArray = new JSONArray();
            Object object = athena.a();
            object = ((CopyOnWriteArrayList)object).iterator();
            while (true) {
                boolean bl;
                if (!(bl = object.hasNext())) {
                    return jSONArray.toString();
                }
                Object object2 = object.next();
                object2 = (Integer)object2;
                jSONArray.put(object2);
            }
        }
        catch (Exception exception) {}
        com.transsion.athena.taaneh.aethna.b(Log.getStackTraceString(exception));
        return "[]";
    }

    public String getGAID() {
        return anehat.a();
    }

    public long getRealTime() {
        aethna aethna2;
        try {
            aethna2 = aethna.b();
        }
        catch (Exception exception) {
            com.transsion.athena.taaneh.aethna.b(Log.getStackTraceString(exception));
            return System.currentTimeMillis();
        }
        long l8 = System.currentTimeMillis();
        long l9 = SystemClock.elapsedRealtime();
        return aethna2.a(l8, l9);
    }

    public String getVAID() {
        try {
            return ehatna.a();
        }
        catch (Exception exception) {
            com.transsion.athena.taaneh.aethna.b(Log.getStackTraceString(exception));
            return "";
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void track(int n8, String string2, String object) {
        Object object2 = new StringBuilder();
        ((StringBuilder)object2).append("track appid = ");
        ((StringBuilder)object2).append(n8);
        Object object3 = ", eventName = ";
        ((StringBuilder)object2).append((String)object3);
        ((StringBuilder)object2).append(string2);
        try {
            object2 = new Bundle();
            object3 = new JSONObject((String)object);
            object = ((JSONObject)object3).keys();
            while (true) {
                boolean bl;
                if (!(bl = object.hasNext())) {
                    object = new a(string2, n8);
                    n8 = 0;
                    a a9 = null;
                    a9 = ((a)object).c((Bundle)object2, null);
                    a9.b();
                    return;
                }
                Object object4 = object.next();
                object4 = (String)object4;
                Object object5 = ((JSONObject)object3).get((String)object4);
                object5 = object5.toString();
                ((BaseBundle)object2).putString((String)object4, (String)object5);
            }
        }
        catch (Exception exception) {}
        String string3 = Log.getStackTraceString(exception);
        com.transsion.athena.taaneh.aethna.b(string3);
    }
}

