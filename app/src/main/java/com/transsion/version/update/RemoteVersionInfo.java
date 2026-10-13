package com.transsion.version.update;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.collection.s;
import androidx.compose.foundation.e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B}\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0006HÆ\u0003J\t\u0010)\u001a\u00020\u0006HÆ\u0003J\t\u0010*\u001a\u00020\tHÆ\u0003J\t\u0010+\u001a\u00020\u0006HÆ\u0003J\t\u0010,\u001a\u00020\tHÆ\u0003J\t\u0010-\u001a\u00020\u0006HÆ\u0003J\t\u0010.\u001a\u00020\tHÆ\u0003J\t\u0010/\u001a\u00020\u0006HÆ\u0003J\t\u00100\u001a\u00020\u0006HÆ\u0003J\t\u00101\u001a\u00020\u0006HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u0001\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001J\u0006\u00104\u001a\u000205J\u0013\u00106\u001a\u00020\u00032\b\u00107\u001a\u0004\u0018\u000108HÖ\u0003J\t\u00109\u001a\u000205HÖ\u0001J\t\u0010:\u001a\u00020\u0006HÖ\u0001J\u0016\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u000205R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0011\u0010\f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0011\u0010\r\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0011\u0010\u000e\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u0011\u0010\u000f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u0011\u0010\u0010\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0019R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%¨\u0006@"}, d2 = {"Lcom/transsion/version/update/RemoteVersionInfo;", "Landroid/os/Parcelable;", "hasUpdate", "", "forceUpdate", "patchUrl", "", "patchMd5", "patchSize", "", "installPkgUrl", "installPkgVersionCode", "installPkgMd5", "installPkgSize", "updateType", "appStoreUrl", "webDownloadUrl", "noticeConfig", "Lcom/transsion/version/update/NoticeConfig;", "<init>", "(ZZLjava/lang/String;Ljava/lang/String;JLjava/lang/String;JLjava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/version/update/NoticeConfig;)V", "getHasUpdate", "()Z", "getForceUpdate", "getPatchUrl", "()Ljava/lang/String;", "getPatchMd5", "getPatchSize", "()J", "getInstallPkgUrl", "getInstallPkgVersionCode", "getInstallPkgMd5", "getInstallPkgSize", "getUpdateType", "getAppStoreUrl", "getWebDownloadUrl", "getNoticeConfig", "()Lcom/transsion/version/update/NoticeConfig;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Update_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class RemoteVersionInfo implements Parcelable {
    public static final Parcelable.Creator<RemoteVersionInfo> CREATOR = new RemoteVersionInfo$a();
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

    public RemoteVersionInfo(boolean z, boolean z2, String str, String str2, long j, String str3, long j2, String str4, long j3, String str5, String str6, String str7, NoticeConfig noticeConfig2) {
        String str8 = str3;
        String str9 = str4;
        String str10 = str5;
        String str11 = str6;
        String str12 = str7;
        Intrinsics.h(str, "patchUrl");
        Intrinsics.h(str2, "patchMd5");
        Intrinsics.h(str8, "installPkgUrl");
        Intrinsics.h(str9, "installPkgMd5");
        Intrinsics.h(str10, "updateType");
        Intrinsics.h(str11, "appStoreUrl");
        Intrinsics.h(str12, "webDownloadUrl");
        this.hasUpdate = z;
        this.forceUpdate = z2;
        this.patchUrl = str;
        this.patchMd5 = str2;
        this.patchSize = j;
        this.installPkgUrl = str8;
        this.installPkgVersionCode = j2;
        this.installPkgMd5 = str9;
        this.installPkgSize = j3;
        this.updateType = str10;
        this.appStoreUrl = str11;
        this.webDownloadUrl = str12;
        this.noticeConfig = noticeConfig2;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RemoteVersionInfo)) {
            return false;
        }
        RemoteVersionInfo remoteVersionInfo = (RemoteVersionInfo) obj;
        if (this.hasUpdate == remoteVersionInfo.hasUpdate && this.forceUpdate == remoteVersionInfo.forceUpdate && Intrinsics.c(this.patchUrl, remoteVersionInfo.patchUrl) && Intrinsics.c(this.patchMd5, remoteVersionInfo.patchMd5) && this.patchSize == remoteVersionInfo.patchSize && Intrinsics.c(this.installPkgUrl, remoteVersionInfo.installPkgUrl) && this.installPkgVersionCode == remoteVersionInfo.installPkgVersionCode && Intrinsics.c(this.installPkgMd5, remoteVersionInfo.installPkgMd5) && this.installPkgSize == remoteVersionInfo.installPkgSize && Intrinsics.c(this.updateType, remoteVersionInfo.updateType) && Intrinsics.c(this.appStoreUrl, remoteVersionInfo.appStoreUrl) && Intrinsics.c(this.webDownloadUrl, remoteVersionInfo.webDownloadUrl) && Intrinsics.c(this.noticeConfig, remoteVersionInfo.noticeConfig)) {
            return true;
        }
        return false;
    }

    public final boolean getForceUpdate() {
        return false;
    }

    public final boolean getHasUpdate() {
        return false;
    }

    public static /* synthetic */ RemoteVersionInfo copy$default(RemoteVersionInfo remoteVersionInfo, boolean z, boolean z2, String str, String str2, long j, String str3, long j2, String str4, long j3, String str5, String str6, String str7, NoticeConfig noticeConfig2, int i, Object obj) {
        boolean z3;
        boolean z4;
        String str8;
        String str9;
        long j4;
        String str10;
        long j5;
        String str11;
        long j6;
        String str12;
        String str13;
        String str14;
        NoticeConfig noticeConfig3;
        RemoteVersionInfo remoteVersionInfo2 = remoteVersionInfo;
        int i2 = i;
        if ((i2 & 1) != 0) {
            z3 = remoteVersionInfo2.hasUpdate;
        } else {
            z3 = z;
        }
        if ((i2 & 2) != 0) {
            z4 = remoteVersionInfo2.forceUpdate;
        } else {
            z4 = z2;
        }
        if ((i2 & 4) != 0) {
            str8 = remoteVersionInfo2.patchUrl;
        } else {
            str8 = str;
        }
        if ((i2 & 8) != 0) {
            str9 = remoteVersionInfo2.patchMd5;
        } else {
            str9 = str2;
        }
        if ((i2 & 16) != 0) {
            j4 = remoteVersionInfo2.patchSize;
        } else {
            j4 = j;
        }
        if ((i2 & 32) != 0) {
            str10 = remoteVersionInfo2.installPkgUrl;
        } else {
            str10 = str3;
        }
        if ((i2 & 64) != 0) {
            j5 = remoteVersionInfo2.installPkgVersionCode;
        } else {
            j5 = j2;
        }
        if ((i2 & 128) != 0) {
            str11 = remoteVersionInfo2.installPkgMd5;
        } else {
            str11 = str4;
        }
        if ((i2 & 256) != 0) {
            j6 = remoteVersionInfo2.installPkgSize;
        } else {
            j6 = j3;
        }
        if ((i2 & 512) != 0) {
            str12 = remoteVersionInfo2.updateType;
        } else {
            str12 = str5;
        }
        if ((i2 & 1024) != 0) {
            str13 = remoteVersionInfo2.appStoreUrl;
        } else {
            str13 = str6;
        }
        String str15 = str13;
        if ((i2 & 2048) != 0) {
            str14 = remoteVersionInfo2.webDownloadUrl;
        } else {
            str14 = str7;
        }
        if ((i2 & 4096) != 0) {
            noticeConfig3 = remoteVersionInfo2.noticeConfig;
        } else {
            noticeConfig3 = noticeConfig2;
        }
        return remoteVersionInfo.copy(z3, z4, str8, str9, j4, str10, j5, str11, j6, str12, str15, str14, noticeConfig3);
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

    public final RemoteVersionInfo copy(boolean z, boolean z2, String str, String str2, long j, String str3, long j2, String str4, long j3, String str5, String str6, String str7, NoticeConfig noticeConfig2) {
        boolean z3 = z;
        Intrinsics.h(str, "patchUrl");
        Intrinsics.h(str2, "patchMd5");
        Intrinsics.h(str3, "installPkgUrl");
        Intrinsics.h(str4, "installPkgMd5");
        Intrinsics.h(str5, "updateType");
        Intrinsics.h(str6, "appStoreUrl");
        Intrinsics.h(str7, "webDownloadUrl");
        return new RemoteVersionInfo(z, z2, str, str2, j, str3, j2, str4, j3, str5, str6, str7, noticeConfig2);
    }

    public final String getAppStoreUrl() {
        return this.appStoreUrl;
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
        int i;
        int a = ((((((((((((((((((((((e.a(this.hasUpdate) * 31) + e.a(this.forceUpdate)) * 31) + this.patchUrl.hashCode()) * 31) + this.patchMd5.hashCode()) * 31) + s.a(this.patchSize)) * 31) + this.installPkgUrl.hashCode()) * 31) + s.a(this.installPkgVersionCode)) * 31) + this.installPkgMd5.hashCode()) * 31) + s.a(this.installPkgSize)) * 31) + this.updateType.hashCode()) * 31) + this.appStoreUrl.hashCode()) * 31) + this.webDownloadUrl.hashCode()) * 31;
        NoticeConfig noticeConfig2 = this.noticeConfig;
        if (noticeConfig2 == null) {
            i = 0;
        } else {
            i = noticeConfig2.hashCode();
        }
        return a + i;
    }

    public String toString() {
        boolean z = this.hasUpdate;
        boolean z2 = this.forceUpdate;
        String str = this.patchUrl;
        String str2 = this.patchMd5;
        long j = this.patchSize;
        String str3 = this.installPkgUrl;
        long j2 = this.installPkgVersionCode;
        String str4 = this.installPkgMd5;
        long j3 = this.installPkgSize;
        String str5 = this.updateType;
        String str6 = this.appStoreUrl;
        String str7 = this.webDownloadUrl;
        NoticeConfig noticeConfig2 = this.noticeConfig;
        return "RemoteVersionInfo(hasUpdate=" + z + ", forceUpdate=" + z2 + ", patchUrl=" + str + ", patchMd5=" + str2 + ", patchSize=" + j + ", installPkgUrl=" + str3 + ", installPkgVersionCode=" + j2 + ", installPkgMd5=" + str4 + ", installPkgSize=" + j3 + ", updateType=" + str5 + ", appStoreUrl=" + str6 + ", webDownloadUrl=" + str7 + ", noticeConfig=" + noticeConfig2 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i) {
        Intrinsics.h(parcel, "dest");
        parcel.writeInt(this.hasUpdate ? 1 : 0);
        parcel.writeInt(this.forceUpdate ? 1 : 0);
        parcel.writeString(this.patchUrl);
        parcel.writeString(this.patchMd5);
        parcel.writeLong(this.patchSize);
        parcel.writeString(this.installPkgUrl);
        parcel.writeLong(this.installPkgVersionCode);
        parcel.writeString(this.installPkgMd5);
        parcel.writeLong(this.installPkgSize);
        parcel.writeString(this.updateType);
        parcel.writeString(this.appStoreUrl);
        parcel.writeString(this.webDownloadUrl);
        NoticeConfig noticeConfig2 = this.noticeConfig;
        if (noticeConfig2 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        noticeConfig2.writeToParcel(parcel, i);
    }

        public /* synthetic */ RemoteVersionInfo(boolean z, boolean z2, String str, String str2, long j, String str3, long j2, String str4, long j3, String str5, String str6, String str7, NoticeConfig noticeConfig2, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(
            (i & 1) != 0 ? false : z,
            (i & 2) != 0 ? false : z2,
            str,
            str2,
            j,
            str3,
            j2,
            str4,
            j3,
            (i & 512) != 0 ? com.transsion.version.update.b.a() : str5,
            (i & 1024) != 0 ? "" : str6,
            (i & 2048) != 0 ? "" : str7,
            (i & 4096) != 0 ? null : noticeConfig2
        );
    }
}
