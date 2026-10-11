package com.transsion.sunflower;

import androidx.annotation.Keep;
import androidx.collection.s;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b$\b\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t\u0012\b\b\u0002\u0010\u0010\u001a\u00020\t¢\u0006\u0002\u0010\u0011J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\tHÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\t\u0010'\u001a\u00020\tHÆ\u0003J\t\u0010(\u001a\u00020\tHÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u000eHÆ\u0003J\t\u0010,\u001a\u00020\tHÆ\u0003Jm\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\tHÆ\u0001J\u0013\u0010.\u001a\u00020\u00032\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u00020\tHÖ\u0001J\t\u00101\u001a\u00020\u000eHÖ\u0001R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0010\u001a\u00020\t8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\r\u001a\u00020\u000e8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u000b\u001a\u00020\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0016\u0010\n\u001a\u00020\t8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u0016\u0010\u000f\u001a\u00020\t8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015¨\u00062"}, d2 = {"Lcom/transsion/sunflower/FSNConfig;", "", "enable", "", "delayTime", "", "banTimeScope", "", "localBanStartHour", "", "localBanEndHour", "effectInterval", "only4SilentUser", "deepLink", "", "timesLimit", "dayLimit", "(ZJ[IIIJZLjava/lang/String;II)V", "getBanTimeScope", "()[I", "getDayLimit", "()I", "getDeepLink", "()Ljava/lang/String;", "getDelayTime", "()J", "getEffectInterval", "getEnable", "()Z", "setEnable", "(Z)V", "getLocalBanEndHour", "getLocalBanStartHour", "getOnly4SilentUser", "getTimesLimit", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "Sunflower_psRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class FSNConfig {
    @SerializedName("banTimeScope")
    private final int[] banTimeScope;
    @SerializedName("dayLimit")
    private final int dayLimit;
    @SerializedName("deepLink")
    private final String deepLink;
    @SerializedName("delayTime")
    private final long delayTime;
    @SerializedName("effectInterval")
    private final long effectInterval;
    @SerializedName("enable")
    private boolean enable;
    @SerializedName("localBanEndHour")
    private final int localBanEndHour;
    @SerializedName("localBanStartHour")
    private final int localBanStartHour;
    @SerializedName("only4SilentUser")
    private final boolean only4SilentUser;
    @SerializedName("timesLimit")
    private final int timesLimit;

    public FSNConfig(boolean z10, long j11, int[] iArr, int i11, int i12, long j12, boolean z11, String str, int i13, int i14) {
        Intrinsics.h(iArr, "banTimeScope");
        Intrinsics.h(str, "deepLink");
        this.enable = z10;
        this.delayTime = j11;
        this.banTimeScope = iArr;
        this.localBanStartHour = i11;
        this.localBanEndHour = i12;
        this.effectInterval = j12;
        this.only4SilentUser = z11;
        this.deepLink = str;
        this.timesLimit = i13;
        this.dayLimit = i14;
    }

    public static /* synthetic */ FSNConfig copy$default(FSNConfig fSNConfig, boolean z10, long j11, int[] iArr, int i11, int i12, long j12, boolean z11, String str, int i13, int i14, int i15, Object obj) {
        boolean z12;
        long j13;
        int[] iArr2;
        int i16;
        int i17;
        long j14;
        boolean z13;
        String str2;
        int i18;
        int i19;
        FSNConfig fSNConfig2 = fSNConfig;
        int i20 = i15;
        if ((i20 & 1) != 0) {
            z12 = fSNConfig2.enable;
        } else {
            z12 = z10;
        }
        if ((i20 & 2) != 0) {
            j13 = fSNConfig2.delayTime;
        } else {
            j13 = j11;
        }
        if ((i20 & 4) != 0) {
            iArr2 = fSNConfig2.banTimeScope;
        } else {
            iArr2 = iArr;
        }
        if ((i20 & 8) != 0) {
            i16 = fSNConfig2.localBanStartHour;
        } else {
            i16 = i11;
        }
        if ((i20 & 16) != 0) {
            i17 = fSNConfig2.localBanEndHour;
        } else {
            i17 = i12;
        }
        if ((i20 & 32) != 0) {
            j14 = fSNConfig2.effectInterval;
        } else {
            j14 = j12;
        }
        if ((i20 & 64) != 0) {
            z13 = fSNConfig2.only4SilentUser;
        } else {
            z13 = z11;
        }
        if ((i20 & 128) != 0) {
            str2 = fSNConfig2.deepLink;
        } else {
            str2 = str;
        }
        if ((i20 & 256) != 0) {
            i18 = fSNConfig2.timesLimit;
        } else {
            i18 = i13;
        }
        if ((i20 & 512) != 0) {
            i19 = fSNConfig2.dayLimit;
        } else {
            i19 = i14;
        }
        return fSNConfig.copy(z12, j13, iArr2, i16, i17, j14, z13, str2, i18, i19);
    }

    public final boolean component1() {
        return this.enable;
    }

    public final int component10() {
        return this.dayLimit;
    }

    public final long component2() {
        return this.delayTime;
    }

    public final int[] component3() {
        return this.banTimeScope;
    }

    public final int component4() {
        return this.localBanStartHour;
    }

    public final int component5() {
        return this.localBanEndHour;
    }

    public final long component6() {
        return this.effectInterval;
    }

    public final boolean component7() {
        return this.only4SilentUser;
    }

    public final String component8() {
        return this.deepLink;
    }

    public final int component9() {
        return this.timesLimit;
    }

    public final FSNConfig copy(boolean z10, long j11, int[] iArr, int i11, int i12, long j12, boolean z11, String str, int i13, int i14) {
        int[] iArr2 = iArr;
        Intrinsics.h(iArr2, "banTimeScope");
        String str2 = str;
        Intrinsics.h(str2, "deepLink");
        return new FSNConfig(z10, j11, iArr2, i11, i12, j12, z11, str2, i13, i14);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FSNConfig)) {
            return false;
        }
        FSNConfig fSNConfig = (FSNConfig) obj;
        if (this.enable == fSNConfig.enable && this.delayTime == fSNConfig.delayTime && Intrinsics.c(this.banTimeScope, fSNConfig.banTimeScope) && this.localBanStartHour == fSNConfig.localBanStartHour && this.localBanEndHour == fSNConfig.localBanEndHour && this.effectInterval == fSNConfig.effectInterval && this.only4SilentUser == fSNConfig.only4SilentUser && Intrinsics.c(this.deepLink, fSNConfig.deepLink) && this.timesLimit == fSNConfig.timesLimit && this.dayLimit == fSNConfig.dayLimit) {
            return true;
        }
        return false;
    }

    public final int[] getBanTimeScope() {
        return this.banTimeScope;
    }

    public final int getDayLimit() {
        return this.dayLimit;
    }

    public final String getDeepLink() {
        return this.deepLink;
    }

    public final long getDelayTime() {
        return this.delayTime;
    }

    public final long getEffectInterval() {
        return this.effectInterval;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getLocalBanEndHour() {
        return this.localBanEndHour;
    }

    public final int getLocalBanStartHour() {
        return this.localBanStartHour;
    }

    public final boolean getOnly4SilentUser() {
        return this.only4SilentUser;
    }

    public final int getTimesLimit() {
        return this.timesLimit;
    }

    public int hashCode() {
        boolean z10 = this.enable;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int a11 = (((((((((((z10 ? 1 : 0) * true) + s.a(this.delayTime)) * 31) + Arrays.hashCode(this.banTimeScope)) * 31) + this.localBanStartHour) * 31) + this.localBanEndHour) * 31) + s.a(this.effectInterval)) * 31;
        boolean z12 = this.only4SilentUser;
        if (!z12) {
            z11 = z12;
        }
        return ((((((a11 + (z11 ? 1 : 0)) * 31) + this.deepLink.hashCode()) * 31) + this.timesLimit) * 31) + this.dayLimit;
    }

    public final void setEnable(boolean z10) {
        this.enable = z10;
    }

    public String toString() {
        boolean z10 = this.enable;
        long j11 = this.delayTime;
        String arrays = Arrays.toString(this.banTimeScope);
        int i11 = this.localBanStartHour;
        int i12 = this.localBanEndHour;
        long j12 = this.effectInterval;
        boolean z11 = this.only4SilentUser;
        String str = this.deepLink;
        int i13 = this.timesLimit;
        int i14 = this.dayLimit;
        return "FSNConfig(enable=" + z10 + ", delayTime=" + j11 + ", banTimeScope=" + arrays + ", localBanStartHour=" + i11 + ", localBanEndHour=" + i12 + ", effectInterval=" + j12 + ", only4SilentUser=" + z11 + ", deepLink=" + str + ", timesLimit=" + i13 + ", dayLimit=" + i14 + ")";
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ FSNConfig(boolean r17, long r18, int[] r20, int r21, int r22, long r23, boolean r25, java.lang.String r26, int r27, int r28, int r29, kotlin.jvm.internal.DefaultConstructorMarker r30) {
        /*
            r16 = this;
            r0 = r29
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r4 = r2
            goto L_0x000b
        L_0x0009:
            r4 = r17
        L_0x000b:
            r1 = r0 & 4
            if (r1 == 0) goto L_0x0013
            int[] r1 = new int[r2]
            r7 = r1
            goto L_0x0015
        L_0x0013:
            r7 = r20
        L_0x0015:
            r1 = r0 & 8
            if (r1 == 0) goto L_0x001d
            r1 = 8
            r8 = r1
            goto L_0x001f
        L_0x001d:
            r8 = r21
        L_0x001f:
            r1 = r0 & 16
            if (r1 == 0) goto L_0x0027
            r1 = 22
            r9 = r1
            goto L_0x0029
        L_0x0027:
            r9 = r22
        L_0x0029:
            r1 = r0 & 256(0x100, float:3.59E-43)
            r2 = 1
            if (r1 == 0) goto L_0x0030
            r14 = r2
            goto L_0x0032
        L_0x0030:
            r14 = r27
        L_0x0032:
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L_0x0038
            r15 = r2
            goto L_0x003a
        L_0x0038:
            r15 = r28
        L_0x003a:
            r3 = r16
            r5 = r18
            r10 = r23
            r12 = r25
            r13 = r26
            r3.<init>(r4, r5, r7, r8, r9, r10, r12, r13, r14, r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.sunflower.FSNConfig.<init>(boolean, long, int[], int, int, long, boolean, java.lang.String, int, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
