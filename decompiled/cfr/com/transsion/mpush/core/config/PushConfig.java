/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.config;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import com.transsion.mpush.core.config.PushConfig$Creator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class PushConfig
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private Boolean brightScreen;
    private boolean enable;
    private String endTime;
    private Boolean floatingWindow;
    private String pushGap;
    private Boolean ring;
    private Boolean shock;
    private String startTime;
    private Boolean unlock;

    static {
        PushConfig$Creator pushConfig$Creator = new PushConfig$Creator();
        CREATOR = pushConfig$Creator;
    }

    public PushConfig() {
        this(false, null, null, null, null, null, null, null, null, 511, null);
    }

    public PushConfig(boolean bl, String string2, String string3, String string4, Boolean bl2, Boolean bl3, Boolean bl4, Boolean bl5, Boolean bl6) {
        this.enable = bl;
        this.startTime = string2;
        this.endTime = string3;
        this.pushGap = string4;
        this.brightScreen = bl2;
        this.unlock = bl3;
        this.floatingWindow = bl4;
        this.ring = bl5;
        this.shock = bl6;
    }

    public /* synthetic */ PushConfig(boolean bl, String string2, String string3, String string4, Boolean object, Boolean bl2, Boolean bl3, Boolean bl4, Boolean bl5, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        Boolean bl6;
        Boolean bl7;
        Boolean bl8;
        Boolean bl9;
        int n9 = n8;
        int n10 = n8 & 1;
        n10 = n10 != 0 ? 1 : (int)(bl ? 1 : 0);
        int n11 = n9 & 2;
        String string5 = n11 != 0 ? "8" : string2;
        int n12 = n9 & 4;
        String string6 = n12 != 0 ? "22" : string3;
        int n13 = n9 & 8;
        String string7 = n13 != 0 ? "2" : string4;
        int n14 = n9 & 0x10;
        Boolean bl10 = null;
        if (n14 != 0) {
            n14 = 0;
            bl9 = null;
        } else {
            bl9 = object;
        }
        int n15 = n9 & 0x20;
        if (n15 != 0) {
            n15 = 0;
            bl8 = null;
        } else {
            bl8 = bl2;
        }
        int n16 = n9 & 0x40;
        if (n16 != 0) {
            n16 = 0;
            bl7 = null;
        } else {
            bl7 = bl3;
        }
        int n17 = n9 & 0x80;
        if (n17 != 0) {
            n17 = 0;
            bl6 = null;
        } else {
            bl6 = bl4;
        }
        if ((n9 &= 0x100) == 0) {
            bl10 = bl5;
        }
        string3 = string5;
        string4 = string6;
        object = string7;
        bl2 = bl9;
        bl3 = bl8;
        bl4 = bl7;
        bl5 = bl6;
        this(n10 != 0, string5, string6, string7, bl9, bl8, bl7, bl6, bl10);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ PushConfig copy$default(PushConfig pushConfig, boolean bl, String string2, String string3, String string4, Boolean bl2, Boolean bl3, Boolean bl4, Boolean bl5, Boolean bl6, int n8, Object object) {
        Boolean bl7;
        Boolean bl8;
        Boolean bl9;
        Boolean bl10;
        Boolean bl11;
        String string5;
        String string6;
        String string7;
        void var10_11;
        PushConfig pushConfig2 = pushConfig;
        int n9 = var10_11;
        int n10 = var10_11 & 1;
        n10 = n10 != 0 ? (int)(pushConfig.enable ? 1 : 0) : (int)(bl ? 1 : 0);
        int n11 = n9 & 2;
        String string8 = n11 != 0 ? pushConfig2.startTime : string7;
        int n12 = n9 & 4;
        String string9 = n12 != 0 ? pushConfig2.endTime : string6;
        int n13 = n9 & 8;
        String string10 = n13 != 0 ? pushConfig2.pushGap : string5;
        int n14 = n9 & 0x10;
        Boolean bl12 = n14 != 0 ? pushConfig2.brightScreen : bl11;
        int n15 = n9 & 0x20;
        Boolean bl13 = n15 != 0 ? pushConfig2.unlock : bl10;
        int n16 = n9 & 0x40;
        Boolean bl14 = n16 != 0 ? pushConfig2.floatingWindow : bl9;
        int n17 = n9 & 0x80;
        Boolean bl15 = n17 != 0 ? pushConfig2.ring : bl8;
        Boolean bl16 = (n9 &= 0x100) != 0 ? pushConfig2.shock : bl7;
        int n18 = n10;
        string7 = string8;
        string6 = string9;
        string5 = string10;
        bl11 = bl12;
        bl10 = bl13;
        bl9 = bl14;
        bl8 = bl15;
        bl7 = bl16;
        return pushConfig.copy(n10 != 0, string8, string9, string10, bl12, bl13, bl14, bl15, bl16);
    }

    public final boolean component1() {
        return this.enable;
    }

    public final String component2() {
        return this.startTime;
    }

    public final String component3() {
        return this.endTime;
    }

    public final String component4() {
        return this.pushGap;
    }

    public final Boolean component5() {
        return this.brightScreen;
    }

    public final Boolean component6() {
        return this.unlock;
    }

    public final Boolean component7() {
        return this.floatingWindow;
    }

    public final Boolean component8() {
        return this.ring;
    }

    public final Boolean component9() {
        return this.shock;
    }

    public final PushConfig copy(boolean bl, String string2, String string3, String string4, Boolean bl2, Boolean bl3, Boolean bl4, Boolean bl5, Boolean bl6) {
        PushConfig pushConfig = new PushConfig(bl, string2, string3, string4, bl2, bl3, bl4, bl5, bl6);
        return pushConfig;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof PushConfig;
        if (!bl2) {
            return false;
        }
        object = (PushConfig)object;
        bl2 = this.enable;
        boolean bl3 = ((PushConfig)object).enable;
        if (bl2 != bl3) {
            return false;
        }
        Object object2 = this.startTime;
        Object object3 = ((PushConfig)object).startTime;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.endTime;
        object3 = ((PushConfig)object).endTime;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.pushGap;
        object3 = ((PushConfig)object).pushGap;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.brightScreen;
        object3 = ((PushConfig)object).brightScreen;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.unlock;
        object3 = ((PushConfig)object).unlock;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.floatingWindow;
        object3 = ((PushConfig)object).floatingWindow;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.ring;
        object3 = ((PushConfig)object).ring;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.shock;
        object = ((PushConfig)object).shock;
        boolean bl4 = Intrinsics.c(object2, object);
        if (!bl4) {
            return false;
        }
        return bl;
    }

    public final Boolean getBrightScreen() {
        return this.brightScreen;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final String getEndTime() {
        return this.endTime;
    }

    public final Boolean getFloatingWindow() {
        return this.floatingWindow;
    }

    public final String getPushGap() {
        return this.pushGap;
    }

    public final Boolean getRing() {
        return this.ring;
    }

    public final Boolean getShock() {
        return this.shock;
    }

    public final String getStartTime() {
        return this.startTime;
    }

    public final Boolean getUnlock() {
        return this.unlock;
    }

    public int hashCode() {
        int n8;
        int n9 = e.a(this.enable) * 31;
        Object object = this.startTime;
        int n10 = 0;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.endTime;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.pushGap;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.brightScreen;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.unlock;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.floatingWindow;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.ring;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.shock;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public final void setBrightScreen(Boolean bl) {
        this.brightScreen = bl;
    }

    public final void setEnable(boolean bl) {
        this.enable = bl;
    }

    public final void setEndTime(String string2) {
        this.endTime = string2;
    }

    public final void setFloatingWindow(Boolean bl) {
        this.floatingWindow = bl;
    }

    public final void setPushGap(String string2) {
        this.pushGap = string2;
    }

    public final void setRing(Boolean bl) {
        this.ring = bl;
    }

    public final void setShock(Boolean bl) {
        this.shock = bl;
    }

    public final void setStartTime(String string2) {
        this.startTime = string2;
    }

    public final void setUnlock(Boolean bl) {
        this.unlock = bl;
    }

    public String toString() {
        boolean bl = this.enable;
        String string2 = this.startTime;
        String string3 = this.endTime;
        String string4 = this.pushGap;
        Boolean bl2 = this.brightScreen;
        Boolean bl3 = this.unlock;
        Boolean bl4 = this.floatingWindow;
        Boolean bl5 = this.ring;
        Boolean bl6 = this.shock;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PushConfig(enable=");
        stringBuilder.append(bl);
        stringBuilder.append(", startTime=");
        stringBuilder.append(string2);
        stringBuilder.append(", endTime=");
        stringBuilder.append(string3);
        stringBuilder.append(", pushGap=");
        stringBuilder.append(string4);
        stringBuilder.append(", brightScreen=");
        stringBuilder.append(bl2);
        stringBuilder.append(", unlock=");
        stringBuilder.append(bl3);
        stringBuilder.append(", floatingWindow=");
        stringBuilder.append(bl4);
        stringBuilder.append(", ring=");
        stringBuilder.append(bl5);
        stringBuilder.append(", shock=");
        stringBuilder.append(bl6);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        n8 = this.enable ? 1 : 0;
        parcel.writeInt(n8);
        Object object = this.startTime;
        parcel.writeString((String)object);
        object = this.endTime;
        parcel.writeString((String)object);
        object = this.pushGap;
        parcel.writeString((String)object);
        object = this.brightScreen;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = ((Boolean)object).booleanValue() ? 1 : 0;
            parcel.writeInt(n8);
        }
        object = this.unlock;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = ((Boolean)object).booleanValue() ? 1 : 0;
            parcel.writeInt(n8);
        }
        object = this.floatingWindow;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = ((Boolean)object).booleanValue() ? 1 : 0;
            parcel.writeInt(n8);
        }
        object = this.ring;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = ((Boolean)object).booleanValue() ? 1 : 0;
            parcel.writeInt(n8);
        }
        object = this.shock;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = ((Boolean)object).booleanValue() ? 1 : 0;
            parcel.writeInt(n8);
        }
    }
}

