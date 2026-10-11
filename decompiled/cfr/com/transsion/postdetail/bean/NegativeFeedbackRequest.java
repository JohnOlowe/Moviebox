/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.bean;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class NegativeFeedbackRequest {
    private final String actionType;
    private final String authorId;
    private final String contact;
    private final String postId;
    private final String reportDetail;
    private final List reportImageTempKeys;
    private final String reportReasonId;

    public NegativeFeedbackRequest() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public NegativeFeedbackRequest(String string2, String string3, String string4, String string5, String string6, List list2, String string7) {
        this.postId = string2;
        this.authorId = string3;
        this.actionType = string4;
        this.reportReasonId = string5;
        this.reportDetail = string6;
        this.reportImageTempKeys = list2;
        this.contact = string7;
    }

    public /* synthetic */ NegativeFeedbackRequest(String object, String object2, String string2, String string3, String string4, List object3, String object4, int n8, DefaultConstructorMarker object5) {
        String string5;
        int n9 = n8 & 1;
        if (n9 != 0) {
            n9 = 0;
            object5 = null;
        } else {
            object5 = object;
        }
        int n10 = n8 & 2;
        Object object6 = n10 != 0 ? null : object2;
        n10 = n8 & 4;
        String string6 = n10 != 0 ? null : string2;
        n10 = n8 & 8;
        String string7 = n10 != 0 ? null : string3;
        n10 = n8 & 0x10;
        String string8 = n10 != 0 ? null : string4;
        n10 = n8 & 0x20;
        Object object7 = n10 != 0 ? null : object3;
        n10 = n8 & 0x40;
        if (n10 != 0) {
            n8 = 0;
            string5 = null;
        } else {
            string5 = object4;
        }
        object = this;
        object2 = object5;
        string2 = object6;
        string3 = string6;
        string4 = string7;
        object3 = string8;
        object4 = object7;
        this((String)object5, (String)object6, string6, string7, string8, (List)object7, string5);
    }

    public static /* synthetic */ NegativeFeedbackRequest copy$default(NegativeFeedbackRequest negativeFeedbackRequest, String string2, String object, String string3, String object2, String string4, List object3, String string5, int n8, Object object4) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = negativeFeedbackRequest.postId;
        }
        if ((n9 = n8 & 2) != 0) {
            object = negativeFeedbackRequest.authorId;
        }
        object4 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            string3 = negativeFeedbackRequest.actionType;
        }
        String string6 = string3;
        n10 = n8 & 8;
        if (n10 != 0) {
            object2 = negativeFeedbackRequest.reportReasonId;
        }
        String string7 = object2;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            string4 = negativeFeedbackRequest.reportDetail;
        }
        String string8 = string4;
        n10 = n8 & 0x20;
        if (n10 != 0) {
            object3 = negativeFeedbackRequest.reportImageTempKeys;
        }
        List list2 = object3;
        n10 = n8 & 0x40;
        if (n10 != 0) {
            string5 = negativeFeedbackRequest.contact;
        }
        String string9 = string5;
        object = negativeFeedbackRequest;
        string3 = string2;
        object2 = object4;
        string4 = string6;
        object3 = string7;
        string5 = string8;
        object4 = string9;
        return negativeFeedbackRequest.copy(string2, (String)object2, string6, string7, string8, list2, string9);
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

    public final List component6() {
        return this.reportImageTempKeys;
    }

    public final String component7() {
        return this.contact;
    }

    public final NegativeFeedbackRequest copy(String string2, String string3, String string4, String string5, String string6, List list2, String string7) {
        NegativeFeedbackRequest negativeFeedbackRequest = new NegativeFeedbackRequest(string2, string3, string4, string5, string6, list2, string7);
        return negativeFeedbackRequest;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof NegativeFeedbackRequest;
        if (!bl2) {
            return false;
        }
        object = (NegativeFeedbackRequest)object;
        Object object2 = this.postId;
        Object object3 = ((NegativeFeedbackRequest)object).postId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.authorId;
        object3 = ((NegativeFeedbackRequest)object).authorId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.actionType;
        object3 = ((NegativeFeedbackRequest)object).actionType;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.reportReasonId;
        object3 = ((NegativeFeedbackRequest)object).reportReasonId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.reportDetail;
        object3 = ((NegativeFeedbackRequest)object).reportDetail;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.reportImageTempKeys;
        object3 = ((NegativeFeedbackRequest)object).reportImageTempKeys;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.contact;
        object = ((NegativeFeedbackRequest)object).contact;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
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

    public final List getReportImageTempKeys() {
        return this.reportImageTempKeys;
    }

    public final String getReportReasonId() {
        return this.reportReasonId;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.postId;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.authorId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.actionType;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.reportReasonId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.reportDetail;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.reportImageTempKeys;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.contact;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.postId;
        String string3 = this.authorId;
        String string4 = this.actionType;
        String string5 = this.reportReasonId;
        String string6 = this.reportDetail;
        List list2 = this.reportImageTempKeys;
        String string7 = this.contact;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("NegativeFeedbackRequest(postId=");
        stringBuilder.append(string2);
        stringBuilder.append(", authorId=");
        stringBuilder.append(string3);
        stringBuilder.append(", actionType=");
        stringBuilder.append(string4);
        stringBuilder.append(", reportReasonId=");
        stringBuilder.append(string5);
        stringBuilder.append(", reportDetail=");
        stringBuilder.append(string6);
        stringBuilder.append(", reportImageTempKeys=");
        stringBuilder.append(list2);
        stringBuilder.append(", contact=");
        stringBuilder.append(string7);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

