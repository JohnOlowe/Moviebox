/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.config;

import androidx.collection.s;
import androidx.compose.foundation.e;
import com.transsion.mpush.R$drawable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class PushSdkConfig {
    private String apiPathPrefix;
    private int defaultImageRes;
    private boolean enableRefresh;
    private String mainDeepLink;
    private String presetAssetPath;
    private long refreshTime;
    private int smallIconRes;

    public PushSdkConfig() {
        this(false, 0, null, 0, 0L, null, null, 127, null);
    }

    public PushSdkConfig(boolean bl, int n8, String string2, int n9, long l8, String string3, String string4) {
        Intrinsics.h(string3, "apiPathPrefix");
        Intrinsics.h(string4, "presetAssetPath");
        this.enableRefresh = bl;
        this.smallIconRes = n8;
        this.mainDeepLink = string2;
        this.defaultImageRes = n9;
        this.refreshTime = l8;
        this.apiPathPrefix = string3;
        this.presetAssetPath = string4;
    }

    public /* synthetic */ PushSdkConfig(boolean bl, int n8, String string2, int n9, long l8, String string3, String string4, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        String string5;
        int n11 = n10 & 1;
        n11 = n11 != 0 ? 1 : (int)(bl ? 1 : 0);
        int n12 = n10 & 2;
        n12 = n12 != 0 ? 17301599 : n8;
        int n13 = n10 & 4;
        if (n13 != 0) {
            n13 = 0;
            string5 = null;
        } else {
            string5 = string2;
        }
        int n14 = n10 & 8;
        n14 = n14 != 0 ? 0 : n9;
        int n15 = n10 & 0x10;
        long l9 = n15 != 0 ? 60000L : l8;
        int n16 = n10 & 0x20;
        String string6 = n16 != 0 ? "wefeed-mobile-bff" : string3;
        int n17 = n10 & 0x40;
        String string7 = n17 != 0 ? "" : string4;
        n8 = n11;
        string4 = string6;
        this(n11 != 0, n12, string5, n14, l9, string6, string7);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ PushSdkConfig copy$default(PushSdkConfig pushSdkConfig, boolean bl, int n8, String string2, int n9, long l8, String string3, String string4, int n10, Object object) {
        String string5;
        String string6;
        long l9;
        int n11;
        String string7;
        int n12;
        void var9_9;
        PushSdkConfig pushSdkConfig2 = pushSdkConfig;
        int n13 = var9_9 & 1;
        n13 = n13 != 0 ? (int)(pushSdkConfig.enableRefresh ? 1 : 0) : (int)(bl ? 1 : 0);
        int n14 = var9_9 & 2;
        n14 = n14 != 0 ? pushSdkConfig2.smallIconRes : n12;
        int n15 = var9_9 & 4;
        String string8 = n15 != 0 ? pushSdkConfig2.mainDeepLink : string7;
        int n16 = var9_9 & 8;
        n16 = n16 != 0 ? pushSdkConfig2.defaultImageRes : n11;
        int n17 = var9_9 & 0x10;
        long l10 = n17 != 0 ? pushSdkConfig2.refreshTime : l9;
        int n18 = var9_9 & 0x20;
        String string9 = n18 != 0 ? pushSdkConfig2.apiPathPrefix : string6;
        int n19 = var9_9 & 0x40;
        String string10 = n19 != 0 ? pushSdkConfig2.presetAssetPath : string5;
        int n20 = n13;
        n12 = n14;
        string7 = string8;
        n11 = n16;
        l9 = l10;
        string6 = string9;
        string5 = string10;
        return pushSdkConfig.copy(n13 != 0, n14, string8, n16, l10, string9, string10);
    }

    public final boolean component1() {
        return this.enableRefresh;
    }

    public final int component2() {
        return this.smallIconRes;
    }

    public final String component3() {
        return this.mainDeepLink;
    }

    public final int component4() {
        return this.defaultImageRes;
    }

    public final long component5() {
        return this.refreshTime;
    }

    public final String component6() {
        return this.apiPathPrefix;
    }

    public final String component7() {
        return this.presetAssetPath;
    }

    public final PushSdkConfig copy(boolean bl, int n8, String string2, int n9, long l8, String string3, String string4) {
        Intrinsics.h(string3, "apiPathPrefix");
        Intrinsics.h(string4, "presetAssetPath");
        PushSdkConfig pushSdkConfig = new PushSdkConfig(bl, n8, string2, n9, l8, string3, string4);
        return pushSdkConfig;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof PushSdkConfig;
        if (n8 == 0) {
            return false;
        }
        object = (PushSdkConfig)object;
        n8 = this.enableRefresh;
        int n9 = ((PushSdkConfig)object).enableRefresh;
        if (n8 != n9) {
            return false;
        }
        n8 = this.smallIconRes;
        n9 = ((PushSdkConfig)object).smallIconRes;
        if (n8 != n9) {
            return false;
        }
        String string2 = this.mainDeepLink;
        String string3 = ((PushSdkConfig)object).mainDeepLink;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        n8 = this.defaultImageRes;
        n9 = ((PushSdkConfig)object).defaultImageRes;
        if (n8 != n9) {
            return false;
        }
        long l8 = this.refreshTime;
        long l9 = ((PushSdkConfig)object).refreshTime;
        long l10 = l8 - l9;
        n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n8 != 0) {
            return false;
        }
        string2 = this.apiPathPrefix;
        string3 = ((PushSdkConfig)object).apiPathPrefix;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.presetAssetPath;
        object = ((PushSdkConfig)object).presetAssetPath;
        boolean bl2 = Intrinsics.c(string2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final String getApiPathPrefix() {
        return this.apiPathPrefix;
    }

    public final int getDefaultImageRes() {
        return this.defaultImageRes;
    }

    public final int getDefaultImgRes() {
        int n8 = this.defaultImageRes;
        if (n8 == 0) {
            n8 = R$drawable.notification_placeholder;
        }
        return n8;
    }

    public final boolean getEnableRefresh() {
        return this.enableRefresh;
    }

    public final String getMainDeepLink() {
        return this.mainDeepLink;
    }

    public final String getPresetAssetPath() {
        return this.presetAssetPath;
    }

    public final long getRefreshTime() {
        return this.refreshTime;
    }

    public final int getSmallIconRes() {
        return this.smallIconRes;
    }

    public int hashCode() {
        int n8 = e.a(this.enableRefresh) * 31;
        int n9 = this.smallIconRes;
        n8 = (n8 + n9) * 31;
        String string2 = this.mainDeepLink;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n8 = (n8 + n9) * 31;
        n9 = this.defaultImageRes;
        n8 = (n8 + n9) * 31;
        n9 = s.a(this.refreshTime);
        n8 = (n8 + n9) * 31;
        n9 = this.apiPathPrefix.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.presetAssetPath.hashCode();
        return n8 + n9;
    }

    public final void setApiPathPrefix(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.apiPathPrefix = string2;
    }

    public final void setDefaultImageRes(int n8) {
        this.defaultImageRes = n8;
    }

    public final void setEnableRefresh(boolean bl) {
        this.enableRefresh = bl;
    }

    public final void setMainDeepLink(String string2) {
        this.mainDeepLink = string2;
    }

    public final void setPresetAssetPath(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.presetAssetPath = string2;
    }

    public final void setRefreshTime(long l8) {
        this.refreshTime = l8;
    }

    public final void setSmallIconRes(int n8) {
        this.smallIconRes = n8;
    }

    public String toString() {
        boolean bl = this.enableRefresh;
        int n8 = this.smallIconRes;
        String string2 = this.mainDeepLink;
        int n9 = this.defaultImageRes;
        long l8 = this.refreshTime;
        String string3 = this.apiPathPrefix;
        String string4 = this.presetAssetPath;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PushSdkConfig(enableRefresh=");
        stringBuilder.append(bl);
        stringBuilder.append(", smallIconRes=");
        stringBuilder.append(n8);
        stringBuilder.append(", mainDeepLink=");
        stringBuilder.append(string2);
        stringBuilder.append(", defaultImageRes=");
        stringBuilder.append(n9);
        stringBuilder.append(", refreshTime=");
        stringBuilder.append(l8);
        stringBuilder.append(", apiPathPrefix=");
        stringBuilder.append(string3);
        stringBuilder.append(", presetAssetPath=");
        stringBuilder.append(string4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

