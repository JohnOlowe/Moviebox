/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.zip.db;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.lib_web.zip.db.WebViewCacheConfigData$a;
import kotlin.jvm.internal.Intrinsics;

public final class WebViewCacheConfigData
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final String htmlUrl;
    private final String scene;
    private final int sourceType;
    private final String updateTime;
    private final String zipMd5;
    private final String zipUrl;

    static {
        WebViewCacheConfigData$a webViewCacheConfigData$a = new WebViewCacheConfigData$a();
        CREATOR = webViewCacheConfigData$a;
    }

    public WebViewCacheConfigData(String string2, String string3, String string4, String string5, int n8, String string6) {
        Intrinsics.h(string2, "scene");
        Intrinsics.h(string3, "htmlUrl");
        Intrinsics.h(string4, "zipUrl");
        Intrinsics.h(string5, "zipMd5");
        this.scene = string2;
        this.htmlUrl = string3;
        this.zipUrl = string4;
        this.zipMd5 = string5;
        this.sourceType = n8;
        this.updateTime = string6;
    }

    public static /* synthetic */ WebViewCacheConfigData copy$default(WebViewCacheConfigData webViewCacheConfigData, String string2, String object, String string3, String object2, int n8, String string4, int n9, Object object3) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            string2 = webViewCacheConfigData.scene;
        }
        if ((n10 = n9 & 2) != 0) {
            object = webViewCacheConfigData.htmlUrl;
        }
        object3 = object;
        int n11 = n9 & 4;
        if (n11 != 0) {
            string3 = webViewCacheConfigData.zipUrl;
        }
        String string5 = string3;
        n11 = n9 & 8;
        if (n11 != 0) {
            object2 = webViewCacheConfigData.zipMd5;
        }
        String string6 = object2;
        n11 = n9 & 0x10;
        if (n11 != 0) {
            n8 = webViewCacheConfigData.sourceType;
        }
        int n12 = n8;
        n11 = n9 & 0x20;
        if (n11 != 0) {
            string4 = webViewCacheConfigData.updateTime;
        }
        String string7 = string4;
        object = webViewCacheConfigData;
        string3 = string2;
        object2 = object3;
        string4 = string6;
        n9 = n12;
        object3 = string7;
        return webViewCacheConfigData.copy(string2, (String)object2, string5, string6, n12, string7);
    }

    public final String component1() {
        return this.scene;
    }

    public final String component2() {
        return this.htmlUrl;
    }

    public final String component3() {
        return this.zipUrl;
    }

    public final String component4() {
        return this.zipMd5;
    }

    public final int component5() {
        return this.sourceType;
    }

    public final String component6() {
        return this.updateTime;
    }

    public final WebViewCacheConfigData copy(String string2, String string3, String string4, String string5, int n8, String string6) {
        Intrinsics.h(string2, "scene");
        Intrinsics.h(string3, "htmlUrl");
        Intrinsics.h(string4, "zipUrl");
        Intrinsics.h(string5, "zipMd5");
        WebViewCacheConfigData webViewCacheConfigData = new WebViewCacheConfigData(string2, string3, string4, string5, n8, string6);
        return webViewCacheConfigData;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof WebViewCacheConfigData;
        if (n8 == 0) {
            return false;
        }
        object = (WebViewCacheConfigData)object;
        String string2 = this.scene;
        String string3 = ((WebViewCacheConfigData)object).scene;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.htmlUrl;
        string3 = ((WebViewCacheConfigData)object).htmlUrl;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.zipUrl;
        string3 = ((WebViewCacheConfigData)object).zipUrl;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.zipMd5;
        string3 = ((WebViewCacheConfigData)object).zipMd5;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.sourceType;
        int n9 = ((WebViewCacheConfigData)object).sourceType;
        if (n8 != n9) {
            return false;
        }
        string2 = this.updateTime;
        object = ((WebViewCacheConfigData)object).updateTime;
        boolean bl2 = Intrinsics.c(string2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final String getHtmlUrl() {
        return this.htmlUrl;
    }

    public final String getScene() {
        return this.scene;
    }

    public final int getSourceType() {
        return this.sourceType;
    }

    public final String getUpdateTime() {
        return this.updateTime;
    }

    public final String getZipMd5() {
        return this.zipMd5;
    }

    public final String getZipUrl() {
        return this.zipUrl;
    }

    public int hashCode() {
        String string2 = this.scene;
        int n8 = string2.hashCode() * 31;
        int n9 = this.htmlUrl.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.zipUrl.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.zipMd5.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.sourceType;
        n8 = (n8 + n9) * 31;
        String string3 = this.updateTime;
        if (string3 == null) {
            n9 = 0;
            string3 = null;
        } else {
            n9 = string3.hashCode();
        }
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.scene;
        String string3 = this.htmlUrl;
        String string4 = this.zipUrl;
        String string5 = this.zipMd5;
        int n8 = this.sourceType;
        String string6 = this.updateTime;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("WebViewCacheConfigData(scene=");
        stringBuilder.append(string2);
        stringBuilder.append(", htmlUrl=");
        stringBuilder.append(string3);
        stringBuilder.append(", zipUrl=");
        stringBuilder.append(string4);
        stringBuilder.append(", zipMd5=");
        stringBuilder.append(string5);
        stringBuilder.append(", sourceType=");
        stringBuilder.append(n8);
        stringBuilder.append(", updateTime=");
        stringBuilder.append(string6);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.scene;
        parcel.writeString(string2);
        string2 = this.htmlUrl;
        parcel.writeString(string2);
        string2 = this.zipUrl;
        parcel.writeString(string2);
        string2 = this.zipMd5;
        parcel.writeString(string2);
        n8 = this.sourceType;
        parcel.writeInt(n8);
        string2 = this.updateTime;
        parcel.writeString(string2);
    }
}

