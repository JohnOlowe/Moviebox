package com.transsion.memberapi;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B+\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\r\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/transsion/memberapi/MemberPriceData;", "", "basicMember", "", "Lcom/transsion/memberapi/MemberPriceItem;", "proMembers", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getBasicMember", "()Ljava/util/List;", "getProMembers", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "MemberApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class MemberPriceData {
    private final List<MemberPriceItem> basicMember;
    private final List<MemberPriceItem> proMembers;

    public MemberPriceData() {
        this((List) null, (List) null, 3, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ MemberPriceData copy$default(MemberPriceData memberPriceData, List<MemberPriceItem> list, List<MemberPriceItem> list2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = memberPriceData.basicMember;
        }
        if ((i11 & 2) != 0) {
            list2 = memberPriceData.proMembers;
        }
        return memberPriceData.copy(list, list2);
    }

    public final List<MemberPriceItem> component1() {
        return this.basicMember;
    }

    public final List<MemberPriceItem> component2() {
        return this.proMembers;
    }

    public final MemberPriceData copy(List<MemberPriceItem> list, List<MemberPriceItem> list2) {
        return new MemberPriceData(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MemberPriceData)) {
            return false;
        }
        MemberPriceData memberPriceData = (MemberPriceData) obj;
        if (Intrinsics.c(this.basicMember, memberPriceData.basicMember) && Intrinsics.c(this.proMembers, memberPriceData.proMembers)) {
            return true;
        }
        return false;
    }

    public final List<MemberPriceItem> getBasicMember() {
        return this.basicMember;
    }

    public final List<MemberPriceItem> getProMembers() {
        return this.proMembers;
    }

    public int hashCode() {
        int i11;
        List<MemberPriceItem> list = this.basicMember;
        int i12 = 0;
        if (list == null) {
            i11 = 0;
        } else {
            i11 = list.hashCode();
        }
        int i13 = i11 * 31;
        List<MemberPriceItem> list2 = this.proMembers;
        if (list2 != null) {
            i12 = list2.hashCode();
        }
        return i13 + i12;
    }

    public String toString() {
        List<MemberPriceItem> list = this.basicMember;
        List<MemberPriceItem> list2 = this.proMembers;
        return "MemberPriceData(basicMember=" + list + ", proMembers=" + list2 + ")";
    }

    public MemberPriceData(List<MemberPriceItem> list, List<MemberPriceItem> list2) {
        this.basicMember = list;
        this.proMembers = list2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MemberPriceData(List list, List list2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : list, (i11 & 2) != 0 ? null : list2);
    }
}
