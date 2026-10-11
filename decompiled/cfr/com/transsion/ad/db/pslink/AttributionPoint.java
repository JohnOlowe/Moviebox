/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.db.pslink;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.collection.s;
import com.transsion.ad.db.pslink.AttributionPoint$AttributionType;
import com.transsion.ad.db.pslink.AttributionPoint$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class AttributionPoint
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private int failCount;
    private final int id;
    private final String psId;
    private final String reportUrl;
    private final AttributionPoint$AttributionType type;
    private long updateTimestamp;

    static {
        AttributionPoint$a attributionPoint$a = new AttributionPoint$a();
        CREATOR = attributionPoint$a;
    }

    public AttributionPoint(int n8, String string2, int n9, String string3, AttributionPoint$AttributionType attributionPoint$AttributionType, long l8) {
        Intrinsics.h(string2, "psId");
        Intrinsics.h(string3, "reportUrl");
        Intrinsics.h((Object)attributionPoint$AttributionType, "type");
        this.id = n8;
        this.psId = string2;
        this.failCount = n9;
        this.reportUrl = string3;
        this.type = attributionPoint$AttributionType;
        this.updateTimestamp = l8;
    }

    public /* synthetic */ AttributionPoint(int n8, String string2, int n9, String string3, AttributionPoint$AttributionType attributionPoint$AttributionType, long l8, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        long l9;
        int n11 = n10 & 1;
        int n12 = n11 != 0 ? 0 : n8;
        n11 = n10 & 4;
        int n13 = n11 != 0 ? 0 : n9;
        n11 = n10 & 0x20;
        long l10 = n11 != 0 ? (l9 = System.currentTimeMillis()) : l8;
        this(n12, string2, n13, string3, attributionPoint$AttributionType, l10);
    }

    public static /* synthetic */ AttributionPoint copy$default(AttributionPoint attributionPoint, int n8, String object, int n9, String object2, AttributionPoint$AttributionType attributionPoint$AttributionType, long l8, int n10, Object object3) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            n8 = attributionPoint.id;
        }
        if ((n11 = n10 & 2) != 0) {
            object = attributionPoint.psId;
        }
        object3 = object;
        int n12 = n10 & 4;
        if (n12 != 0) {
            n9 = attributionPoint.failCount;
        }
        int n13 = n9;
        n12 = n10 & 8;
        if (n12 != 0) {
            object2 = attributionPoint.reportUrl;
        }
        String string2 = object2;
        n12 = n10 & 0x10;
        if (n12 != 0) {
            attributionPoint$AttributionType = attributionPoint.type;
        }
        AttributionPoint$AttributionType attributionPoint$AttributionType2 = attributionPoint$AttributionType;
        n12 = n10 & 0x20;
        if (n12 != 0) {
            l8 = attributionPoint.updateTimestamp;
        }
        object = attributionPoint;
        n9 = n8;
        object2 = object3;
        return attributionPoint.copy(n8, (String)object3, n13, string2, attributionPoint$AttributionType2, l8);
    }

    public final int component1() {
        return this.id;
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

    public final AttributionPoint$AttributionType component5() {
        return this.type;
    }

    public final long component6() {
        return this.updateTimestamp;
    }

    public final AttributionPoint copy(int n8, String string2, int n9, String string3, AttributionPoint$AttributionType attributionPoint$AttributionType, long l8) {
        Intrinsics.h(string2, "psId");
        Intrinsics.h(string3, "reportUrl");
        Intrinsics.h((Object)attributionPoint$AttributionType, "type");
        AttributionPoint attributionPoint = new AttributionPoint(n8, string2, n9, string3, attributionPoint$AttributionType, l8);
        return attributionPoint;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof AttributionPoint;
        if (n8 == 0) {
            return false;
        }
        object = (AttributionPoint)object;
        n8 = this.id;
        int n9 = ((AttributionPoint)object).id;
        if (n8 != n9) {
            return false;
        }
        Object object2 = this.psId;
        Object object3 = ((AttributionPoint)object).psId;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        n8 = this.failCount;
        n9 = ((AttributionPoint)object).failCount;
        if (n8 != n9) {
            return false;
        }
        object2 = this.reportUrl;
        object3 = ((AttributionPoint)object).reportUrl;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.type;
        object3 = ((AttributionPoint)object).type;
        if (object2 != object3) {
            return false;
        }
        long l8 = this.updateTimestamp;
        long l9 = ((AttributionPoint)object).updateTimestamp;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 != false) {
            return false;
        }
        return bl;
    }

    public final int getFailCount() {
        return this.failCount;
    }

    public final int getId() {
        return this.id;
    }

    public final String getPsId() {
        return this.psId;
    }

    public final String getReportUrl() {
        return this.reportUrl;
    }

    public final AttributionPoint$AttributionType getType() {
        return this.type;
    }

    public final long getUpdateTimestamp() {
        return this.updateTimestamp;
    }

    public int hashCode() {
        int n8 = this.id * 31;
        int n9 = this.psId.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.failCount;
        n8 = (n8 + n9) * 31;
        n9 = this.reportUrl.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = ((Object)((Object)this.type)).hashCode();
        n8 = (n8 + n9) * 31;
        n9 = s.a(this.updateTimestamp);
        return n8 + n9;
    }

    public final void setFailCount(int n8) {
        this.failCount = n8;
    }

    public final void setUpdateTimestamp(long l8) {
        this.updateTimestamp = l8;
    }

    public String toString() {
        int n8 = this.id;
        String string2 = this.psId;
        int n9 = this.failCount;
        String string3 = this.reportUrl;
        AttributionPoint$AttributionType attributionPoint$AttributionType = this.type;
        long l8 = this.updateTimestamp;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AttributionPoint(id=");
        stringBuilder.append(n8);
        stringBuilder.append(", psId=");
        stringBuilder.append(string2);
        stringBuilder.append(", failCount=");
        stringBuilder.append(n9);
        stringBuilder.append(", reportUrl=");
        stringBuilder.append(string3);
        stringBuilder.append(", type=");
        stringBuilder.append((Object)attributionPoint$AttributionType);
        stringBuilder.append(", updateTimestamp=");
        stringBuilder.append(l8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        n8 = this.id;
        parcel.writeInt(n8);
        String string2 = this.psId;
        parcel.writeString(string2);
        n8 = this.failCount;
        parcel.writeInt(n8);
        string2 = this.reportUrl;
        parcel.writeString(string2);
        string2 = this.type.name();
        parcel.writeString(string2);
        long l8 = this.updateTimestamp;
        parcel.writeLong(l8);
    }
}

