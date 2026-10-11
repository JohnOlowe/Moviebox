package com.transsion.lib_web.download_render.init;

import androidx.annotation.Keep;
import androidx.collection.s;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/transsion/lib_web/download_render/init/FileInfo;", "", "url", "", "size", "", "usedTime", "upgradeTime", "path", "<init>", "(Ljava/lang/String;JJJLjava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "getSize", "()J", "getUsedTime", "getUpgradeTime", "getPath", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "lib_web_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class FileInfo {
    private final String path;
    private final long size;
    private final long upgradeTime;
    private final String url;
    private final long usedTime;

    public FileInfo(String str, long j11, long j12, long j13, String str2) {
        Intrinsics.h(str, "url");
        Intrinsics.h(str2, "path");
        this.url = str;
        this.size = j11;
        this.usedTime = j12;
        this.upgradeTime = j13;
        this.path = str2;
    }

    public static /* synthetic */ FileInfo copy$default(FileInfo fileInfo, String str, long j11, long j12, long j13, String str2, int i11, Object obj) {
        String str3;
        long j14;
        long j15;
        long j16;
        String str4;
        FileInfo fileInfo2 = fileInfo;
        if ((i11 & 1) != 0) {
            str3 = fileInfo2.url;
        } else {
            str3 = str;
        }
        if ((i11 & 2) != 0) {
            j14 = fileInfo2.size;
        } else {
            j14 = j11;
        }
        if ((i11 & 4) != 0) {
            j15 = fileInfo2.usedTime;
        } else {
            j15 = j12;
        }
        if ((i11 & 8) != 0) {
            j16 = fileInfo2.upgradeTime;
        } else {
            j16 = j13;
        }
        if ((i11 & 16) != 0) {
            str4 = fileInfo2.path;
        } else {
            str4 = str2;
        }
        return fileInfo.copy(str3, j14, j15, j16, str4);
    }

    public final String component1() {
        return this.url;
    }

    public final long component2() {
        return this.size;
    }

    public final long component3() {
        return this.usedTime;
    }

    public final long component4() {
        return this.upgradeTime;
    }

    public final String component5() {
        return this.path;
    }

    public final FileInfo copy(String str, long j11, long j12, long j13, String str2) {
        Intrinsics.h(str, "url");
        String str3 = str2;
        Intrinsics.h(str3, "path");
        return new FileInfo(str, j11, j12, j13, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FileInfo)) {
            return false;
        }
        FileInfo fileInfo = (FileInfo) obj;
        if (Intrinsics.c(this.url, fileInfo.url) && this.size == fileInfo.size && this.usedTime == fileInfo.usedTime && this.upgradeTime == fileInfo.upgradeTime && Intrinsics.c(this.path, fileInfo.path)) {
            return true;
        }
        return false;
    }

    public final String getPath() {
        return this.path;
    }

    public final long getSize() {
        return this.size;
    }

    public final long getUpgradeTime() {
        return this.upgradeTime;
    }

    public final String getUrl() {
        return this.url;
    }

    public final long getUsedTime() {
        return this.usedTime;
    }

    public int hashCode() {
        return (((((((this.url.hashCode() * 31) + s.a(this.size)) * 31) + s.a(this.usedTime)) * 31) + s.a(this.upgradeTime)) * 31) + this.path.hashCode();
    }

    public String toString() {
        String str = this.url;
        long j11 = this.size;
        long j12 = this.usedTime;
        long j13 = this.upgradeTime;
        String str2 = this.path;
        return "FileInfo(url=" + str + ", size=" + j11 + ", usedTime=" + j12 + ", upgradeTime=" + j13 + ", path=" + str2 + ")";
    }
}
