/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.athena.data.TrackData;
import com.transsion.athena.data.TrackDataWrapper$athena;

public class TrackDataWrapper
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String a;
    private TrackData b;
    private long c;

    static {
        TrackDataWrapper$athena trackDataWrapper$athena = new TrackDataWrapper$athena();
        CREATOR = trackDataWrapper$athena;
    }

    protected TrackDataWrapper(Parcel parcel) {
        long l8;
        Object object = parcel.readString();
        this.a = object;
        object = TrackData.class.getClassLoader();
        this.b = object = (TrackData)parcel.readParcelable((ClassLoader)object);
        this.c = l8 = parcel.readLong();
    }

    public TrackDataWrapper(String string2, TrackData trackData, long l8) {
        this.a = string2;
        this.b = trackData;
        this.c = l8;
    }

    public String a() {
        String string2 = this.a;
        if (string2 == null) {
            string2 = "";
        }
        return string2;
    }

    public long b() {
        return this.c;
    }

    public TrackData c() {
        return this.b;
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel parcel, int n8) {
        Object object = this.a;
        parcel.writeString((String)object);
        object = this.b;
        parcel.writeParcelable((Parcelable)object, n8);
        long l8 = this.c;
        parcel.writeLong(l8);
    }
}

