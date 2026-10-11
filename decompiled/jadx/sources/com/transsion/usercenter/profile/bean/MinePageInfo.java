package com.transsion.usercenter.profile.bean;

import com.transsion.memberapi.MemberInfo;
import com.transsnet.loginapi.bean.UserInfo;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001Bu\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u0001\u00107\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÆ\u0001J\u0013\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010;HÖ\u0003J\t\u0010<\u001a\u00020=HÖ\u0001J\t\u0010>\u001a\u00020?HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b'\u0010%R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+¨\u0006@"}, d2 = {"Lcom/transsion/usercenter/profile/bean/MinePageInfo;", "Ljava/io/Serializable;", "userInfo", "Lcom/transsnet/loginapi/bean/UserInfo;", "myGroup", "Lcom/transsion/usercenter/profile/bean/MyGroup;", "novelEntry", "Lcom/transsion/usercenter/profile/bean/MineNovel;", "mySubject", "Lcom/transsion/usercenter/profile/bean/MySubject;", "blockInfo", "Lcom/transsion/usercenter/profile/bean/BlockInfo;", "vipInfo", "Lcom/transsion/memberapi/MemberInfo;", "myPost", "Lcom/transsion/usercenter/profile/bean/CountInfo;", "myLike", "myComment", "favoriteInfo", "Lcom/transsion/usercenter/profile/bean/BffFavoriteInfo;", "subscribeInfo", "Lcom/transsion/usercenter/profile/bean/SubscribeInfo;", "<init>", "(Lcom/transsnet/loginapi/bean/UserInfo;Lcom/transsion/usercenter/profile/bean/MyGroup;Lcom/transsion/usercenter/profile/bean/MineNovel;Lcom/transsion/usercenter/profile/bean/MySubject;Lcom/transsion/usercenter/profile/bean/BlockInfo;Lcom/transsion/memberapi/MemberInfo;Lcom/transsion/usercenter/profile/bean/CountInfo;Lcom/transsion/usercenter/profile/bean/CountInfo;Lcom/transsion/usercenter/profile/bean/CountInfo;Lcom/transsion/usercenter/profile/bean/BffFavoriteInfo;Lcom/transsion/usercenter/profile/bean/SubscribeInfo;)V", "getUserInfo", "()Lcom/transsnet/loginapi/bean/UserInfo;", "getMyGroup", "()Lcom/transsion/usercenter/profile/bean/MyGroup;", "getNovelEntry", "()Lcom/transsion/usercenter/profile/bean/MineNovel;", "getMySubject", "()Lcom/transsion/usercenter/profile/bean/MySubject;", "getBlockInfo", "()Lcom/transsion/usercenter/profile/bean/BlockInfo;", "getVipInfo", "()Lcom/transsion/memberapi/MemberInfo;", "getMyPost", "()Lcom/transsion/usercenter/profile/bean/CountInfo;", "getMyLike", "getMyComment", "getFavoriteInfo", "()Lcom/transsion/usercenter/profile/bean/BffFavoriteInfo;", "getSubscribeInfo", "()Lcom/transsion/usercenter/profile/bean/SubscribeInfo;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class MinePageInfo implements Serializable {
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

    public MinePageInfo(UserInfo userInfo2, MyGroup myGroup2, MineNovel mineNovel, MySubject mySubject2, BlockInfo blockInfo2, MemberInfo memberInfo, CountInfo countInfo, CountInfo countInfo2, CountInfo countInfo3, BffFavoriteInfo bffFavoriteInfo, SubscribeInfo subscribeInfo2) {
        this.userInfo = userInfo2;
        this.myGroup = myGroup2;
        this.novelEntry = mineNovel;
        this.mySubject = mySubject2;
        this.blockInfo = blockInfo2;
        this.vipInfo = memberInfo;
        this.myPost = countInfo;
        this.myLike = countInfo2;
        this.myComment = countInfo3;
        this.favoriteInfo = bffFavoriteInfo;
        this.subscribeInfo = subscribeInfo2;
    }

    public static /* synthetic */ MinePageInfo copy$default(MinePageInfo minePageInfo, UserInfo userInfo2, MyGroup myGroup2, MineNovel mineNovel, MySubject mySubject2, BlockInfo blockInfo2, MemberInfo memberInfo, CountInfo countInfo, CountInfo countInfo2, CountInfo countInfo3, BffFavoriteInfo bffFavoriteInfo, SubscribeInfo subscribeInfo2, int i11, Object obj) {
        UserInfo userInfo3;
        MyGroup myGroup3;
        MineNovel mineNovel2;
        MySubject mySubject3;
        BlockInfo blockInfo3;
        MemberInfo memberInfo2;
        CountInfo countInfo4;
        CountInfo countInfo5;
        CountInfo countInfo6;
        BffFavoriteInfo bffFavoriteInfo2;
        SubscribeInfo subscribeInfo3;
        MinePageInfo minePageInfo2 = minePageInfo;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            userInfo3 = minePageInfo2.userInfo;
        } else {
            userInfo3 = userInfo2;
        }
        if ((i12 & 2) != 0) {
            myGroup3 = minePageInfo2.myGroup;
        } else {
            myGroup3 = myGroup2;
        }
        if ((i12 & 4) != 0) {
            mineNovel2 = minePageInfo2.novelEntry;
        } else {
            mineNovel2 = mineNovel;
        }
        if ((i12 & 8) != 0) {
            mySubject3 = minePageInfo2.mySubject;
        } else {
            mySubject3 = mySubject2;
        }
        if ((i12 & 16) != 0) {
            blockInfo3 = minePageInfo2.blockInfo;
        } else {
            blockInfo3 = blockInfo2;
        }
        if ((i12 & 32) != 0) {
            memberInfo2 = minePageInfo2.vipInfo;
        } else {
            memberInfo2 = memberInfo;
        }
        if ((i12 & 64) != 0) {
            countInfo4 = minePageInfo2.myPost;
        } else {
            countInfo4 = countInfo;
        }
        if ((i12 & 128) != 0) {
            countInfo5 = minePageInfo2.myLike;
        } else {
            countInfo5 = countInfo2;
        }
        if ((i12 & 256) != 0) {
            countInfo6 = minePageInfo2.myComment;
        } else {
            countInfo6 = countInfo3;
        }
        if ((i12 & 512) != 0) {
            bffFavoriteInfo2 = minePageInfo2.favoriteInfo;
        } else {
            bffFavoriteInfo2 = bffFavoriteInfo;
        }
        if ((i12 & 1024) != 0) {
            subscribeInfo3 = minePageInfo2.subscribeInfo;
        } else {
            subscribeInfo3 = subscribeInfo2;
        }
        return minePageInfo.copy(userInfo3, myGroup3, mineNovel2, mySubject3, blockInfo3, memberInfo2, countInfo4, countInfo5, countInfo6, bffFavoriteInfo2, subscribeInfo3);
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

    public final MinePageInfo copy(UserInfo userInfo2, MyGroup myGroup2, MineNovel mineNovel, MySubject mySubject2, BlockInfo blockInfo2, MemberInfo memberInfo, CountInfo countInfo, CountInfo countInfo2, CountInfo countInfo3, BffFavoriteInfo bffFavoriteInfo, SubscribeInfo subscribeInfo2) {
        return new MinePageInfo(userInfo2, myGroup2, mineNovel, mySubject2, blockInfo2, memberInfo, countInfo, countInfo2, countInfo3, bffFavoriteInfo, subscribeInfo2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MinePageInfo)) {
            return false;
        }
        MinePageInfo minePageInfo = (MinePageInfo) obj;
        if (Intrinsics.c(this.userInfo, minePageInfo.userInfo) && Intrinsics.c(this.myGroup, minePageInfo.myGroup) && Intrinsics.c(this.novelEntry, minePageInfo.novelEntry) && Intrinsics.c(this.mySubject, minePageInfo.mySubject) && Intrinsics.c(this.blockInfo, minePageInfo.blockInfo) && Intrinsics.c(this.vipInfo, minePageInfo.vipInfo) && Intrinsics.c(this.myPost, minePageInfo.myPost) && Intrinsics.c(this.myLike, minePageInfo.myLike) && Intrinsics.c(this.myComment, minePageInfo.myComment) && Intrinsics.c(this.favoriteInfo, minePageInfo.favoriteInfo) && Intrinsics.c(this.subscribeInfo, minePageInfo.subscribeInfo)) {
            return true;
        }
        return false;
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
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        UserInfo userInfo2 = this.userInfo;
        int i21 = 0;
        if (userInfo2 == null) {
            i11 = 0;
        } else {
            i11 = userInfo2.hashCode();
        }
        int i22 = i11 * 31;
        MyGroup myGroup2 = this.myGroup;
        if (myGroup2 == null) {
            i12 = 0;
        } else {
            i12 = myGroup2.hashCode();
        }
        int i23 = (i22 + i12) * 31;
        MineNovel mineNovel = this.novelEntry;
        if (mineNovel == null) {
            i13 = 0;
        } else {
            i13 = mineNovel.hashCode();
        }
        int i24 = (i23 + i13) * 31;
        MySubject mySubject2 = this.mySubject;
        if (mySubject2 == null) {
            i14 = 0;
        } else {
            i14 = mySubject2.hashCode();
        }
        int i25 = (i24 + i14) * 31;
        BlockInfo blockInfo2 = this.blockInfo;
        if (blockInfo2 == null) {
            i15 = 0;
        } else {
            i15 = blockInfo2.hashCode();
        }
        int i26 = (i25 + i15) * 31;
        MemberInfo memberInfo = this.vipInfo;
        if (memberInfo == null) {
            i16 = 0;
        } else {
            i16 = memberInfo.hashCode();
        }
        int i27 = (i26 + i16) * 31;
        CountInfo countInfo = this.myPost;
        if (countInfo == null) {
            i17 = 0;
        } else {
            i17 = countInfo.hashCode();
        }
        int i28 = (i27 + i17) * 31;
        CountInfo countInfo2 = this.myLike;
        if (countInfo2 == null) {
            i18 = 0;
        } else {
            i18 = countInfo2.hashCode();
        }
        int i29 = (i28 + i18) * 31;
        CountInfo countInfo3 = this.myComment;
        if (countInfo3 == null) {
            i19 = 0;
        } else {
            i19 = countInfo3.hashCode();
        }
        int i30 = (i29 + i19) * 31;
        BffFavoriteInfo bffFavoriteInfo = this.favoriteInfo;
        if (bffFavoriteInfo == null) {
            i20 = 0;
        } else {
            i20 = bffFavoriteInfo.hashCode();
        }
        int i31 = (i30 + i20) * 31;
        SubscribeInfo subscribeInfo2 = this.subscribeInfo;
        if (subscribeInfo2 != null) {
            i21 = subscribeInfo2.hashCode();
        }
        return i31 + i21;
    }

    public String toString() {
        UserInfo userInfo2 = this.userInfo;
        MyGroup myGroup2 = this.myGroup;
        MineNovel mineNovel = this.novelEntry;
        MySubject mySubject2 = this.mySubject;
        BlockInfo blockInfo2 = this.blockInfo;
        MemberInfo memberInfo = this.vipInfo;
        CountInfo countInfo = this.myPost;
        CountInfo countInfo2 = this.myLike;
        CountInfo countInfo3 = this.myComment;
        BffFavoriteInfo bffFavoriteInfo = this.favoriteInfo;
        SubscribeInfo subscribeInfo2 = this.subscribeInfo;
        return "MinePageInfo(userInfo=" + userInfo2 + ", myGroup=" + myGroup2 + ", novelEntry=" + mineNovel + ", mySubject=" + mySubject2 + ", blockInfo=" + blockInfo2 + ", vipInfo=" + memberInfo + ", myPost=" + countInfo + ", myLike=" + countInfo2 + ", myComment=" + countInfo3 + ", favoriteInfo=" + bffFavoriteInfo + ", subscribeInfo=" + subscribeInfo2 + ")";
    }
}
