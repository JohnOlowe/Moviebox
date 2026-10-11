/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.web.model.WebDownloadBean$a;
import kotlin.jvm.internal.Intrinsics;

public final class WebDownloadBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String downloadUrl;
    private String jsUrl;
    private String method;
    private String name;

    static {
        WebDownloadBean$a webDownloadBean$a = new WebDownloadBean$a();
        CREATOR = webDownloadBean$a;
    }

    public WebDownloadBean(String string2, String string3, String string4, String string5) {
        Intrinsics.h(string2, "method");
        Intrinsics.h(string3, "downloadUrl");
        Intrinsics.h(string4, "jsUrl");
        Intrinsics.h(string5, "name");
        this.method = string2;
        this.downloadUrl = string3;
        this.jsUrl = string4;
        this.name = string5;
    }

    public static /* synthetic */ WebDownloadBean copy$default(WebDownloadBean webDownloadBean, String string2, String string3, String string4, String string5, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = webDownloadBean.method;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = webDownloadBean.downloadUrl;
        }
        if ((n9 = n8 & 4) != 0) {
            string4 = webDownloadBean.jsUrl;
        }
        if ((n8 &= 8) != 0) {
            string5 = webDownloadBean.name;
        }
        return webDownloadBean.copy(string2, string3, string4, string5);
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

    public final WebDownloadBean copy(String string2, String string3, String string4, String string5) {
        Intrinsics.h(string2, "method");
        Intrinsics.h(string3, "downloadUrl");
        Intrinsics.h(string4, "jsUrl");
        Intrinsics.h(string5, "name");
        WebDownloadBean webDownloadBean = new WebDownloadBean(string2, string3, string4, string5);
        return webDownloadBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof WebDownloadBean;
        if (!bl2) {
            return false;
        }
        object = (WebDownloadBean)object;
        String string2 = this.method;
        String string3 = ((WebDownloadBean)object).method;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.downloadUrl;
        string3 = ((WebDownloadBean)object).downloadUrl;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.jsUrl;
        string3 = ((WebDownloadBean)object).jsUrl;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.name;
        object = ((WebDownloadBean)object).name;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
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

    public int hashCode() {
        int n8 = this.method.hashCode() * 31;
        int n9 = this.downloadUrl.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.jsUrl.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.name.hashCode();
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

    public String toString() {
        String string2 = this.method;
        String string3 = this.downloadUrl;
        String string4 = this.jsUrl;
        String string5 = this.name;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("WebDownloadBean(method=");
        stringBuilder.append(string2);
        stringBuilder.append(", downloadUrl=");
        stringBuilder.append(string3);
        stringBuilder.append(", jsUrl=");
        stringBuilder.append(string4);
        stringBuilder.append(", name=");
        stringBuilder.append(string5);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.method;
        parcel.writeString(string2);
        string2 = this.downloadUrl;
        parcel.writeString(string2);
        string2 = this.jsUrl;
        parcel.writeString(string2);
        string2 = this.name;
        parcel.writeString(string2);
    }
}

