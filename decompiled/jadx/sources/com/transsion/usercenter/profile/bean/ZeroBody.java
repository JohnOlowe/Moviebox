package com.transsion.usercenter.profile.bean;

import androidx.annotation.Keep;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010$\u001a\u00020\tHÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003JW\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020\tHÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0010R\u001a\u0010\b\u001a\u00020\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\n\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u0010¨\u0006-"}, d2 = {"Lcom/transsion/usercenter/profile/bean/ZeroBody;", "Ljava/io/Serializable;", "countryIso", "", "mobile", "mvboxId", "gaid", "timezone", "limit", "", "utmSource", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getCountryIso", "()Ljava/lang/String;", "setCountryIso", "(Ljava/lang/String;)V", "getMobile", "setMobile", "getMvboxId", "setMvboxId", "getGaid", "setGaid", "getTimezone", "setTimezone", "getLimit", "()I", "setLimit", "(I)V", "getUtmSource", "setUtmSource", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class ZeroBody implements Serializable {
    private String countryIso;
    private String gaid;
    private int limit;
    private String mobile;
    private String mvboxId;
    private String timezone;
    private String utmSource;

    public ZeroBody(String str, String str2, String str3, String str4, String str5, int i11, String str6) {
        Intrinsics.h(str, "countryIso");
        Intrinsics.h(str6, "utmSource");
        this.countryIso = str;
        this.mobile = str2;
        this.mvboxId = str3;
        this.gaid = str4;
        this.timezone = str5;
        this.limit = i11;
        this.utmSource = str6;
    }

    public static /* synthetic */ ZeroBody copy$default(ZeroBody zeroBody, String str, String str2, String str3, String str4, String str5, int i11, String str6, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = zeroBody.countryIso;
        }
        if ((i12 & 2) != 0) {
            str2 = zeroBody.mobile;
        }
        String str7 = str2;
        if ((i12 & 4) != 0) {
            str3 = zeroBody.mvboxId;
        }
        String str8 = str3;
        if ((i12 & 8) != 0) {
            str4 = zeroBody.gaid;
        }
        String str9 = str4;
        if ((i12 & 16) != 0) {
            str5 = zeroBody.timezone;
        }
        String str10 = str5;
        if ((i12 & 32) != 0) {
            i11 = zeroBody.limit;
        }
        int i13 = i11;
        if ((i12 & 64) != 0) {
            str6 = zeroBody.utmSource;
        }
        return zeroBody.copy(str, str7, str8, str9, str10, i13, str6);
    }

    public final String component1() {
        return this.countryIso;
    }

    public final String component2() {
        return this.mobile;
    }

    public final String component3() {
        return this.mvboxId;
    }

    public final String component4() {
        return this.gaid;
    }

    public final String component5() {
        return this.timezone;
    }

    public final int component6() {
        return this.limit;
    }

    public final String component7() {
        return this.utmSource;
    }

    public final ZeroBody copy(String str, String str2, String str3, String str4, String str5, int i11, String str6) {
        Intrinsics.h(str, "countryIso");
        String str7 = str6;
        Intrinsics.h(str7, "utmSource");
        return new ZeroBody(str, str2, str3, str4, str5, i11, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZeroBody)) {
            return false;
        }
        ZeroBody zeroBody = (ZeroBody) obj;
        if (Intrinsics.c(this.countryIso, zeroBody.countryIso) && Intrinsics.c(this.mobile, zeroBody.mobile) && Intrinsics.c(this.mvboxId, zeroBody.mvboxId) && Intrinsics.c(this.gaid, zeroBody.gaid) && Intrinsics.c(this.timezone, zeroBody.timezone) && this.limit == zeroBody.limit && Intrinsics.c(this.utmSource, zeroBody.utmSource)) {
            return true;
        }
        return false;
    }

    public final String getCountryIso() {
        return this.countryIso;
    }

    public final String getGaid() {
        return this.gaid;
    }

    public final int getLimit() {
        return this.limit;
    }

    public final String getMobile() {
        return this.mobile;
    }

    public final String getMvboxId() {
        return this.mvboxId;
    }

    public final String getTimezone() {
        return this.timezone;
    }

    public final String getUtmSource() {
        return this.utmSource;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int hashCode = this.countryIso.hashCode() * 31;
        String str = this.mobile;
        int i14 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i15 = (hashCode + i11) * 31;
        String str2 = this.mvboxId;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i16 = (i15 + i12) * 31;
        String str3 = this.gaid;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i17 = (i16 + i13) * 31;
        String str4 = this.timezone;
        if (str4 != null) {
            i14 = str4.hashCode();
        }
        return ((((i17 + i14) * 31) + this.limit) * 31) + this.utmSource.hashCode();
    }

    public final void setCountryIso(String str) {
        Intrinsics.h(str, "<set-?>");
        this.countryIso = str;
    }

    public final void setGaid(String str) {
        this.gaid = str;
    }

    public final void setLimit(int i11) {
        this.limit = i11;
    }

    public final void setMobile(String str) {
        this.mobile = str;
    }

    public final void setMvboxId(String str) {
        this.mvboxId = str;
    }

    public final void setTimezone(String str) {
        this.timezone = str;
    }

    public final void setUtmSource(String str) {
        Intrinsics.h(str, "<set-?>");
        this.utmSource = str;
    }

    public String toString() {
        String str = this.countryIso;
        String str2 = this.mobile;
        String str3 = this.mvboxId;
        String str4 = this.gaid;
        String str5 = this.timezone;
        int i11 = this.limit;
        String str6 = this.utmSource;
        return "ZeroBody(countryIso=" + str + ", mobile=" + str2 + ", mvboxId=" + str3 + ", gaid=" + str4 + ", timezone=" + str5 + ", limit=" + i11 + ", utmSource=" + str6 + ")";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ZeroBody(String str, String str2, String str3, String str4, String str5, int i11, String str6, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, (i12 & 32) != 0 ? 1 : i11, (i12 & 64) != 0 ? "mb" : str6);
    }
}
