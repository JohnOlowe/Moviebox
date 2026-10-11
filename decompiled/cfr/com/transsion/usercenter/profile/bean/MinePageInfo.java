/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.bean;

import com.transsion.memberapi.MemberInfo;
import com.transsion.usercenter.profile.bean.BffFavoriteInfo;
import com.transsion.usercenter.profile.bean.BlockInfo;
import com.transsion.usercenter.profile.bean.CountInfo;
import com.transsion.usercenter.profile.bean.MineNovel;
import com.transsion.usercenter.profile.bean.MyGroup;
import com.transsion.usercenter.profile.bean.MySubject;
import com.transsion.usercenter.profile.bean.SubscribeInfo;
import com.transsnet.loginapi.bean.UserInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class MinePageInfo
implements Serializable {
    private final BlockInfo blockInfo;
    private final BffFavoriteInfo favoriteInfo;
    private final CountInfo myComment;
    private final MyGroup myGroup;
    private final CountInfo myLike;
    private final CountInfo myPost;
    private final MySubject mySubject;
    private final MineNovel novelEntry;
    private final SubscribeInfo subscribeInfo;
    private final UserInfo userInfo;
    private final MemberInfo vipInfo;

    public MinePageInfo(UserInfo userInfo, MyGroup myGroup, MineNovel mineNovel, MySubject mySubject, BlockInfo blockInfo, MemberInfo memberInfo, CountInfo countInfo, CountInfo countInfo2, CountInfo countInfo3, BffFavoriteInfo bffFavoriteInfo, SubscribeInfo subscribeInfo) {
        this.userInfo = userInfo;
        this.myGroup = myGroup;
        this.novelEntry = mineNovel;
        this.mySubject = mySubject;
        this.blockInfo = blockInfo;
        this.vipInfo = memberInfo;
        this.myPost = countInfo;
        this.myLike = countInfo2;
        this.myComment = countInfo3;
        this.favoriteInfo = bffFavoriteInfo;
        this.subscribeInfo = subscribeInfo;
    }

    public static /* synthetic */ MinePageInfo copy$default(MinePageInfo minePageInfo, UserInfo userInfo, MyGroup myGroup, MineNovel mineNovel, MySubject mySubject, BlockInfo blockInfo, MemberInfo memberInfo, CountInfo countInfo, CountInfo countInfo2, CountInfo countInfo3, BffFavoriteInfo bffFavoriteInfo, SubscribeInfo subscribeInfo, int n8, Object object) {
        MinePageInfo minePageInfo2 = minePageInfo;
        int n9 = n8;
        int n10 = n8 & 1;
        UserInfo userInfo2 = n10 != 0 ? minePageInfo.userInfo : userInfo;
        int n11 = n9 & 2;
        MyGroup myGroup2 = n11 != 0 ? minePageInfo2.myGroup : myGroup;
        int n12 = n9 & 4;
        MineNovel mineNovel2 = n12 != 0 ? minePageInfo2.novelEntry : mineNovel;
        int n13 = n9 & 8;
        MySubject mySubject2 = n13 != 0 ? minePageInfo2.mySubject : mySubject;
        int n14 = n9 & 0x10;
        BlockInfo blockInfo2 = n14 != 0 ? minePageInfo2.blockInfo : blockInfo;
        int n15 = n9 & 0x20;
        MemberInfo memberInfo2 = n15 != 0 ? minePageInfo2.vipInfo : memberInfo;
        int n16 = n9 & 0x40;
        CountInfo countInfo4 = n16 != 0 ? minePageInfo2.myPost : countInfo;
        int n17 = n9 & 0x80;
        CountInfo countInfo5 = n17 != 0 ? minePageInfo2.myLike : countInfo2;
        int n18 = n9 & 0x100;
        CountInfo countInfo6 = n18 != 0 ? minePageInfo2.myComment : countInfo3;
        int n19 = n9 & 0x200;
        BffFavoriteInfo bffFavoriteInfo2 = n19 != 0 ? minePageInfo2.favoriteInfo : bffFavoriteInfo;
        SubscribeInfo subscribeInfo2 = (n9 &= 0x400) != 0 ? minePageInfo2.subscribeInfo : subscribeInfo;
        userInfo = userInfo2;
        myGroup = myGroup2;
        mineNovel = mineNovel2;
        mySubject = mySubject2;
        blockInfo = blockInfo2;
        memberInfo = memberInfo2;
        countInfo = countInfo4;
        countInfo2 = countInfo5;
        countInfo3 = countInfo6;
        bffFavoriteInfo = bffFavoriteInfo2;
        subscribeInfo = subscribeInfo2;
        return minePageInfo.copy(userInfo2, myGroup2, mineNovel2, mySubject2, blockInfo2, memberInfo2, countInfo4, countInfo5, countInfo6, bffFavoriteInfo2, subscribeInfo2);
    }

    public final UserInfo component1() {
        return this.userInfo;
    }

    public final BffFavoriteInfo component10() {
        return this.favoriteInfo;
    }

    public final SubscribeInfo component11() {
        return this.subscribeInfo;
    }

    public final MyGroup component2() {
        return this.myGroup;
    }

    public final MineNovel component3() {
        return this.novelEntry;
    }

    public final MySubject component4() {
        return this.mySubject;
    }

    public final BlockInfo component5() {
        return this.blockInfo;
    }

    public final MemberInfo component6() {
        return this.vipInfo;
    }

    public final CountInfo component7() {
        return this.myPost;
    }

    public final CountInfo component8() {
        return this.myLike;
    }

    public final CountInfo component9() {
        return this.myComment;
    }

    public final MinePageInfo copy(UserInfo userInfo, MyGroup myGroup, MineNovel mineNovel, MySubject mySubject, BlockInfo blockInfo, MemberInfo memberInfo, CountInfo countInfo, CountInfo countInfo2, CountInfo countInfo3, BffFavoriteInfo bffFavoriteInfo, SubscribeInfo subscribeInfo) {
        MinePageInfo minePageInfo = new MinePageInfo(userInfo, myGroup, mineNovel, mySubject, blockInfo, memberInfo, countInfo, countInfo2, countInfo3, bffFavoriteInfo, subscribeInfo);
        return minePageInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof MinePageInfo;
        if (!bl2) {
            return false;
        }
        object = (MinePageInfo)object;
        Object object2 = this.userInfo;
        Object object3 = ((MinePageInfo)object).userInfo;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.myGroup;
        object3 = ((MinePageInfo)object).myGroup;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.novelEntry;
        object3 = ((MinePageInfo)object).novelEntry;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.mySubject;
        object3 = ((MinePageInfo)object).mySubject;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.blockInfo;
        object3 = ((MinePageInfo)object).blockInfo;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.vipInfo;
        object3 = ((MinePageInfo)object).vipInfo;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.myPost;
        object3 = ((MinePageInfo)object).myPost;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.myLike;
        object3 = ((MinePageInfo)object).myLike;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.myComment;
        object3 = ((MinePageInfo)object).myComment;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.favoriteInfo;
        object3 = ((MinePageInfo)object).favoriteInfo;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.subscribeInfo;
        object = ((MinePageInfo)object).subscribeInfo;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final BlockInfo getBlockInfo() {
        return this.blockInfo;
    }

    public final BffFavoriteInfo getFavoriteInfo() {
        return this.favoriteInfo;
    }

    public final CountInfo getMyComment() {
        return this.myComment;
    }

    public final MyGroup getMyGroup() {
        return this.myGroup;
    }

    public final CountInfo getMyLike() {
        return this.myLike;
    }

    public final CountInfo getMyPost() {
        return this.myPost;
    }

    public final MySubject getMySubject() {
        return this.mySubject;
    }

    public final MineNovel getNovelEntry() {
        return this.novelEntry;
    }

    public final SubscribeInfo getSubscribeInfo() {
        return this.subscribeInfo;
    }

    public final UserInfo getUserInfo() {
        return this.userInfo;
    }

    public final MemberInfo getVipInfo() {
        return this.vipInfo;
    }

    public int hashCode() {
        int n8;
        int n9;
        UserInfo userInfo = this.userInfo;
        int n10 = 0;
        if (userInfo == null) {
            n9 = 0;
            userInfo = null;
        } else {
            n9 = userInfo.hashCode();
        }
        n9 *= 31;
        Object object = this.myGroup;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((MyGroup)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.novelEntry;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((MineNovel)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.mySubject;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((MySubject)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.blockInfo;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((BlockInfo)object).hashCode();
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
            n8 = ((CountInfo)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.myLike;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((CountInfo)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.myComment;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((CountInfo)object).hashCode();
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
            n10 = ((SubscribeInfo)object).hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        UserInfo userInfo = this.userInfo;
        MyGroup myGroup = this.myGroup;
        MineNovel mineNovel = this.novelEntry;
        MySubject mySubject = this.mySubject;
        BlockInfo blockInfo = this.blockInfo;
        MemberInfo memberInfo = this.vipInfo;
        CountInfo countInfo = this.myPost;
        CountInfo countInfo2 = this.myLike;
        CountInfo countInfo3 = this.myComment;
        BffFavoriteInfo bffFavoriteInfo = this.favoriteInfo;
        SubscribeInfo subscribeInfo = this.subscribeInfo;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MinePageInfo(userInfo=");
        stringBuilder.append(userInfo);
        stringBuilder.append(", myGroup=");
        stringBuilder.append(myGroup);
        stringBuilder.append(", novelEntry=");
        stringBuilder.append(mineNovel);
        stringBuilder.append(", mySubject=");
        stringBuilder.append(mySubject);
        stringBuilder.append(", blockInfo=");
        stringBuilder.append(blockInfo);
        stringBuilder.append(", vipInfo=");
        stringBuilder.append(memberInfo);
        stringBuilder.append(", myPost=");
        stringBuilder.append(countInfo);
        stringBuilder.append(", myLike=");
        stringBuilder.append(countInfo2);
        stringBuilder.append(", myComment=");
        stringBuilder.append(countInfo3);
        stringBuilder.append(", favoriteInfo=");
        stringBuilder.append(bffFavoriteInfo);
        stringBuilder.append(", subscribeInfo=");
        stringBuilder.append(subscribeInfo);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

