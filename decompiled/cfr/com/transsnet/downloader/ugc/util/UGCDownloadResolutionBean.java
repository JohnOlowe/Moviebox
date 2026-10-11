/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.util;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class UGCDownloadResolutionBean
implements Serializable {
    private final int content;
    private boolean isSelected;
    private final String name;

    public UGCDownloadResolutionBean(int n8, String string2) {
        Intrinsics.h(string2, "name");
        this.content = n8;
        this.name = string2;
    }

    public static /* synthetic */ UGCDownloadResolutionBean copy$default(UGCDownloadResolutionBean uGCDownloadResolutionBean, int n8, String string2, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = uGCDownloadResolutionBean.content;
        }
        if ((n9 &= 2) != 0) {
            string2 = uGCDownloadResolutionBean.name;
        }
        return uGCDownloadResolutionBean.copy(n8, string2);
    }

    public final int component1() {
        return this.content;
    }

    public final String component2() {
        return this.name;
    }

    public final UGCDownloadResolutionBean copy(int n8, String string2) {
        Intrinsics.h(string2, "name");
        UGCDownloadResolutionBean uGCDownloadResolutionBean = new UGCDownloadResolutionBean(n8, string2);
        return uGCDownloadResolutionBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof UGCDownloadResolutionBean;
        if (n8 == 0) {
            return false;
        }
        object = (UGCDownloadResolutionBean)object;
        n8 = this.content;
        int n9 = ((UGCDownloadResolutionBean)object).content;
        if (n8 != n9) {
            return false;
        }
        String string2 = this.name;
        object = ((UGCDownloadResolutionBean)object).name;
        boolean bl2 = Intrinsics.c(string2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final int getContent() {
        return this.content;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int n8 = this.content * 31;
        int n9 = this.name.hashCode();
        return n8 + n9;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setSelected(boolean bl) {
        this.isSelected = bl;
    }

    public String toString() {
        int n8 = this.content;
        String string2 = this.name;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UGCDownloadResolutionBean(content=");
        stringBuilder.append(n8);
        stringBuilder.append(", name=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

