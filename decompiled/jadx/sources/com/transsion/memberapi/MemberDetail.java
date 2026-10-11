package com.transsion.memberapi;

import androidx.annotation.Keep;
import com.transsnet.loginapi.bean.UserInfo;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B]\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0005¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\t\u0010-\u001a\u00020\bHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0011\u00100\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005HÆ\u0003J\u0011\u00101\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0005HÆ\u0003Jm\u00102\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00052\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0005HÆ\u0001J\u0013\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u000106HÖ\u0003J\t\u00107\u001a\u000208HÖ\u0001J\t\u00109\u001a\u00020:HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0018\"\u0004\b(\u0010\u001aR\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0018\"\u0004\b*\u0010\u001a¨\u0006;"}, d2 = {"Lcom/transsion/memberapi/MemberDetail;", "Ljava/io/Serializable;", "memberInfo", "Lcom/transsion/memberapi/MemberInfo;", "memberRights", "", "Lcom/transsion/memberapi/MemberRight;", "rewardInfo", "Lcom/transsion/memberapi/RewardInfo;", "userInfo", "Lcom/transsnet/loginapi/bean/UserInfo;", "pointInfo", "Lcom/transsion/memberapi/PointInfo;", "memberAgreements", "Lcom/transsion/memberapi/MemberAgreement;", "entitlements", "Lcom/transsion/memberapi/EntitlementsBean;", "<init>", "(Lcom/transsion/memberapi/MemberInfo;Ljava/util/List;Lcom/transsion/memberapi/RewardInfo;Lcom/transsnet/loginapi/bean/UserInfo;Lcom/transsion/memberapi/PointInfo;Ljava/util/List;Ljava/util/List;)V", "getMemberInfo", "()Lcom/transsion/memberapi/MemberInfo;", "setMemberInfo", "(Lcom/transsion/memberapi/MemberInfo;)V", "getMemberRights", "()Ljava/util/List;", "setMemberRights", "(Ljava/util/List;)V", "getRewardInfo", "()Lcom/transsion/memberapi/RewardInfo;", "setRewardInfo", "(Lcom/transsion/memberapi/RewardInfo;)V", "getUserInfo", "()Lcom/transsnet/loginapi/bean/UserInfo;", "setUserInfo", "(Lcom/transsnet/loginapi/bean/UserInfo;)V", "getPointInfo", "()Lcom/transsion/memberapi/PointInfo;", "setPointInfo", "(Lcom/transsion/memberapi/PointInfo;)V", "getMemberAgreements", "setMemberAgreements", "getEntitlements", "setEntitlements", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "MemberApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class MemberDetail implements Serializable {
    private List<EntitlementsBean> entitlements;
    private List<MemberAgreement> memberAgreements;
    private MemberInfo memberInfo;
    private List<MemberRight> memberRights;
    private PointInfo pointInfo;
    private RewardInfo rewardInfo;
    private UserInfo userInfo;

    public MemberDetail(MemberInfo memberInfo2, List<MemberRight> list, RewardInfo rewardInfo2, UserInfo userInfo2, PointInfo pointInfo2, List<MemberAgreement> list2, List<EntitlementsBean> list3) {
        Intrinsics.h(rewardInfo2, "rewardInfo");
        this.memberInfo = memberInfo2;
        this.memberRights = list;
        this.rewardInfo = rewardInfo2;
        this.userInfo = userInfo2;
        this.pointInfo = pointInfo2;
        this.memberAgreements = list2;
        this.entitlements = list3;
    }

    public static /* synthetic */ MemberDetail copy$default(MemberDetail memberDetail, MemberInfo memberInfo2, List<MemberRight> list, RewardInfo rewardInfo2, UserInfo userInfo2, PointInfo pointInfo2, List<MemberAgreement> list2, List<EntitlementsBean> list3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            memberInfo2 = memberDetail.memberInfo;
        }
        if ((i11 & 2) != 0) {
            list = memberDetail.memberRights;
        }
        List<MemberRight> list4 = list;
        if ((i11 & 4) != 0) {
            rewardInfo2 = memberDetail.rewardInfo;
        }
        RewardInfo rewardInfo3 = rewardInfo2;
        if ((i11 & 8) != 0) {
            userInfo2 = memberDetail.userInfo;
        }
        UserInfo userInfo3 = userInfo2;
        if ((i11 & 16) != 0) {
            pointInfo2 = memberDetail.pointInfo;
        }
        PointInfo pointInfo3 = pointInfo2;
        if ((i11 & 32) != 0) {
            list2 = memberDetail.memberAgreements;
        }
        List<MemberAgreement> list5 = list2;
        if ((i11 & 64) != 0) {
            list3 = memberDetail.entitlements;
        }
        return memberDetail.copy(memberInfo2, list4, rewardInfo3, userInfo3, pointInfo3, list5, list3);
    }

    public final MemberInfo component1() {
        return this.memberInfo;
    }

    public final List<MemberRight> component2() {
        return this.memberRights;
    }

    public final RewardInfo component3() {
        return this.rewardInfo;
    }

    public final UserInfo component4() {
        return this.userInfo;
    }

    public final PointInfo component5() {
        return this.pointInfo;
    }

    public final List<MemberAgreement> component6() {
        return this.memberAgreements;
    }

    public final List<EntitlementsBean> component7() {
        return this.entitlements;
    }

    public final MemberDetail copy(MemberInfo memberInfo2, List<MemberRight> list, RewardInfo rewardInfo2, UserInfo userInfo2, PointInfo pointInfo2, List<MemberAgreement> list2, List<EntitlementsBean> list3) {
        Intrinsics.h(rewardInfo2, "rewardInfo");
        return new MemberDetail(memberInfo2, list, rewardInfo2, userInfo2, pointInfo2, list2, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MemberDetail)) {
            return false;
        }
        MemberDetail memberDetail = (MemberDetail) obj;
        if (Intrinsics.c(this.memberInfo, memberDetail.memberInfo) && Intrinsics.c(this.memberRights, memberDetail.memberRights) && Intrinsics.c(this.rewardInfo, memberDetail.rewardInfo) && Intrinsics.c(this.userInfo, memberDetail.userInfo) && Intrinsics.c(this.pointInfo, memberDetail.pointInfo) && Intrinsics.c(this.memberAgreements, memberDetail.memberAgreements) && Intrinsics.c(this.entitlements, memberDetail.entitlements)) {
            return true;
        }
        return false;
    }

    public final List<EntitlementsBean> getEntitlements() {
        return this.entitlements;
    }

    public final List<MemberAgreement> getMemberAgreements() {
        return this.memberAgreements;
    }

    public final MemberInfo getMemberInfo() {
        return this.memberInfo;
    }

    public final List<MemberRight> getMemberRights() {
        return this.memberRights;
    }

    public final PointInfo getPointInfo() {
        return this.pointInfo;
    }

    public final RewardInfo getRewardInfo() {
        return this.rewardInfo;
    }

    public final UserInfo getUserInfo() {
        return this.userInfo;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        MemberInfo memberInfo2 = this.memberInfo;
        int i16 = 0;
        if (memberInfo2 == null) {
            i11 = 0;
        } else {
            i11 = memberInfo2.hashCode();
        }
        int i17 = i11 * 31;
        List<MemberRight> list = this.memberRights;
        if (list == null) {
            i12 = 0;
        } else {
            i12 = list.hashCode();
        }
        int hashCode = (((i17 + i12) * 31) + this.rewardInfo.hashCode()) * 31;
        UserInfo userInfo2 = this.userInfo;
        if (userInfo2 == null) {
            i13 = 0;
        } else {
            i13 = userInfo2.hashCode();
        }
        int i18 = (hashCode + i13) * 31;
        PointInfo pointInfo2 = this.pointInfo;
        if (pointInfo2 == null) {
            i14 = 0;
        } else {
            i14 = pointInfo2.hashCode();
        }
        int i19 = (i18 + i14) * 31;
        List<MemberAgreement> list2 = this.memberAgreements;
        if (list2 == null) {
            i15 = 0;
        } else {
            i15 = list2.hashCode();
        }
        int i20 = (i19 + i15) * 31;
        List<EntitlementsBean> list3 = this.entitlements;
        if (list3 != null) {
            i16 = list3.hashCode();
        }
        return i20 + i16;
    }

    public final void setEntitlements(List<EntitlementsBean> list) {
        this.entitlements = list;
    }

    public final void setMemberAgreements(List<MemberAgreement> list) {
        this.memberAgreements = list;
    }

    public final void setMemberInfo(MemberInfo memberInfo2) {
        this.memberInfo = memberInfo2;
    }

    public final void setMemberRights(List<MemberRight> list) {
        this.memberRights = list;
    }

    public final void setPointInfo(PointInfo pointInfo2) {
        this.pointInfo = pointInfo2;
    }

    public final void setRewardInfo(RewardInfo rewardInfo2) {
        Intrinsics.h(rewardInfo2, "<set-?>");
        this.rewardInfo = rewardInfo2;
    }

    public final void setUserInfo(UserInfo userInfo2) {
        this.userInfo = userInfo2;
    }

    public String toString() {
        MemberInfo memberInfo2 = this.memberInfo;
        List<MemberRight> list = this.memberRights;
        RewardInfo rewardInfo2 = this.rewardInfo;
        UserInfo userInfo2 = this.userInfo;
        PointInfo pointInfo2 = this.pointInfo;
        List<MemberAgreement> list2 = this.memberAgreements;
        List<EntitlementsBean> list3 = this.entitlements;
        return "MemberDetail(memberInfo=" + memberInfo2 + ", memberRights=" + list + ", rewardInfo=" + rewardInfo2 + ", userInfo=" + userInfo2 + ", pointInfo=" + pointInfo2 + ", memberAgreements=" + list2 + ", entitlements=" + list3 + ")";
    }
}
