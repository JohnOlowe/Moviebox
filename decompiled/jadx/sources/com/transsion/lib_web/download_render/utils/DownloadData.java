package com.transsion.lib_web.download_render.utils;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J1\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013¨\u0006 "}, d2 = {"Lcom/transsion/lib_web/download_render/utils/DownloadData;", "", "url", "", "version", "totalFiles", "", "downloadFiles", "<init>", "(Ljava/lang/String;Ljava/lang/String;II)V", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "getVersion", "setVersion", "getTotalFiles", "()I", "setTotalFiles", "(I)V", "getDownloadFiles", "setDownloadFiles", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "lib_web_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class DownloadData {
    private int downloadFiles;
    private int totalFiles;
    private String url;
    private String version;

    public DownloadData(String str, String str2, int i11, int i12) {
        Intrinsics.h(str, "url");
        Intrinsics.h(str2, "version");
        this.url = str;
        this.version = str2;
        this.totalFiles = i11;
        this.downloadFiles = i12;
    }

    public static /* synthetic */ DownloadData copy$default(DownloadData downloadData, String str, String str2, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            str = downloadData.url;
        }
        if ((i13 & 2) != 0) {
            str2 = downloadData.version;
        }
        if ((i13 & 4) != 0) {
            i11 = downloadData.totalFiles;
        }
        if ((i13 & 8) != 0) {
            i12 = downloadData.downloadFiles;
        }
        return downloadData.copy(str, str2, i11, i12);
    }

    public final String component1() {
        return this.url;
    }

    public final String component2() {
        return this.version;
    }

    public final int component3() {
        return this.totalFiles;
    }

    public final int component4() {
        return this.downloadFiles;
    }

    public final DownloadData copy(String str, String str2, int i11, int i12) {
        Intrinsics.h(str, "url");
        Intrinsics.h(str2, "version");
        return new DownloadData(str, str2, i11, i12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DownloadData)) {
            return false;
        }
        DownloadData downloadData = (DownloadData) obj;
        if (Intrinsics.c(this.url, downloadData.url) && Intrinsics.c(this.version, downloadData.version) && this.totalFiles == downloadData.totalFiles && this.downloadFiles == downloadData.downloadFiles) {
            return true;
        }
        return false;
    }

    public final int getDownloadFiles() {
        return this.downloadFiles;
    }

    public final int getTotalFiles() {
        return this.totalFiles;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        return (((((this.url.hashCode() * 31) + this.version.hashCode()) * 31) + this.totalFiles) * 31) + this.downloadFiles;
    }

    public final void setDownloadFiles(int i11) {
        this.downloadFiles = i11;
    }

    public final void setTotalFiles(int i11) {
        this.totalFiles = i11;
    }

    public final void setUrl(String str) {
        Intrinsics.h(str, "<set-?>");
        this.url = str;
    }

    public final void setVersion(String str) {
        Intrinsics.h(str, "<set-?>");
        this.version = str;
    }

    public String toString() {
        String str = this.url;
        String str2 = this.version;
        int i11 = this.totalFiles;
        int i12 = this.downloadFiles;
        return "DownloadData(url=" + str + ", version=" + str2 + ", totalFiles=" + i11 + ", downloadFiles=" + i12 + ")";
    }
}
