/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.notification;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.baselib.db.notification.MsgConfig$a;
import kotlin.jvm.internal.Intrinsics;

public final class MsgConfig
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private Boolean brightScreen;
    private Boolean enable;
    private String endTime;
    private Boolean floatingWindow;
    private String pushGap;
    private Boolean ring;
    private Boolean shock;
    private String startTime;
    private Boolean unlock;

    static {
        MsgConfig$a msgConfig$a = new MsgConfig$a();
        CREATOR = msgConfig$a;
    }

    public MsgConfig(Boolean bl, Boolean bl2, String string2, Boolean bl3, String string3, Boolean bl4, Boolean bl5, String string4, Boolean bl6) {
        this.brightScreen = bl;
        this.enable = bl2;
        this.endTime = string2;
        this.floatingWindow = bl3;
        this.pushGap = string3;
        this.ring = bl4;
        this.shock = bl5;
        this.startTime = string4;
        this.unlock = bl6;
    }

    public static /* synthetic */ MsgConfig copy$default(MsgConfig msgConfig, Boolean bl, Boolean bl2, String string2, Boolean bl3, String string3, Boolean bl4, Boolean bl5, String string4, Boolean bl6, int n8, Object object) {
        MsgConfig msgConfig2 = msgConfig;
        int n9 = n8;
        int n10 = n8 & 1;
        Boolean bl7 = n10 != 0 ? msgConfig.brightScreen : bl;
        int n11 = n9 & 2;
        Boolean bl8 = n11 != 0 ? msgConfig2.enable : bl2;
        int n12 = n9 & 4;
        String string5 = n12 != 0 ? msgConfig2.endTime : string2;
        int n13 = n9 & 8;
        Boolean bl9 = n13 != 0 ? msgConfig2.floatingWindow : bl3;
        int n14 = n9 & 0x10;
        String string6 = n14 != 0 ? msgConfig2.pushGap : string3;
        int n15 = n9 & 0x20;
        Boolean bl10 = n15 != 0 ? msgConfig2.ring : bl4;
        int n16 = n9 & 0x40;
        Boolean bl11 = n16 != 0 ? msgConfig2.shock : bl5;
        int n17 = n9 & 0x80;
        String string7 = n17 != 0 ? msgConfig2.startTime : string4;
        Boolean bl12 = (n9 &= 0x100) != 0 ? msgConfig2.unlock : bl6;
        bl = bl7;
        bl2 = bl8;
        string2 = string5;
        bl3 = bl9;
        string3 = string6;
        bl4 = bl10;
        bl5 = bl11;
        string4 = string7;
        bl6 = bl12;
        return msgConfig.copy(bl7, bl8, string5, bl9, string6, bl10, bl11, string7, bl12);
    }

    public final Boolean component1() {
        return this.brightScreen;
    }

    public final Boolean component2() {
        return this.enable;
    }

    public final String component3() {
        return this.endTime;
    }

    public final Boolean component4() {
        return this.floatingWindow;
    }

    public final String component5() {
        return this.pushGap;
    }

    public final Boolean component6() {
        return this.ring;
    }

    public final Boolean component7() {
        return this.shock;
    }

    public final String component8() {
        return this.startTime;
    }

    public final Boolean component9() {
        return this.unlock;
    }

    public final MsgConfig copy(Boolean bl, Boolean bl2, String string2, Boolean bl3, String string3, Boolean bl4, Boolean bl5, String string4, Boolean bl6) {
        MsgConfig msgConfig = new MsgConfig(bl, bl2, string2, bl3, string3, bl4, bl5, string4, bl6);
        return msgConfig;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof MsgConfig;
        if (!bl2) {
            return false;
        }
        object = (MsgConfig)object;
        Object object2 = this.brightScreen;
        Object object3 = ((MsgConfig)object).brightScreen;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.enable;
        object3 = ((MsgConfig)object).enable;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.endTime;
        object3 = ((MsgConfig)object).endTime;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.floatingWindow;
        object3 = ((MsgConfig)object).floatingWindow;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.pushGap;
        object3 = ((MsgConfig)object).pushGap;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.ring;
        object3 = ((MsgConfig)object).ring;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.shock;
        object3 = ((MsgConfig)object).shock;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.startTime;
        object3 = ((MsgConfig)object).startTime;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.unlock;
        object = ((MsgConfig)object).unlock;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Boolean getBrightScreen() {
        return this.brightScreen;
    }

    public final Boolean getEnable() {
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
        int n9;
        Boolean bl = this.brightScreen;
        int n10 = 0;
        if (bl == null) {
            n9 = 0;
            bl = null;
        } else {
            n9 = ((Object)bl).hashCode();
        }
        n9 *= 31;
        Object object = this.enable;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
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
        object = this.floatingWindow;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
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
        object = this.ring;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.shock;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.startTime;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.unlock;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public final void setBrightScreen(Boolean bl) {
        this.brightScreen = bl;
    }

    public final void setEnable(Boolean bl) {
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
        Boolean bl = this.brightScreen;
        Boolean bl2 = this.enable;
        String string2 = this.endTime;
        Boolean bl3 = this.floatingWindow;
        String string3 = this.pushGap;
        Boolean bl4 = this.ring;
        Boolean bl5 = this.shock;
        String string4 = this.startTime;
        Boolean bl6 = this.unlock;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MsgConfig(brightScreen=");
        stringBuilder.append(bl);
        stringBuilder.append(", enable=");
        stringBuilder.append(bl2);
        stringBuilder.append(", endTime=");
        stringBuilder.append(string2);
        stringBuilder.append(", floatingWindow=");
        stringBuilder.append(bl3);
        stringBuilder.append(", pushGap=");
        stringBuilder.append(string3);
        stringBuilder.append(", ring=");
        stringBuilder.append(bl4);
        stringBuilder.append(", shock=");
        stringBuilder.append(bl5);
        stringBuilder.append(", startTime=");
        stringBuilder.append(string4);
        stringBuilder.append(", unlock=");
        stringBuilder.append(bl6);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.brightScreen;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = ((Boolean)object).booleanValue() ? 1 : 0;
            parcel.writeInt(n8);
        }
        object = this.enable;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = ((Boolean)object).booleanValue() ? 1 : 0;
            parcel.writeInt(n8);
        }
        object = this.endTime;
        parcel.writeString((String)object);
        object = this.floatingWindow;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = ((Boolean)object).booleanValue() ? 1 : 0;
            parcel.writeInt(n8);
        }
        object = this.pushGap;
        parcel.writeString((String)object);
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
        object = this.startTime;
        parcel.writeString((String)object);
        object = this.unlock;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = ((Boolean)object).booleanValue() ? 1 : 0;
            parcel.writeInt(n8);
        }
    }
}

