/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.bean;

import com.transsion.postdetail.bean.ReportConfig;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class NegativeFeedbackConfigBean {
    private final List actions;
    private final ReportConfig reportConfig;

    public NegativeFeedbackConfigBean() {
        this(null, null, 3, null);
    }

    public NegativeFeedbackConfigBean(List list2, ReportConfig reportConfig) {
        this.actions = list2;
        this.reportConfig = reportConfig;
    }

    public /* synthetic */ NegativeFeedbackConfigBean(List list2, ReportConfig reportConfig, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = null;
        }
        if ((n8 &= 2) != 0) {
            reportConfig = null;
        }
        this(list2, reportConfig);
    }

    public static /* synthetic */ NegativeFeedbackConfigBean copy$default(NegativeFeedbackConfigBean negativeFeedbackConfigBean, List list2, ReportConfig reportConfig, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = negativeFeedbackConfigBean.actions;
        }
        if ((n8 &= 2) != 0) {
            reportConfig = negativeFeedbackConfigBean.reportConfig;
        }
        return negativeFeedbackConfigBean.copy(list2, reportConfig);
    }

    public final List component1() {
        return this.actions;
    }

    public final ReportConfig component2() {
        return this.reportConfig;
    }

    public final NegativeFeedbackConfigBean copy(List list2, ReportConfig reportConfig) {
        NegativeFeedbackConfigBean negativeFeedbackConfigBean = new NegativeFeedbackConfigBean(list2, reportConfig);
        return negativeFeedbackConfigBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof NegativeFeedbackConfigBean;
        if (!bl2) {
            return false;
        }
        object = (NegativeFeedbackConfigBean)object;
        Object object2 = this.actions;
        List list2 = ((NegativeFeedbackConfigBean)object).actions;
        bl2 = Intrinsics.c(object2, list2);
        if (!bl2) {
            return false;
        }
        object2 = this.reportConfig;
        object = ((NegativeFeedbackConfigBean)object).reportConfig;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getActions() {
        return this.actions;
    }

    public final ReportConfig getReportConfig() {
        return this.reportConfig;
    }

    public int hashCode() {
        int n8;
        List list2 = this.actions;
        int n9 = 0;
        if (list2 == null) {
            n8 = 0;
            list2 = null;
        } else {
            n8 = ((Object)list2).hashCode();
        }
        n8 *= 31;
        ReportConfig reportConfig = this.reportConfig;
        if (reportConfig != null) {
            n9 = reportConfig.hashCode();
        }
        return n8 + n9;
    }

    public String toString() {
        List list2 = this.actions;
        ReportConfig reportConfig = this.reportConfig;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("NegativeFeedbackConfigBean(actions=");
        stringBuilder.append(list2);
        stringBuilder.append(", reportConfig=");
        stringBuilder.append(reportConfig);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

