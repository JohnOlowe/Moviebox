package com.transsion.ugcvideodetail.api.bean;

import androidx.annotation.Keep;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003Jc\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010)\u001a\u00020\u001d2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000fR\u001a\u0010\u000b\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u000f\"\u0004\b\u001b\u0010\u0011R\u0011\u0010\u001c\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001e¨\u0006/"}, d2 = {"Lcom/transsion/ugcvideodetail/api/bean/UGCVideoPlayStream;", "Ljava/io/Serializable;", "format", "", "id", "url", "resolutions", "size", "duration", "codecName", "signCookie", "idType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFormat", "()Ljava/lang/String;", "setFormat", "(Ljava/lang/String;)V", "getId", "getUrl", "setUrl", "getResolutions", "getSize", "getDuration", "getCodecName", "getSignCookie", "getIdType", "setIdType", "isOnline", "", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "", "hashCode", "", "toString", "UGCVideoDetailApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class UGCVideoPlayStream implements Serializable {
    private final String codecName;
    private final String duration;
    private String format;

    /* renamed from: id  reason: collision with root package name */
    private final String f68147id;
    private String idType;
    private final String resolutions;
    private final String signCookie;
    private final String size;
    private String url;

    public UGCVideoPlayStream(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        Intrinsics.h(str, "format");
        Intrinsics.h(str2, "id");
        Intrinsics.h(str3, "url");
        Intrinsics.h(str4, "resolutions");
        Intrinsics.h(str5, "size");
        Intrinsics.h(str6, "duration");
        Intrinsics.h(str7, "codecName");
        Intrinsics.h(str8, "signCookie");
        Intrinsics.h(str9, "idType");
        this.format = str;
        this.f68147id = str2;
        this.url = str3;
        this.resolutions = str4;
        this.size = str5;
        this.duration = str6;
        this.codecName = str7;
        this.signCookie = str8;
        this.idType = str9;
    }

    public static /* synthetic */ UGCVideoPlayStream copy$default(UGCVideoPlayStream uGCVideoPlayStream, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i11, Object obj) {
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        UGCVideoPlayStream uGCVideoPlayStream2 = uGCVideoPlayStream;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            str10 = uGCVideoPlayStream2.format;
        } else {
            str10 = str;
        }
        if ((i12 & 2) != 0) {
            str11 = uGCVideoPlayStream2.f68147id;
        } else {
            str11 = str2;
        }
        if ((i12 & 4) != 0) {
            str12 = uGCVideoPlayStream2.url;
        } else {
            str12 = str3;
        }
        if ((i12 & 8) != 0) {
            str13 = uGCVideoPlayStream2.resolutions;
        } else {
            str13 = str4;
        }
        if ((i12 & 16) != 0) {
            str14 = uGCVideoPlayStream2.size;
        } else {
            str14 = str5;
        }
        if ((i12 & 32) != 0) {
            str15 = uGCVideoPlayStream2.duration;
        } else {
            str15 = str6;
        }
        if ((i12 & 64) != 0) {
            str16 = uGCVideoPlayStream2.codecName;
        } else {
            str16 = str7;
        }
        if ((i12 & 128) != 0) {
            str17 = uGCVideoPlayStream2.signCookie;
        } else {
            str17 = str8;
        }
        if ((i12 & 256) != 0) {
            str18 = uGCVideoPlayStream2.idType;
        } else {
            str18 = str9;
        }
        return uGCVideoPlayStream.copy(str10, str11, str12, str13, str14, str15, str16, str17, str18);
    }

    public final String component1() {
        return this.format;
    }

    public final String component2() {
        return this.f68147id;
    }

    public final String component3() {
        return this.url;
    }

    public final String component4() {
        return this.resolutions;
    }

    public final String component5() {
        return this.size;
    }

    public final String component6() {
        return this.duration;
    }

    public final String component7() {
        return this.codecName;
    }

    public final String component8() {
        return this.signCookie;
    }

    public final String component9() {
        return this.idType;
    }

    public final UGCVideoPlayStream copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        Intrinsics.h(str, "format");
        Intrinsics.h(str2, "id");
        Intrinsics.h(str3, "url");
        Intrinsics.h(str4, "resolutions");
        String str10 = str5;
        Intrinsics.h(str10, "size");
        String str11 = str6;
        Intrinsics.h(str11, "duration");
        String str12 = str7;
        Intrinsics.h(str12, "codecName");
        String str13 = str8;
        Intrinsics.h(str13, "signCookie");
        String str14 = str9;
        Intrinsics.h(str14, "idType");
        return new UGCVideoPlayStream(str, str2, str3, str4, str10, str11, str12, str13, str14);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UGCVideoPlayStream)) {
            return false;
        }
        UGCVideoPlayStream uGCVideoPlayStream = (UGCVideoPlayStream) obj;
        if (Intrinsics.c(this.format, uGCVideoPlayStream.format) && Intrinsics.c(this.f68147id, uGCVideoPlayStream.f68147id) && Intrinsics.c(this.url, uGCVideoPlayStream.url) && Intrinsics.c(this.resolutions, uGCVideoPlayStream.resolutions) && Intrinsics.c(this.size, uGCVideoPlayStream.size) && Intrinsics.c(this.duration, uGCVideoPlayStream.duration) && Intrinsics.c(this.codecName, uGCVideoPlayStream.codecName) && Intrinsics.c(this.signCookie, uGCVideoPlayStream.signCookie) && Intrinsics.c(this.idType, uGCVideoPlayStream.idType)) {
            return true;
        }
        return false;
    }

    public final String getCodecName() {
        return this.codecName;
    }

    public final String getDuration() {
        return this.duration;
    }

    public final String getFormat() {
        return this.format;
    }

    public final String getId() {
        return this.f68147id;
    }

    public final String getIdType() {
        return this.idType;
    }

    public final String getResolutions() {
        return this.resolutions;
    }

    public final String getSignCookie() {
        return this.signCookie;
    }

    public final String getSize() {
        return this.size;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (((((((((((((((this.format.hashCode() * 31) + this.f68147id.hashCode()) * 31) + this.url.hashCode()) * 31) + this.resolutions.hashCode()) * 31) + this.size.hashCode()) * 31) + this.duration.hashCode()) * 31) + this.codecName.hashCode()) * 31) + this.signCookie.hashCode()) * 31) + this.idType.hashCode();
    }

    public final boolean isOnline() {
        return StringsKt.W(this.url, "http", false, 2, (Object) null);
    }

    public final void setFormat(String str) {
        Intrinsics.h(str, "<set-?>");
        this.format = str;
    }

    public final void setIdType(String str) {
        Intrinsics.h(str, "<set-?>");
        this.idType = str;
    }

    public final void setUrl(String str) {
        Intrinsics.h(str, "<set-?>");
        this.url = str;
    }

    public String toString() {
        String str = this.format;
        String str2 = this.f68147id;
        String str3 = this.url;
        String str4 = this.resolutions;
        String str5 = this.size;
        String str6 = this.duration;
        String str7 = this.codecName;
        String str8 = this.signCookie;
        String str9 = this.idType;
        return "UGCVideoPlayStream(format=" + str + ", id=" + str2 + ", url=" + str3 + ", resolutions=" + str4 + ", size=" + str5 + ", duration=" + str6 + ", codecName=" + str7 + ", signCookie=" + str8 + ", idType=" + str9 + ")";
    }
}
