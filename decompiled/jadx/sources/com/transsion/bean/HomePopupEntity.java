package com.transsion.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.collection.s;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J1\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0006\u0010\u001e\u001a\u00020\u0006J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020\u0006HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001J\u0016\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u0006R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006+"}, d2 = {"Lcom/transsion/bean/HomePopupEntity;", "Landroid/os/Parcelable;", "popup", "Lcom/transsion/bean/HomePopupInfo;", "widget", "requestInterval", "", "ts", "", "<init>", "(Lcom/transsion/bean/HomePopupInfo;Lcom/transsion/bean/HomePopupInfo;IJ)V", "getPopup", "()Lcom/transsion/bean/HomePopupInfo;", "setPopup", "(Lcom/transsion/bean/HomePopupInfo;)V", "getWidget", "setWidget", "getRequestInterval", "()I", "setRequestInterval", "(I)V", "getTs", "()J", "setTs", "(J)V", "component1", "component2", "component3", "component4", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "CommercializationApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class HomePopupEntity implements Parcelable {
    public static final Parcelable.Creator<HomePopupEntity> CREATOR = new a();
    private HomePopupInfo popup;
    private int requestInterval;

    /* renamed from: ts  reason: collision with root package name */
    private long f52916ts;
    private HomePopupInfo widget;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final HomePopupEntity createFromParcel(Parcel parcel) {
            Intrinsics.h(parcel, "parcel");
            Parcelable.Creator<HomePopupInfo> creator = HomePopupInfo.CREATOR;
            return new HomePopupEntity(creator.createFromParcel(parcel), creator.createFromParcel(parcel), parcel.readInt(), parcel.readLong());
        }

        /* renamed from: b */
        public final HomePopupEntity[] newArray(int i11) {
            return new HomePopupEntity[i11];
        }
    }

    public HomePopupEntity(HomePopupInfo homePopupInfo, HomePopupInfo homePopupInfo2, int i11, long j11) {
        Intrinsics.h(homePopupInfo, "popup");
        Intrinsics.h(homePopupInfo2, "widget");
        this.popup = homePopupInfo;
        this.widget = homePopupInfo2;
        this.requestInterval = i11;
        this.f52916ts = j11;
    }

    public static /* synthetic */ HomePopupEntity copy$default(HomePopupEntity homePopupEntity, HomePopupInfo homePopupInfo, HomePopupInfo homePopupInfo2, int i11, long j11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            homePopupInfo = homePopupEntity.popup;
        }
        if ((i12 & 2) != 0) {
            homePopupInfo2 = homePopupEntity.widget;
        }
        HomePopupInfo homePopupInfo3 = homePopupInfo2;
        if ((i12 & 4) != 0) {
            i11 = homePopupEntity.requestInterval;
        }
        int i13 = i11;
        if ((i12 & 8) != 0) {
            j11 = homePopupEntity.f52916ts;
        }
        return homePopupEntity.copy(homePopupInfo, homePopupInfo3, i13, j11);
    }

    public final HomePopupInfo component1() {
        return this.popup;
    }

    public final HomePopupInfo component2() {
        return this.widget;
    }

    public final int component3() {
        return this.requestInterval;
    }

    public final long component4() {
        return this.f52916ts;
    }

    public final HomePopupEntity copy(HomePopupInfo homePopupInfo, HomePopupInfo homePopupInfo2, int i11, long j11) {
        Intrinsics.h(homePopupInfo, "popup");
        Intrinsics.h(homePopupInfo2, "widget");
        return new HomePopupEntity(homePopupInfo, homePopupInfo2, i11, j11);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomePopupEntity)) {
            return false;
        }
        HomePopupEntity homePopupEntity = (HomePopupEntity) obj;
        if (Intrinsics.c(this.popup, homePopupEntity.popup) && Intrinsics.c(this.widget, homePopupEntity.widget) && this.requestInterval == homePopupEntity.requestInterval && this.f52916ts == homePopupEntity.f52916ts) {
            return true;
        }
        return false;
    }

    public final HomePopupInfo getPopup() {
        return this.popup;
    }

    public final int getRequestInterval() {
        return this.requestInterval;
    }

    public final long getTs() {
        return this.f52916ts;
    }

    public final HomePopupInfo getWidget() {
        return this.widget;
    }

    public int hashCode() {
        return (((((this.popup.hashCode() * 31) + this.widget.hashCode()) * 31) + this.requestInterval) * 31) + s.a(this.f52916ts);
    }

    public final void setPopup(HomePopupInfo homePopupInfo) {
        Intrinsics.h(homePopupInfo, "<set-?>");
        this.popup = homePopupInfo;
    }

    public final void setRequestInterval(int i11) {
        this.requestInterval = i11;
    }

    public final void setTs(long j11) {
        this.f52916ts = j11;
    }

    public final void setWidget(HomePopupInfo homePopupInfo) {
        Intrinsics.h(homePopupInfo, "<set-?>");
        this.widget = homePopupInfo;
    }

    public String toString() {
        HomePopupInfo homePopupInfo = this.popup;
        HomePopupInfo homePopupInfo2 = this.widget;
        int i11 = this.requestInterval;
        long j11 = this.f52916ts;
        return "HomePopupEntity(popup=" + homePopupInfo + ", widget=" + homePopupInfo2 + ", requestInterval=" + i11 + ", ts=" + j11 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        this.popup.writeToParcel(parcel, i11);
        this.widget.writeToParcel(parcel, i11);
        parcel.writeInt(this.requestInterval);
        parcel.writeLong(this.f52916ts);
    }
}
