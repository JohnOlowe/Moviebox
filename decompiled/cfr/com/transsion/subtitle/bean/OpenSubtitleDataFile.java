/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.bean;

import kotlin.jvm.internal.Intrinsics;

public final class OpenSubtitleDataFile {
    private final int cdNumber;
    private final String fileId;
    private final String fileName;

    public OpenSubtitleDataFile(int n8, String string2, String string3) {
        Intrinsics.h(string2, "fileId");
        Intrinsics.h(string3, "fileName");
        this.cdNumber = n8;
        this.fileId = string2;
        this.fileName = string3;
    }

    public static /* synthetic */ OpenSubtitleDataFile copy$default(OpenSubtitleDataFile openSubtitleDataFile, int n8, String string2, String string3, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = openSubtitleDataFile.cdNumber;
        }
        if ((n10 = n9 & 2) != 0) {
            string2 = openSubtitleDataFile.fileId;
        }
        if ((n9 &= 4) != 0) {
            string3 = openSubtitleDataFile.fileName;
        }
        return openSubtitleDataFile.copy(n8, string2, string3);
    }

    public final int component1() {
        return this.cdNumber;
    }

    public final String component2() {
        return this.fileId;
    }

    public final String component3() {
        return this.fileName;
    }

    public final OpenSubtitleDataFile copy(int n8, String string2, String string3) {
        Intrinsics.h(string2, "fileId");
        Intrinsics.h(string3, "fileName");
        OpenSubtitleDataFile openSubtitleDataFile = new OpenSubtitleDataFile(n8, string2, string3);
        return openSubtitleDataFile;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof OpenSubtitleDataFile;
        if (n8 == 0) {
            return false;
        }
        object = (OpenSubtitleDataFile)object;
        n8 = this.cdNumber;
        int n9 = ((OpenSubtitleDataFile)object).cdNumber;
        if (n8 != n9) {
            return false;
        }
        String string2 = this.fileId;
        String string3 = ((OpenSubtitleDataFile)object).fileId;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.fileName;
        object = ((OpenSubtitleDataFile)object).fileName;
        boolean bl2 = Intrinsics.c(string2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final int getCdNumber() {
        return this.cdNumber;
    }

    public final String getFileId() {
        return this.fileId;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public int hashCode() {
        int n8 = this.cdNumber * 31;
        int n9 = this.fileId.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.fileName.hashCode();
        return n8 + n9;
    }

    public String toString() {
        int n8 = this.cdNumber;
        String string2 = this.fileId;
        String string3 = this.fileName;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("OpenSubtitleDataFile(cdNumber=");
        stringBuilder.append(n8);
        stringBuilder.append(", fileId=");
        stringBuilder.append(string2);
        stringBuilder.append(", fileName=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

