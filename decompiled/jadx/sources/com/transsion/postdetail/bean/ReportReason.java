package com.transsion.postdetail.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0012J>\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/transsion/postdetail/bean/ReportReason;", "", "reportReasonId", "", "title", "sort", "", "needDetailInput", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "getReportReasonId", "()Ljava/lang/String;", "getTitle", "getSort", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getNeedDetailInput", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;)Lcom/transsion/postdetail/bean/ReportReason;", "equals", "other", "hashCode", "toString", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class ReportReason {
    @SerializedName("needDetailInput")
    private final Boolean needDetailInput;
    @SerializedName("reportReasonId")
    private final String reportReasonId;
    @SerializedName("sort")
    private final Integer sort;
    @SerializedName("title")
    private final String title;

    public ReportReason() {
        this((String) null, (String) null, (Integer) null, (Boolean) null, 15, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ ReportReason copy$default(ReportReason reportReason, String str, String str2, Integer num, Boolean bool, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = reportReason.reportReasonId;
        }
        if ((i11 & 2) != 0) {
            str2 = reportReason.title;
        }
        if ((i11 & 4) != 0) {
            num = reportReason.sort;
        }
        if ((i11 & 8) != 0) {
            bool = reportReason.needDetailInput;
        }
        return reportReason.copy(str, str2, num, bool);
    }

    public final String component1() {
        return this.reportReasonId;
    }

    public final String component2() {
        return this.title;
    }

    public final Integer component3() {
        return this.sort;
    }

    public final Boolean component4() {
        return this.needDetailInput;
    }

    public final ReportReason copy(String str, String str2, Integer num, Boolean bool) {
        return new ReportReason(str, str2, num, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReportReason)) {
            return false;
        }
        ReportReason reportReason = (ReportReason) obj;
        if (Intrinsics.c(this.reportReasonId, reportReason.reportReasonId) && Intrinsics.c(this.title, reportReason.title) && Intrinsics.c(this.sort, reportReason.sort) && Intrinsics.c(this.needDetailInput, reportReason.needDetailInput)) {
            return true;
        }
        return false;
    }

    public final Boolean getNeedDetailInput() {
        return this.needDetailInput;
    }

    public final String getReportReasonId() {
        return this.reportReasonId;
    }

    public final Integer getSort() {
        return this.sort;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        String str = this.reportReasonId;
        int i14 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i15 = i11 * 31;
        String str2 = this.title;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i16 = (i15 + i12) * 31;
        Integer num = this.sort;
        if (num == null) {
            i13 = 0;
        } else {
            i13 = num.hashCode();
        }
        int i17 = (i16 + i13) * 31;
        Boolean bool = this.needDetailInput;
        if (bool != null) {
            i14 = bool.hashCode();
        }
        return i17 + i14;
    }

    public String toString() {
        String str = this.reportReasonId;
        String str2 = this.title;
        Integer num = this.sort;
        Boolean bool = this.needDetailInput;
        return "ReportReason(reportReasonId=" + str + ", title=" + str2 + ", sort=" + num + ", needDetailInput=" + bool + ")";
    }

    public ReportReason(String str, String str2, Integer num, Boolean bool) {
        this.reportReasonId = str;
        this.title = str2;
        this.sort = num;
        this.needDetailInput = bool;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ReportReason(String str, String str2, Integer num, Boolean bool, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : num, (i11 & 8) != 0 ? null : bool);
    }
}
