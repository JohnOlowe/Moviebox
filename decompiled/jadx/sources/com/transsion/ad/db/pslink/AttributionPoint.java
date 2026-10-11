package com.transsion.ad.db.pslink;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.collection.s;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\b\u0018\u00002\u00020\u0001:\u000267B=\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0015J\u0010\u0010\u001a\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0010\u0010\u001b\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJL\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b!\u0010\u0018J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0015J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b&\u0010'R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010*\u001a\u0004\b+\u0010\u0018R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010(\u001a\u0004\b,\u0010\u0015\"\u0004\b-\u0010.R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b/\u0010\u0018R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u00100\u001a\u0004\b1\u0010\u001cR\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u00102\u001a\u0004\b3\u0010\u001e\"\u0004\b4\u00105¨\u00068"}, d2 = {"Lcom/transsion/ad/db/pslink/AttributionPoint;", "Landroid/os/Parcelable;", "", "id", "", "psId", "failCount", "reportUrl", "Lcom/transsion/ad/db/pslink/AttributionPoint$AttributionType;", "type", "", "updateTimestamp", "<init>", "(ILjava/lang/String;ILjava/lang/String;Lcom/transsion/ad/db/pslink/AttributionPoint$AttributionType;J)V", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "()Lcom/transsion/ad/db/pslink/AttributionPoint$AttributionType;", "component6", "()J", "copy", "(ILjava/lang/String;ILjava/lang/String;Lcom/transsion/ad/db/pslink/AttributionPoint$AttributionType;J)Lcom/transsion/ad/db/pslink/AttributionPoint;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getId", "Ljava/lang/String;", "getPsId", "getFailCount", "setFailCount", "(I)V", "getReportUrl", "Lcom/transsion/ad/db/pslink/AttributionPoint$AttributionType;", "getType", "J", "getUpdateTimestamp", "setUpdateTimestamp", "(J)V", "AttributionType", "b", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class AttributionPoint implements Parcelable {
    public static final Parcelable.Creator<AttributionPoint> CREATOR = new a();
    private int failCount;

    /* renamed from: id  reason: collision with root package name */
    private final int f51442id;
    private final String psId;
    private final String reportUrl;
    private final AttributionType type;
    private long updateTimestamp;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/transsion/ad/db/pslink/AttributionPoint$AttributionType;", "", "<init>", "(Ljava/lang/String;I)V", "DISPLAY", "CLICK", "GP_CLICK", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public enum AttributionType {
        DISPLAY,
        CLICK,
        GP_CLICK;

        static {
            AttributionType[] $values;
            $ENTRIES = EnumEntriesKt.a($values);
        }

        public static EnumEntries<AttributionType> getEntries() {
            return $ENTRIES;
        }
    }

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final AttributionPoint createFromParcel(Parcel parcel) {
            Intrinsics.h(parcel, "parcel");
            return new AttributionPoint(parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readString(), AttributionType.valueOf(parcel.readString()), parcel.readLong());
        }

        /* renamed from: b */
        public final AttributionPoint[] newArray(int i11) {
            return new AttributionPoint[i11];
        }
    }

    /* compiled from: source */
    public static final class b {
        public final String a(AttributionType attributionType) {
            Intrinsics.h(attributionType, NativeComponentConstants.KEY_COMPONENT_TYPE);
            return attributionType.name();
        }

        public final AttributionType b(String str) {
            Intrinsics.h(str, AppMeasurementSdk.ConditionalUserProperty.VALUE);
            return AttributionType.valueOf(str);
        }
    }

    public AttributionPoint(int i11, String str, int i12, String str2, AttributionType attributionType, long j11) {
        Intrinsics.h(str, "psId");
        Intrinsics.h(str2, "reportUrl");
        Intrinsics.h(attributionType, NativeComponentConstants.KEY_COMPONENT_TYPE);
        this.f51442id = i11;
        this.psId = str;
        this.failCount = i12;
        this.reportUrl = str2;
        this.type = attributionType;
        this.updateTimestamp = j11;
    }

    public static /* synthetic */ AttributionPoint copy$default(AttributionPoint attributionPoint, int i11, String str, int i12, String str2, AttributionType attributionType, long j11, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = attributionPoint.f51442id;
        }
        if ((i13 & 2) != 0) {
            str = attributionPoint.psId;
        }
        String str3 = str;
        if ((i13 & 4) != 0) {
            i12 = attributionPoint.failCount;
        }
        int i14 = i12;
        if ((i13 & 8) != 0) {
            str2 = attributionPoint.reportUrl;
        }
        String str4 = str2;
        if ((i13 & 16) != 0) {
            attributionType = attributionPoint.type;
        }
        AttributionType attributionType2 = attributionType;
        if ((i13 & 32) != 0) {
            j11 = attributionPoint.updateTimestamp;
        }
        return attributionPoint.copy(i11, str3, i14, str4, attributionType2, j11);
    }

    public final int component1() {
        return this.f51442id;
    }

    public final String component2() {
        return this.psId;
    }

    public final int component3() {
        return this.failCount;
    }

    public final String component4() {
        return this.reportUrl;
    }

    public final AttributionType component5() {
        return this.type;
    }

    public final long component6() {
        return this.updateTimestamp;
    }

    public final AttributionPoint copy(int i11, String str, int i12, String str2, AttributionType attributionType, long j11) {
        Intrinsics.h(str, "psId");
        Intrinsics.h(str2, "reportUrl");
        Intrinsics.h(attributionType, NativeComponentConstants.KEY_COMPONENT_TYPE);
        return new AttributionPoint(i11, str, i12, str2, attributionType, j11);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AttributionPoint)) {
            return false;
        }
        AttributionPoint attributionPoint = (AttributionPoint) obj;
        if (this.f51442id == attributionPoint.f51442id && Intrinsics.c(this.psId, attributionPoint.psId) && this.failCount == attributionPoint.failCount && Intrinsics.c(this.reportUrl, attributionPoint.reportUrl) && this.type == attributionPoint.type && this.updateTimestamp == attributionPoint.updateTimestamp) {
            return true;
        }
        return false;
    }

    public final int getFailCount() {
        return this.failCount;
    }

    public final int getId() {
        return this.f51442id;
    }

    public final String getPsId() {
        return this.psId;
    }

    public final String getReportUrl() {
        return this.reportUrl;
    }

    public final AttributionType getType() {
        return this.type;
    }

    public final long getUpdateTimestamp() {
        return this.updateTimestamp;
    }

    public int hashCode() {
        return (((((((((this.f51442id * 31) + this.psId.hashCode()) * 31) + this.failCount) * 31) + this.reportUrl.hashCode()) * 31) + this.type.hashCode()) * 31) + s.a(this.updateTimestamp);
    }

    public final void setFailCount(int i11) {
        this.failCount = i11;
    }

    public final void setUpdateTimestamp(long j11) {
        this.updateTimestamp = j11;
    }

    public String toString() {
        int i11 = this.f51442id;
        String str = this.psId;
        int i12 = this.failCount;
        String str2 = this.reportUrl;
        AttributionType attributionType = this.type;
        long j11 = this.updateTimestamp;
        return "AttributionPoint(id=" + i11 + ", psId=" + str + ", failCount=" + i12 + ", reportUrl=" + str2 + ", type=" + attributionType + ", updateTimestamp=" + j11 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeInt(this.f51442id);
        parcel.writeString(this.psId);
        parcel.writeInt(this.failCount);
        parcel.writeString(this.reportUrl);
        parcel.writeString(this.type.name());
        parcel.writeLong(this.updateTimestamp);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AttributionPoint(int i11, String str, int i12, String str2, AttributionType attributionType, long j11, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? 0 : i11, str, (i13 & 4) != 0 ? 0 : i12, str2, attributionType, (i13 & 32) != 0 ? System.currentTimeMillis() : j11);
    }
}
