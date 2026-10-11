package com.transsion.mpush.core.config;

import androidx.collection.s;
import androidx.compose.foundation.e;
import com.transsion.mpush.R$drawable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b(\b\b\u0018\u00002\u00020\u0001BO\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0003\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0006\u0010%\u001a\u00020\u0005J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\nHÆ\u0003J\t\u0010+\u001a\u00020\u0007HÆ\u0003J\t\u0010,\u001a\u00020\u0007HÆ\u0003JQ\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0003\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u0007HÆ\u0001J\u0013\u0010.\u001a\u00020\u00032\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u00020\u0005HÖ\u0001J\t\u00101\u001a\u00020\u0007HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\b\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R\u001a\u0010\t\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\u000b\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0018\"\u0004\b\"\u0010\u001aR\u001a\u0010\f\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0018\"\u0004\b$\u0010\u001a¨\u00062"}, d2 = {"Lcom/transsion/mpush/core/config/PushSdkConfig;", "", "enableRefresh", "", "smallIconRes", "", "mainDeepLink", "", "defaultImageRes", "refreshTime", "", "apiPathPrefix", "presetAssetPath", "<init>", "(ZILjava/lang/String;IJLjava/lang/String;Ljava/lang/String;)V", "getEnableRefresh", "()Z", "setEnableRefresh", "(Z)V", "getSmallIconRes", "()I", "setSmallIconRes", "(I)V", "getMainDeepLink", "()Ljava/lang/String;", "setMainDeepLink", "(Ljava/lang/String;)V", "getDefaultImageRes", "setDefaultImageRes", "getRefreshTime", "()J", "setRefreshTime", "(J)V", "getApiPathPrefix", "setApiPathPrefix", "getPresetAssetPath", "setPresetAssetPath", "getDefaultImgRes", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "MBPush_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class PushSdkConfig {
    private String apiPathPrefix;
    private int defaultImageRes;
    private boolean enableRefresh;
    private String mainDeepLink;
    private String presetAssetPath;
    private long refreshTime;
    private int smallIconRes;

    public PushSdkConfig() {
        this(false, 0, (String) null, 0, 0, (String) null, (String) null, 127, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ PushSdkConfig copy$default(PushSdkConfig pushSdkConfig, boolean z10, int i11, String str, int i12, long j11, String str2, String str3, int i13, Object obj) {
        boolean z11;
        int i14;
        String str4;
        int i15;
        long j12;
        String str5;
        String str6;
        PushSdkConfig pushSdkConfig2 = pushSdkConfig;
        if ((i13 & 1) != 0) {
            z11 = pushSdkConfig2.enableRefresh;
        } else {
            z11 = z10;
        }
        if ((i13 & 2) != 0) {
            i14 = pushSdkConfig2.smallIconRes;
        } else {
            i14 = i11;
        }
        if ((i13 & 4) != 0) {
            str4 = pushSdkConfig2.mainDeepLink;
        } else {
            str4 = str;
        }
        if ((i13 & 8) != 0) {
            i15 = pushSdkConfig2.defaultImageRes;
        } else {
            i15 = i12;
        }
        if ((i13 & 16) != 0) {
            j12 = pushSdkConfig2.refreshTime;
        } else {
            j12 = j11;
        }
        if ((i13 & 32) != 0) {
            str5 = pushSdkConfig2.apiPathPrefix;
        } else {
            str5 = str2;
        }
        if ((i13 & 64) != 0) {
            str6 = pushSdkConfig2.presetAssetPath;
        } else {
            str6 = str3;
        }
        return pushSdkConfig.copy(z11, i14, str4, i15, j12, str5, str6);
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

    public final PushSdkConfig copy(boolean z10, int i11, String str, int i12, long j11, String str2, String str3) {
        String str4 = str2;
        Intrinsics.h(str4, "apiPathPrefix");
        String str5 = str3;
        Intrinsics.h(str5, "presetAssetPath");
        return new PushSdkConfig(z10, i11, str, i12, j11, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PushSdkConfig)) {
            return false;
        }
        PushSdkConfig pushSdkConfig = (PushSdkConfig) obj;
        if (this.enableRefresh == pushSdkConfig.enableRefresh && this.smallIconRes == pushSdkConfig.smallIconRes && Intrinsics.c(this.mainDeepLink, pushSdkConfig.mainDeepLink) && this.defaultImageRes == pushSdkConfig.defaultImageRes && this.refreshTime == pushSdkConfig.refreshTime && Intrinsics.c(this.apiPathPrefix, pushSdkConfig.apiPathPrefix) && Intrinsics.c(this.presetAssetPath, pushSdkConfig.presetAssetPath)) {
            return true;
        }
        return false;
    }

    public final String getApiPathPrefix() {
        return this.apiPathPrefix;
    }

    public final int getDefaultImageRes() {
        return this.defaultImageRes;
    }

    public final int getDefaultImgRes() {
        int i11 = this.defaultImageRes;
        if (i11 == 0) {
            return R$drawable.notification_placeholder;
        }
        return i11;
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
        int i11;
        int a11 = ((e.a(this.enableRefresh) * 31) + this.smallIconRes) * 31;
        String str = this.mainDeepLink;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        return ((((((((a11 + i11) * 31) + this.defaultImageRes) * 31) + s.a(this.refreshTime)) * 31) + this.apiPathPrefix.hashCode()) * 31) + this.presetAssetPath.hashCode();
    }

    public final void setApiPathPrefix(String str) {
        Intrinsics.h(str, "<set-?>");
        this.apiPathPrefix = str;
    }

    public final void setDefaultImageRes(int i11) {
        this.defaultImageRes = i11;
    }

    public final void setEnableRefresh(boolean z10) {
        this.enableRefresh = z10;
    }

    public final void setMainDeepLink(String str) {
        this.mainDeepLink = str;
    }

    public final void setPresetAssetPath(String str) {
        Intrinsics.h(str, "<set-?>");
        this.presetAssetPath = str;
    }

    public final void setRefreshTime(long j11) {
        this.refreshTime = j11;
    }

    public final void setSmallIconRes(int i11) {
        this.smallIconRes = i11;
    }

    public String toString() {
        boolean z10 = this.enableRefresh;
        int i11 = this.smallIconRes;
        String str = this.mainDeepLink;
        int i12 = this.defaultImageRes;
        long j11 = this.refreshTime;
        String str2 = this.apiPathPrefix;
        String str3 = this.presetAssetPath;
        return "PushSdkConfig(enableRefresh=" + z10 + ", smallIconRes=" + i11 + ", mainDeepLink=" + str + ", defaultImageRes=" + i12 + ", refreshTime=" + j11 + ", apiPathPrefix=" + str2 + ", presetAssetPath=" + str3 + ")";
    }

    public PushSdkConfig(boolean z10, int i11, String str, int i12, long j11, String str2, String str3) {
        Intrinsics.h(str2, "apiPathPrefix");
        Intrinsics.h(str3, "presetAssetPath");
        this.enableRefresh = z10;
        this.smallIconRes = i11;
        this.mainDeepLink = str;
        this.defaultImageRes = i12;
        this.refreshTime = j11;
        this.apiPathPrefix = str2;
        this.presetAssetPath = str3;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ PushSdkConfig(boolean r9, int r10, java.lang.String r11, int r12, long r13, java.lang.String r15, java.lang.String r16, int r17, kotlin.jvm.internal.DefaultConstructorMarker r18) {
        /*
            r8 = this;
            r0 = r17 & 1
            if (r0 == 0) goto L_0x0006
            r0 = 1
            goto L_0x0007
        L_0x0006:
            r0 = r9
        L_0x0007:
            r1 = r17 & 2
            if (r1 == 0) goto L_0x000f
            r1 = 17301599(0x108005f, float:2.497952E-38)
            goto L_0x0010
        L_0x000f:
            r1 = r10
        L_0x0010:
            r2 = r17 & 4
            if (r2 == 0) goto L_0x0016
            r2 = 0
            goto L_0x0017
        L_0x0016:
            r2 = r11
        L_0x0017:
            r3 = r17 & 8
            if (r3 == 0) goto L_0x001d
            r3 = 0
            goto L_0x001e
        L_0x001d:
            r3 = r12
        L_0x001e:
            r4 = r17 & 16
            if (r4 == 0) goto L_0x0026
            r4 = 60000(0xea60, double:2.9644E-319)
            goto L_0x0027
        L_0x0026:
            r4 = r13
        L_0x0027:
            r6 = r17 & 32
            if (r6 == 0) goto L_0x002e
            java.lang.String r6 = "wefeed-mobile-bff"
            goto L_0x002f
        L_0x002e:
            r6 = r15
        L_0x002f:
            r7 = r17 & 64
            if (r7 == 0) goto L_0x0036
            java.lang.String r7 = ""
            goto L_0x0038
        L_0x0036:
            r7 = r16
        L_0x0038:
            r9 = r8
            r10 = r0
            r11 = r1
            r12 = r2
            r13 = r3
            r14 = r4
            r16 = r6
            r17 = r7
            r9.<init>(r10, r11, r12, r13, r14, r16, r17)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.mpush.core.config.PushSdkConfig.<init>(boolean, int, java.lang.String, int, long, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
