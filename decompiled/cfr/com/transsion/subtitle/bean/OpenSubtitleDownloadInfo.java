/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.bean;

import kotlin.jvm.internal.Intrinsics;

public final class OpenSubtitleDownloadInfo {
    private final String fileName;
    private final String link;
    private final int remaining;
    private final String resetTimeUtc;

    public OpenSubtitleDownloadInfo(String string2, String string3, int n8, String string4) {
        Intrinsics.h(string2, "link");
        Intrinsics.h(string3, "fileName");
        Intrinsics.h(string4, "resetTimeUtc");
        this.link = string2;
        this.fileName = string3;
        this.remaining = n8;
        this.resetTimeUtc = string4;
    }

    public static /* synthetic */ OpenSubtitleDownloadInfo copy$default(OpenSubtitleDownloadInfo openSubtitleDownloadInfo, String string2, String string3, int n8, String string4, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            string2 = openSubtitleDownloadInfo.link;
        }
        if ((n10 = n9 & 2) != 0) {
            string3 = openSubtitleDownloadInfo.fileName;
        }
        if ((n10 = n9 & 4) != 0) {
            n8 = openSubtitleDownloadInfo.remaining;
        }
        if ((n9 &= 8) != 0) {
            string4 = openSubtitleDownloadInfo.resetTimeUtc;
        }
        return openSubtitleDownloadInfo.copy(string2, string3, n8, string4);
    }

    public final String component1() {
        return this.link;
    }

    public final String component2() {
        return this.fileName;
    }

    public final int component3() {
        return this.remaining;
    }

    public final String component4() {
        return this.resetTimeUtc;
    }

    public final OpenSubtitleDownloadInfo copy(String string2, String string3, int n8, String string4) {
        Intrinsics.h(string2, "link");
        Intrinsics.h(string3, "fileName");
        Intrinsics.h(string4, "resetTimeUtc");
        OpenSubtitleDownloadInfo openSubtitleDownloadInfo = new OpenSubtitleDownloadInfo(string2, string3, n8, string4);
        return openSubtitleDownloadInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof OpenSubtitleDownloadInfo;
        if (n8 == 0) {
            return false;
        }
        object = (OpenSubtitleDownloadInfo)object;
        String string2 = this.link;
        String string3 = ((OpenSubtitleDownloadInfo)object).link;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.fileName;
        string3 = ((OpenSubtitleDownloadInfo)object).fileName;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.remaining;
        int n9 = ((OpenSubtitleDownloadInfo)object).remaining;
        if (n8 != n9) {
            return false;
        }
        string2 = this.resetTimeUtc;
        object = ((OpenSubtitleDownloadInfo)object).resetTimeUtc;
        boolean bl2 = Intrinsics.c(string2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final String getLink() {
        return this.link;
    }

    public final int getRemaining() {
        return this.remaining;
    }

    public final String getResetTimeUtc() {
        return this.resetTimeUtc;
    }

    public int hashCode() {
        int n8 = this.link.hashCode() * 31;
        int n9 = this.fileName.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.remaining;
        n8 = (n8 + n9) * 31;
        n9 = this.resetTimeUtc.hashCode();
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.link;
        String string3 = this.fileName;
        int n8 = this.remaining;
        String string4 = this.resetTimeUtc;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("OpenSubtitleDownloadInfo(link=");
        stringBuilder.append(string2);
        stringBuilder.append(", fileName=");
        stringBuilder.append(string3);
        stringBuilder.append(", remaining=");
        stringBuilder.append(n8);
        stringBuilder.append(", resetTimeUtc=");
        stringBuilder.append(string4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

