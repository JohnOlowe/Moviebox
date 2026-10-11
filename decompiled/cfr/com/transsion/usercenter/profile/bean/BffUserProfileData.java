/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.bean;

import com.transsion.memberapi.MemberInfo;
import com.transsion.usercenter.profile.bean.BffBlockInfo;
import com.transsion.usercenter.profile.bean.BffCountInfo;
import com.transsion.usercenter.profile.bean.BffFavoriteInfo;
import com.transsion.usercenter.profile.bean.BffFissionState;
import com.transsion.usercenter.profile.bean.BffMyGroup;
import com.transsion.usercenter.profile.bean.BffMySubject;
import com.transsion.usercenter.profile.bean.BffNovelEntry;
import com.transsion.usercenter.profile.bean.BffSubscribeInfo;
import com.transsion.usercenter.profile.bean.BffUserInfo;
import kotlin.jvm.internal.Intrinsics;

public final class BffUserProfileData {
    private final BffBlockInfo blockInfo;
    private final BffFavoriteInfo favoriteInfo;
    private final BffFissionState fissionState;
    private final BffCountInfo myComment;
    private final BffMyGroup myGroup;
    private final BffCountInfo myLike;
    private final BffCountInfo myPost;
    private final BffMySubject mySubject;
    private final BffNovelEntry novelEntry;
    private final BffSubscribeInfo subscribeInfo;
    private final BffUserInfo userInfo;
    private final MemberInfo vipInfo;

    public BffUserProfileData(BffUserInfo bffUserInfo, BffMyGroup bffMyGroup, BffMySubject bffMySubject, BffBlockInfo bffBlockInfo, BffFissionState bffFissionState, MemberInfo memberInfo, BffCountInfo bffCountInfo, BffCountInfo bffCountInfo2, BffCountInfo bffCountInfo3, BffNovelEntry bffNovelEntry, BffFavoriteInfo bffFavoriteInfo, BffSubscribeInfo bffSubscribeInfo) {
        this.userInfo = bffUserInfo;
        this.myGroup = bffMyGroup;
        this.mySubject = bffMySubject;
        this.blockInfo = bffBlockInfo;
        this.fissionState = bffFissionState;
        this.vipInfo = memberInfo;
        this.myPost = bffCountInfo;
        this.myLike = bffCountInfo2;
        this.myComment = bffCountInfo3;
        this.novelEntry = bffNovelEntry;
        this.favoriteInfo = bffFavoriteInfo;
        this.subscribeInfo = bffSubscribeInfo;
    }

