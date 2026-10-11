/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.db.scene;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.collection.s;
import com.transsion.ad.db.scene.AdSceneLimit$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class AdSceneLimit
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private int displayTimes;
    private String lastDisplayAdDate;
    private long lastDisplayAdTimestamp;
    private String sceneId;

    static {
        AdSceneLimit$a adSceneLimit$a = new AdSceneLimit$a();
        CREATOR = adSceneLimit$a;
    }

    public AdSceneLimit(String string2, String string3, long l8, int n8) {
        Intrinsics.h(string2, "sceneId");
        Intrinsics.h(string3, "lastDisplayAdDate");
        this.sceneId = string2;
        this.lastDisplayAdDate = string3;
        this.lastDisplayAdTimestamp = l8;
        this.displayTimes = n8;
    }

    public /* synthetic */ AdSceneLimit(String string2, String string3, long l8, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 4;
        if (n10 != 0) {
            l8 = 0L;
        }
        long l9 = l8;
        int n11 = n9 & 8;
        if (n11 != 0) {
            n8 = 0;
        }
        this(string2, string3, l9, n8);
    }

    public static /* synthetic */ AdSceneLimit copy$default(AdSceneLimit adSceneLimit, String string2, String object, long l8, int n8, int n9, Object object2) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            string2 = adSceneLimit.sceneId;
        }
        if ((n10 = n9 & 2) != 0) {
            object = adSceneLimit.lastDisplayAdDate;
        }
        object2 = object;
        int n11 = n9 & 4;
        if (n11 != 0) {
            l8 = adSceneLimit.lastDisplayAdTimestamp;
        }
        long l9 = l8;
        n11 = n9 & 8;
        if (n11 != 0) {
            n8 = adSceneLimit.displayTimes;
        }
        object = adSceneLimit;
        n10 = n8;
        return adSceneLimit.copy(string2, (String)object2, l9, n8);
    }

    public final String component1() {
        return this.sceneId;
    }

    public final String component2() {
        return this.lastDisplayAdDate;
    }

    public final long component3() {
        return this.lastDisplayAdTimestamp;
    }

    public final int component4() {
        return this.displayTimes;
    }

    public final AdSceneLimit copy(String string2, String string3, long l8, int n8) {
        Intrinsics.h(string2, "sceneId");
        Intrinsics.h(string3, "lastDisplayAdDate");
        AdSceneLimit adSceneLimit = new AdSceneLimit(string2, string3, l8, n8);
        return adSceneLimit;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof AdSceneLimit;
        if (n8 == 0) {
            return false;
        }
        object = (AdSceneLimit)object;
        String string2 = this.sceneId;
        String string3 = ((AdSceneLimit)object).sceneId;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.lastDisplayAdDate;
        string3 = ((AdSceneLimit)object).lastDisplayAdDate;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        long l8 = this.lastDisplayAdTimestamp;
        long l9 = ((AdSceneLimit)object).lastDisplayAdTimestamp;
        long l10 = l8 - l9;
        n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n8 != 0) {
            return false;
        }
        n8 = this.displayTimes;
        int n9 = ((AdSceneLimit)object).displayTimes;
        if (n8 != n9) {
            return false;
        }
        return bl;
    }

    public final int getDisplayTimes() {
        return this.displayTimes;
    }

    public final String getLastDisplayAdDate() {
        return this.lastDisplayAdDate;
    }

    public final long getLastDisplayAdTimestamp() {
        return this.lastDisplayAdTimestamp;
    }

    public final String getSceneId() {
        return this.sceneId;
    }

    public int hashCode() {
        int n8 = this.sceneId.hashCode() * 31;
        int n9 = this.lastDisplayAdDate.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = s.a(this.lastDisplayAdTimestamp);
        n8 = (n8 + n9) * 31;
        n9 = this.displayTimes;
        return n8 + n9;
    }

    public final void setDisplayTimes(int n8) {
        this.displayTimes = n8;
    }

    public final void setLastDisplayAdDate(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.lastDisplayAdDate = string2;
    }

    public final void setLastDisplayAdTimestamp(long l8) {
        this.lastDisplayAdTimestamp = l8;
    }

    public final void setSceneId(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.sceneId = string2;
    }

    public String toString() {
        String string2 = this.sceneId;
        String string3 = this.lastDisplayAdDate;
        long l8 = this.lastDisplayAdTimestamp;
        int n8 = this.displayTimes;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AdSceneLimit(sceneId=");
        stringBuilder.append(string2);
        stringBuilder.append(", lastDisplayAdDate=");
        stringBuilder.append(string3);
        stringBuilder.append(", lastDisplayAdTimestamp=");
        stringBuilder.append(l8);
        stringBuilder.append(", displayTimes=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.sceneId;
        parcel.writeString(string2);
        string2 = this.lastDisplayAdDate;
        parcel.writeString(string2);
        long l8 = this.lastDisplayAdTimestamp;
        parcel.writeLong(l8);
        n8 = this.displayTimes;
        parcel.writeInt(n8);
    }
}

