package com.transsion.memberapi;

import androidx.annotation.Keep;
import com.transsnet.loginapi.bean.UserInfo;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Keep
@SuppressWarnings({"unchecked", "rawtypes"})
public final class MemberDetail implements Serializable {
    private List<EntitlementsBean> entitlements;
    private List<MemberAgreement> memberAgreements;
    private MemberInfo memberInfo;
    private List<MemberRight> memberRights;
    private PointInfo pointInfo;
    private RewardInfo rewardInfo;
    private UserInfo userInfo;

    public MemberDetail() {
        this(new MemberInfo(), null, null, new UserInfo(), null, null, null);
    }

    public MemberDetail(
            MemberInfo memberInfo,
            List<MemberRight> memberRights,
            RewardInfo rewardInfo,
            UserInfo userInfo,
            PointInfo pointInfo,
            List<MemberAgreement> memberAgreements,
            List<EntitlementsBean> entitlements
    ) {
        this.memberInfo = memberInfo != null ? memberInfo : new MemberInfo();
        this.memberRights = memberRights;
        this.rewardInfo = rewardInfo;
        this.userInfo = userInfo != null ? userInfo : new UserInfo();
        this.pointInfo = pointInfo;
        this.memberAgreements = memberAgreements;
        this.entitlements = entitlements;
    }

    public /* synthetic */ MemberDetail(
            MemberInfo memberInfo,
            List list,
            RewardInfo rewardInfo,
            UserInfo userInfo,
            PointInfo pointInfo,
            List list2,
            List list3,
            int i,
            DefaultConstructorMarker defaultConstructorMarker
    ) {
        this(
                memberInfo,
                (i & 2) != 0 ? null : list,
                (i & 4) != 0 ? null : rewardInfo,
                (i & 8) != 0 ? null : userInfo,
                (i & 16) != 0 ? null : pointInfo,
                (i & 32) != 0 ? null : list2,
                (i & 64) != 0 ? null : list3
        );
    }

    public static /* synthetic */ MemberDetail copy$default(
            MemberDetail memberDetail,
            MemberInfo memberInfo,
            List list,
            RewardInfo rewardInfo,
            UserInfo userInfo,
            PointInfo pointInfo,
            List list2,
            List list3,
            int i,
            Object obj
    ) {
        if ((i & 1) != 0) {
            memberInfo = memberDetail.memberInfo;
        }
        if ((i & 2) != 0) {
            list = memberDetail.memberRights;
        }
        if ((i & 4) != 0) {
            rewardInfo = memberDetail.rewardInfo;
        }
        if ((i & 8) != 0) {
            userInfo = memberDetail.userInfo;
        }
        if ((i & 16) != 0) {
            pointInfo = memberDetail.pointInfo;
        }
        if ((i & 32) != 0) {
            list2 = memberDetail.memberAgreements;
        }
        if ((i & 64) != 0) {
            list3 = memberDetail.entitlements;
        }
        return memberDetail.copy(memberInfo, list, rewardInfo, userInfo, pointInfo, list2, list3);
    }

    public final MemberInfo component1() {
        return getMemberInfo();
    }

    public final List<MemberRight> component2() {
        return this.memberRights;
    }

    public final RewardInfo component3() {
        return this.rewardInfo;
    }

    public final UserInfo component4() {
        return getUserInfo();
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

    public final MemberDetail copy(
            MemberInfo memberInfo,
            List<MemberRight> list,
            RewardInfo rewardInfo,
            UserInfo userInfo,
            PointInfo pointInfo,
            List<MemberAgreement> list2,
            List<EntitlementsBean> list3
    ) {
        return new MemberDetail(memberInfo, list, rewardInfo, userInfo, pointInfo, list2, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MemberDetail)) {
            return false;
        }
        MemberDetail other = (MemberDetail) obj;
        return Intrinsics.c(this.memberInfo, other.memberInfo)
                && Intrinsics.c(this.memberRights, other.memberRights)
                && Intrinsics.c(this.rewardInfo, other.rewardInfo)
                && Intrinsics.c(this.userInfo, other.userInfo)
                && Intrinsics.c(this.pointInfo, other.pointInfo)
                && Intrinsics.c(this.memberAgreements, other.memberAgreements)
                && Intrinsics.c(this.entitlements, other.entitlements);
    }

    public final List<EntitlementsBean> getEntitlements() {
        return this.entitlements;
    }

    public final List<MemberAgreement> getMemberAgreements() {
        return this.memberAgreements;
    }

    public final MemberInfo getMemberInfo() {
        if (this.memberInfo == null) {
            this.memberInfo = new MemberInfo();
        }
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
        if (this.userInfo == null) {
            this.userInfo = new UserInfo();
        }
        return this.userInfo;
    }

    public int hashCode() {
        int result = this.memberInfo != null ? this.memberInfo.hashCode() : 0;
        result = result * 31 + (this.memberRights != null ? this.memberRights.hashCode() : 0);
        result = result * 31 + (this.rewardInfo != null ? this.rewardInfo.hashCode() : 0);
        result = result * 31 + (this.userInfo != null ? this.userInfo.hashCode() : 0);
        result = result * 31 + (this.pointInfo != null ? this.pointInfo.hashCode() : 0);
        result = result * 31 + (this.memberAgreements != null ? this.memberAgreements.hashCode() : 0);
        result = result * 31 + (this.entitlements != null ? this.entitlements.hashCode() : 0);
        return result;
    }

    public final void setEntitlements(List<EntitlementsBean> list) {
        this.entitlements = list;
    }

    public final void setMemberAgreements(List<MemberAgreement> list) {
        this.memberAgreements = list;
    }

    public final void setMemberInfo(MemberInfo memberInfo) {
        this.memberInfo = memberInfo != null ? memberInfo : new MemberInfo();
    }

    public final void setMemberRights(List<MemberRight> list) {
        this.memberRights = list;
    }

    public final void setPointInfo(PointInfo pointInfo) {
        this.pointInfo = pointInfo;
    }

    public final void setRewardInfo(RewardInfo rewardInfo) {
        this.rewardInfo = rewardInfo;
    }

    public final void setUserInfo(UserInfo userInfo) {
        this.userInfo = userInfo != null ? userInfo : new UserInfo();
    }

    public String toString() {
        return "MemberDetail(memberInfo=" + this.memberInfo
                + ", memberRights=" + this.memberRights
                + ", rewardInfo=" + this.rewardInfo
                + ", userInfo=" + this.userInfo
                + ", pointInfo=" + this.pointInfo
                + ", memberAgreements=" + this.memberAgreements
                + ", entitlements=" + this.entitlements + ")";
    }
}
