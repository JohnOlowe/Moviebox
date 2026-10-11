/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.download_render.utils;

import kotlin.jvm.internal.Intrinsics;

public final class DownloadData {
    private int downloadFiles;
    private int totalFiles;
    private String url;
    private String version;

    public DownloadData(String string2, String string3, int n8, int n9) {
        Intrinsics.h(string2, "url");
        Intrinsics.h(string3, "version");
        this.url = string2;
        this.version = string3;
        this.totalFiles = n8;
        this.downloadFiles = n9;
    }

    public static /* synthetic */ DownloadData copy$default(DownloadData downloadData, String string2, String string3, int n8, int n9, int n10, Object object) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            string2 = downloadData.url;
        }
        if ((n11 = n10 & 2) != 0) {
            string3 = downloadData.version;
        }
        if ((n11 = n10 & 4) != 0) {
            n8 = downloadData.totalFiles;
        }
        if ((n10 &= 8) != 0) {
            n9 = downloadData.downloadFiles;
        }
        return downloadData.copy(string2, string3, n8, n9);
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

    public final DownloadData copy(String string2, String string3, int n8, int n9) {
        Intrinsics.h(string2, "url");
        Intrinsics.h(string3, "version");
        DownloadData downloadData = new DownloadData(string2, string3, n8, n9);
        return downloadData;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof DownloadData;
        if (n8 == 0) {
            return false;
        }
        object = (DownloadData)object;
        String string2 = this.url;
        String string3 = ((DownloadData)object).url;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.version;
        string3 = ((DownloadData)object).version;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.totalFiles;
        int n9 = ((DownloadData)object).totalFiles;
        if (n8 != n9) {
            return false;
        }
        n8 = this.downloadFiles;
        int n10 = ((DownloadData)object).downloadFiles;
        if (n8 != n10) {
            return false;
        }
        return bl;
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
        int n8 = this.url.hashCode() * 31;
        int n9 = this.version.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.totalFiles;
        n8 = (n8 + n9) * 31;
        n9 = this.downloadFiles;
        return n8 + n9;
    }

    public final void setDownloadFiles(int n8) {
        this.downloadFiles = n8;
    }

    public final void setTotalFiles(int n8) {
        this.totalFiles = n8;
    }

    public final void setUrl(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.url = string2;
    }

    public final void setVersion(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.version = string2;
    }

    public String toString() {
        String string2 = this.url;
        String string3 = this.version;
        int n8 = this.totalFiles;
        int n9 = this.downloadFiles;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DownloadData(url=");
        stringBuilder.append(string2);
        stringBuilder.append(", version=");
        stringBuilder.append(string3);
        stringBuilder.append(", totalFiles=");
        stringBuilder.append(n8);
        stringBuilder.append(", downloadFiles=");
        stringBuilder.append(n9);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

