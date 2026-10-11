package com.transsion.athena.data;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: source */
public class TrackDataWrapper implements Parcelable {
    public static final Parcelable.Creator<TrackDataWrapper> CREATOR = new athena();

    /* renamed from: a  reason: collision with root package name */
    private String f51961a;

    /* renamed from: b  reason: collision with root package name */
    private TrackData f51962b;

    /* renamed from: c  reason: collision with root package name */
    private long f51963c;

    /* compiled from: source */
    class athena implements Parcelable.Creator<TrackDataWrapper> {
        athena() {
        }

        public Object createFromParcel(Parcel parcel) {
            return new TrackDataWrapper(parcel);
        }

        public Object[] newArray(int i11) {
            return new TrackDataWrapper[i11];
        }
    }

    public TrackDataWrapper(String str, TrackData trackData, long j11) {
        this.f51961a = str;
        this.f51962b = trackData;
        this.f51963c = j11;
    }

    public String a() {
        String str = this.f51961a;
        if (str == null) {
            return "";
        }
        return str;
    }

    public long b() {
        return this.f51963c;
    }

    public TrackData c() {
        return this.f51962b;
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f51961a);
        parcel.writeParcelable(this.f51962b, i11);
        parcel.writeLong(this.f51963c);
    }

    protected TrackDataWrapper(Parcel parcel) {
        this.f51961a = parcel.readString();
        this.f51962b = (TrackData) parcel.readParcelable(TrackData.class.getClassLoader());
        this.f51963c = parcel.readLong();
    }
}
