/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.data;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.transsion.athena.config.data.model.ehanat;
import com.transsion.athena.data.AppIdData$athena;
import com.transsion.athena.data.anehat;
import com.transsion.athena.taaneh.aethna;
import com.transsion.athena.taaneh.athena;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

public class AppIdData
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public int a;
    public String b;
    public String c;
    public int d;
    public List e;
    public String f;

    static {
        AppIdData$athena appIdData$athena = new AppIdData$athena();
        CREATOR = appIdData$athena;
    }

    public AppIdData() {
        ArrayList arrayList;
        this.e = arrayList = new ArrayList();
    }

    public AppIdData(Parcel object) {
        int n8;
        ArrayList arrayList;
        this.e = arrayList = new ArrayList();
        this.a = n8 = ((Parcel)object).readInt();
        this.b = object = ((Parcel)object).readString();
    }

    public static AppIdData a(Context object, int n8) {
        AppIdData appIdData = new AppIdData();
        appIdData.a = n8;
        Object object2 = new JSONObject();
        String string2 = "pkgName";
        String string3 = athena.h((Context)object);
        ((JSONObject)object2).put(string2, string3);
        string2 = "versionSDK";
        string3 = "3.1.1.4";
        ((JSONObject)object2).put(string2, string3);
        string2 = "channel";
        string3 = ehanat.g();
        ((JSONObject)object2).put(string2, string3);
        string2 = "installer";
        string3 = athena.e((Context)object);
        ((JSONObject)object2).put(string2, string3);
        string2 = "versionName";
        string3 = athena.j((Context)object);
        ((JSONObject)object2).put(string2, string3);
        string2 = "versionCode";
        int n9 = athena.i((Context)object);
        object = String.valueOf(n9);
        ((JSONObject)object2).put(string2, object);
        object = ((JSONObject)object2).toString();
        try {
            appIdData.b = object;
        }
        catch (Exception exception) {
            object2 = aethna.a;
            String string4 = Log.getStackTraceString(exception);
            aethna.b(string4);
        }
        return appIdData;
    }

    public int describeContents() {
        return 0;
    }

    public String toString() {
        String string2;
        boolean c9;
        StringBuilder stringBuilder = new StringBuilder();
        Object object = this.e.iterator();
        while (c9 = object.hasNext()) {
            string2 = ((anehat)object.next()).toString();
            stringBuilder.append(string2);
        }
        object = new StringBuilder();
        ((StringBuilder)object).append("AppIdData{appid=");
        int n8 = this.a;
        ((StringBuilder)object).append(n8);
        ((StringBuilder)object).append(", baseInfo='");
        string2 = this.b;
        ((StringBuilder)object).append(string2);
        char c10 = '\'';
        ((StringBuilder)object).append(c10);
        ((StringBuilder)object).append(", packetUid='");
        String string3 = this.c;
        ((StringBuilder)object).append(string3);
        ((StringBuilder)object).append(c10);
        ((StringBuilder)object).append(", retryTimes=");
        int n9 = this.d;
        ((StringBuilder)object).append(n9);
        ((StringBuilder)object).append(", serverUrl='");
        string3 = this.f;
        ((StringBuilder)object).append(string3);
        ((StringBuilder)object).append(c10);
        ((StringBuilder)object).append(", tidEventSets='");
        ((StringBuilder)object).append((Object)stringBuilder);
        ((StringBuilder)object).append(c10);
        ((StringBuilder)object).append('}');
        return ((StringBuilder)object).toString();
    }

    public void writeToParcel(Parcel parcel, int n8) {
        n8 = this.a;
        parcel.writeInt(n8);
        String string2 = this.b;
        parcel.writeString(string2);
    }
}