    public static /* synthetic */ BffUserProfileData copy$default(BffUserProfileData bffUserProfileData, BffUserInfo bffUserInfo, BffMyGroup bffMyGroup, BffMySubject bffMySubject, BffBlockInfo bffBlockInfo, BffFissionState bffFissionState, MemberInfo memberInfo, BffCountInfo bffCountInfo, BffCountInfo bffCountInfo2, BffCountInfo bffCountInfo3, BffNovelEntry bffNovelEntry, BffFavoriteInfo bffFavoriteInfo, BffSubscribeInfo bffSubscribeInfo, int n8, Object object) {
        BffUserProfileData bffUserProfileData2 = bffUserProfileData;
        int n9 = n8;
        int n10 = n8 & 1;
        BffUserInfo bffUserInfo2 = n10 != 0 ? bffUserProfileData.userInfo : bffUserInfo;
        int n11 = n9 & 2;
        BffMyGroup bffMyGroup2 = n11 != 0 ? bffUserProfileData2.myGroup : bffMyGroup;
        int n12 = n9 & 4;
        BffMySubject bffMySubject2 = n12 != 0 ? bffUserProfileData2.mySubject : bffMySubject;
        int n13 = n9 & 8;
        BffBlockInfo bffBlockInfo2 = n13 != 0 ? bffUserProfileData2.blockInfo : bffBlockInfo;
        int n14 = n9 & 0x10;
        BffFissionState bffFissionState2 = n14 != 0 ? bffUserProfileData2.fissionState : bffFissionState;
        int n15 = n9 & 0x20;
        MemberInfo memberInfo2 = n15 != 0 ? bffUserProfileData2.vipInfo : memberInfo;
        int n16 = n9 & 0x40;
        BffCountInfo bffCountInfo4 = n16 != 0 ? bffUserProfileData2.myPost : bffCountInfo;
        int n17 = n9 & 0x80;
        BffCountInfo bffCountInfo5 = n17 != 0 ? bffUserProfileData2.myLike : bffCountInfo2;
        int n18 = n9 & 0x100;
        BffCountInfo bffCountInfo6 = n18 != 0 ? bffUserProfileData2.myComment : bffCountInfo3;
        int n19 = n9 & 0x200;
        BffNovelEntry bffNovelEntry2 = n19 != 0 ? bffUserProfileData2.novelEntry : bffNovelEntry;
        int n20 = n9 & 0x400;
        BffFavoriteInfo bffFavoriteInfo2 = n20 != 0 ? bffUserProfileData2.favoriteInfo : bffFavoriteInfo;
        BffSubscribeInfo bffSubscribeInfo2 = (n9 &= 0x800) != 0 ? bffUserProfileData2.subscribeInfo : bffSubscribeInfo;
        bffUserInfo = bffUserInfo2;
        bffMyGroup = bffMyGroup2;
        bffMySubject = bffMySubject2;
        bffBlockInfo = bffBlockInfo2;
        bffFissionState = bffFissionState2;
        memberInfo = memberInfo2;
        bffCountInfo = bffCountInfo4;
        bffCountInfo2 = bffCountInfo5;
        bffCountInfo3 = bffCountInfo6;
        bffNovelEntry = bffNovelEntry2;
        bffFavoriteInfo = bffFavoriteInfo2;
        bffSubscribeInfo = bffSubscribeInfo2;
        return bffUserProfileData.copy(bffUserInfo2, bffMyGroup2, bffMySubject2, bffBlockInfo2, bffFissionState2, memberInfo2, bffCountInfo4, bffCountInfo5, bffCountInfo6, bffNovelEntry2, bffFavoriteInfo2, bffSubscribeInfo2);
    }

    public final BffUserInfo component1() {
        return this.userInfo;
    }

    public final BffNovelEntry component10() {
        return this.novelEntry;
    }

    public final BffFavoriteInfo component11() {
        return this.favoriteInfo;
    }

    public final BffSubscribeInfo component12() {
        return this.subscribeInfo;
    }

    public final BffMyGroup component2() {
        return this.myGroup;
    }

    public final BffMySubject component3() {
        return this.mySubject;
    }

    public final BffBlockInfo component4() {
        return this.blockInfo;
    }

    public final BffFissionState component5() {
        return this.fissionState;
    }

    public final MemberInfo component6() {
        return this.vipInfo;
    }

    public final BffCountInfo component7() {
        return this.myPost;
    }

    public final BffCountInfo component8() {
        return this.myLike;
    }

    public final BffCountInfo component9() {
        return this.myComment;
    }

