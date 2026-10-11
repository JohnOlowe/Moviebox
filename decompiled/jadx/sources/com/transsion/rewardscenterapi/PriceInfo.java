package com.transsion.rewardscenterapi;

import androidx.annotation.Keep;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001BW\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003JY\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020\u0007HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006$"}, d2 = {"Lcom/transsion/rewardscenterapi/PriceInfo;", "Ljava/io/Serializable;", "id", "", "name", "priceType", "value", "", "count", "countryCode", "imgUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getPriceType", "getValue", "()I", "getCount", "getCountryCode", "getImgUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", "RewardsCenterApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class PriceInfo implements Serializable {
    private final int count;
    private final String countryCode;

    /* renamed from: id  reason: collision with root package name */
    private final String f60195id;
    private final String imgUrl;
    private final String name;
    private final String priceType;
    private final int value;

    public PriceInfo() {
        this((String) null, (String) null, (String) null, 0, 0, (String) null, (String) null, 127, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ PriceInfo copy$default(PriceInfo priceInfo, String str, String str2, String str3, int i11, int i12, String str4, String str5, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            str = priceInfo.f60195id;
        }
        if ((i13 & 2) != 0) {
            str2 = priceInfo.name;
        }
        String str6 = str2;
        if ((i13 & 4) != 0) {
            str3 = priceInfo.priceType;
        }
        String str7 = str3;
        if ((i13 & 8) != 0) {
            i11 = priceInfo.value;
        }
        int i14 = i11;
        if ((i13 & 16) != 0) {
            i12 = priceInfo.count;
        }
        int i15 = i12;
        if ((i13 & 32) != 0) {
            str4 = priceInfo.countryCode;
        }
        String str8 = str4;
        if ((i13 & 64) != 0) {
            str5 = priceInfo.imgUrl;
        }
        return priceInfo.copy(str, str6, str7, i14, i15, str8, str5);
    }

    public final String component1() {
        return this.f60195id;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.priceType;
    }

    public final int component4() {
        return this.value;
    }

    public final int component5() {
        return this.count;
    }

    public final String component6() {
        return this.countryCode;
    }

    public final String component7() {
        return this.imgUrl;
    }

    public final PriceInfo copy(String str, String str2, String str3, int i11, int i12, String str4, String str5) {
        return new PriceInfo(str, str2, str3, i11, i12, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PriceInfo)) {
            return false;
        }
        PriceInfo priceInfo = (PriceInfo) obj;
        if (Intrinsics.c(this.f60195id, priceInfo.f60195id) && Intrinsics.c(this.name, priceInfo.name) && Intrinsics.c(this.priceType, priceInfo.priceType) && this.value == priceInfo.value && this.count == priceInfo.count && Intrinsics.c(this.countryCode, priceInfo.countryCode) && Intrinsics.c(this.imgUrl, priceInfo.imgUrl)) {
            return true;
        }
        return false;
    }

    public final int getCount() {
        return this.count;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getId() {
        return this.f60195id;
    }

    public final String getImgUrl() {
        return this.imgUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPriceType() {
        return this.priceType;
    }

    public final int getValue() {
        return this.value;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        String str = this.f60195id;
        int i15 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i16 = i11 * 31;
        String str2 = this.name;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i17 = (i16 + i12) * 31;
        String str3 = this.priceType;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i18 = (((((i17 + i13) * 31) + this.value) * 31) + this.count) * 31;
        String str4 = this.countryCode;
        if (str4 == null) {
            i14 = 0;
        } else {
            i14 = str4.hashCode();
        }
        int i19 = (i18 + i14) * 31;
        String str5 = this.imgUrl;
        if (str5 != null) {
            i15 = str5.hashCode();
        }
        return i19 + i15;
    }

    public String toString() {
        String str = this.f60195id;
        String str2 = this.name;
        String str3 = this.priceType;
        int i11 = this.value;
        int i12 = this.count;
        String str4 = this.countryCode;
        String str5 = this.imgUrl;
        return "PriceInfo(id=" + str + ", name=" + str2 + ", priceType=" + str3 + ", value=" + i11 + ", count=" + i12 + ", countryCode=" + str4 + ", imgUrl=" + str5 + ")";
    }

    public PriceInfo(String str, String str2, String str3, int i11, int i12, String str4, String str5) {
        this.f60195id = str;
        this.name = str2;
        this.priceType = str3;
        this.value = i11;
        this.count = i12;
        this.countryCode = str4;
        this.imgUrl = str5;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ PriceInfo(java.lang.String r7, java.lang.String r8, java.lang.String r9, int r10, int r11, java.lang.String r12, java.lang.String r13, int r14, kotlin.jvm.internal.DefaultConstructorMarker r15) {
        /*
            r6 = this;
            r15 = r14 & 1
            r0 = 0
            if (r15 == 0) goto L_0x0007
            r15 = r0
            goto L_0x0008
        L_0x0007:
            r15 = r7
        L_0x0008:
            r7 = r14 & 2
            if (r7 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r8
        L_0x000f:
            r7 = r14 & 4
            if (r7 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r9
        L_0x0016:
            r7 = r14 & 8
            r8 = 0
            if (r7 == 0) goto L_0x001d
            r3 = r8
            goto L_0x001e
        L_0x001d:
            r3 = r10
        L_0x001e:
            r7 = r14 & 16
            if (r7 == 0) goto L_0x0024
            r4 = r8
            goto L_0x0025
        L_0x0024:
            r4 = r11
        L_0x0025:
            r7 = r14 & 32
            if (r7 == 0) goto L_0x002b
            r5 = r0
            goto L_0x002c
        L_0x002b:
            r5 = r12
        L_0x002c:
            r7 = r14 & 64
            if (r7 == 0) goto L_0x0032
            r14 = r0
            goto L_0x0033
        L_0x0032:
            r14 = r13
        L_0x0033:
            r7 = r6
            r8 = r15
            r9 = r1
            r10 = r2
            r11 = r3
            r12 = r4
            r13 = r5
            r7.<init>(r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.rewardscenterapi.PriceInfo.<init>(java.lang.String, java.lang.String, java.lang.String, int, int, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
