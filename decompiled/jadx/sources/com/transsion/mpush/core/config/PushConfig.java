package com.transsion.mpush.core.config;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.compose.foundation.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b.\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Bq\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001cJ\u0010\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001cJ\u0010\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001cJ\u0010\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001cJ\u0010\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001cJx\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00102J\u0006\u00103\u001a\u000204J\u0013\u00105\u001a\u00020\u00032\b\u00106\u001a\u0004\u0018\u000107HÖ\u0003J\t\u00108\u001a\u000204HÖ\u0001J\t\u00109\u001a\u00020\u0005HÖ\u0001J\u0016\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u000204R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R\u001e\u0010\b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001e\u0010\t\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001eR\u001e\u0010\n\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b\"\u0010\u001c\"\u0004\b#\u0010\u001eR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b$\u0010\u001c\"\u0004\b%\u0010\u001eR\u001e\u0010\f\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b&\u0010\u001c\"\u0004\b'\u0010\u001e¨\u0006?"}, d2 = {"Lcom/transsion/mpush/core/config/PushConfig;", "Landroid/os/Parcelable;", "enable", "", "startTime", "", "endTime", "pushGap", "brightScreen", "unlock", "floatingWindow", "ring", "shock", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getEnable", "()Z", "setEnable", "(Z)V", "getStartTime", "()Ljava/lang/String;", "setStartTime", "(Ljava/lang/String;)V", "getEndTime", "setEndTime", "getPushGap", "setPushGap", "getBrightScreen", "()Ljava/lang/Boolean;", "setBrightScreen", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getUnlock", "setUnlock", "getFloatingWindow", "setFloatingWindow", "getRing", "setRing", "getShock", "setShock", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/transsion/mpush/core/config/PushConfig;", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "MBPush_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class PushConfig implements Parcelable {
    public static final Parcelable.Creator<PushConfig> CREATOR = new Creator();
    private Boolean brightScreen;
    private boolean enable;
    private String endTime;
    private Boolean floatingWindow;
    private String pushGap;
    private Boolean ring;
    private Boolean shock;
    private String startTime;
    private Boolean unlock;

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class Creator implements Parcelable.Creator<PushConfig> {
        public final PushConfig createFromParcel(Parcel parcel) {
            Boolean bool;
            Boolean bool2;
            Boolean bool3;
            Boolean bool4;
            Boolean bool5;
            Intrinsics.h(parcel, "parcel");
            boolean z10 = false;
            boolean z11 = parcel.readInt() != 0;
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            if (parcel.readInt() == 0) {
                bool = null;
            } else {
                bool = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                bool2 = null;
            } else {
                bool2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                bool3 = null;
            } else {
                bool3 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                bool4 = null;
            } else {
                bool4 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                bool5 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z10 = true;
                }
                bool5 = Boolean.valueOf(z10);
            }
            return new PushConfig(z11, readString, readString2, readString3, bool, bool2, bool3, bool4, bool5);
        }

        public final PushConfig[] newArray(int i11) {
            return new PushConfig[i11];
        }
    }

    public PushConfig() {
        this(false, (String) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, 511, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ PushConfig copy$default(PushConfig pushConfig, boolean z10, String str, String str2, String str3, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, int i11, Object obj) {
        boolean z11;
        String str4;
        String str5;
        String str6;
        Boolean bool6;
        Boolean bool7;
        Boolean bool8;
        Boolean bool9;
        Boolean bool10;
        PushConfig pushConfig2 = pushConfig;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            z11 = pushConfig2.enable;
        } else {
            z11 = z10;
        }
        if ((i12 & 2) != 0) {
            str4 = pushConfig2.startTime;
        } else {
            str4 = str;
        }
        if ((i12 & 4) != 0) {
            str5 = pushConfig2.endTime;
        } else {
            str5 = str2;
        }
        if ((i12 & 8) != 0) {
            str6 = pushConfig2.pushGap;
        } else {
            str6 = str3;
        }
        if ((i12 & 16) != 0) {
            bool6 = pushConfig2.brightScreen;
        } else {
            bool6 = bool;
        }
        if ((i12 & 32) != 0) {
            bool7 = pushConfig2.unlock;
        } else {
            bool7 = bool2;
        }
        if ((i12 & 64) != 0) {
            bool8 = pushConfig2.floatingWindow;
        } else {
            bool8 = bool3;
        }
        if ((i12 & 128) != 0) {
            bool9 = pushConfig2.ring;
        } else {
            bool9 = bool4;
        }
        if ((i12 & 256) != 0) {
            bool10 = pushConfig2.shock;
        } else {
            bool10 = bool5;
        }
        return pushConfig.copy(z11, str4, str5, str6, bool6, bool7, bool8, bool9, bool10);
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

    public final PushConfig copy(boolean z10, String str, String str2, String str3, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5) {
        return new PushConfig(z10, str, str2, str3, bool, bool2, bool3, bool4, bool5);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PushConfig)) {
            return false;
        }
        PushConfig pushConfig = (PushConfig) obj;
        if (this.enable == pushConfig.enable && Intrinsics.c(this.startTime, pushConfig.startTime) && Intrinsics.c(this.endTime, pushConfig.endTime) && Intrinsics.c(this.pushGap, pushConfig.pushGap) && Intrinsics.c(this.brightScreen, pushConfig.brightScreen) && Intrinsics.c(this.unlock, pushConfig.unlock) && Intrinsics.c(this.floatingWindow, pushConfig.floatingWindow) && Intrinsics.c(this.ring, pushConfig.ring) && Intrinsics.c(this.shock, pushConfig.shock)) {
            return true;
        }
        return false;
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
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int a11 = e.a(this.enable) * 31;
        String str = this.startTime;
        int i18 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i19 = (a11 + i11) * 31;
        String str2 = this.endTime;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i20 = (i19 + i12) * 31;
        String str3 = this.pushGap;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i21 = (i20 + i13) * 31;
        Boolean bool = this.brightScreen;
        if (bool == null) {
            i14 = 0;
        } else {
            i14 = bool.hashCode();
        }
        int i22 = (i21 + i14) * 31;
        Boolean bool2 = this.unlock;
        if (bool2 == null) {
            i15 = 0;
        } else {
            i15 = bool2.hashCode();
        }
        int i23 = (i22 + i15) * 31;
        Boolean bool3 = this.floatingWindow;
        if (bool3 == null) {
            i16 = 0;
        } else {
            i16 = bool3.hashCode();
        }
        int i24 = (i23 + i16) * 31;
        Boolean bool4 = this.ring;
        if (bool4 == null) {
            i17 = 0;
        } else {
            i17 = bool4.hashCode();
        }
        int i25 = (i24 + i17) * 31;
        Boolean bool5 = this.shock;
        if (bool5 != null) {
            i18 = bool5.hashCode();
        }
        return i25 + i18;
    }

    public final void setBrightScreen(Boolean bool) {
        this.brightScreen = bool;
    }

    public final void setEnable(boolean z10) {
        this.enable = z10;
    }

    public final void setEndTime(String str) {
        this.endTime = str;
    }

    public final void setFloatingWindow(Boolean bool) {
        this.floatingWindow = bool;
    }

    public final void setPushGap(String str) {
        this.pushGap = str;
    }

    public final void setRing(Boolean bool) {
        this.ring = bool;
    }

    public final void setShock(Boolean bool) {
        this.shock = bool;
    }

    public final void setStartTime(String str) {
        this.startTime = str;
    }

    public final void setUnlock(Boolean bool) {
        this.unlock = bool;
    }

    public String toString() {
        boolean z10 = this.enable;
        String str = this.startTime;
        String str2 = this.endTime;
        String str3 = this.pushGap;
        Boolean bool = this.brightScreen;
        Boolean bool2 = this.unlock;
        Boolean bool3 = this.floatingWindow;
        Boolean bool4 = this.ring;
        Boolean bool5 = this.shock;
        return "PushConfig(enable=" + z10 + ", startTime=" + str + ", endTime=" + str2 + ", pushGap=" + str3 + ", brightScreen=" + bool + ", unlock=" + bool2 + ", floatingWindow=" + bool3 + ", ring=" + bool4 + ", shock=" + bool5 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeInt(this.enable ? 1 : 0);
        parcel.writeString(this.startTime);
        parcel.writeString(this.endTime);
        parcel.writeString(this.pushGap);
        Boolean bool = this.brightScreen;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.unlock;
        if (bool2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.floatingWindow;
        if (bool3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Boolean bool4 = this.ring;
        if (bool4 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool4.booleanValue() ? 1 : 0);
        }
        Boolean bool5 = this.shock;
        if (bool5 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(bool5.booleanValue() ? 1 : 0);
    }

    public PushConfig(boolean z10, String str, String str2, String str3, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5) {
        this.enable = z10;
        this.startTime = str;
        this.endTime = str2;
        this.pushGap = str3;
        this.brightScreen = bool;
        this.unlock = bool2;
        this.floatingWindow = bool3;
        this.ring = bool4;
        this.shock = bool5;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ PushConfig(boolean r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.Boolean r15, java.lang.Boolean r16, java.lang.Boolean r17, java.lang.Boolean r18, java.lang.Boolean r19, int r20, kotlin.jvm.internal.DefaultConstructorMarker r21) {
        /*
            r10 = this;
            r0 = r20
            r1 = r0 & 1
            if (r1 == 0) goto L_0x0008
            r1 = 1
            goto L_0x0009
        L_0x0008:
            r1 = r11
        L_0x0009:
            r2 = r0 & 2
            if (r2 == 0) goto L_0x0010
            java.lang.String r2 = "8"
            goto L_0x0011
        L_0x0010:
            r2 = r12
        L_0x0011:
            r3 = r0 & 4
            if (r3 == 0) goto L_0x0018
            java.lang.String r3 = "22"
            goto L_0x0019
        L_0x0018:
            r3 = r13
        L_0x0019:
            r4 = r0 & 8
            if (r4 == 0) goto L_0x0020
            java.lang.String r4 = "2"
            goto L_0x0021
        L_0x0020:
            r4 = r14
        L_0x0021:
            r5 = r0 & 16
            r6 = 0
            if (r5 == 0) goto L_0x0028
            r5 = r6
            goto L_0x0029
        L_0x0028:
            r5 = r15
        L_0x0029:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002f
            r7 = r6
            goto L_0x0031
        L_0x002f:
            r7 = r16
        L_0x0031:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0037
            r8 = r6
            goto L_0x0039
        L_0x0037:
            r8 = r17
        L_0x0039:
            r9 = r0 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L_0x003f
            r9 = r6
            goto L_0x0041
        L_0x003f:
            r9 = r18
        L_0x0041:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x0046
            goto L_0x0048
        L_0x0046:
            r6 = r19
        L_0x0048:
            r11 = r10
            r12 = r1
            r13 = r2
            r14 = r3
            r15 = r4
            r16 = r5
            r17 = r7
            r18 = r8
            r19 = r9
            r20 = r6
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.mpush.core.config.PushConfig.<init>(boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.Boolean, java.lang.Boolean, java.lang.Boolean, java.lang.Boolean, java.lang.Boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
