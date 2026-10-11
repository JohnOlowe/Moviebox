package com.transsion.baselib.db.notification;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b+\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Ba\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010(\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010*\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010-\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010Jz\u0010/\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00100J\u0006\u00101\u001a\u000202J\u0013\u00103\u001a\u00020\u00032\b\u00104\u001a\u0004\u0018\u000105HÖ\u0003J\t\u00106\u001a\u000202HÖ\u0001J\t\u00107\u001a\u00020\u0006HÖ\u0001J\u0016\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u000202R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b\u001d\u0010\u0019R\u001e\u0010\t\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u001e\u0010\u0010\"\u0004\b\u001f\u0010\u0012R\u001e\u0010\n\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b \u0010\u0010\"\u0004\b!\u0010\u0012R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0017\"\u0004\b#\u0010\u0019R\u001e\u0010\f\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b$\u0010\u0010\"\u0004\b%\u0010\u0012¨\u0006="}, d2 = {"Lcom/transsion/baselib/db/notification/MsgConfig;", "Landroid/os/Parcelable;", "brightScreen", "", "enable", "endTime", "", "floatingWindow", "pushGap", "ring", "shock", "startTime", "unlock", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;)V", "getBrightScreen", "()Ljava/lang/Boolean;", "setBrightScreen", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getEnable", "setEnable", "getEndTime", "()Ljava/lang/String;", "setEndTime", "(Ljava/lang/String;)V", "getFloatingWindow", "setFloatingWindow", "getPushGap", "setPushGap", "getRing", "setRing", "getShock", "setShock", "getStartTime", "setStartTime", "getUnlock", "setUnlock", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/transsion/baselib/db/notification/MsgConfig;", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "BaseLib_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class MsgConfig implements Parcelable {
    public static final Parcelable.Creator<MsgConfig> CREATOR = new a();
    private Boolean brightScreen;
    private Boolean enable;
    private String endTime;
    private Boolean floatingWindow;
    private String pushGap;
    private Boolean ring;
    private Boolean shock;
    private String startTime;
    private Boolean unlock;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final MsgConfig createFromParcel(Parcel parcel) {
            Boolean bool;
            Boolean bool2;
            Boolean bool3;
            Boolean bool4;
            Boolean bool5;
            Boolean bool6;
            boolean z10;
            boolean z11;
            boolean z12;
            boolean z13;
            boolean z14;
            Intrinsics.h(parcel, "parcel");
            boolean z15 = false;
            if (parcel.readInt() == 0) {
                bool = null;
            } else {
                if (parcel.readInt() != 0) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                bool = Boolean.valueOf(z14);
            }
            if (parcel.readInt() == 0) {
                bool2 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                bool2 = Boolean.valueOf(z13);
            }
            String readString = parcel.readString();
            if (parcel.readInt() == 0) {
                bool3 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                bool3 = Boolean.valueOf(z12);
            }
            String readString2 = parcel.readString();
            if (parcel.readInt() == 0) {
                bool4 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                bool4 = Boolean.valueOf(z11);
            }
            if (parcel.readInt() == 0) {
                bool5 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                bool5 = Boolean.valueOf(z10);
            }
            String readString3 = parcel.readString();
            if (parcel.readInt() == 0) {
                bool6 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z15 = true;
                }
                bool6 = Boolean.valueOf(z15);
            }
            return new MsgConfig(bool, bool2, readString, bool3, readString2, bool4, bool5, readString3, bool6);
        }

        /* renamed from: b */
        public final MsgConfig[] newArray(int i11) {
            return new MsgConfig[i11];
        }
    }

    public MsgConfig(Boolean bool, Boolean bool2, String str, Boolean bool3, String str2, Boolean bool4, Boolean bool5, String str3, Boolean bool6) {
        this.brightScreen = bool;
        this.enable = bool2;
        this.endTime = str;
        this.floatingWindow = bool3;
        this.pushGap = str2;
        this.ring = bool4;
        this.shock = bool5;
        this.startTime = str3;
        this.unlock = bool6;
    }

    public static /* synthetic */ MsgConfig copy$default(MsgConfig msgConfig, Boolean bool, Boolean bool2, String str, Boolean bool3, String str2, Boolean bool4, Boolean bool5, String str3, Boolean bool6, int i11, Object obj) {
        Boolean bool7;
        Boolean bool8;
        String str4;
        Boolean bool9;
        String str5;
        Boolean bool10;
        Boolean bool11;
        String str6;
        Boolean bool12;
        MsgConfig msgConfig2 = msgConfig;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            bool7 = msgConfig2.brightScreen;
        } else {
            bool7 = bool;
        }
        if ((i12 & 2) != 0) {
            bool8 = msgConfig2.enable;
        } else {
            bool8 = bool2;
        }
        if ((i12 & 4) != 0) {
            str4 = msgConfig2.endTime;
        } else {
            str4 = str;
        }
        if ((i12 & 8) != 0) {
            bool9 = msgConfig2.floatingWindow;
        } else {
            bool9 = bool3;
        }
        if ((i12 & 16) != 0) {
            str5 = msgConfig2.pushGap;
        } else {
            str5 = str2;
        }
        if ((i12 & 32) != 0) {
            bool10 = msgConfig2.ring;
        } else {
            bool10 = bool4;
        }
        if ((i12 & 64) != 0) {
            bool11 = msgConfig2.shock;
        } else {
            bool11 = bool5;
        }
        if ((i12 & 128) != 0) {
            str6 = msgConfig2.startTime;
        } else {
            str6 = str3;
        }
        if ((i12 & 256) != 0) {
            bool12 = msgConfig2.unlock;
        } else {
            bool12 = bool6;
        }
        return msgConfig.copy(bool7, bool8, str4, bool9, str5, bool10, bool11, str6, bool12);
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

    public final MsgConfig copy(Boolean bool, Boolean bool2, String str, Boolean bool3, String str2, Boolean bool4, Boolean bool5, String str3, Boolean bool6) {
        return new MsgConfig(bool, bool2, str, bool3, str2, bool4, bool5, str3, bool6);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MsgConfig)) {
            return false;
        }
        MsgConfig msgConfig = (MsgConfig) obj;
        if (Intrinsics.c(this.brightScreen, msgConfig.brightScreen) && Intrinsics.c(this.enable, msgConfig.enable) && Intrinsics.c(this.endTime, msgConfig.endTime) && Intrinsics.c(this.floatingWindow, msgConfig.floatingWindow) && Intrinsics.c(this.pushGap, msgConfig.pushGap) && Intrinsics.c(this.ring, msgConfig.ring) && Intrinsics.c(this.shock, msgConfig.shock) && Intrinsics.c(this.startTime, msgConfig.startTime) && Intrinsics.c(this.unlock, msgConfig.unlock)) {
            return true;
        }
        return false;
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
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        Boolean bool = this.brightScreen;
        int i19 = 0;
        if (bool == null) {
            i11 = 0;
        } else {
            i11 = bool.hashCode();
        }
        int i20 = i11 * 31;
        Boolean bool2 = this.enable;
        if (bool2 == null) {
            i12 = 0;
        } else {
            i12 = bool2.hashCode();
        }
        int i21 = (i20 + i12) * 31;
        String str = this.endTime;
        if (str == null) {
            i13 = 0;
        } else {
            i13 = str.hashCode();
        }
        int i22 = (i21 + i13) * 31;
        Boolean bool3 = this.floatingWindow;
        if (bool3 == null) {
            i14 = 0;
        } else {
            i14 = bool3.hashCode();
        }
        int i23 = (i22 + i14) * 31;
        String str2 = this.pushGap;
        if (str2 == null) {
            i15 = 0;
        } else {
            i15 = str2.hashCode();
        }
        int i24 = (i23 + i15) * 31;
        Boolean bool4 = this.ring;
        if (bool4 == null) {
            i16 = 0;
        } else {
            i16 = bool4.hashCode();
        }
        int i25 = (i24 + i16) * 31;
        Boolean bool5 = this.shock;
        if (bool5 == null) {
            i17 = 0;
        } else {
            i17 = bool5.hashCode();
        }
        int i26 = (i25 + i17) * 31;
        String str3 = this.startTime;
        if (str3 == null) {
            i18 = 0;
        } else {
            i18 = str3.hashCode();
        }
        int i27 = (i26 + i18) * 31;
        Boolean bool6 = this.unlock;
        if (bool6 != null) {
            i19 = bool6.hashCode();
        }
        return i27 + i19;
    }

    public final void setBrightScreen(Boolean bool) {
        this.brightScreen = bool;
    }

    public final void setEnable(Boolean bool) {
        this.enable = bool;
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
        Boolean bool = this.brightScreen;
        Boolean bool2 = this.enable;
        String str = this.endTime;
        Boolean bool3 = this.floatingWindow;
        String str2 = this.pushGap;
        Boolean bool4 = this.ring;
        Boolean bool5 = this.shock;
        String str3 = this.startTime;
        Boolean bool6 = this.unlock;
        return "MsgConfig(brightScreen=" + bool + ", enable=" + bool2 + ", endTime=" + str + ", floatingWindow=" + bool3 + ", pushGap=" + str2 + ", ring=" + bool4 + ", shock=" + bool5 + ", startTime=" + str3 + ", unlock=" + bool6 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        Boolean bool = this.brightScreen;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.enable;
        if (bool2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        parcel.writeString(this.endTime);
        Boolean bool3 = this.floatingWindow;
        if (bool3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        parcel.writeString(this.pushGap);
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
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool5.booleanValue() ? 1 : 0);
        }
        parcel.writeString(this.startTime);
        Boolean bool6 = this.unlock;
        if (bool6 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(bool6.booleanValue() ? 1 : 0);
    }
}
