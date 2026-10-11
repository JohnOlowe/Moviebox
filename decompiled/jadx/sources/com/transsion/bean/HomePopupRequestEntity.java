package com.transsion.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.collection.s;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J.\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0006\u0010\u0019\u001a\u00020\u0006J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\u0016\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006&"}, d2 = {"Lcom/transsion/bean/HomePopupRequestEntity;", "Landroid/os/Parcelable;", "id", "", "ts", "count", "", "<init>", "(JLjava/lang/Long;I)V", "getId", "()J", "getTs", "()Ljava/lang/Long;", "setTs", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getCount", "()I", "setCount", "(I)V", "component1", "component2", "component3", "copy", "(JLjava/lang/Long;I)Lcom/transsion/bean/HomePopupRequestEntity;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "CommercializationApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class HomePopupRequestEntity implements Parcelable {
    public static final Parcelable.Creator<HomePopupRequestEntity> CREATOR = new a();
    private int count;

    /* renamed from: id  reason: collision with root package name */
    private final long f52918id;

    /* renamed from: ts  reason: collision with root package name */
    private Long f52919ts;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final HomePopupRequestEntity createFromParcel(Parcel parcel) {
            Long l11;
            Intrinsics.h(parcel, "parcel");
            long readLong = parcel.readLong();
            if (parcel.readInt() == 0) {
                l11 = null;
            } else {
                l11 = Long.valueOf(parcel.readLong());
            }
            return new HomePopupRequestEntity(readLong, l11, parcel.readInt());
        }

        /* renamed from: b */
        public final HomePopupRequestEntity[] newArray(int i11) {
            return new HomePopupRequestEntity[i11];
        }
    }

    public HomePopupRequestEntity(long j11, Long l11, int i11) {
        this.f52918id = j11;
        this.f52919ts = l11;
        this.count = i11;
    }

    public static /* synthetic */ HomePopupRequestEntity copy$default(HomePopupRequestEntity homePopupRequestEntity, long j11, Long l11, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            j11 = homePopupRequestEntity.f52918id;
        }
        if ((i12 & 2) != 0) {
            l11 = homePopupRequestEntity.f52919ts;
        }
        if ((i12 & 4) != 0) {
            i11 = homePopupRequestEntity.count;
        }
        return homePopupRequestEntity.copy(j11, l11, i11);
    }

    public final long component1() {
        return this.f52918id;
    }

    public final Long component2() {
        return this.f52919ts;
    }

    public final int component3() {
        return this.count;
    }

    public final HomePopupRequestEntity copy(long j11, Long l11, int i11) {
        return new HomePopupRequestEntity(j11, l11, i11);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomePopupRequestEntity)) {
            return false;
        }
        HomePopupRequestEntity homePopupRequestEntity = (HomePopupRequestEntity) obj;
        if (this.f52918id == homePopupRequestEntity.f52918id && Intrinsics.c(this.f52919ts, homePopupRequestEntity.f52919ts) && this.count == homePopupRequestEntity.count) {
            return true;
        }
        return false;
    }

    public final int getCount() {
        return this.count;
    }

    public final long getId() {
        return this.f52918id;
    }

    public final Long getTs() {
        return this.f52919ts;
    }

    public int hashCode() {
        int i11;
        int a11 = s.a(this.f52918id) * 31;
        Long l11 = this.f52919ts;
        if (l11 == null) {
            i11 = 0;
        } else {
            i11 = l11.hashCode();
        }
        return ((a11 + i11) * 31) + this.count;
    }

    public final void setCount(int i11) {
        this.count = i11;
    }

    public final void setTs(Long l11) {
        this.f52919ts = l11;
    }

    public String toString() {
        long j11 = this.f52918id;
        Long l11 = this.f52919ts;
        int i11 = this.count;
        return "HomePopupRequestEntity(id=" + j11 + ", ts=" + l11 + ", count=" + i11 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeLong(this.f52918id);
        Long l11 = this.f52919ts;
        if (l11 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l11.longValue());
        }
        parcel.writeInt(this.count);
    }
}
