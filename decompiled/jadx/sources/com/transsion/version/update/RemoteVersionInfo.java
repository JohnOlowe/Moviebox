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
    public static final Parcelable.Creator<RemoteVersionInfo> CREATOR = new a();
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

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final RemoteVersionInfo createFromParcel(Parcel parcel) {
            boolean z10;
            NoticeConfig noticeConfig;
            Parcel parcel2 = parcel;
            Intrinsics.h(parcel2, "parcel");
            boolean z11 = true;
            if (parcel.readInt() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (parcel.readInt() == 0) {
                z11 = false;
            }
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            long readLong = parcel.readLong();
            String readString3 = parcel.readString();
            long readLong2 = parcel.readLong();
            String readString4 = parcel.readString();
            long readLong3 = parcel.readLong();
            String readString5 = parcel.readString();
            String readString6 = parcel.readString();
            String readString7 = parcel.readString();
            if (parcel.readInt() == 0) {
                noticeConfig = null;
            } else {
                noticeConfig = NoticeConfig.CREATOR.createFromParcel(parcel2);
            }
            return new RemoteVersionInfo(z10, z11, readString, readString2, readLong, readString3, readLong2, readString4, readLong3, readString5, readString6, readString7, noticeConfig);
        }

        /* renamed from: b */
        public final RemoteVersionInfo[] newArray(int i11) {
            return new RemoteVersionInfo[i11];
        }
    }

    public RemoteVersionInfo(boolean z10, boolean z11, String str, String str2, long j11, String str3, long j12, String str4, long j13, String str5, String str6, String str7, NoticeConfig noticeConfig2) {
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
        this.hasUpdate = z10;
        this.forceUpdate = z11;
        this.patchUrl = str;
        this.patchMd5 = str2;
        this.patchSize = j11;
        this.installPkgUrl = str8;
        this.installPkgVersionCode = j12;
        this.installPkgMd5 = str9;
        this.installPkgSize = j13;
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

    public static /* synthetic */ RemoteVersionInfo copy$default(RemoteVersionInfo remoteVersionInfo, boolean z10, boolean z11, String str, String str2, long j11, String str3, long j12, String str4, long j13, String str5, String str6, String str7, NoticeConfig noticeConfig2, int i11, Object obj) {
        boolean z12;
        boolean z13;
        String str8;
        String str9;
        long j14;
        String str10;
        long j15;
        String str11;
        long j16;
        String str12;
        String str13;
        String str14;
        NoticeConfig noticeConfig3;
        RemoteVersionInfo remoteVersionInfo2 = remoteVersionInfo;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            z12 = remoteVersionInfo2.hasUpdate;
        } else {
            z12 = z10;
        }
        if ((i12 & 2) != 0) {
            z13 = remoteVersionInfo2.forceUpdate;
        } else {
            z13 = z11;
        }
        if ((i12 & 4) != 0) {
            str8 = remoteVersionInfo2.patchUrl;
        } else {
            str8 = str;
        }
        if ((i12 & 8) != 0) {
            str9 = remoteVersionInfo2.patchMd5;
        } else {
            str9 = str2;
        }
        if ((i12 & 16) != 0) {
            j14 = remoteVersionInfo2.patchSize;
        } else {
            j14 = j11;
        }
        if ((i12 & 32) != 0) {
            str10 = remoteVersionInfo2.installPkgUrl;
        } else {
            str10 = str3;
        }
        if ((i12 & 64) != 0) {
            j15 = remoteVersionInfo2.installPkgVersionCode;
        } else {
            j15 = j12;
        }
        if ((i12 & 128) != 0) {
            str11 = remoteVersionInfo2.installPkgMd5;
        } else {
            str11 = str4;
        }
        if ((i12 & 256) != 0) {
            j16 = remoteVersionInfo2.installPkgSize;
        } else {
            j16 = j13;
        }
        if ((i12 & 512) != 0) {
            str12 = remoteVersionInfo2.updateType;
        } else {
            str12 = str5;
        }
        if ((i12 & 1024) != 0) {
            str13 = remoteVersionInfo2.appStoreUrl;
        } else {
            str13 = str6;
        }
        String str15 = str13;
        if ((i12 & 2048) != 0) {
            str14 = remoteVersionInfo2.webDownloadUrl;
        } else {
            str14 = str7;
        }
        if ((i12 & 4096) != 0) {
            noticeConfig3 = remoteVersionInfo2.noticeConfig;
        } else {
            noticeConfig3 = noticeConfig2;
        }
        return remoteVersionInfo.copy(z12, z13, str8, str9, j14, str10, j15, str11, j16, str12, str15, str14, noticeConfig3);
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

    public final RemoteVersionInfo copy(boolean z10, boolean z11, String str, String str2, long j11, String str3, long j12, String str4, long j13, String str5, String str6, String str7, NoticeConfig noticeConfig2) {
        boolean z12 = z10;
        Intrinsics.h(str, "patchUrl");
        Intrinsics.h(str2, "patchMd5");
        Intrinsics.h(str3, "installPkgUrl");
        Intrinsics.h(str4, "installPkgMd5");
        Intrinsics.h(str5, "updateType");
        Intrinsics.h(str6, "appStoreUrl");
        Intrinsics.h(str7, "webDownloadUrl");
        return new RemoteVersionInfo(z10, z11, str, str2, j11, str3, j12, str4, j13, str5, str6, str7, noticeConfig2);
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
        int i11;
        int a11 = ((((((((((((((((((((((e.a(this.hasUpdate) * 31) + e.a(this.forceUpdate)) * 31) + this.patchUrl.hashCode()) * 31) + this.patchMd5.hashCode()) * 31) + s.a(this.patchSize)) * 31) + this.installPkgUrl.hashCode()) * 31) + s.a(this.installPkgVersionCode)) * 31) + this.installPkgMd5.hashCode()) * 31) + s.a(this.installPkgSize)) * 31) + this.updateType.hashCode()) * 31) + this.appStoreUrl.hashCode()) * 31) + this.webDownloadUrl.hashCode()) * 31;
        NoticeConfig noticeConfig2 = this.noticeConfig;
        if (noticeConfig2 == null) {
            i11 = 0;
        } else {
            i11 = noticeConfig2.hashCode();
        }
        return a11 + i11;
    }

    public String toString() {
        boolean z10 = this.hasUpdate;
        boolean z11 = this.forceUpdate;
        String str = this.patchUrl;
        String str2 = this.patchMd5;
        long j11 = this.patchSize;
        String str3 = this.installPkgUrl;
        long j12 = this.installPkgVersionCode;
        String str4 = this.installPkgMd5;
        long j13 = this.installPkgSize;
        String str5 = this.updateType;
        String str6 = this.appStoreUrl;
        String str7 = this.webDownloadUrl;
        NoticeConfig noticeConfig2 = this.noticeConfig;
        return "RemoteVersionInfo(hasUpdate=" + z10 + ", forceUpdate=" + z11 + ", patchUrl=" + str + ", patchMd5=" + str2 + ", patchSize=" + j11 + ", installPkgUrl=" + str3 + ", installPkgVersionCode=" + j12 + ", installPkgMd5=" + str4 + ", installPkgSize=" + j13 + ", updateType=" + str5 + ", appStoreUrl=" + str6 + ", webDownloadUrl=" + str7 + ", noticeConfig=" + noticeConfig2 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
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
        noticeConfig2.writeToParcel(parcel, i11);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ RemoteVersionInfo(boolean r21, boolean r22, java.lang.String r23, java.lang.String r24, long r25, java.lang.String r27, long r28, java.lang.String r30, long r31, java.lang.String r33, java.lang.String r34, java.lang.String r35, com.transsion.version.update.NoticeConfig r36, int r37, kotlin.jvm.internal.DefaultConstructorMarker r38) {
        /*
            r20 = this;
            r0 = r37
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r4 = r2
            goto L_0x000b
        L_0x0009:
            r4 = r21
        L_0x000b:
            r1 = r0 & 2
            if (r1 == 0) goto L_0x0011
            r5 = r2
            goto L_0x0013
        L_0x0011:
            r5 = r22
        L_0x0013:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L_0x001e
            java.lang.String r1 = com.transsion.version.update.b.a()
            r16 = r1
            goto L_0x0020
        L_0x001e:
            r16 = r33
        L_0x0020:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            java.lang.String r2 = ""
            if (r1 == 0) goto L_0x0029
            r17 = r2
            goto L_0x002b
        L_0x0029:
            r17 = r34
        L_0x002b:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L_0x0032
            r18 = r2
            goto L_0x0034
        L_0x0032:
            r18 = r35
        L_0x0034:
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L_0x003c
            r0 = 0
            r19 = r0
            goto L_0x003e
        L_0x003c:
            r19 = r36
        L_0x003e:
            r3 = r20
            r6 = r23
            r7 = r24
            r8 = r25
            r10 = r27
            r11 = r28
            r13 = r30
            r14 = r31
            r3.<init>(r4, r5, r6, r7, r8, r10, r11, r13, r14, r16, r17, r18, r19)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.version.update.RemoteVersionInfo.<init>(boolean, boolean, java.lang.String, java.lang.String, long, java.lang.String, long, java.lang.String, long, java.lang.String, java.lang.String, java.lang.String, com.transsion.version.update.NoticeConfig, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
