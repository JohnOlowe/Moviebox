/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.viewmodel;

import androidx.compose.foundation.e;
import com.transsion.baselib.db.download.DownloadBean;
import kotlin.jvm.internal.Intrinsics;

public final class b {
    private final int a;
    private final String b;
    private final DownloadBean c;
    private final boolean d;

    public b(int n8, String string2, DownloadBean downloadBean, boolean bl) {
        Intrinsics.h(string2, "formatSize");
        Intrinsics.h(downloadBean, "downloadBean");
        this.a = n8;
        this.b = string2;
        this.c = downloadBean;
        this.d = bl;
    }

    public final int a() {
        return this.a;
    }

    public final DownloadBean b() {
        return this.c;
    }

    public final String c() {
        return this.b;
    }

    public final boolean d() {
        return this.d;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof b;
        if (n8 == 0) {
            return false;
        }
        object = (b)object;
        n8 = this.a;
        int n9 = ((b)object).a;
        if (n8 != n9) {
            return false;
        }
        Object object2 = this.b;
        Object object3 = ((b)object).b;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.c;
        object3 = ((b)object).c;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        n8 = this.d ? 1 : 0;
        int n10 = ((b)object).d;
        if (n8 != n10) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        int n8 = this.a * 31;
        int n9 = this.b.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.c.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = e.a(this.d);
        return n8 + n9;
    }

    public String toString() {
        int n8 = this.a;
        String string2 = this.b;
        DownloadBean downloadBean = this.c;
        boolean bl = this.d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Download2ResultContent(count=");
        stringBuilder.append(n8);
        stringBuilder.append(", formatSize=");
        stringBuilder.append(string2);
        stringBuilder.append(", downloadBean=");
        stringBuilder.append(downloadBean);
        stringBuilder.append(", isCancel=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

