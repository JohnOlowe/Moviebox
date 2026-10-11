package com.transsion.moviedetailapi.bean;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\b\u0018\u0000 ,2\u00020\u0001:\u0001-B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J(\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0013J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000fJ\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010 R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u0013\"\u0004\b#\u0010$R(\u0010%\u001a\u00020\u001a8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b%\u0010&\u0012\u0004\b*\u0010+\u001a\u0004\b%\u0010'\"\u0004\b(\u0010)¨\u0006."}, d2 = {"Lcom/transsion/moviedetailapi/bean/RoomFilter;", "Landroid/os/Parcelable;", "", "cid", "", "title", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/lang/String;", "copy", "(Ljava/lang/Integer;Ljava/lang/String;)Lcom/transsion/moviedetailapi/bean/RoomFilter;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getCid", "setCid", "(Ljava/lang/Integer;)V", "Ljava/lang/String;", "getTitle", "setTitle", "(Ljava/lang/String;)V", "isSelected", "Z", "()Z", "setSelected", "(Z)V", "isSelected$annotations", "()V", "Companion", "a", "MovieDetailApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class RoomFilter implements Parcelable {
    public static final Parcelable.Creator<RoomFilter> CREATOR = new b();
    public static final a Companion = new a((DefaultConstructorMarker) null);
    public static final int NEARBY_CID = -2;
    public static final int RECOMMEND_CID = -1;
    private Integer cid;
    private transient boolean isSelected;
    private String title;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements Parcelable.Creator {
        /* renamed from: a */
        public final RoomFilter createFromParcel(Parcel parcel) {
            Integer num;
            Intrinsics.h(parcel, "parcel");
            if (parcel.readInt() == 0) {
                num = null;
            } else {
                num = Integer.valueOf(parcel.readInt());
            }
            return new RoomFilter(num, parcel.readString());
        }

        /* renamed from: b */
        public final RoomFilter[] newArray(int i11) {
            return new RoomFilter[i11];
        }
    }

    public RoomFilter(Integer num, String str) {
        this.cid = num;
        this.title = str;
    }

    public static /* synthetic */ RoomFilter copy$default(RoomFilter roomFilter, Integer num, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = roomFilter.cid;
        }
        if ((i11 & 2) != 0) {
            str = roomFilter.title;
        }
        return roomFilter.copy(num, str);
    }

    public final Integer component1() {
        return this.cid;
    }

    public final String component2() {
        return this.title;
    }

    public final RoomFilter copy(Integer num, String str) {
        return new RoomFilter(num, str);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RoomFilter)) {
            return false;
        }
        RoomFilter roomFilter = (RoomFilter) obj;
        if (Intrinsics.c(this.cid, roomFilter.cid) && Intrinsics.c(this.title, roomFilter.title)) {
            return true;
        }
        return false;
    }

    public final Integer getCid() {
        return this.cid;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int i11;
        Integer num = this.cid;
        int i12 = 0;
        if (num == null) {
            i11 = 0;
        } else {
            i11 = num.hashCode();
        }
        int i13 = i11 * 31;
        String str = this.title;
        if (str != null) {
            i12 = str.hashCode();
        }
        return i13 + i12;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setCid(Integer num) {
        this.cid = num;
    }

    public final void setSelected(boolean z10) {
        this.isSelected = z10;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        Integer num = this.cid;
        String str = this.title;
        return "RoomFilter(cid=" + num + ", title=" + str + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        int intValue;
        Intrinsics.h(parcel, "dest");
        Integer num = this.cid;
        if (num == null) {
            intValue = 0;
        } else {
            parcel.writeInt(1);
            intValue = num.intValue();
        }
        parcel.writeInt(intValue);
        parcel.writeString(this.title);
    }

    public static /* synthetic */ void isSelected$annotations() {
    }
}
