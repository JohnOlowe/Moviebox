package com.transsion.memberapi;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/transsion/memberapi/MembershipDetailType;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "GUEST", "TRIAL", "SUBSCRIPTION_MEMBER", "FINANCIAL_MEMBER", "EXPIRED", "MemberApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public enum MembershipDetailType {
    GUEST,
    TRIAL,
    SUBSCRIPTION_MEMBER,
    FINANCIAL_MEMBER,
    EXPIRED;
    
    public static final a Companion = null;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MembershipDetailType a(MemberInfo memberInfo) {
            if (memberInfo == null || !memberInfo.isActive()) {
                if (memberInfo == null || memberInfo.getMemberType() != 0) {
                    return MembershipDetailType.EXPIRED;
                }
                return MembershipDetailType.GUEST;
            } else if (memberInfo.getMemberType() == 1) {
                return MembershipDetailType.TRIAL;
            } else {
                if (memberInfo.isAutoRenew()) {
                    return MembershipDetailType.SUBSCRIPTION_MEMBER;
                }
                return MembershipDetailType.FINANCIAL_MEMBER;
            }
        }

        private a() {
        }
    }

    static {
        MembershipDetailType[] $values;
        $ENTRIES = EnumEntriesKt.a($values);
        Companion = new a((DefaultConstructorMarker) null);
    }

    public static EnumEntries<MembershipDetailType> getEntries() {
        return $ENTRIES;
    }
}
