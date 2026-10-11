/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.config;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import com.transsion.mpush.core.config.PermanentConfig$Creator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class PermanentConfig
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private boolean enable;
    private int interval;
    private String startTime;
    private String title;

    static {
        PermanentConfig$Creator permanentConfig$Creator = new PermanentConfig$Creator();
        CREATOR = permanentConfig$Creator;
    }

    public PermanentConfig(boolean bl, String string2, int n8, String string3) {
        this.enable = bl;
        this.startTime = string2;
        this.interval = n8;
        this.title = string3;
    }

    public /* synthetic */ PermanentConfig(boolean bl, String string2, int n8, String string3, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            bl = true;
        }
        if ((n10 = n9 & 4) != 0) {
            n8 = 0;
        }
        if ((n9 &= 8) != 0) {
            string3 = null;
        }
        this(bl, string2, n8, string3);
    }

    public static /* synthetic */ PermanentConfig copy$default(PermanentConfig permanentConfig, boolean bl, String string2, int n8, String string3, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            bl = permanentConfig.enable;
        }
        if ((n10 = n9 & 2) != 0) {
            string2 = permanentConfig.startTime;
        }
        if ((n10 = n9 & 4) != 0) {
            n8 = permanentConfig.interval;
        }
        if ((n9 &= 8) != 0) {
            string3 = permanentConfig.title;
        }
        return permanentConfig.copy(bl, string2, n8, string3);
    }

    public final boolean component1() {
        return this.enable;
    }

    public final String component2() {
        return this.startTime;
    }

    public final int component3() {
        return this.interval;
    }

    public final String component4() {
        return this.title;
    }

    public final PermanentConfig copy(boolean bl, String string2, int n8, String string3) {
        PermanentConfig permanentConfig = new PermanentConfig(bl, string2, n8, string3);
        return permanentConfig;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof PermanentConfig;
        if (n8 == 0) {
            return false;
        }
        object = (PermanentConfig)object;
        n8 = this.enable;
        int n9 = ((PermanentConfig)object).enable;
        if (n8 != n9) {
            return false;
        }
        String string2 = this.startTime;
        String string3 = ((PermanentConfig)object).startTime;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.interval;
        n9 = ((PermanentConfig)object).interval;
        if (n8 != n9) {
            return false;
        }
        string2 = this.title;
        object = ((PermanentConfig)object).title;
        boolean bl2 = Intrinsics.c(string2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getInterval() {
        return this.interval;
    }

    public final String getStartTime() {
        return this.startTime;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int n8;
        int n9 = e.a(this.enable) * 31;
        String string2 = this.startTime;
        int n10 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n9 = (n9 + n8) * 31;
        n8 = this.interval;
        n9 = (n9 + n8) * 31;
        string2 = this.title;
        if (string2 != null) {
            n10 = string2.hashCode();
        }
        return n9 + n10;
    }

    public final void setEnable(boolean bl) {
        this.enable = bl;
    }

    public final void setInterval(int n8) {
        this.interval = n8;
    }

    public final void setStartTime(String string2) {
        this.startTime = string2;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public String toString() {
        boolean bl = this.enable;
        String string2 = this.startTime;
        int n8 = this.interval;
        String string3 = this.title;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PermanentConfig(enable=");
        stringBuilder.append(bl);
        stringBuilder.append(", startTime=");
        stringBuilder.append(string2);
        stringBuilder.append(", interval=");
        stringBuilder.append(n8);
        stringBuilder.append(", title=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        n8 = this.enable ? 1 : 0;
        parcel.writeInt(n8);
        String string2 = this.startTime;
        parcel.writeString(string2);
        n8 = this.interval;
        parcel.writeInt(n8);
        string2 = this.title;
        parcel.writeString(string2);
    }
}

