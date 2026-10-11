/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.bean;

import com.transsion.moviedetailapi.DownloadItem;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class DownloadUrlBean
implements Serializable {
    private String downloadUrl;
    private String jsUrl;
    private String method;
    private String name;
    private DownloadItem resource;
    private int totalEpisode;

    public DownloadUrlBean(String string2, String string3, String string4, String string5, DownloadItem downloadItem, int n8) {
        Intrinsics.h(string2, "method");
        Intrinsics.h(string3, "downloadUrl");
        Intrinsics.h(string4, "jsUrl");
        Intrinsics.h(string5, "name");
        this.method = string2;
        this.downloadUrl = string3;
        this.jsUrl = string4;
        this.name = string5;
        this.resource = downloadItem;
        this.totalEpisode = n8;
    }

    public /* synthetic */ DownloadUrlBean(String string2, String string3, String string4, String string5, DownloadItem downloadItem, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n9 &= 0x20) != 0) {
            n8 = 1;
        }
        this(string2, string3, string4, string5, downloadItem, n8);
    }

    public static /* synthetic */ DownloadUrlBean copy$default(DownloadUrlBean downloadUrlBean, String string2, String object, String string3, String object2, DownloadItem object3, int n8, int n9, Object object4) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            string2 = downloadUrlBean.method;
        }
        if ((n10 = n9 & 2) != 0) {
            object = downloadUrlBean.downloadUrl;
        }
        object4 = object;
        int n11 = n9 & 4;
        if (n11 != 0) {
            string3 = downloadUrlBean.jsUrl;
        }
        String string4 = string3;
        n11 = n9 & 8;
        if (n11 != 0) {
            object2 = downloadUrlBean.name;
        }
        String string5 = object2;
        n11 = n9 & 0x10;
        if (n11 != 0) {
            object3 = downloadUrlBean.resource;
        }
        DownloadItem downloadItem = object3;
        n11 = n9 & 0x20;
        if (n11 != 0) {
            n8 = downloadUrlBean.totalEpisode;
        }
        object = downloadUrlBean;
        string3 = string2;
        object2 = object4;
        object3 = string4;
        n10 = n8;
        return downloadUrlBean.copy(string2, (String)object4, string4, string5, downloadItem, n8);
    }

    public final String component1() {
        return this.method;
    }

    public final String component2() {
        return this.downloadUrl;
    }

    public final String component3() {
        return this.jsUrl;
    }

    public final String component4() {
        return this.name;
    }

    public final DownloadItem component5() {
        return this.resource;
    }

    public final int component6() {
        return this.totalEpisode;
    }

    public final DownloadUrlBean copy(String string2, String string3, String string4, String string5, DownloadItem downloadItem, int n8) {
        Intrinsics.h(string2, "method");
        Intrinsics.h(string3, "downloadUrl");
        Intrinsics.h(string4, "jsUrl");
        Intrinsics.h(string5, "name");
        DownloadUrlBean downloadUrlBean = new DownloadUrlBean(string2, string3, string4, string5, downloadItem, n8);
        return downloadUrlBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof DownloadUrlBean;
        if (n8 == 0) {
            return false;
        }
        object = (DownloadUrlBean)object;
        Object object2 = this.method;
        Object object3 = ((DownloadUrlBean)object).method;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.downloadUrl;
        object3 = ((DownloadUrlBean)object).downloadUrl;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.jsUrl;
        object3 = ((DownloadUrlBean)object).jsUrl;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.name;
        object3 = ((DownloadUrlBean)object).name;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.resource;
        object3 = ((DownloadUrlBean)object).resource;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.totalEpisode;
        int n9 = ((DownloadUrlBean)object).totalEpisode;
        if (n8 != n9) {
            return false;
        }
        return bl;
    }

    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    public final String getJsUrl() {
        return this.jsUrl;
    }

    public final String getMethod() {
        return this.method;
    }

    public final String getName() {
        return this.name;
    }

    public final DownloadItem getResource() {
        return this.resource;
    }

    public final int getTotalEpisode() {
        return this.totalEpisode;
    }

    public int hashCode() {
        String string2 = this.method;
        int n8 = string2.hashCode() * 31;
        int n9 = this.downloadUrl.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.jsUrl.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.name.hashCode();
        n8 = (n8 + n9) * 31;
        DownloadItem downloadItem = this.resource;
        if (downloadItem == null) {
            n9 = 0;
            downloadItem = null;
        } else {
            n9 = downloadItem.hashCode();
        }
        n8 = (n8 + n9) * 31;
        n9 = this.totalEpisode;
        return n8 + n9;
    }

    public final void setDownloadUrl(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.downloadUrl = string2;
    }

    public final void setJsUrl(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.jsUrl = string2;
    }

    public final void setMethod(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.method = string2;
    }

    public final void setName(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.name = string2;
    }

    public final void setResource(DownloadItem downloadItem) {
        this.resource = downloadItem;
    }

    public final void setTotalEpisode(int n8) {
        this.totalEpisode = n8;
    }

    public String toString() {
        String string2 = this.method;
        String string3 = this.downloadUrl;
        String string4 = this.jsUrl;
        String string5 = this.name;
        DownloadItem downloadItem = this.resource;
        int n8 = this.totalEpisode;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DownloadUrlBean(method=");
        stringBuilder.append(string2);
        stringBuilder.append(", downloadUrl=");
        stringBuilder.append(string3);
        stringBuilder.append(", jsUrl=");
        stringBuilder.append(string4);
        stringBuilder.append(", name=");
        stringBuilder.append(string5);
        stringBuilder.append(", resource=");
        stringBuilder.append(downloadItem);
        stringBuilder.append(", totalEpisode=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

