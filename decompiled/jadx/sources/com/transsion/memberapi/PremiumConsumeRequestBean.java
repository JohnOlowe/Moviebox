package com.transsion.memberapi;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ>\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/transsion/memberapi/PremiumConsumeRequestBean;", "", "entitlementKey", "", "entitlementProperty", "subjectId", "count", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getEntitlementKey", "()Ljava/lang/String;", "getEntitlementProperty", "getSubjectId", "getCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/transsion/memberapi/PremiumConsumeRequestBean;", "equals", "", "other", "hashCode", "toString", "MemberApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class PremiumConsumeRequestBean {
    private final Integer count;
    private final String entitlementKey;
    private final String entitlementProperty;
    private final String subjectId;

    public PremiumConsumeRequestBean() {
        this((String) null, (String) null, (String) null, (Integer) null, 15, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ PremiumConsumeRequestBean copy$default(PremiumConsumeRequestBean premiumConsumeRequestBean, String str, String str2, String str3, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = premiumConsumeRequestBean.entitlementKey;
        }
        if ((i11 & 2) != 0) {
            str2 = premiumConsumeRequestBean.entitlementProperty;
        }
        if ((i11 & 4) != 0) {
            str3 = premiumConsumeRequestBean.subjectId;
        }
        if ((i11 & 8) != 0) {
            num = premiumConsumeRequestBean.count;
        }
        return premiumConsumeRequestBean.copy(str, str2, str3, num);
    }

    public final String component1() {
        return this.entitlementKey;
    }

    public final String component2() {
        return this.entitlementProperty;
    }

    public final String component3() {
        return this.subjectId;
    }

    public final Integer component4() {
        return this.count;
    }

    public final PremiumConsumeRequestBean copy(String str, String str2, String str3, Integer num) {
        return new PremiumConsumeRequestBean(str, str2, str3, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PremiumConsumeRequestBean)) {
            return false;
        }
        PremiumConsumeRequestBean premiumConsumeRequestBean = (PremiumConsumeRequestBean) obj;
        if (Intrinsics.c(this.entitlementKey, premiumConsumeRequestBean.entitlementKey) && Intrinsics.c(this.entitlementProperty, premiumConsumeRequestBean.entitlementProperty) && Intrinsics.c(this.subjectId, premiumConsumeRequestBean.subjectId) && Intrinsics.c(this.count, premiumConsumeRequestBean.count)) {
            return true;
        }
        return false;
    }

    public final Integer getCount() {
        return this.count;
    }

    public final String getEntitlementKey() {
        return this.entitlementKey;
    }

    public final String getEntitlementProperty() {
        return this.entitlementProperty;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        String str = this.entitlementKey;
        int i14 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i15 = i11 * 31;
        String str2 = this.entitlementProperty;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i16 = (i15 + i12) * 31;
        String str3 = this.subjectId;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i17 = (i16 + i13) * 31;
        Integer num = this.count;
        if (num != null) {
            i14 = num.hashCode();
        }
        return i17 + i14;
    }

    public String toString() {
        String str = this.entitlementKey;
        String str2 = this.entitlementProperty;
        String str3 = this.subjectId;
        Integer num = this.count;
        return "PremiumConsumeRequestBean(entitlementKey=" + str + ", entitlementProperty=" + str2 + ", subjectId=" + str3 + ", count=" + num + ")";
    }

    public PremiumConsumeRequestBean(String str, String str2, String str3, Integer num) {
        this.entitlementKey = str;
        this.entitlementProperty = str2;
        this.subjectId = str3;
        this.count = num;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PremiumConsumeRequestBean(String str, String str2, String str3, Integer num, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? null : num);
    }
}
