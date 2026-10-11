/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.bean;

import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.api.gateway.bean.GatewayTrackData$1;
import com.transsion.api.gateway.utils.GatewayUtils;
import com.transsion.api.gateway.utils.ObjectLogUtils;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class GatewayTrackData
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private JSONObject jsonObject;

    static {
        GatewayTrackData$1 gatewayTrackData$1 = new GatewayTrackData$1();
        CREATOR = gatewayTrackData$1;
    }

    public GatewayTrackData() {
        JSONObject jSONObject;
        this.jsonObject = jSONObject = new JSONObject();
    }

    public GatewayTrackData(Bundle bundle) {
        Object object = new JSONObject();
        this.jsonObject = object;
        if (bundle != null) {
            boolean bl;
            object = bundle.keySet().iterator();
            while (bl = object.hasNext()) {
                String string2 = (String)object.next();
                String string3 = String.valueOf(bundle.get(string2));
                this.add(string2, string3);
            }
        }
    }

    public GatewayTrackData(Parcel object) {
        object = ((Parcel)object).readString();
        JSONObject jSONObject = new JSONObject((String)object);
        try {
            this.jsonObject = jSONObject;
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public GatewayTrackData add(String string2, double d9) {
        Object object = new StringBuilder();
        String string3 = "_";
        ((StringBuilder)object).append(string3);
        string2 = string2.toLowerCase();
        ((StringBuilder)object).append(string2);
        string2 = ((StringBuilder)object).toString();
        try {
            object = this.jsonObject;
        }
        catch (Exception exception) {
            return this;
        }
        ((JSONObject)object).put(string2, d9);
        return this;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public GatewayTrackData add(String string2, int n8) {
        Object object = new StringBuilder();
        String string3 = "_";
        ((StringBuilder)object).append(string3);
        string2 = string2.toLowerCase();
        ((StringBuilder)object).append(string2);
        string2 = ((StringBuilder)object).toString();
        try {
            object = this.jsonObject;
        }
        catch (Exception exception) {
            return this;
        }
        ((JSONObject)object).put(string2, n8);
        return this;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public GatewayTrackData add(String string2, long l8) {
        Object object = new StringBuilder();
        String string3 = "_";
        ((StringBuilder)object).append(string3);
        string2 = string2.toLowerCase();
        ((StringBuilder)object).append(string2);
        string2 = ((StringBuilder)object).toString();
        try {
            object = this.jsonObject;
        }
        catch (Exception exception) {
            return this;
        }
        ((JSONObject)object).put(string2, l8);
        return this;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public GatewayTrackData add(String string2, Bundle object) {
        if (object == null) {
            return this;
        }
        string2 = string2.toLowerCase();
        Object object2 = ((BaseBundle)object).keySet();
        JSONObject jSONObject = new JSONObject();
        try {
            object2 = object2.iterator();
            while (true) {
                boolean bl;
                if (!(bl = object2.hasNext())) {
                    object = this.jsonObject;
                    ((JSONObject)object).put(string2, jSONObject);
                    return this;
                }
                Object object3 = object2.next();
                object3 = (String)object3;
                Object object4 = ((BaseBundle)object).get((String)object3);
                jSONObject.put((String)object3, object4);
            }
        }
        catch (Exception exception) {}
        object = GatewayUtils.L;
        ((ObjectLogUtils)object).e(exception);
        return this;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public GatewayTrackData add(String string2, String string3) {
        if (string3 == null) {
            string3 = "null";
        }
        Object object = new StringBuilder();
        String string4 = "_";
        ((StringBuilder)object).append(string4);
        string2 = string2.toLowerCase();
        ((StringBuilder)object).append(string2);
        string2 = ((StringBuilder)object).toString();
        try {
            object = this.jsonObject;
        }
        catch (Exception exception) {
            return this;
        }
        ((JSONObject)object).put(string2, string3);
        return this;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public GatewayTrackData add(String string2, List object) {
        Object object2 = new StringBuilder();
        String string3 = "_";
        ((StringBuilder)object2).append(string3);
        string2 = string2.toLowerCase();
        ((StringBuilder)object2).append(string2);
        string2 = ((StringBuilder)object2).toString();
        try {
            object2 = new JSONArray();
            object = object.iterator();
            while (true) {
                boolean bl;
                JSONObject jSONObject;
                Object object3;
                Object object4;
                boolean bl2;
                if (bl2 = object.hasNext()) {
                    object4 = object.next();
                    object4 = (Bundle)object4;
                    object3 = ((BaseBundle)object4).keySet();
                    jSONObject = new JSONObject();
                    object3 = object3.iterator();
                } else {
                    object = this.jsonObject;
                    ((JSONObject)object).put(string2, object2);
                    return this;
                }
                while (bl = object3.hasNext()) {
                    Object object5 = object3.next();
                    Object object6 = ((BaseBundle)object4).get((String)(object5 = (String)object5));
                    boolean bl3 = object6 instanceof String;
                    if (bl3) {
                        object6 = new StringBuilder();
                        ((StringBuilder)object6).append(string3);
                        ((StringBuilder)object6).append((String)object5);
                        object6 = ((StringBuilder)object6).toString();
                        object5 = ((BaseBundle)object4).get((String)object5);
                        jSONObject.put((String)object6, object5);
                        continue;
                    }
                    object6 = new StringBuilder();
                    ((StringBuilder)object6).append(string3);
                    ((StringBuilder)object6).append((String)object5);
                    object6 = ((StringBuilder)object6).toString();
                    object5 = ((BaseBundle)object4).get((String)object5);
                    jSONObject.put((String)object6, object5);
                }
                ((JSONArray)object2).put(jSONObject);
            }
        }
        catch (Exception exception) {
            return this;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public GatewayTrackData add(String string2, boolean bl) {
        Object object = new StringBuilder();
        String string3 = "_";
        ((StringBuilder)object).append(string3);
        string2 = string2.toLowerCase();
        ((StringBuilder)object).append(string2);
        string2 = ((StringBuilder)object).toString();
        try {
            object = this.jsonObject;
        }
        catch (Exception exception) {
            return this;
        }
        ((JSONObject)object).put(string2, bl);
        return this;
    }

    public int describeContents() {
        return 0;
    }

    public JSONObject getJsonObject() {
        return this.jsonObject;
    }

    public boolean has(String string2) {
        boolean bl;
        JSONObject jSONObject = this.jsonObject;
        if (jSONObject != null && (bl = jSONObject.has(string2))) {
            bl = true;
        } else {
            bl = false;
            string2 = null;
        }
        return bl;
    }

    public void writeToParcel(Parcel parcel, int n8) {
        String string2 = this.jsonObject.toString();
        parcel.writeString(string2);
    }
}

