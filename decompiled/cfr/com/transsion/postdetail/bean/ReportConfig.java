/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.bean;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ReportConfig {
    private final List reasons;
    private final String title;

    public ReportConfig() {
        this(null, null, 3, null);
    }

    public ReportConfig(String string2, List list2) {
        this.title = string2;
        this.reasons = list2;
    }

    public /* synthetic */ ReportConfig(String string2, List list2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n8 &= 2) != 0) {
            list2 = null;
        }
        this(string2, list2);
    }

    public static /* synthetic */ ReportConfig copy$default(ReportConfig reportConfig, String string2, List list2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = reportConfig.title;
        }
        if ((n8 &= 2) != 0) {
            list2 = reportConfig.reasons;
        }
        return reportConfig.copy(string2, list2);
    }

    public final String component1() {
        return this.title;
    }

    public final List component2() {
        return this.reasons;
    }

    public final ReportConfig copy(String string2, List list2) {
        ReportConfig reportConfig = new ReportConfig(string2, list2);
        return reportConfig;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ReportConfig;
        if (!bl2) {
            return false;
        }
        object = (ReportConfig)object;
        Object object2 = this.title;
        String string2 = ((ReportConfig)object).title;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.reasons;
        object = ((ReportConfig)object).reasons;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getReasons() {
        return this.reasons;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int n8;
        String string2 = this.title;
        int n9 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n8 *= 31;
        List list2 = this.reasons;
        if (list2 != null) {
            n9 = ((Object)list2).hashCode();
        }
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.title;
        List list2 = this.reasons;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ReportConfig(title=");
        stringBuilder.append(string2);
        stringBuilder.append(", reasons=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

