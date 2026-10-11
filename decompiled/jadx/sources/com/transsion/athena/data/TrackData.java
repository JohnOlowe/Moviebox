package com.transsion.athena.data;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.cloud.tmc.kernel.utils.UrlUtils;
import com.transsion.athena.taaneh.aethna;
import com.transsion.ga.AthenaAnalytics;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: source */
public class TrackData implements Parcelable {
    public static final Parcelable.Creator<TrackData> CREATOR = new athena();
    public static final int TRACK_ADD = 1;
    public static final int TRACK_APPEND = 2;
    public static final int TRACK_NORMAL = 0;

    /* renamed from: a  reason: collision with root package name */
    private JSONObject f1589a;

    /* renamed from: b  reason: collision with root package name */
    private int f1590b;

    /* renamed from: c  reason: collision with root package name */
    private float f1591c;

    /* compiled from: source */
    class athena implements Parcelable.Creator<TrackData> {
        athena() {
        }

        public Object createFromParcel(Parcel parcel) {
            return new TrackData(parcel);
        }

        public Object[] newArray(int i11) {
            return new TrackData[i11];
        }
    }

    public TrackData() {
        this.f1590b = 0;
        this.f1591c = 1.0f;
        this.f1589a = new JSONObject();
    }

    public JSONObject a() {
        return this.f1589a;
    }

    public TrackData add(String str, String str2) {
        if (str2 == null) {
            str2 = "null";
        }
        return add(str, str2, 0);
    }

    public float b() {
        return this.f1591c;
    }

    public int c() {
        try {
            return this.f1589a.toString().getBytes().length + 4;
        } catch (Exception unused) {
            return 4;
        }
    }

