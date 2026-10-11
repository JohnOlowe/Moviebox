package com.transsion.athena.data;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.NonNull;
import com.meituan.android.walle.ChannelReader;
import com.transsion.athena.config.data.model.ehanat;
import com.transsion.athena.taaneh.aethna;
import com.transsion.core.log.ObjectLogUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: source */
public class AppIdData implements Parcelable {
    public static final Parcelable.Creator<AppIdData> CREATOR = new athena();

    /* renamed from: a  reason: collision with root package name */
    public int f1583a;

    /* renamed from: b  reason: collision with root package name */
    public String f1584b;

    /* renamed from: c  reason: collision with root package name */
    public String f1585c;

    /* renamed from: d  reason: collision with root package name */
    public int f1586d;

    /* renamed from: e  reason: collision with root package name */
    public List<anehat> f1587e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    public String f1588f;

    /* compiled from: source */
    class athena implements Parcelable.Creator<AppIdData> {
        athena() {
        }

        public Object createFromParcel(Parcel parcel) {
            return new AppIdData(parcel);
        }

        public Object[] newArray(int i11) {
            return new AppIdData[i11];
        }
    }

    public AppIdData() {
    }

    public static AppIdData a(Context context, int i11) {
        AppIdData appIdData = new AppIdData();
        appIdData.f1583a = i11;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("pkgName", com.transsion.athena.taaneh.athena.h(context));
            jSONObject.put("versionSDK", "3.1.1.4");
            jSONObject.put(ChannelReader.CHANNEL_KEY, ehanat.g());
            jSONObject.put("installer", com.transsion.athena.taaneh.athena.e(context));
            jSONObject.put("versionName", com.transsion.athena.taaneh.athena.j(context));
            jSONObject.put("versionCode", String.valueOf(com.transsion.athena.taaneh.athena.i(context)));
            appIdData.f1584b = jSONObject.toString();
        } catch (Exception e11) {
            ObjectLogUtils objectLogUtils = aethna.f52099a;
            aethna.b(Log.getStackTraceString(e11));
        }
        return appIdData;
    }

    public int describeContents() {
        return 0;
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        for (anehat anehat : this.f1587e) {
            sb2.append(anehat.toString());
        }
        return "AppIdData{appid=" + this.f1583a + ", baseInfo='" + this.f1584b + '\'' + ", packetUid='" + this.f1585c + '\'' + ", retryTimes=" + this.f1586d + ", serverUrl='" + this.f1588f + '\'' + ", tidEventSets='" + sb2 + '\'' + '}';
    }

    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f1583a);
        parcel.writeString(this.f1584b);
    }

    public AppIdData(Parcel parcel) {
        this.f1583a = parcel.readInt();
        this.f1584b = parcel.readString();
    }
}
