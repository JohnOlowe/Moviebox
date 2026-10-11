/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.version.update;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.collection.s;
import androidx.compose.foundation.e;
import com.transsion.version.update.NoticeConfig;
import com.transsion.version.update.RemoteVersionInfo$a;
import com.transsion.version.update.b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class RemoteVersionInfo
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final String appStoreUrl;
    private final boolean forceUpdate;
    private final boolean hasUpdate;
    private final String installPkgMd5;
    private final long installPkgSize;
    private final String installPkgUrl;
    private final long installPkgVersionCode;
    private final NoticeConfig noticeConfig;
    private final String patchMd5;
    private final long patchSize;
    private final String patchUrl;
    private final String updateType;
    private final String webDownloadUrl;

    static {
        RemoteVersionInfo$a remoteVersionInfo$a = new RemoteVersionInfo$a();
        CREATOR = remoteVersionInfo$a;
    }

    public RemoteVersionInfo(boolean bl, boolean bl2, String string2, String string3, long l8, String string4, long l9, String string5, long l10, String string6, String string7, String string8, NoticeConfig noticeConfig) {
        Intrinsics.h(string2, "patchUrl");
        Intrinsics.h(string3, "patchMd5");
        Intrinsics.h(string4, "installPkgUrl");
        Intrinsics.h(string5, "installPkgMd5");
        Intrinsics.h(string6, "updateType");
        Intrinsics.h(string7, "appStoreUrl");
        Intrinsics.h(string8, "webDownloadUrl");
        this.hasUpdate = bl;
        this.forceUpdate = bl2;
        this.patchUrl = string2;
        this.patchMd5 = string3;
        this.patchSize = l8;
        this.installPkgUrl = string4;
        this.installPkgVersionCode = l9;
        this.installPkgMd5 = string5;
        this.installPkgSize = l10;
        this.updateType = string6;
        this.appStoreUrl = string7;
        this.webDownloadUrl = string8;
        this.noticeConfig = noticeConfig;
    }

    public /* synthetic */ RemoteVersionInfo(boolean bl, boolean bl2, String string2, String string3, long l8, String string4, long l9, String string5, long l10, String string6, String string7, String string8, NoticeConfig noticeConfig, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        NoticeConfig noticeConfig2;
        String string9;
        int n9 = n8;
        int n10 = n8 & 1;
        String string10 = null;
        boolean bl3 = n10 != 0 ? false : bl;
        n10 = n9 & 2;
        boolean bl4 = n10 != 0 ? false : bl2;
        n10 = n9 & 0x200;
        String string11 = n10 != 0 ? (string9 = b.a()) : string6;
        n10 = n9 & 0x400;
        string10 = "";
        String string12 = n10 != 0 ? string10 : string7;
        n10 = n9 & 0x800;
        String string13 = n10 != 0 ? string10 : string8;
        if ((n9 &= 0x1000) != 0) {
            n9 = 0;
            noticeConfig2 = null;
        } else {
            noticeConfig2 = noticeConfig;
        }
        this(bl3, bl4, string2, string3, l8, string4, l9, string5, l10, string11, string12, string13, noticeConfig2);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ RemoteVersionInfo copy$default(RemoteVersionInfo remoteVersionInfo, boolean bl, boolean bl2, String string2, String string3, long l8, String string4, long l9, String string5, long l10, String string6, String string7, String string8, NoticeConfig noticeConfig, int n8, Object object) {
        void var22_23;
        NoticeConfig noticeConfig2;
        String string9;
        String string10;
        String string11;
        long l11;
        String string12;
        long l12;
        String string13;
        long l13;
        String string14;
        String string15;
        void var2_3;
        void var17_15;
        RemoteVersionInfo remoteVersionInfo2 = remoteVersionInfo;
        int n9 = var17_15;
        int n10 = var17_15 & 1;
        n10 = n10 != 0 ? (int)(remoteVersionInfo.hasUpdate ? 1 : 0) : (int)(bl ? 1 : 0);
        int n11 = n9 & 2;
        if (n11 != 0) {
            boolean bl3 = remoteVersionInfo2.forceUpdate;
        } else {
            void var22_22 = var2_3;
        }
        int n12 = n9 & 4;
        String string16 = n12 != 0 ? remoteVersionInfo2.patchUrl : string15;
        int n13 = n9 & 8;
        String string17 = n13 != 0 ? remoteVersionInfo2.patchMd5 : string14;
        int n14 = n9 & 0x10;
        long l14 = n14 != 0 ? remoteVersionInfo2.patchSize : l13;
        int n15 = n9 & 0x20;
        String string18 = n15 != 0 ? remoteVersionInfo2.installPkgUrl : string13;
        int n16 = n9 & 0x40;
        long l15 = n16 != 0 ? remoteVersionInfo2.installPkgVersionCode : l12;
        int n17 = n9 & 0x80;
        String string19 = n17 != 0 ? remoteVersionInfo2.installPkgMd5 : string12;
        int n18 = n9 & 0x100;
        long l16 = n18 != 0 ? remoteVersionInfo2.installPkgSize : l11;
        int n19 = n9 & 0x200;
        String string20 = n19 != 0 ? remoteVersionInfo2.updateType : string11;
        int n20 = n9 & 0x400;
        String string21 = n20 != 0 ? remoteVersionInfo2.appStoreUrl : string10;
        string10 = string21;
        n20 = n9 & 0x800;
        string21 = n20 != 0 ? remoteVersionInfo2.webDownloadUrl : string9;
        NoticeConfig noticeConfig3 = (n9 &= 0x1000) != 0 ? remoteVersionInfo2.noticeConfig : noticeConfig2;
        int n21 = n10;
        var2_3 = var22_23;
        string15 = string16;
        string14 = string17;
        l13 = l14;
        string13 = string18;
        l12 = l15;
        string12 = string19;
        l11 = l16;
        string11 = string20;
        string9 = string21;
        noticeConfig2 = noticeConfig3;
        return remoteVersionInfo.copy(n10 != 0, (boolean)var22_23, string16, string17, l14, string18, l15, string19, l16, string20, string10, string21, noticeConfig3);
    }

    public final boolean component1() {
        return this.hasUpdate;
    }

    public final String component10() {
        return this.updateType;
    }

    public final String component11() {
        return this.appStoreUrl;
    }

    public final String component12() {
        return this.webDownloadUrl;
    }

    public final NoticeConfig component13() {
        return this.noticeConfig;
    }

    public final boolean component2() {
        return this.forceUpdate;
    }

    public final String component3() {
        return this.patchUrl;
    }

    public final String component4() {
        return this.patchMd5;
    }

    public final long component5() {
        return this.patchSize;
    }

    public final String component6() {
        return this.installPkgUrl;
    }

    public final long component7() {
        return this.installPkgVersionCode;
    }

    public final String component8() {
        return this.installPkgMd5;
    }

    public final long component9() {
        return this.installPkgSize;
    }

    public final RemoteVersionInfo copy(boolean bl, boolean bl2, String string2, String string3, long l8, String string4, long l9, String string5, long l10, String string6, String string7, String string8, NoticeConfig noticeConfig) {
        Intrinsics.h(string2, "patchUrl");
        Intrinsics.h(string3, "patchMd5");
        Intrinsics.h(string4, "installPkgUrl");
        Intrinsics.h(string5, "installPkgMd5");
        Intrinsics.h(string6, "updateType");
        Intrinsics.h(string7, "appStoreUrl");
        Intrinsics.h(string8, "webDownloadUrl");
        RemoteVersionInfo remoteVersionInfo = new RemoteVersionInfo(bl, bl2, string2, string3, l8, string4, l9, string5, l10, string6, string7, string8, noticeConfig);
        return remoteVersionInfo;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof RemoteVersionInfo;
        if (!n8) {
            return false;
        }
        object = (RemoteVersionInfo)object;
        n8 = this.hasUpdate;
        int n9 = ((RemoteVersionInfo)object).hasUpdate;
        if (n8 != n9) {
            return false;
        }
        n8 = this.forceUpdate;
        n9 = ((RemoteVersionInfo)object).forceUpdate;
        if (n8 != n9) {
            return false;
        }
        Object object2 = this.patchUrl;
        String string2 = ((RemoteVersionInfo)object).patchUrl;
        n8 = Intrinsics.c(object2, string2);
        if (!n8) {
            return false;
        }
        object2 = this.patchMd5;
        string2 = ((RemoteVersionInfo)object).patchMd5;
        n8 = Intrinsics.c(object2, string2);
        if (!n8) {
            return false;
        }
        long l8 = this.patchSize;
        long l9 = ((RemoteVersionInfo)object).patchSize;
        long l10 = l8 - l9;
        n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n8) {
            return false;
        }
        object2 = this.installPkgUrl;
        string2 = ((RemoteVersionInfo)object).installPkgUrl;
        n8 = Intrinsics.c(object2, string2);
        if (!n8) {
            return false;
        }
        l8 = this.installPkgVersionCode;
        l9 = ((RemoteVersionInfo)object).installPkgVersionCode;
        long l11 = l8 - l9;
        n8 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (n8) {
            return false;
        }
        object2 = this.installPkgMd5;
        string2 = ((RemoteVersionInfo)object).installPkgMd5;
        n8 = Intrinsics.c(object2, string2);
        if (!n8) {
            return false;
        }
        l8 = this.installPkgSize;
        l9 = ((RemoteVersionInfo)object).installPkgSize;
        long l12 = l8 - l9;
        n8 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
        if (n8) {
            return false;
        }
        object2 = this.updateType;
        string2 = ((RemoteVersionInfo)object).updateType;
        n8 = Intrinsics.c(object2, string2);
        if (!n8) {
            return false;
        }
        object2 = this.appStoreUrl;
        string2 = ((RemoteVersionInfo)object).appStoreUrl;
        n8 = Intrinsics.c(object2, string2);
        if (!n8) {
            return false;
        }
        object2 = this.webDownloadUrl;
        string2 = ((RemoteVersionInfo)object).webDownloadUrl;
        n8 = Intrinsics.c(object2, string2);
        if (!n8) {
            return false;
        }
        object2 = this.noticeConfig;
        object = ((RemoteVersionInfo)object).noticeConfig;
        boolean bl2 = Intrinsics.c(object2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final String getAppStoreUrl() {
        return this.appStoreUrl;
    }

    public final boolean getForceUpdate() {
        return false;
    }

    public final boolean getHasUpdate() {
        return false;
    }

    public final String getInstallPkgMd5() {
        return this.installPkgMd5;
    }

    public final long getInstallPkgSize() {
        return this.installPkgSize;
    }

    public final String getInstallPkgUrl() {
        return this.installPkgUrl;
    }

    public final long getInstallPkgVersionCode() {
        return this.installPkgVersionCode;
    }

    public final NoticeConfig getNoticeConfig() {
        return this.noticeConfig;
    }

    public final String getPatchMd5() {
        return this.patchMd5;
    }

    public final long getPatchSize() {
        return this.patchSize;
    }

    public final String getPatchUrl() {
        return this.patchUrl;
    }

    public final String getUpdateType() {
        return this.updateType;
    }

    public final String getWebDownloadUrl() {
        return this.webDownloadUrl;
    }

    public int hashCode() {
        int n8 = e.a(this.hasUpdate) * 31;
        int n9 = e.a(this.forceUpdate);
        n8 = (n8 + n9) * 31;
        n9 = this.patchUrl.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.patchMd5.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = s.a(this.patchSize);
        n8 = (n8 + n9) * 31;
        n9 = this.installPkgUrl.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = s.a(this.installPkgVersionCode);
        n8 = (n8 + n9) * 31;
        n9 = this.installPkgMd5.hashCode();
        n8 = (n8 + n9) * 31;
        long l8 = this.installPkgSize;
        n9 = s.a(l8);
        n8 = (n8 + n9) * 31;
        n9 = this.updateType.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.appStoreUrl.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.webDownloadUrl.hashCode();
        n8 = (n8 + n9) * 31;
        NoticeConfig noticeConfig = this.noticeConfig;
        if (noticeConfig == null) {
            n9 = 0;
            noticeConfig = null;
        } else {
            n9 = noticeConfig.hashCode();
        }
        return n8 + n9;
    }

    public String toString() {
        Object object = this;
        boolean bl = this.hasUpdate;
        boolean bl2 = this.forceUpdate;
        String string2 = this.patchUrl;
        String string3 = this.patchMd5;
        long l8 = this.patchSize;
        String string4 = this.installPkgUrl;
        long l9 = this.installPkgVersionCode;
        String string5 = this.installPkgMd5;
        long l10 = this.installPkgSize;
        String string6 = this.updateType;
        String string7 = this.appStoreUrl;
        String string8 = this.webDownloadUrl;
        NoticeConfig noticeConfig = this.noticeConfig;
        object = new StringBuilder();
        ((StringBuilder)object).append("RemoteVersionInfo(hasUpdate=");
        ((StringBuilder)object).append(bl);
        ((StringBuilder)object).append(", forceUpdate=");
        ((StringBuilder)object).append(bl2);
        ((StringBuilder)object).append(", patchUrl=");
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append(", patchMd5=");
        ((StringBuilder)object).append(string3);
        ((StringBuilder)object).append(", patchSize=");
        ((StringBuilder)object).append(l8);
        ((StringBuilder)object).append(", installPkgUrl=");
        ((StringBuilder)object).append(string4);
        ((StringBuilder)object).append(", installPkgVersionCode=");
        ((StringBuilder)object).append(l9);
        ((StringBuilder)object).append(", installPkgMd5=");
        ((StringBuilder)object).append(string5);
        ((StringBuilder)object).append(", installPkgSize=");
        ((StringBuilder)object).append(l10);
        ((StringBuilder)object).append(", updateType=");
        ((StringBuilder)object).append(string6);
        ((StringBuilder)object).append(", appStoreUrl=");
        ((StringBuilder)object).append(string7);
        ((StringBuilder)object).append(", webDownloadUrl=");
        ((StringBuilder)object).append(string8);
        ((StringBuilder)object).append(", noticeConfig=");
        ((StringBuilder)object).append(noticeConfig);
        ((StringBuilder)object).append(")");
        return ((StringBuilder)object).toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        int n9 = this.hasUpdate;
        parcel.writeInt(n9);
        int n10 = this.forceUpdate;
        parcel.writeInt(n10);
        Object object = this.patchUrl;
        parcel.writeString((String)object);
        object = this.patchMd5;
        parcel.writeString((String)object);
        long l8 = this.patchSize;
        parcel.writeLong(l8);
        object = this.installPkgUrl;
        parcel.writeString((String)object);
        l8 = this.installPkgVersionCode;
        parcel.writeLong(l8);
        object = this.installPkgMd5;
        parcel.writeString((String)object);
        l8 = this.installPkgSize;
        parcel.writeLong(l8);
        object = this.updateType;
        parcel.writeString((String)object);
        object = this.appStoreUrl;
        parcel.writeString((String)object);
        object = this.webDownloadUrl;
        parcel.writeString((String)object);
        object = this.noticeConfig;
        if (object == null) {
            n8 = 0;
            parcel.writeInt(0);
        } else {
            int n11 = 1;
            parcel.writeInt(n11);
            ((NoticeConfig)object).writeToParcel(parcel, n8);
        }
    }
}