    public int d() {
        return this.f1590b;
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f1590b);
        parcel.writeString(this.f1589a.toString());
        parcel.writeFloat(this.f1591c);
    }

    public void a(float f11) {
        this.f1591c = f11;
    }

    public TrackData add(String str, String str2, int i11) {
        String str3 = "_" + str;
        if (i11 != 0) {
            this.f1590b = i11;
        }
        if (i11 == 0) {
            this.f1589a.put(str3, AthenaAnalytics.M().a(str2));
        } else if (i11 == 1) {
            throw new IllegalArgumentException("json object can not set TRACK_ADD flag");
        } else if (i11 == 2) {
            try {
                this.f1589a.put(str3 + UrlUtils.AND_MARK + RequestParameters.SUBRESOURCE_APPEND, AthenaAnalytics.M().a(str2));
            } catch (Exception e11) {
                aethna.b(Log.getStackTraceString(e11));
            }
        }
        return this;
    }

    public TrackData(Bundle bundle) {
        this.f1590b = 0;
        this.f1591c = 1.0f;
        this.f1589a = new JSONObject();
        if (bundle != null) {
            for (String next : bundle.keySet()) {
                add(next, String.valueOf(bundle.get(next)));
            }
        }
    }

    public TrackData add(String str, boolean z10) {
        return add(str, z10, 0);
    }

    public TrackData add(String str, boolean z10, int i11) {
        String str2 = "_" + str;
        if (i11 != 0) {
            this.f1590b = i11;
        }
        if (i11 == 0) {
            this.f1589a.put(str2, z10);
        } else if (i11 == 1) {
            throw new IllegalArgumentException("json object can not set TRACK_ADD flag");
        } else if (i11 == 2) {
            try {
                this.f1589a.put(str2 + UrlUtils.AND_MARK + RequestParameters.SUBRESOURCE_APPEND, z10);
            } catch (Exception e11) {
                aethna.b(Log.getStackTraceString(e11));
            }
        }
        return this;
    }

    public TrackData(int i11, String str) {
        this.f1591c = 1.0f;
        this.f1590b = i11;
        try {
            if (TextUtils.isEmpty(str)) {
                this.f1589a = new JSONObject();
            } else {
                this.f1589a = new JSONObject(str);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public TrackData add(String str, int i11) {
        return add(str, i11, 0);
    }

    public TrackData add(String str, int i11, int i12) {
        String str2 = "_" + str;
        if (i12 != 0) {
            this.f1590b = i12;
        }
        if (i12 == 0) {
            this.f1589a.put(str2, i11);
        } else if (i12 == 1) {
            this.f1589a.put(str2 + UrlUtils.AND_MARK + "add", i11);
        } else if (i12 == 2) {
            try {
                this.f1589a.put(str2 + UrlUtils.AND_MARK + RequestParameters.SUBRESOURCE_APPEND, i11);
            } catch (Exception e11) {
                aethna.b(Log.getStackTraceString(e11));
            }
        }
        return this;
    }

    public TrackData(int i11, JSONObject jSONObject) {
        this.f1591c = 1.0f;
        this.f1590b = i11;
        this.f1589a = jSONObject;
    }

    public TrackData add(String str, long j11) {
        return add(str, j11, 0);
    }

    protected TrackData(Parcel parcel) {
        this.f1590b = 0;
        this.f1591c = 1.0f;
        try {
            this.f1590b = parcel.readInt();
            this.f1589a = new JSONObject(parcel.readString());
            this.f1591c = parcel.readFloat();
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public TrackData add(String str, long j11, int i11) {
        String str2 = "_" + str;
        if (i11 != 0) {
            this.f1590b = i11;
        }
        if (i11 == 0) {
            this.f1589a.put(str2, j11);
        } else if (i11 == 1) {
            this.f1589a.put(str2 + UrlUtils.AND_MARK + "add", j11);
        } else if (i11 == 2) {
            try {
                this.f1589a.put(str2 + UrlUtils.AND_MARK + RequestParameters.SUBRESOURCE_APPEND, j11);
            } catch (Exception e11) {
                aethna.b(Log.getStackTraceString(e11));
            }
        }
        return this;
    }

    public TrackData add(String str, double d11) {
        return add(str, d11, 0);
    }

    public TrackData add(String str, double d11, int i11) {
        String str2 = "_" + str;
        if (i11 != 0) {
            this.f1590b = i11;
        }
        if (i11 == 0) {
            this.f1589a.put(str2, d11);
        } else if (i11 == 1) {
            this.f1589a.put(str2 + UrlUtils.AND_MARK + "add", d11);
        } else if (i11 == 2) {
            try {
                this.f1589a.put(str2 + UrlUtils.AND_MARK + RequestParameters.SUBRESOURCE_APPEND, d11);
            } catch (Exception e11) {
                aethna.b(Log.getStackTraceString(e11));
            }
        }
        return this;
    }

    public TrackData add(String str, Number number) {
        return add(str, number, 0);
    }

    public TrackData add(String str, Number number, int i11) {
        String str2 = "_" + str;
        if (i11 != 0) {
            this.f1590b = i11;
        }
        if (i11 == 0) {
            this.f1589a.put(str2, number);
        } else if (i11 == 1) {
            this.f1589a.put(str2 + UrlUtils.AND_MARK + "add", number);
        } else if (i11 == 2) {
            try {
                this.f1589a.put(str2 + UrlUtils.AND_MARK + RequestParameters.SUBRESOURCE_APPEND, number);
            } catch (Exception e11) {
                aethna.b(Log.getStackTraceString(e11));
            }
        }
        return this;
    }

    public TrackData add(String str, Bundle bundle) {
        return add(str, bundle, 0);
    }

    public TrackData add(String str, Bundle bundle, int i11) {
        if (bundle == null) {
            return this;
        }
        String str2 = "_" + str;
        if (i11 != 0) {
            this.f1590b = i11;
        }
        Set<String> keySet = bundle.keySet();
        JSONObject jSONObject = new JSONObject();
        if (i11 == 0) {
            for (String next : keySet) {
                if (bundle.get(next) instanceof String) {
                    jSONObject.put("_" + next, AthenaAnalytics.M().a((String) bundle.get(next)));
                } else {
                    jSONObject.put("_" + next, bundle.get(next));
                }
            }
            this.f1589a.put(str2, jSONObject);
        } else if (i11 == 1) {
            throw new IllegalArgumentException("json object can not set TRACK_ADD flag");
        } else if (i11 == 2) {
            try {
                for (String next2 : keySet) {
                    if (bundle.get(next2) instanceof String) {
                        jSONObject.put("_" + next2, AthenaAnalytics.M().a((String) bundle.get(next2)));
                    } else {
                        jSONObject.put("_" + next2, bundle.get(next2));
                    }
                }
                this.f1589a.put(str2 + UrlUtils.AND_MARK + RequestParameters.SUBRESOURCE_APPEND, jSONObject);
            } catch (Exception e11) {
                aethna.b(Log.getStackTraceString(e11));
            }
        }
        return this;
    }

    public TrackData add(String str, List<Bundle> list) {
        String str2 = "_" + str;
        try {
            JSONArray jSONArray = new JSONArray();
            for (Bundle next : list) {
                Set<String> keySet = next.keySet();
                JSONObject jSONObject = new JSONObject();
                for (String next2 : keySet) {
                    if (next.get(next2) instanceof String) {
                        jSONObject.put("_" + next2, AthenaAnalytics.M().a((String) next.get(next2)));
                    } else {
                        jSONObject.put("_" + next2, next.get(next2));
                    }
                }
                jSONArray.put(jSONObject);
            }
            this.f1589a.put(str2, jSONArray);
        } catch (Exception e11) {
            aethna.b(Log.getStackTraceString(e11));
        }
        return this;
    }
}
