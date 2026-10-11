/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class MemberPriceData {
    private final List basicMember;
    private final List proMembers;

    public MemberPriceData() {
        this(null, null, 3, null);
    }

    public MemberPriceData(List list2, List list3) {
        this.basicMember = list2;
        this.proMembers = list3;
    }

    public /* synthetic */ MemberPriceData(List list2, List list3, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = null;
        }
        if ((n8 &= 2) != 0) {
            list3 = null;
        }
        this(list2, list3);
    }

    public static /* synthetic */ MemberPriceData copy$default(MemberPriceData memberPriceData, List list2, List list3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = memberPriceData.basicMember;
        }
        if ((n8 &= 2) != 0) {
            list3 = memberPriceData.proMembers;
        }
        return memberPriceData.copy(list2, list3);
    }

    public final List component1() {
        return this.basicMember;
    }

    public final List component2() {
        return this.proMembers;
    }

    public final MemberPriceData copy(List list2, List list3) {
        MemberPriceData memberPriceData = new MemberPriceData(list2, list3);
        return memberPriceData;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof MemberPriceData;
        if (!bl2) {
            return false;
        }
        object = (MemberPriceData)object;
        List list2 = this.basicMember;
        List list3 = ((MemberPriceData)object).basicMember;
        bl2 = Intrinsics.c(list2, list3);
        if (!bl2) {
            return false;
        }
        list2 = this.proMembers;
        object = ((MemberPriceData)object).proMembers;
        boolean bl3 = Intrinsics.c(list2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getBasicMember() {
        return this.basicMember;
    }

    public final List getProMembers() {
        return this.proMembers;
    }

    public int hashCode() {
        int n8;
        List list2 = this.basicMember;
        int n9 = 0;
        if (list2 == null) {
            n8 = 0;
            list2 = null;
        } else {
            n8 = ((Object)list2).hashCode();
        }
        n8 *= 31;
        List list3 = this.proMembers;
        if (list3 != null) {
            n9 = ((Object)list3).hashCode();
        }
        return n8 + n9;
    }

    public String toString() {
        List list2 = this.basicMember;
        List list3 = this.proMembers;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MemberPriceData(basicMember=");
        stringBuilder.append(list2);
        stringBuilder.append(", proMembers=");
        stringBuilder.append(list3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

