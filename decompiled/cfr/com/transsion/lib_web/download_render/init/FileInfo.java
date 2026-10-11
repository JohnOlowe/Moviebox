/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.download_render.init;

import androidx.collection.s;
import kotlin.jvm.internal.Intrinsics;

public final class FileInfo {
    private final String path;
    private final long size;
    private final long upgradeTime;
    private final String url;
    private final long usedTime;

    public FileInfo(String string2, long l8, long l9, long l10, String string3) {
        Intrinsics.h(string2, "url");
        Intrinsics.h(string3, "path");
        this.url = string2;
        this.size = l8;
        this.usedTime = l9;
        this.upgradeTime = l10;
        this.path = string3;
    }

    public static /* synthetic */ FileInfo copy$default(FileInfo fileInfo, String string2, long l8, long l9, long l10, String string3, int n8, Object object) {
        FileInfo fileInfo2 = fileInfo;
        int n9 = n8 & 1;
        String string4 = n9 != 0 ? fileInfo.url : string2;
        int n10 = n8 & 2;
        long l11 = n10 != 0 ? fileInfo2.size : l8;
        int n11 = n8 & 4;
        long l12 = n11 != 0 ? fileInfo2.usedTime : l9;
        int n12 = n8 & 8;
        long l13 = n12 != 0 ? fileInfo2.upgradeTime : l10;
        int n13 = n8 & 0x10;
        String string5 = n13 != 0 ? fileInfo2.path : string3;
        string2 = string4;
        l8 = l11;
        l9 = l12;
        l10 = l13;
        string3 = string5;
        return fileInfo.copy(string4, l11, l12, l13, string5);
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

    public final FileInfo copy(String string2, long l8, long l9, long l10, String string3) {
        Intrinsics.h(string2, "url");
        Intrinsics.h(string3, "path");
        FileInfo fileInfo = new FileInfo(string2, l8, l9, l10, string3);
        return fileInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof FileInfo;
        if (!n8) {
            return false;
        }
        object = (FileInfo)object;
        String string2 = this.url;
        String string3 = ((FileInfo)object).url;
        n8 = Intrinsics.c(string2, string3);
        if (!n8) {
            return false;
        }
        long l8 = this.size;
        long l9 = ((FileInfo)object).size;
        long l10 = l8 - l9;
        n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n8) {
            return false;
        }
        l8 = this.usedTime;
        l9 = ((FileInfo)object).usedTime;
        long l11 = l8 - l9;
        n8 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (n8) {
            return false;
        }
        l8 = this.upgradeTime;
        l9 = ((FileInfo)object).upgradeTime;
        long l12 = l8 - l9;
        n8 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
        if (n8) {
            return false;
        }
        string2 = this.path;
        object = ((FileInfo)object).path;
        boolean bl2 = Intrinsics.c(string2, object);
        if (!bl2) {
            return false;
        }
        return bl;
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
        int n8 = this.url.hashCode() * 31;
        int n9 = s.a(this.size);
        n8 = (n8 + n9) * 31;
        n9 = s.a(this.usedTime);
        n8 = (n8 + n9) * 31;
        n9 = s.a(this.upgradeTime);
        n8 = (n8 + n9) * 31;
        n9 = this.path.hashCode();
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.url;
        long l8 = this.size;
        long l9 = this.usedTime;
        long l10 = this.upgradeTime;
        String string3 = this.path;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FileInfo(url=");
        stringBuilder.append(string2);
        stringBuilder.append(", size=");
        stringBuilder.append(l8);
        stringBuilder.append(", usedTime=");
        stringBuilder.append(l9);
        stringBuilder.append(", upgradeTime=");
        stringBuilder.append(l10);
        stringBuilder.append(", path=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

