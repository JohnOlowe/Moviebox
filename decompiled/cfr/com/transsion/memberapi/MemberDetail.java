/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import com.transsion.memberapi.MemberInfo;
import com.transsion.memberapi.PointInfo;
import com.transsion.memberapi.RewardInfo;
import com.transsnet.loginapi.bean.UserInfo;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class MemberDetail
implements Serializable {
    private List entitlements;
    private List memberAgreements;
    private MemberInfo memberInfo;
    private List memberRights;
    private PointInfo pointInfo;
    private RewardInfo rewardInfo;
    private UserInfo userInfo;

    public MemberDetail(MemberInfo memberInfo, List list2, RewardInfo rewardInfo, UserInfo userInfo, PointInfo pointInfo, List list3, List list4) {
        Intrinsics.h(rewardInfo, "rewardInfo");
        this.memberInfo = memberInfo;
        this.memberRights = list2;
        this.rewardInfo = rewardInfo;
        this.userInfo = userInfo;
        this.pointInfo = pointInfo;
        this.memberAgreements = list3;
        this.entitlements = list4;
    }

    public static /* synthetic */ MemberDetail copy$default(MemberDetail memberDetail, MemberInfo memberInfo, List object, RewardInfo serializable, UserInfo object2, PointInfo serializable2, List object3, List object4, int n8, Object object5) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            memberInfo = memberDetail.memberInfo;
        }
        if ((n9 = n8 & 2) != 0) {
            object = memberDetail.memberRights;
        }
        object5 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            serializable = memberDetail.rewardInfo;
        }
        RewardInfo rewardInfo = serializable;
        n10 = n8 & 8;
        if (n10 != 0) {
            object2 = memberDetail.userInfo;
        }
        UserInfo userInfo = object2;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            serializable2 = memberDetail.pointInfo;
        }
        PointInfo pointInfo = serializable2;
        n10 = n8 & 0x20;
        if (n10 != 0) {
            object3 = memberDetail.memberAgreements;
        }
        List list2 = object3;
        n10 = n8 & 0x40;
        if (n10 != 0) {
            object4 = memberDetail.entitlements;
        }
        List list3 = object4;
        object = memberDetail;
        serializable = memberInfo;
        object2 = object5;
        serializable2 = rewardInfo;
        object3 = userInfo;
        object4 = pointInfo;
        object5 = list3;
        return memberDetail.copy(memberInfo, (List)object2, rewardInfo, userInfo, pointInfo, list2, list3);
    }

    public final MemberInfo component1() {
        return this.memberInfo;
    }

    public final List component2() {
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

    public final List component6() {
        return this.memberAgreements;
    }

    public final List component7() {
        return this.entitlements;
    }

    public final MemberDetail copy(MemberInfo memberInfo, List list2, RewardInfo rewardInfo, UserInfo userInfo, PointInfo pointInfo, List list3, List list4) {
        Intrinsics.h(rewardInfo, "rewardInfo");
        MemberDetail memberDetail = new MemberDetail(memberInfo, list2, rewardInfo, userInfo, pointInfo, list3, list4);
        return memberDetail;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof MemberDetail;
        if (!bl2) {
            return false;
        }
        object = (MemberDetail)object;
        Object object2 = this.memberInfo;
        Object object3 = ((MemberDetail)object).memberInfo;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.memberRights;
        object3 = ((MemberDetail)object).memberRights;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.rewardInfo;
        object3 = ((MemberDetail)object).rewardInfo;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.userInfo;
        object3 = ((MemberDetail)object).userInfo;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.pointInfo;
        object3 = ((MemberDetail)object).pointInfo;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.memberAgreements;
        object3 = ((MemberDetail)object).memberAgreements;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.entitlements;
        object = ((MemberDetail)object).entitlements;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getEntitlements() {
        return this.entitlements;
    }

    public final List getMemberAgreements() {
        return this.memberAgreements;
    }

    public final MemberInfo getMemberInfo() {
        return this.memberInfo;
    }

    public final List getMemberRights() {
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
        int n8;
        int n9;
        MemberInfo memberInfo = this.memberInfo;
        int n10 = 0;
        if (memberInfo == null) {
            n9 = 0;
            memberInfo = null;
        } else {
            n9 = memberInfo.hashCode();
        }
        n9 *= 31;
        Object object = this.memberRights;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        n8 = this.rewardInfo.hashCode();
        n9 = (n9 + n8) * 31;
        object = this.userInfo;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.pointInfo;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((PointInfo)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.memberAgreements;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.entitlements;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public final void setEntitlements(List list2) {
        this.entitlements = list2;
    }

    public final void setMemberAgreements(List list2) {
        this.memberAgreements = list2;
    }

    public final void setMemberInfo(MemberInfo memberInfo) {
        this.memberInfo = memberInfo;
    }

    public final void setMemberRights(List list2) {
        this.memberRights = list2;
    }

    public final void setPointInfo(PointInfo pointInfo) {
        this.pointInfo = pointInfo;
    }

    public final void setRewardInfo(RewardInfo rewardInfo) {
        Intrinsics.h(rewardInfo, "<set-?>");
        this.rewardInfo = rewardInfo;
    }

    public final void setUserInfo(UserInfo userInfo) {
        this.userInfo = userInfo;
    }

    public String toString() {
        MemberInfo memberInfo = this.memberInfo;
        List list2 = this.memberRights;
        RewardInfo rewardInfo = this.rewardInfo;
        UserInfo userInfo = this.userInfo;
        PointInfo pointInfo = this.pointInfo;
        List list3 = this.memberAgreements;
        List list4 = this.entitlements;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MemberDetail(memberInfo=");
        stringBuilder.append(memberInfo);
        stringBuilder.append(", memberRights=");
        stringBuilder.append(list2);
        stringBuilder.append(", rewardInfo=");
        stringBuilder.append(rewardInfo);
        stringBuilder.append(", userInfo=");
        stringBuilder.append(userInfo);
        stringBuilder.append(", pointInfo=");
        stringBuilder.append(pointInfo);
        stringBuilder.append(", memberAgreements=");
        stringBuilder.append(list3);
        stringBuilder.append(", entitlements=");
        stringBuilder.append(list4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

