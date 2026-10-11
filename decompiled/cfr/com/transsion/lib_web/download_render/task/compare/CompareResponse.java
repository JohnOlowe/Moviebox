/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.download_render.task.compare;

import androidx.collection.s;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class CompareResponse {
    private final List copyFileList;
    private final List downloadFileList;
    private final List removeFileList;
    private final long totalFileSize;

    public CompareResponse(List list2, List list3, List list4, long l8) {
        Intrinsics.h(list2, "removeFileList");
        Intrinsics.h(list3, "copyFileList");
        Intrinsics.h(list4, "downloadFileList");
        this.removeFileList = list2;
        this.copyFileList = list3;
        this.downloadFileList = list4;
        this.totalFileSize = l8;
    }

    public static /* synthetic */ CompareResponse copy$default(CompareResponse compareResponse, List list2, List object, List list3, long l8, int n8, Object object2) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = compareResponse.removeFileList;
        }
        if ((n9 = n8 & 2) != 0) {
            object = compareResponse.copyFileList;
        }
        object2 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            list3 = compareResponse.downloadFileList;
        }
        List list4 = list3;
        n10 = n8 & 8;
        if (n10 != 0) {
            l8 = compareResponse.totalFileSize;
        }
        object = compareResponse;
        list3 = list2;
        return compareResponse.copy(list2, (List)object2, list4, l8);
    }

    public final List component1() {
        return this.removeFileList;
    }

    public final List component2() {
        return this.copyFileList;
    }

    public final List component3() {
        return this.downloadFileList;
    }

    public final long component4() {
        return this.totalFileSize;
    }

    public final CompareResponse copy(List list2, List list3, List list4, long l8) {
        Intrinsics.h(list2, "removeFileList");
        Intrinsics.h(list3, "copyFileList");
        Intrinsics.h(list4, "downloadFileList");
        CompareResponse compareResponse = new CompareResponse(list2, list3, list4, l8);
        return compareResponse;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof CompareResponse;
        if (!bl2) {
            return false;
        }
        object = (CompareResponse)object;
        List list2 = this.removeFileList;
        List list3 = ((CompareResponse)object).removeFileList;
        bl2 = Intrinsics.c(list2, list3);
        if (!bl2) {
            return false;
        }
        list2 = this.copyFileList;
        list3 = ((CompareResponse)object).copyFileList;
        bl2 = Intrinsics.c(list2, list3);
        if (!bl2) {
            return false;
        }
        list2 = this.downloadFileList;
        list3 = ((CompareResponse)object).downloadFileList;
        bl2 = Intrinsics.c(list2, list3);
        if (!bl2) {
            return false;
        }
        long l8 = this.totalFileSize;
        long l9 = ((CompareResponse)object).totalFileSize;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 != false) {
            return false;
        }
        return bl;
    }

    public final List getCopyFileList() {
        return this.copyFileList;
    }

    public final List getDownloadFileList() {
        return this.downloadFileList;
    }

    public final List getRemoveFileList() {
        return this.removeFileList;
    }

    public final long getTotalFileSize() {
        return this.totalFileSize;
    }

    public int hashCode() {
        int n8 = ((Object)this.removeFileList).hashCode() * 31;
        int n9 = ((Object)this.copyFileList).hashCode();
        n8 = (n8 + n9) * 31;
        n9 = ((Object)this.downloadFileList).hashCode();
        n8 = (n8 + n9) * 31;
        n9 = s.a(this.totalFileSize);
        return n8 + n9;
    }

    public String toString() {
        List list2 = this.removeFileList;
        List list3 = this.copyFileList;
        List list4 = this.downloadFileList;
        long l8 = this.totalFileSize;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CompareResponse(removeFileList=");
        stringBuilder.append(list2);
        stringBuilder.append(", copyFileList=");
        stringBuilder.append(list3);
        stringBuilder.append(", downloadFileList=");
        stringBuilder.append(list4);
        stringBuilder.append(", totalFileSize=");
        stringBuilder.append(l8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

