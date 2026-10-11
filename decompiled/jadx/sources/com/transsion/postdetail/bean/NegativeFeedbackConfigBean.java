package com.transsion.postdetail.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B%\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/transsion/postdetail/bean/NegativeFeedbackConfigBean;", "", "actions", "", "Lcom/transsion/postdetail/bean/NegativeFeedbackAction;", "reportConfig", "Lcom/transsion/postdetail/bean/ReportConfig;", "<init>", "(Ljava/util/List;Lcom/transsion/postdetail/bean/ReportConfig;)V", "getActions", "()Ljava/util/List;", "getReportConfig", "()Lcom/transsion/postdetail/bean/ReportConfig;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class NegativeFeedbackConfigBean {
    @SerializedName("actions")
    private final List<NegativeFeedbackAction> actions;
    @SerializedName("reportConfig")
    private final ReportConfig reportConfig;

    public NegativeFeedbackConfigBean() {
        this((List) null, (ReportConfig) null, 3, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ NegativeFeedbackConfigBean copy$default(NegativeFeedbackConfigBean negativeFeedbackConfigBean, List<NegativeFeedbackAction> list, ReportConfig reportConfig2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = negativeFeedbackConfigBean.actions;
        }
        if ((i11 & 2) != 0) {
            reportConfig2 = negativeFeedbackConfigBean.reportConfig;
        }
        return negativeFeedbackConfigBean.copy(list, reportConfig2);
    }

    public final List<NegativeFeedbackAction> component1() {
        return this.actions;
    }

    public final ReportConfig component2() {
        return this.reportConfig;
    }

    public final NegativeFeedbackConfigBean copy(List<NegativeFeedbackAction> list, ReportConfig reportConfig2) {
        return new NegativeFeedbackConfigBean(list, reportConfig2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NegativeFeedbackConfigBean)) {
            return false;
        }
        NegativeFeedbackConfigBean negativeFeedbackConfigBean = (NegativeFeedbackConfigBean) obj;
        if (Intrinsics.c(this.actions, negativeFeedbackConfigBean.actions) && Intrinsics.c(this.reportConfig, negativeFeedbackConfigBean.reportConfig)) {
            return true;
        }
        return false;
    }

    public final List<NegativeFeedbackAction> getActions() {
        return this.actions;
    }

    public final ReportConfig getReportConfig() {
        return this.reportConfig;
    }

    public int hashCode() {
        int i11;
        List<NegativeFeedbackAction> list = this.actions;
        int i12 = 0;
        if (list == null) {
            i11 = 0;
        } else {
            i11 = list.hashCode();
        }
        int i13 = i11 * 31;
        ReportConfig reportConfig2 = this.reportConfig;
        if (reportConfig2 != null) {
            i12 = reportConfig2.hashCode();
        }
        return i13 + i12;
    }

    public String toString() {
        List<NegativeFeedbackAction> list = this.actions;
        ReportConfig reportConfig2 = this.reportConfig;
        return "NegativeFeedbackConfigBean(actions=" + list + ", reportConfig=" + reportConfig2 + ")";
    }

    public NegativeFeedbackConfigBean(List<NegativeFeedbackAction> list, ReportConfig reportConfig2) {
        this.actions = list;
        this.reportConfig = reportConfig2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ NegativeFeedbackConfigBean(List list, ReportConfig reportConfig2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : list, (i11 & 2) != 0 ? null : reportConfig2);
    }
}
