/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.fission;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.fission.WebViewCacheConfigData$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public class WebViewCacheConfigData
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String htmlUrl;
    private String zipMd5;
    private String zipUrl;

    static {
        WebViewCacheConfigData$a webViewCacheConfigData$a = new WebViewCacheConfigData$a();
        CREATOR = webViewCacheConfigData$a;
    }

    public WebViewCacheConfigData() {
        this(null, null, null, 7, null);
    }

    public WebViewCacheConfigData(String string2, String string3, String string4) {
        this.htmlUrl = string2;
        this.zipUrl = string3;
        this.zipMd5 = string4;
    }

    public /* synthetic */ WebViewCacheConfigData(String string2, String string3, String string4, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = null;
        }
        if ((n8 &= 4) != 0) {
            string4 = null;
        }
        this(string2, string3, string4);
    }

    public int describeContents() {
        return 0;
    }

    public String getHtmlUrl() {
        return this.htmlUrl;
    }

    public String getZipMd5() {
        return this.zipMd5;
    }

    public String getZipUrl() {
        return this.zipUrl;
    }

    public void setHtmlUrl(String string2) {
        this.htmlUrl = string2;
    }

    public void setZipMd5(String string2) {
        this.zipMd5 = string2;
    }

    public void setZipUrl(String string2) {
        this.zipUrl = string2;
    }

    public void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.htmlUrl;
        parcel.writeString(string2);
        string2 = this.zipUrl;
        parcel.writeString(string2);
        string2 = this.zipMd5;
        parcel.writeString(string2);
    }
}

