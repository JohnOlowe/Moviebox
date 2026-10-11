/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.sunflower;

import androidx.collection.s;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class FSNConfig {
    private final int[] banTimeScope;
    private final int dayLimit;
    private final String deepLink;
    private final long delayTime;
    private final long effectInterval;
    private boolean enable;
    private final int localBanEndHour;
    private final int localBanStartHour;
    private final boolean only4SilentUser;
    private final int timesLimit;

    public FSNConfig(boolean bl, long l8, int[] nArray, int n8, int n9, long l9, boolean bl2, String string2, int n10, int n11) {
        Intrinsics.h(nArray, "banTimeScope");
        Intrinsics.h(string2, "deepLink");
        this.enable = bl;
        this.delayTime = l8;
        this.banTimeScope = nArray;
        this.localBanStartHour = n8;
        this.localBanEndHour = n9;
        this.effectInterval = l9;
        this.only4SilentUser = bl2;
        this.deepLink = string2;
        this.timesLimit = n10;
        this.dayLimit = n11;
    }

    public /* synthetic */ FSNConfig(boolean bl, long l8, int[] nArray, int n8, int n9, long l9, boolean bl2, String string2, int n10, int n11, int n12, DefaultConstructorMarker defaultConstructorMarker) {
        int[] nArray2;
        int n13 = n12;
        int n14 = n12 & 1;
        int n15 = 0;
        boolean bl3 = n14 != 0 ? false : bl;
        n14 = n13 & 4;
        if (n14 != 0) {
            int[] nArray3 = new int[]{};
            nArray2 = nArray3;
        } else {
            nArray2 = nArray;
        }
        n14 = n13 & 8;
        int n16 = n14 != 0 ? (n14 = 8) : n8;
        n14 = n13 & 0x10;
        int n17 = n14 != 0 ? (n14 = 22) : n9;
        n14 = n13 & 0x100;
        n15 = 1;
        int n18 = n14 != 0 ? n15 : n10;
        int n19 = (n13 &= 0x200) != 0 ? n15 : n11;
        this(bl3, l8, nArray2, n16, n17, l9, bl2, string2, n18, n19);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ FSNConfig copy$default(FSNConfig fSNConfig, boolean bl, long l8, int[] nArray, int n8, int n9, long l9, boolean bl2, String string2, int n10, int n11, int n12, Object object) {
        void var28_28;
        int n13;
        int n14;
        String string3;
        void var9_8;
        long l10;
        int n15;
        int n16;
        int[] nArray2;
        long l11;
        void var13_12;
        FSNConfig fSNConfig2 = fSNConfig;
        int n17 = var13_12;
        int n18 = var13_12 & 1;
        n18 = n18 != 0 ? (int)(fSNConfig.enable ? 1 : 0) : (int)(bl ? 1 : 0);
        int n19 = n17 & 2;
        long l12 = n19 != 0 ? fSNConfig2.delayTime : l11;
        int n20 = n17 & 4;
        int[] nArray3 = n20 != 0 ? fSNConfig2.banTimeScope : nArray2;
        int n21 = n17 & 8;
        n21 = n21 != 0 ? fSNConfig2.localBanStartHour : n16;
        int n22 = n17 & 0x10;
        n22 = n22 != 0 ? fSNConfig2.localBanEndHour : n15;
        int n23 = n17 & 0x20;
        long l13 = n23 != 0 ? fSNConfig2.effectInterval : l10;
        int n24 = n17 & 0x40;
        if (n24 != 0) {
            boolean bl3 = fSNConfig2.only4SilentUser;
        } else {
            void var28_27 = var9_8;
        }
        int n25 = n17 & 0x80;
        String string4 = n25 != 0 ? fSNConfig2.deepLink : string3;
        int n26 = n17 & 0x100;
        n26 = n26 != 0 ? fSNConfig2.timesLimit : n14;
        n17 = (n17 &= 0x200) != 0 ? fSNConfig2.dayLimit : n13;
        int n27 = n18;
        l11 = l12;
        nArray2 = nArray3;
        n16 = n21;
        n15 = n22;
        l10 = l13;
        var9_8 = var28_28;
        string3 = string4;
        n14 = n26;
        n13 = n17;
        return fSNConfig.copy(n18 != 0, l12, nArray3, n21, n22, l13, (boolean)var28_28, string4, n26, n17);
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

    public final FSNConfig copy(boolean bl, long l8, int[] nArray, int n8, int n9, long l9, boolean bl2, String string2, int n10, int n11) {
        Intrinsics.h(nArray, "banTimeScope");
        Intrinsics.h(string2, "deepLink");
        FSNConfig fSNConfig = new FSNConfig(bl, l8, nArray, n8, n9, l9, bl2, string2, n10, n11);
        return fSNConfig;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof FSNConfig;
        if (n8 == 0) {
            return false;
        }
        object = (FSNConfig)object;
        n8 = this.enable;
        int n9 = ((FSNConfig)object).enable;
        if (n8 != n9) {
            return false;
        }
        long l8 = this.delayTime;
        long l9 = ((FSNConfig)object).delayTime;
        long l10 = l8 - l9;
        n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n8 != 0) {
            return false;
        }
        Object object2 = this.banTimeScope;
        Object object3 = ((FSNConfig)object).banTimeScope;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.localBanStartHour;
        n9 = ((FSNConfig)object).localBanStartHour;
        if (n8 != n9) {
            return false;
        }
        n8 = this.localBanEndHour;
        n9 = ((FSNConfig)object).localBanEndHour;
        if (n8 != n9) {
            return false;
        }
        l8 = this.effectInterval;
        l9 = ((FSNConfig)object).effectInterval;
        long l11 = l8 - l9;
        n8 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (n8 != 0) {
            return false;
        }
        n8 = this.only4SilentUser ? 1 : 0;
        n9 = ((FSNConfig)object).only4SilentUser ? 1 : 0;
        if (n8 != n9) {
            return false;
        }
        object2 = this.deepLink;
        object3 = ((FSNConfig)object).deepLink;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        n8 = this.timesLimit;
        n9 = ((FSNConfig)object).timesLimit;
        if (n8 != n9) {
            return false;
        }
        n8 = this.dayLimit;
        int n10 = ((FSNConfig)object).dayLimit;
        if (n8 != n10) {
            return false;
        }
        return bl;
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
        int n8;
        boolean n82 = this.enable;
        int n9 = 1;
        if (n82) {
            n8 = n9;
        }
        void var1_3 = n8 * 31;
        int n10 = s.a(this.delayTime);
        void var1_4 = (var1_3 + n10) * 31;
        int[] nArray = this.banTimeScope;
        n10 = Arrays.hashCode(nArray);
        void var1_5 = (var1_4 + n10) * 31;
        n10 = this.localBanStartHour;
        void var1_6 = (var1_5 + n10) * 31;
        n10 = this.localBanEndHour;
        void var1_7 = (var1_6 + n10) * 31;
        long l8 = this.effectInterval;
        n10 = s.a(l8);
        void var1_8 = (var1_7 + n10) * 31;
        n10 = this.only4SilentUser ? 1 : 0;
        if (n10 == 0) {
            n9 = n10;
        }
        void var1_9 = (var1_8 + n9) * 31;
        n9 = this.deepLink.hashCode();
        void var1_10 = (var1_9 + n9) * 31;
        n9 = this.timesLimit;
        void var1_11 = (var1_10 + n9) * 31;
        n9 = this.dayLimit;
        return (int)(var1_11 + n9);
    }

    public final void setEnable(boolean bl) {
        this.enable = bl;
    }

    public String toString() {
        boolean bl = this.enable;
        long l8 = this.delayTime;
        String string2 = Arrays.toString(this.banTimeScope);
        int n8 = this.localBanStartHour;
        int n9 = this.localBanEndHour;
        long l9 = this.effectInterval;
        boolean bl2 = this.only4SilentUser;
        String string3 = this.deepLink;
        int n10 = this.timesLimit;
        int n11 = this.dayLimit;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FSNConfig(enable=");
        stringBuilder.append(bl);
        stringBuilder.append(", delayTime=");
        stringBuilder.append(l8);
        stringBuilder.append(", banTimeScope=");
        stringBuilder.append(string2);
        stringBuilder.append(", localBanStartHour=");
        stringBuilder.append(n8);
        stringBuilder.append(", localBanEndHour=");
        stringBuilder.append(n9);
        stringBuilder.append(", effectInterval=");
        stringBuilder.append(l9);
        stringBuilder.append(", only4SilentUser=");
        stringBuilder.append(bl2);
        stringBuilder.append(", deepLink=");
        stringBuilder.append(string3);
        stringBuilder.append(", timesLimit=");
        stringBuilder.append(n10);
        stringBuilder.append(", dayLimit=");
        stringBuilder.append(n11);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

