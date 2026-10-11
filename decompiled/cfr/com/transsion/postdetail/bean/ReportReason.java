/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ReportReason {
    private final Boolean needDetailInput;
    private final String reportReasonId;
    private final Integer sort;
    private final String title;

    public ReportReason() {
        this(null, null, null, null, 15, null);
    }

    public ReportReason(String string2, String string3, Integer n8, Boolean bl) {
        this.reportReasonId = string2;
        this.title = string3;
        this.sort = n8;
        this.needDetailInput = bl;
    }

    public /* synthetic */ ReportReason(String string2, String string3, Integer n8, Boolean bl, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            string2 = null;
        }
        if ((n10 = n9 & 2) != 0) {
            string3 = null;
        }
        if ((n10 = n9 & 4) != 0) {
            n8 = null;
        }
        if ((n9 &= 8) != 0) {
            bl = null;
        }
        this(string2, string3, n8, bl);
    }

    public static /* synthetic */ ReportReason copy$default(ReportReason reportReason, String string2, String string3, Integer n8, Boolean bl, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            string2 = reportReason.reportReasonId;
        }
        if ((n10 = n9 & 2) != 0) {
            string3 = reportReason.title;
        }
        if ((n10 = n9 & 4) != 0) {
            n8 = reportReason.sort;
        }
        if ((n9 &= 8) != 0) {
            bl = reportReason.needDetailInput;
        }
        return reportReason.copy(string2, string3, n8, bl);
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

    public final ReportReason copy(String string2, String string3, Integer n8, Boolean bl) {
        ReportReason reportReason = new ReportReason(string2, string3, n8, bl);
        return reportReason;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ReportReason;
        if (!bl2) {
            return false;
        }
        object = (ReportReason)object;
        Object object2 = this.reportReasonId;
        Object object3 = ((ReportReason)object).reportReasonId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.title;
        object3 = ((ReportReason)object).title;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.sort;
        object3 = ((ReportReason)object).sort;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.needDetailInput;
        object = ((ReportReason)object).needDetailInput;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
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
        int n8;
        int n9;
        String string2 = this.reportReasonId;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.title;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.sort;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.needDetailInput;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.reportReasonId;
        String string3 = this.title;
        Integer n8 = this.sort;
        Boolean bl = this.needDetailInput;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ReportReason(reportReasonId=");
        stringBuilder.append(string2);
        stringBuilder.append(", title=");
        stringBuilder.append(string3);
        stringBuilder.append(", sort=");
        stringBuilder.append(n8);
        stringBuilder.append(", needDetailInput=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