    public final BffUserProfileData copy(BffUserInfo bffUserInfo, BffMyGroup bffMyGroup, BffMySubject bffMySubject, BffBlockInfo bffBlockInfo, BffFissionState bffFissionState, MemberInfo memberInfo, BffCountInfo bffCountInfo, BffCountInfo bffCountInfo2, BffCountInfo bffCountInfo3, BffNovelEntry bffNovelEntry, BffFavoriteInfo bffFavoriteInfo, BffSubscribeInfo bffSubscribeInfo) {
        BffUserProfileData bffUserProfileData = new BffUserProfileData(bffUserInfo, bffMyGroup, bffMySubject, bffBlockInfo, bffFissionState, memberInfo, bffCountInfo, bffCountInfo2, bffCountInfo3, bffNovelEntry, bffFavoriteInfo, bffSubscribeInfo);
        return bffUserProfileData;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof BffUserProfileData;
        if (!bl2) {
            return false;
        }
        object = (BffUserProfileData)object;
        Object object2 = this.userInfo;
        Object object3 = ((BffUserProfileData)object).userInfo;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.myGroup;
        object3 = ((BffUserProfileData)object).myGroup;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.mySubject;
        object3 = ((BffUserProfileData)object).mySubject;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.blockInfo;
        object3 = ((BffUserProfileData)object).blockInfo;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.fissionState;
        object3 = ((BffUserProfileData)object).fissionState;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.vipInfo;
        object3 = ((BffUserProfileData)object).vipInfo;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.myPost;
        object3 = ((BffUserProfileData)object).myPost;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.myLike;
        object3 = ((BffUserProfileData)object).myLike;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.myComment;
        object3 = ((BffUserProfileData)object).myComment;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.novelEntry;
        object3 = ((BffUserProfileData)object).novelEntry;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.favoriteInfo;
        object3 = ((BffUserProfileData)object).favoriteInfo;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.subscribeInfo;
        object = ((BffUserProfileData)object).subscribeInfo;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final BffBlockInfo getBlockInfo() {
        return this.blockInfo;
    }

    public final BffFavoriteInfo getFavoriteInfo() {
        return this.favoriteInfo;
    }

    public final BffFissionState getFissionState() {
        return this.fissionState;
    }

    public final BffCountInfo getMyComment() {
        return this.myComment;
    }

    public final BffMyGroup getMyGroup() {
        return this.myGroup;
    }

    public final BffCountInfo getMyLike() {
        return this.myLike;
    }

    public final BffCountInfo getMyPost() {
        return this.myPost;
    }

    public final BffMySubject getMySubject() {
        return this.mySubject;
    }

    public final BffNovelEntry getNovelEntry() {
        return this.novelEntry;
    }

    public final BffSubscribeInfo getSubscribeInfo() {
        return this.subscribeInfo;
    }

    public final BffUserInfo getUserInfo() {
        return this.userInfo;
    }

    public final MemberInfo getVipInfo() {
        return this.vipInfo;
    }

    public int hashCode() {
        int n8;
        int n9;
        BffUserInfo bffUserInfo = this.userInfo;
        int n10 = 0;
        if (bffUserInfo == null) {
            n9 = 0;
            bffUserInfo = null;
        } else {
            n9 = bffUserInfo.hashCode();
        }
        n9 *= 31;
        Object object = this.myGroup;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((BffMyGroup)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.mySubject;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((BffMySubject)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.blockInfo;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((BffBlockInfo)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.fissionState;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((BffFissionState)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.vipInfo;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((MemberInfo)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.myPost;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((BffCountInfo)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.myLike;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((BffCountInfo)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.myComment;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((BffCountInfo)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.novelEntry;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((BffNovelEntry)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.favoriteInfo;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((BffFavoriteInfo)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.subscribeInfo;
        if (object != null) {
            n10 = ((BffSubscribeInfo)object).hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        BffUserInfo bffUserInfo = this.userInfo;
        BffMyGroup bffMyGroup = this.myGroup;
        BffMySubject bffMySubject = this.mySubject;
        BffBlockInfo bffBlockInfo = this.blockInfo;
        BffFissionState bffFissionState = this.fissionState;
        MemberInfo memberInfo = this.vipInfo;
        BffCountInfo bffCountInfo = this.myPost;
        BffCountInfo bffCountInfo2 = this.myLike;
        BffCountInfo bffCountInfo3 = this.myComment;
        BffNovelEntry bffNovelEntry = this.novelEntry;
        BffFavoriteInfo bffFavoriteInfo = this.favoriteInfo;
        BffSubscribeInfo bffSubscribeInfo = this.subscribeInfo;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("BffUserProfileData(userInfo=");
        stringBuilder.append(bffUserInfo);
        stringBuilder.append(", myGroup=");
        stringBuilder.append(bffMyGroup);
        stringBuilder.append(", mySubject=");
        stringBuilder.append(bffMySubject);
        stringBuilder.append(", blockInfo=");
        stringBuilder.append(bffBlockInfo);
        stringBuilder.append(", fissionState=");
        stringBuilder.append(bffFissionState);
        stringBuilder.append(", vipInfo=");
        stringBuilder.append(memberInfo);
        stringBuilder.append(", myPost=");
        stringBuilder.append(bffCountInfo);
        stringBuilder.append(", myLike=");
        stringBuilder.append(bffCountInfo2);
        stringBuilder.append(", myComment=");
        stringBuilder.append(bffCountInfo3);
        stringBuilder.append(", novelEntry=");
        stringBuilder.append(bffNovelEntry);
        stringBuilder.append(", favoriteInfo=");
        stringBuilder.append(bffFavoriteInfo);
        stringBuilder.append(", subscribeInfo=");
        stringBuilder.append(bffSubscribeInfo);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

