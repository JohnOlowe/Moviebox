package com.transsion.rewardscenterapi;

import androidx.annotation.Keep;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003Ju\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006)"}, d2 = {"Lcom/transsion/rewardscenterapi/DrawResult;", "Ljava/io/Serializable;", "drawResultId", "", "source", "claimStatus", "needFill", "fillStatus", "fulfillStatus", "imgUrl", "title", "prizeType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDrawResultId", "()Ljava/lang/String;", "getSource", "getClaimStatus", "getNeedFill", "getFillStatus", "getFulfillStatus", "getImgUrl", "getTitle", "getPrizeType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RewardsCenterApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class DrawResult implements Serializable {
    private final String claimStatus;
    private final String drawResultId;
    private final String fillStatus;
    private final String fulfillStatus;
    private final String imgUrl;
    private final String needFill;
    private final String prizeType;
    private final String source;
    private final String title;

    public DrawResult() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 511, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ DrawResult copy$default(DrawResult drawResult, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i11, Object obj) {
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        DrawResult drawResult2 = drawResult;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            str10 = drawResult2.drawResultId;
        } else {
            str10 = str;
        }
        if ((i12 & 2) != 0) {
            str11 = drawResult2.source;
        } else {
            str11 = str2;
        }
        if ((i12 & 4) != 0) {
            str12 = drawResult2.claimStatus;
        } else {
            str12 = str3;
        }
        if ((i12 & 8) != 0) {
            str13 = drawResult2.needFill;
        } else {
            str13 = str4;
        }
        if ((i12 & 16) != 0) {
            str14 = drawResult2.fillStatus;
        } else {
            str14 = str5;
        }
        if ((i12 & 32) != 0) {
            str15 = drawResult2.fulfillStatus;
        } else {
            str15 = str6;
        }
        if ((i12 & 64) != 0) {
            str16 = drawResult2.imgUrl;
        } else {
            str16 = str7;
        }
        if ((i12 & 128) != 0) {
            str17 = drawResult2.title;
        } else {
            str17 = str8;
        }
        if ((i12 & 256) != 0) {
            str18 = drawResult2.prizeType;
        } else {
            str18 = str9;
        }
        return drawResult.copy(str10, str11, str12, str13, str14, str15, str16, str17, str18);
    }

    public final String component1() {
        return this.drawResultId;
    }

    public final String component2() {
        return this.source;
    }

    public final String component3() {
        return this.claimStatus;
    }

    public final String component4() {
        return this.needFill;
    }

    public final String component5() {
        return this.fillStatus;
    }

    public final String component6() {
        return this.fulfillStatus;
    }

    public final String component7() {
        return this.imgUrl;
    }

    public final String component8() {
        return this.title;
    }

    public final String component9() {
        return this.prizeType;
    }

    public final DrawResult copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        return new DrawResult(str, str2, str3, str4, str5, str6, str7, str8, str9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DrawResult)) {
            return false;
        }
        DrawResult drawResult = (DrawResult) obj;
        if (Intrinsics.c(this.drawResultId, drawResult.drawResultId) && Intrinsics.c(this.source, drawResult.source) && Intrinsics.c(this.claimStatus, drawResult.claimStatus) && Intrinsics.c(this.needFill, drawResult.needFill) && Intrinsics.c(this.fillStatus, drawResult.fillStatus) && Intrinsics.c(this.fulfillStatus, drawResult.fulfillStatus) && Intrinsics.c(this.imgUrl, drawResult.imgUrl) && Intrinsics.c(this.title, drawResult.title) && Intrinsics.c(this.prizeType, drawResult.prizeType)) {
            return true;
        }
        return false;
    }

    public final String getClaimStatus() {
        return this.claimStatus;
    }

    public final String getDrawResultId() {
        return this.drawResultId;
    }

    public final String getFillStatus() {
        return this.fillStatus;
    }

    public final String getFulfillStatus() {
        return this.fulfillStatus;
    }

    public final String getImgUrl() {
        return this.imgUrl;
    }

    public final String getNeedFill() {
        return this.needFill;
    }

    public final String getPrizeType() {
        return this.prizeType;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        String str = this.drawResultId;
        int i19 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i20 = i11 * 31;
        String str2 = this.source;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i21 = (i20 + i12) * 31;
        String str3 = this.claimStatus;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i22 = (i21 + i13) * 31;
        String str4 = this.needFill;
        if (str4 == null) {
            i14 = 0;
        } else {
            i14 = str4.hashCode();
        }
        int i23 = (i22 + i14) * 31;
        String str5 = this.fillStatus;
        if (str5 == null) {
            i15 = 0;
        } else {
            i15 = str5.hashCode();
        }
        int i24 = (i23 + i15) * 31;
        String str6 = this.fulfillStatus;
        if (str6 == null) {
            i16 = 0;
        } else {
            i16 = str6.hashCode();
        }
        int i25 = (i24 + i16) * 31;
        String str7 = this.imgUrl;
        if (str7 == null) {
            i17 = 0;
        } else {
            i17 = str7.hashCode();
        }
        int i26 = (i25 + i17) * 31;
        String str8 = this.title;
        if (str8 == null) {
            i18 = 0;
        } else {
            i18 = str8.hashCode();
        }
        int i27 = (i26 + i18) * 31;
        String str9 = this.prizeType;
        if (str9 != null) {
            i19 = str9.hashCode();
        }
        return i27 + i19;
    }

    public String toString() {
        String str = this.drawResultId;
        String str2 = this.source;
        String str3 = this.claimStatus;
        String str4 = this.needFill;
        String str5 = this.fillStatus;
        String str6 = this.fulfillStatus;
        String str7 = this.imgUrl;
        String str8 = this.title;
        String str9 = this.prizeType;
        return "DrawResult(drawResultId=" + str + ", source=" + str2 + ", claimStatus=" + str3 + ", needFill=" + str4 + ", fillStatus=" + str5 + ", fulfillStatus=" + str6 + ", imgUrl=" + str7 + ", title=" + str8 + ", prizeType=" + str9 + ")";
    }

    public DrawResult(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.drawResultId = str;
        this.source = str2;
        this.claimStatus = str3;
        this.needFill = str4;
        this.fillStatus = str5;
        this.fulfillStatus = str6;
        this.imgUrl = str7;
        this.title = str8;
        this.prizeType = str9;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ DrawResult(java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, int r20, kotlin.jvm.internal.DefaultConstructorMarker r21) {
        /*
            r10 = this;
            r0 = r20
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r11
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r12
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0018
        L_0x0017:
            r4 = r13
        L_0x0018:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001e
            r5 = r2
            goto L_0x001f
        L_0x001e:
            r5 = r14
        L_0x001f:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0025
            r6 = r2
            goto L_0x0026
        L_0x0025:
            r6 = r15
        L_0x0026:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002c
            r7 = r2
            goto L_0x002e
        L_0x002c:
            r7 = r16
        L_0x002e:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0034
            r8 = r2
            goto L_0x0036
        L_0x0034:
            r8 = r17
        L_0x0036:
            r9 = r0 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L_0x003c
            r9 = r2
            goto L_0x003e
        L_0x003c:
            r9 = r18
        L_0x003e:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x0043
            goto L_0x0045
        L_0x0043:
            r2 = r19
        L_0x0045:
            r11 = r10
            r12 = r1
            r13 = r3
            r14 = r4
            r15 = r5
            r16 = r6
            r17 = r7
            r18 = r8
            r19 = r9
            r20 = r2
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.rewardscenterapi.DrawResult.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
