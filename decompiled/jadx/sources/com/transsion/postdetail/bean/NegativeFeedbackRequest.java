package com.transsion.postdetail.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Ba\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jc\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006$"}, d2 = {"Lcom/transsion/postdetail/bean/NegativeFeedbackRequest;", "", "postId", "", "authorId", "actionType", "reportReasonId", "reportDetail", "reportImageTempKeys", "", "contact", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getPostId", "()Ljava/lang/String;", "getAuthorId", "getActionType", "getReportReasonId", "getReportDetail", "getReportImageTempKeys", "()Ljava/util/List;", "getContact", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class NegativeFeedbackRequest {
    @SerializedName("actionType")
    private final String actionType;
    @SerializedName("authorId")
    private final String authorId;
    @SerializedName("contact")
    private final String contact;
    @SerializedName("postId")
    private final String postId;
    @SerializedName("reportDetail")
    private final String reportDetail;
    @SerializedName("reportImageTempKeys")
    private final List<String> reportImageTempKeys;
    @SerializedName("reportReasonId")
    private final String reportReasonId;

    public NegativeFeedbackRequest() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (List) null, (String) null, 127, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ NegativeFeedbackRequest copy$default(NegativeFeedbackRequest negativeFeedbackRequest, String str, String str2, String str3, String str4, String str5, List<String> list, String str6, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = negativeFeedbackRequest.postId;
        }
        if ((i11 & 2) != 0) {
            str2 = negativeFeedbackRequest.authorId;
        }
        String str7 = str2;
        if ((i11 & 4) != 0) {
            str3 = negativeFeedbackRequest.actionType;
        }
        String str8 = str3;
        if ((i11 & 8) != 0) {
            str4 = negativeFeedbackRequest.reportReasonId;
        }
        String str9 = str4;
        if ((i11 & 16) != 0) {
            str5 = negativeFeedbackRequest.reportDetail;
        }
        String str10 = str5;
        if ((i11 & 32) != 0) {
            list = negativeFeedbackRequest.reportImageTempKeys;
        }
        List<String> list2 = list;
        if ((i11 & 64) != 0) {
            str6 = negativeFeedbackRequest.contact;
        }
        return negativeFeedbackRequest.copy(str, str7, str8, str9, str10, list2, str6);
    }

    public final String component1() {
        return this.postId;
    }

    public final String component2() {
        return this.authorId;
    }

    public final String component3() {
        return this.actionType;
    }

    public final String component4() {
        return this.reportReasonId;
    }

    public final String component5() {
        return this.reportDetail;
    }

    public final List<String> component6() {
        return this.reportImageTempKeys;
    }

    public final String component7() {
        return this.contact;
    }

    public final NegativeFeedbackRequest copy(String str, String str2, String str3, String str4, String str5, List<String> list, String str6) {
        return new NegativeFeedbackRequest(str, str2, str3, str4, str5, list, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NegativeFeedbackRequest)) {
            return false;
        }
        NegativeFeedbackRequest negativeFeedbackRequest = (NegativeFeedbackRequest) obj;
        if (Intrinsics.c(this.postId, negativeFeedbackRequest.postId) && Intrinsics.c(this.authorId, negativeFeedbackRequest.authorId) && Intrinsics.c(this.actionType, negativeFeedbackRequest.actionType) && Intrinsics.c(this.reportReasonId, negativeFeedbackRequest.reportReasonId) && Intrinsics.c(this.reportDetail, negativeFeedbackRequest.reportDetail) && Intrinsics.c(this.reportImageTempKeys, negativeFeedbackRequest.reportImageTempKeys) && Intrinsics.c(this.contact, negativeFeedbackRequest.contact)) {
            return true;
        }
        return false;
    }

    public final String getActionType() {
        return this.actionType;
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getContact() {
        return this.contact;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final String getReportDetail() {
        return this.reportDetail;
    }

    public final List<String> getReportImageTempKeys() {
        return this.reportImageTempKeys;
    }

    public final String getReportReasonId() {
        return this.reportReasonId;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        String str = this.postId;
        int i17 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i18 = i11 * 31;
        String str2 = this.authorId;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i19 = (i18 + i12) * 31;
        String str3 = this.actionType;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i20 = (i19 + i13) * 31;
        String str4 = this.reportReasonId;
        if (str4 == null) {
            i14 = 0;
        } else {
            i14 = str4.hashCode();
        }
        int i21 = (i20 + i14) * 31;
        String str5 = this.reportDetail;
        if (str5 == null) {
            i15 = 0;
        } else {
            i15 = str5.hashCode();
        }
        int i22 = (i21 + i15) * 31;
        List<String> list = this.reportImageTempKeys;
        if (list == null) {
            i16 = 0;
        } else {
            i16 = list.hashCode();
        }
        int i23 = (i22 + i16) * 31;
        String str6 = this.contact;
        if (str6 != null) {
            i17 = str6.hashCode();
        }
        return i23 + i17;
    }

    public String toString() {
        String str = this.postId;
        String str2 = this.authorId;
        String str3 = this.actionType;
        String str4 = this.reportReasonId;
        String str5 = this.reportDetail;
        List<String> list = this.reportImageTempKeys;
        String str6 = this.contact;
        return "NegativeFeedbackRequest(postId=" + str + ", authorId=" + str2 + ", actionType=" + str3 + ", reportReasonId=" + str4 + ", reportDetail=" + str5 + ", reportImageTempKeys=" + list + ", contact=" + str6 + ")";
    }

    public NegativeFeedbackRequest(String str, String str2, String str3, String str4, String str5, List<String> list, String str6) {
        this.postId = str;
        this.authorId = str2;
        this.actionType = str3;
        this.reportReasonId = str4;
        this.reportDetail = str5;
        this.reportImageTempKeys = list;
        this.contact = str6;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ NegativeFeedbackRequest(java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.util.List r12, java.lang.String r13, int r14, kotlin.jvm.internal.DefaultConstructorMarker r15) {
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
            if (r7 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r10
        L_0x001d:
            r7 = r14 & 16
            if (r7 == 0) goto L_0x0023
            r4 = r0
            goto L_0x0024
        L_0x0023:
            r4 = r11
        L_0x0024:
            r7 = r14 & 32
            if (r7 == 0) goto L_0x002a
            r5 = r0
            goto L_0x002b
        L_0x002a:
            r5 = r12
        L_0x002b:
            r7 = r14 & 64
            if (r7 == 0) goto L_0x0031
            r14 = r0
            goto L_0x0032
        L_0x0031:
            r14 = r13
        L_0x0032:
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
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.bean.NegativeFeedbackRequest.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.List, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
