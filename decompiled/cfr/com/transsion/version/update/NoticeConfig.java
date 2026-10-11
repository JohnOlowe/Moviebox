/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.version.update;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.version.update.NoticeConfig$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class NoticeConfig
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final float notifyInterval;
    private final int notifyTimes;
    private final String silentPolicy;
    private final String updateDesc;
    private final String updateTitle;
    private final int updateVersionCode;
    private final String updateVersionName;

    static {
        NoticeConfig$a noticeConfig$a = new NoticeConfig$a();
        CREATOR = noticeConfig$a;
    }

    public NoticeConfig(int n8, float f9, String string2, String string3, String string4, int n9, String string5) {
        Intrinsics.h(string2, "silentPolicy");
        Intrinsics.h(string3, "updateDesc");
        Intrinsics.h(string4, "updateTitle");
        Intrinsics.h(string5, "updateVersionName");
        this.notifyTimes = n8;
        this.notifyInterval = f9;
        this.silentPolicy = string2;
        this.updateDesc = string3;
        this.updateTitle = string4;
        this.updateVersionCode = n9;
        this.updateVersionName = string5;
    }

    public /* synthetic */ NoticeConfig(int n8, float f9, String string2, String string3, String string4, int n9, String string5, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        int n11 = n10 & 1;
        int n12 = n11 != 0 ? (n11 = 3) : n8;
        this(n12, f9, string2, string3, string4, n9, string5);
    }

    public static /* synthetic */ NoticeConfig copy$default(NoticeConfig noticeConfig, int n8, float f9, String string2, String string3, String string4, int n9, String string5, int n10, Object object) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            n8 = noticeConfig.notifyTimes;
        }
        if ((n11 = n10 & 2) != 0) {
            f9 = noticeConfig.notifyInterval;
        }
        float f10 = f9;
        int n12 = n10 & 4;
        if (n12 != 0) {
            string2 = noticeConfig.silentPolicy;
        }
        String string6 = string2;
        n12 = n10 & 8;
        if (n12 != 0) {
            string3 = noticeConfig.updateDesc;
        }
        String string7 = string3;
        n12 = n10 & 0x10;
        if (n12 != 0) {
            string4 = noticeConfig.updateTitle;
        }
        String string8 = string4;
        n12 = n10 & 0x20;
        if (n12 != 0) {
            n9 = noticeConfig.updateVersionCode;
        }
        int n13 = n9;
        n12 = n10 & 0x40;
        if (n12 != 0) {
            string5 = noticeConfig.updateVersionName;
        }
        String string9 = string5;
        string4 = string6;
        string5 = string8;
        n10 = n13;
        return noticeConfig.copy(n8, f10, string6, string7, string8, n13, string9);
    }

    public final int component1() {
        return this.notifyTimes;
    }

    public final float component2() {
        return this.notifyInterval;
    }

    public final String component3() {
        return this.silentPolicy;
    }

    public final String component4() {
        return this.updateDesc;
    }

    public final String component5() {
        return this.updateTitle;
    }

    public final int component6() {
        return this.updateVersionCode;
    }

    public final String component7() {
        return this.updateVersionName;
    }

    public final NoticeConfig copy(int n8, float f9, String string2, String string3, String string4, int n9, String string5) {
        Intrinsics.h(string2, "silentPolicy");
        Intrinsics.h(string3, "updateDesc");
        Intrinsics.h(string4, "updateTitle");
        Intrinsics.h(string5, "updateVersionName");
        NoticeConfig noticeConfig = new NoticeConfig(n8, f9, string2, string3, string4, n9, string5);
        return noticeConfig;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof NoticeConfig;
        if (n8 == 0) {
            return false;
        }
        object = (NoticeConfig)object;
        n8 = this.notifyTimes;
        int n9 = ((NoticeConfig)object).notifyTimes;
        if (n8 != n9) {
            return false;
        }
        float f9 = this.notifyInterval;
        float f10 = ((NoticeConfig)object).notifyInterval;
        n8 = Float.compare(f9, f10);
        if (n8 != 0) {
            return false;
        }
        String string2 = this.silentPolicy;
        String string3 = ((NoticeConfig)object).silentPolicy;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.updateDesc;
        string3 = ((NoticeConfig)object).updateDesc;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.updateTitle;
        string3 = ((NoticeConfig)object).updateTitle;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        n8 = this.updateVersionCode;
        n9 = ((NoticeConfig)object).updateVersionCode;
        if (n8 != n9) {
            return false;
        }
        string2 = this.updateVersionName;
        object = ((NoticeConfig)object).updateVersionName;
        boolean bl2 = Intrinsics.c(string2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final float getNotifyInterval() {
        return this.notifyInterval;
    }

    public final int getNotifyTimes() {
        return this.notifyTimes;
    }

    public final String getSilentPolicy() {
        return this.silentPolicy;
    }

    public final String getUpdateDesc() {
        return this.updateDesc;
    }

    public final String getUpdateTitle() {
        return this.updateTitle;
    }

    public final int getUpdateVersionCode() {
        return this.updateVersionCode;
    }

    public final String getUpdateVersionName() {
        return this.updateVersionName;
    }

    public int hashCode() {
        int n8 = this.notifyTimes * 31;
        int n9 = Float.floatToIntBits(this.notifyInterval);
        n8 = (n8 + n9) * 31;
        n9 = this.silentPolicy.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.updateDesc.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.updateTitle.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.updateVersionCode;
        n8 = (n8 + n9) * 31;
        n9 = this.updateVersionName.hashCode();
        return n8 + n9;
    }

    public String toString() {
        int n8 = this.notifyTimes;
        float f9 = this.notifyInterval;
        String string2 = this.silentPolicy;
        String string3 = this.updateDesc;
        String string4 = this.updateTitle;
        int n9 = this.updateVersionCode;
        String string5 = this.updateVersionName;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("NoticeConfig(notifyTimes=");
        stringBuilder.append(n8);
        stringBuilder.append(", notifyInterval=");
        stringBuilder.append(f9);
        stringBuilder.append(", silentPolicy=");
        stringBuilder.append(string2);
        stringBuilder.append(", updateDesc=");
        stringBuilder.append(string3);
        stringBuilder.append(", updateTitle=");
        stringBuilder.append(string4);
        stringBuilder.append(", updateVersionCode=");
        stringBuilder.append(n9);
        stringBuilder.append(", updateVersionName=");
        stringBuilder.append(string5);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        n8 = this.notifyTimes;
        parcel.writeInt(n8);
        float f9 = this.notifyInterval;
        parcel.writeFloat(f9);
        String string2 = this.silentPolicy;
        parcel.writeString(string2);
        string2 = this.updateDesc;
        parcel.writeString(string2);
        string2 = this.updateTitle;
        parcel.writeString(string2);
        n8 = this.updateVersionCode;
        parcel.writeInt(n8);
        string2 = this.updateVersionName;
        parcel.writeString(string2);
    }
}

