package com.transsion.api.gateway.bean;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.api.gateway.utils.GatewayUtils;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: source */
public class GatewayTrackData implements Parcelable {
    public static final Parcelable.Creator<GatewayTrackData> CREATOR = new Parcelable.Creator<GatewayTrackData>() {
        public GatewayTrackData createFromParcel(Parcel parcel) {
            return new GatewayTrackData(parcel);
        }

        public GatewayTrackData[] newArray(int i11) {
            return new GatewayTrackData[i11];
        }
    };
    private JSONObject jsonObject;

    public GatewayTrackData() {
        this.jsonObject = new JSONObject();
    }

    public GatewayTrackData add(String str, String str2) {
        if (str2 == null) {
            str2 = "null";
        }
        try {
            this.jsonObject.put("_" + str.toLowerCase(), str2);
        } catch (Exception unused) {
        }
        return this;
    }

    public int describeContents() {
        return 0;
    }

    public JSONObject getJsonObject() {
        return this.jsonObject;
    }

    public boolean has(String str) {
        JSONObject jSONObject = this.jsonObject;
        if (jSONObject == null || !jSONObject.has(str)) {
            return false;
        }
        return true;
    }

    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.jsonObject.toString());
    }

    public GatewayTrackData(Bundle bundle) {
        this.jsonObject = new JSONObject();
        if (bundle != null) {
            for (String next : bundle.keySet()) {
                add(next, String.valueOf(bundle.get(next)));
            }
        }
    }

    public GatewayTrackData add(String str, boolean z10) {
        try {
            this.jsonObject.put("_" + str.toLowerCase(), z10);
        } catch (Exception unused) {
        }
        return this;
    }

    public GatewayTrackData add(String str, int i11) {
        try {
            this.jsonObject.put("_" + str.toLowerCase(), i11);
        } catch (Exception unused) {
        }
        return this;
    }

    public GatewayTrackData add(String str, long j11) {
        try {
            this.jsonObject.put("_" + str.toLowerCase(), j11);
        } catch (Exception unused) {
        }
        return this;
    }

    public GatewayTrackData(Parcel parcel) {
        try {
            this.jsonObject = new JSONObject(parcel.readString());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public GatewayTrackData add(String str, double d11) {
        try {
            this.jsonObject.put("_" + str.toLowerCase(), d11);
        } catch (Exception unused) {
        }
        return this;
    }

    public GatewayTrackData add(String str, Bundle bundle) {
        if (bundle == null) {
            return this;
        }
        String lowerCase = str.toLowerCase();
        Set<String> keySet = bundle.keySet();
        JSONObject jSONObject = new JSONObject();
        try {
            for (String next : keySet) {
                jSONObject.put(next, bundle.get(next));
            }
            this.jsonObject.put(lowerCase, jSONObject);
        } catch (Exception e11) {
            GatewayUtils.L.e(e11);
        }
        return this;
    }

    public GatewayTrackData add(String str, List<Bundle> list) {
        String str2 = "_" + str.toLowerCase();
        try {
            JSONArray jSONArray = new JSONArray();
            for (Bundle next : list) {
                Set<String> keySet = next.keySet();
                JSONObject jSONObject = new JSONObject();
                for (String next2 : keySet) {
                    if (next.get(next2) instanceof String) {
                        jSONObject.put("_" + next2, next.get(next2));
                    } else {
                        jSONObject.put("_" + next2, next.get(next2));
                    }
                }
                jSONArray.put(jSONObject);
            }
            this.jsonObject.put(str2, jSONArray);
        } catch (Exception unused) {
        }
        return this;
    }
}
