package com.transsion.lib_web.zip.db;

import android.os.Parcel;
import android.os.Parcelable;
import com.cloud.tmc.kernel.framework.FrameworkConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JG\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u001b\u001a\u00020\bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020\bHÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006'"}, d2 = {"Lcom/transsion/lib_web/zip/db/WebViewCacheConfigData;", "Landroid/os/Parcelable;", "scene", "", "htmlUrl", "zipUrl", "zipMd5", "sourceType", "", "updateTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getScene", "()Ljava/lang/String;", "getHtmlUrl", "getZipUrl", "getZipMd5", "getSourceType", "()I", "getUpdateTime", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "lib_web_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* compiled from: source */
public final class WebViewCacheConfigData implements Parcelable {
    public static final Parcelable.Creator<WebViewCacheConfigData> CREATOR = new a();
    private final String htmlUrl;
    private final String scene;
    private final int sourceType;
    private final String updateTime;
    private final String zipMd5;
    private final String zipUrl;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final WebViewCacheConfigData createFromParcel(Parcel parcel) {
            Intrinsics.h(parcel, "parcel");
            return new WebViewCacheConfigData(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString());
        }

        /* renamed from: b */
        public final WebViewCacheConfigData[] newArray(int i11) {
            return new WebViewCacheConfigData[i11];
        }
    }

    public WebViewCacheConfigData(String str, String str2, String str3, String str4, int i11, String str5) {
        Intrinsics.h(str, FrameworkConstants.GLOBAL_DATA_KEY_SCENE);
        Intrinsics.h(str2, "htmlUrl");
        Intrinsics.h(str3, "zipUrl");
        Intrinsics.h(str4, "zipMd5");
        this.scene = str;
        this.htmlUrl = str2;
        this.zipUrl = str3;
        this.zipMd5 = str4;
        this.sourceType = i11;
        this.updateTime = str5;
    }

    public static /* synthetic */ WebViewCacheConfigData copy$default(WebViewCacheConfigData webViewCacheConfigData, String str, String str2, String str3, String str4, int i11, String str5, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = webViewCacheConfigData.scene;
        }
        if ((i12 & 2) != 0) {
            str2 = webViewCacheConfigData.htmlUrl;
        }
        String str6 = str2;
        if ((i12 & 4) != 0) {
            str3 = webViewCacheConfigData.zipUrl;
        }
        String str7 = str3;
        if ((i12 & 8) != 0) {
            str4 = webViewCacheConfigData.zipMd5;
        }
        String str8 = str4;
        if ((i12 & 16) != 0) {
            i11 = webViewCacheConfigData.sourceType;
        }
        int i13 = i11;
        if ((i12 & 32) != 0) {
            str5 = webViewCacheConfigData.updateTime;
        }
        return webViewCacheConfigData.copy(str, str6, str7, str8, i13, str5);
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

    public final WebViewCacheConfigData copy(String str, String str2, String str3, String str4, int i11, String str5) {
        Intrinsics.h(str, FrameworkConstants.GLOBAL_DATA_KEY_SCENE);
        Intrinsics.h(str2, "htmlUrl");
        Intrinsics.h(str3, "zipUrl");
        Intrinsics.h(str4, "zipMd5");
        return new WebViewCacheConfigData(str, str2, str3, str4, i11, str5);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WebViewCacheConfigData)) {
            return false;
        }
        WebViewCacheConfigData webViewCacheConfigData = (WebViewCacheConfigData) obj;
        if (Intrinsics.c(this.scene, webViewCacheConfigData.scene) && Intrinsics.c(this.htmlUrl, webViewCacheConfigData.htmlUrl) && Intrinsics.c(this.zipUrl, webViewCacheConfigData.zipUrl) && Intrinsics.c(this.zipMd5, webViewCacheConfigData.zipMd5) && this.sourceType == webViewCacheConfigData.sourceType && Intrinsics.c(this.updateTime, webViewCacheConfigData.updateTime)) {
            return true;
        }
        return false;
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
        int i11;
        int hashCode = ((((((((this.scene.hashCode() * 31) + this.htmlUrl.hashCode()) * 31) + this.zipUrl.hashCode()) * 31) + this.zipMd5.hashCode()) * 31) + this.sourceType) * 31;
        String str = this.updateTime;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        return hashCode + i11;
    }

    public String toString() {
        String str = this.scene;
        String str2 = this.htmlUrl;
        String str3 = this.zipUrl;
        String str4 = this.zipMd5;
        int i11 = this.sourceType;
        String str5 = this.updateTime;
        return "WebViewCacheConfigData(scene=" + str + ", htmlUrl=" + str2 + ", zipUrl=" + str3 + ", zipMd5=" + str4 + ", sourceType=" + i11 + ", updateTime=" + str5 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.scene);
        parcel.writeString(this.htmlUrl);
        parcel.writeString(this.zipUrl);
        parcel.writeString(this.zipMd5);
        parcel.writeInt(this.sourceType);
        parcel.writeString(this.updateTime);
    }
}
