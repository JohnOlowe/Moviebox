package com.transsion.usercenter.profile.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.transsion.memberapi.MemberInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u0001\u0010<\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÆ\u0001J\u0013\u0010=\u001a\u00020>2\b\u0010?\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010@\u001a\u00020AHÖ\u0001J\t\u0010B\u001a\u00020CHÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0018\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000f8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010'R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00138\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00158\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00178\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/¨\u0006D"}, d2 = {"Lcom/transsion/usercenter/profile/bean/BffUserProfileData;", "", "userInfo", "Lcom/transsion/usercenter/profile/bean/BffUserInfo;", "myGroup", "Lcom/transsion/usercenter/profile/bean/BffMyGroup;", "mySubject", "Lcom/transsion/usercenter/profile/bean/BffMySubject;", "blockInfo", "Lcom/transsion/usercenter/profile/bean/BffBlockInfo;", "fissionState", "Lcom/transsion/usercenter/profile/bean/BffFissionState;", "vipInfo", "Lcom/transsion/memberapi/MemberInfo;", "myPost", "Lcom/transsion/usercenter/profile/bean/BffCountInfo;", "myLike", "myComment", "novelEntry", "Lcom/transsion/usercenter/profile/bean/BffNovelEntry;", "favoriteInfo", "Lcom/transsion/usercenter/profile/bean/BffFavoriteInfo;", "subscribeInfo", "Lcom/transsion/usercenter/profile/bean/BffSubscribeInfo;", "<init>", "(Lcom/transsion/usercenter/profile/bean/BffUserInfo;Lcom/transsion/usercenter/profile/bean/BffMyGroup;Lcom/transsion/usercenter/profile/bean/BffMySubject;Lcom/transsion/usercenter/profile/bean/BffBlockInfo;Lcom/transsion/usercenter/profile/bean/BffFissionState;Lcom/transsion/memberapi/MemberInfo;Lcom/transsion/usercenter/profile/bean/BffCountInfo;Lcom/transsion/usercenter/profile/bean/BffCountInfo;Lcom/transsion/usercenter/profile/bean/BffCountInfo;Lcom/transsion/usercenter/profile/bean/BffNovelEntry;Lcom/transsion/usercenter/profile/bean/BffFavoriteInfo;Lcom/transsion/usercenter/profile/bean/BffSubscribeInfo;)V", "getUserInfo", "()Lcom/transsion/usercenter/profile/bean/BffUserInfo;", "getMyGroup", "()Lcom/transsion/usercenter/profile/bean/BffMyGroup;", "getMySubject", "()Lcom/transsion/usercenter/profile/bean/BffMySubject;", "getBlockInfo", "()Lcom/transsion/usercenter/profile/bean/BffBlockInfo;", "getFissionState", "()Lcom/transsion/usercenter/profile/bean/BffFissionState;", "getVipInfo", "()Lcom/transsion/memberapi/MemberInfo;", "getMyPost", "()Lcom/transsion/usercenter/profile/bean/BffCountInfo;", "getMyLike", "getMyComment", "getNovelEntry", "()Lcom/transsion/usercenter/profile/bean/BffNovelEntry;", "getFavoriteInfo", "()Lcom/transsion/usercenter/profile/bean/BffFavoriteInfo;", "getSubscribeInfo", "()Lcom/transsion/usercenter/profile/bean/BffSubscribeInfo;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "hashCode", "", "toString", "", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class BffUserProfileData {
    @SerializedName("blockInfo")
    private final BffBlockInfo blockInfo;
    @SerializedName("favoriteInfo")
    private final BffFavoriteInfo favoriteInfo;
    @SerializedName("fissionState")
    private final BffFissionState fissionState;
    @SerializedName("myComment")
    private final BffCountInfo myComment;
    @SerializedName("myGroup")
    private final BffMyGroup myGroup;
    @SerializedName("myLike")
    private final BffCountInfo myLike;
    @SerializedName("myPost")
    private final BffCountInfo myPost;
    @SerializedName("mySubject")
    private final BffMySubject mySubject;
    @SerializedName("novelEntry")
    private final BffNovelEntry novelEntry;
    @SerializedName("subscribeInfo")
    private final BffSubscribeInfo subscribeInfo;
    @SerializedName("userInfo")
    private final BffUserInfo userInfo;
    @SerializedName("vipInfo")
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

    public static /* synthetic */ BffUserProfileData copy$default(BffUserProfileData bffUserProfileData, BffUserInfo bffUserInfo, BffMyGroup bffMyGroup, BffMySubject bffMySubject, BffBlockInfo bffBlockInfo, BffFissionState bffFissionState, MemberInfo memberInfo, BffCountInfo bffCountInfo, BffCountInfo bffCountInfo2, BffCountInfo bffCountInfo3, BffNovelEntry bffNovelEntry, BffFavoriteInfo bffFavoriteInfo, BffSubscribeInfo bffSubscribeInfo, int i11, Object obj) {
        BffUserInfo bffUserInfo2;
        BffMyGroup bffMyGroup2;
        BffMySubject bffMySubject2;
        BffBlockInfo bffBlockInfo2;
        BffFissionState bffFissionState2;
        MemberInfo memberInfo2;
        BffCountInfo bffCountInfo4;
        BffCountInfo bffCountInfo5;
        BffCountInfo bffCountInfo6;
        BffNovelEntry bffNovelEntry2;
        BffFavoriteInfo bffFavoriteInfo2;
        BffSubscribeInfo bffSubscribeInfo2;
        BffUserProfileData bffUserProfileData2 = bffUserProfileData;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            bffUserInfo2 = bffUserProfileData2.userInfo;
        } else {
            bffUserInfo2 = bffUserInfo;
        }
        if ((i12 & 2) != 0) {
            bffMyGroup2 = bffUserProfileData2.myGroup;
        } else {
            bffMyGroup2 = bffMyGroup;
        }
        if ((i12 & 4) != 0) {
            bffMySubject2 = bffUserProfileData2.mySubject;
        } else {
            bffMySubject2 = bffMySubject;
        }
        if ((i12 & 8) != 0) {
            bffBlockInfo2 = bffUserProfileData2.blockInfo;
        } else {
            bffBlockInfo2 = bffBlockInfo;
        }
        if ((i12 & 16) != 0) {
            bffFissionState2 = bffUserProfileData2.fissionState;
        } else {
            bffFissionState2 = bffFissionState;
        }
        if ((i12 & 32) != 0) {
            memberInfo2 = bffUserProfileData2.vipInfo;
        } else {
            memberInfo2 = memberInfo;
        }
        if ((i12 & 64) != 0) {
            bffCountInfo4 = bffUserProfileData2.myPost;
        } else {
            bffCountInfo4 = bffCountInfo;
        }
        if ((i12 & 128) != 0) {
            bffCountInfo5 = bffUserProfileData2.myLike;
        } else {
            bffCountInfo5 = bffCountInfo2;
        }
        if ((i12 & 256) != 0) {
            bffCountInfo6 = bffUserProfileData2.myComment;
        } else {
            bffCountInfo6 = bffCountInfo3;
        }
        if ((i12 & 512) != 0) {
            bffNovelEntry2 = bffUserProfileData2.novelEntry;
        } else {
            bffNovelEntry2 = bffNovelEntry;
        }
        if ((i12 & 1024) != 0) {
            bffFavoriteInfo2 = bffUserProfileData2.favoriteInfo;
        } else {
            bffFavoriteInfo2 = bffFavoriteInfo;
        }
        if ((i12 & 2048) != 0) {
            bffSubscribeInfo2 = bffUserProfileData2.subscribeInfo;
        } else {
            bffSubscribeInfo2 = bffSubscribeInfo;
        }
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
        return new BffUserProfileData(bffUserInfo, bffMyGroup, bffMySubject, bffBlockInfo, bffFissionState, memberInfo, bffCountInfo, bffCountInfo2, bffCountInfo3, bffNovelEntry, bffFavoriteInfo, bffSubscribeInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BffUserProfileData)) {
            return false;
        }
        BffUserProfileData bffUserProfileData = (BffUserProfileData) obj;
        if (Intrinsics.c(this.userInfo, bffUserProfileData.userInfo) && Intrinsics.c(this.myGroup, bffUserProfileData.myGroup) && Intrinsics.c(this.mySubject, bffUserProfileData.mySubject) && Intrinsics.c(this.blockInfo, bffUserProfileData.blockInfo) && Intrinsics.c(this.fissionState, bffUserProfileData.fissionState) && Intrinsics.c(this.vipInfo, bffUserProfileData.vipInfo) && Intrinsics.c(this.myPost, bffUserProfileData.myPost) && Intrinsics.c(this.myLike, bffUserProfileData.myLike) && Intrinsics.c(this.myComment, bffUserProfileData.myComment) && Intrinsics.c(this.novelEntry, bffUserProfileData.novelEntry) && Intrinsics.c(this.favoriteInfo, bffUserProfileData.favoriteInfo) && Intrinsics.c(this.subscribeInfo, bffUserProfileData.subscribeInfo)) {
            return true;
        }
        return false;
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
        int i21;
        BffUserInfo bffUserInfo = this.userInfo;
        int i22 = 0;
        if (bffUserInfo == null) {
            i11 = 0;
        } else {
            i11 = bffUserInfo.hashCode();
        }
        int i23 = i11 * 31;
        BffMyGroup bffMyGroup = this.myGroup;
        if (bffMyGroup == null) {
            i12 = 0;
        } else {
            i12 = bffMyGroup.hashCode();
        }
        int i24 = (i23 + i12) * 31;
        BffMySubject bffMySubject = this.mySubject;
        if (bffMySubject == null) {
            i13 = 0;
        } else {
            i13 = bffMySubject.hashCode();
        }
        int i25 = (i24 + i13) * 31;
        BffBlockInfo bffBlockInfo = this.blockInfo;
        if (bffBlockInfo == null) {
            i14 = 0;
        } else {
            i14 = bffBlockInfo.hashCode();
        }
        int i26 = (i25 + i14) * 31;
        BffFissionState bffFissionState = this.fissionState;
        if (bffFissionState == null) {
            i15 = 0;
        } else {
            i15 = bffFissionState.hashCode();
        }
        int i27 = (i26 + i15) * 31;
        MemberInfo memberInfo = this.vipInfo;
        if (memberInfo == null) {
            i16 = 0;
        } else {
            i16 = memberInfo.hashCode();
        }
        int i28 = (i27 + i16) * 31;
        BffCountInfo bffCountInfo = this.myPost;
        if (bffCountInfo == null) {
            i17 = 0;
        } else {
            i17 = bffCountInfo.hashCode();
        }
        int i29 = (i28 + i17) * 31;
        BffCountInfo bffCountInfo2 = this.myLike;
        if (bffCountInfo2 == null) {
            i18 = 0;
        } else {
            i18 = bffCountInfo2.hashCode();
        }
        int i30 = (i29 + i18) * 31;
        BffCountInfo bffCountInfo3 = this.myComment;
        if (bffCountInfo3 == null) {
            i19 = 0;
        } else {
            i19 = bffCountInfo3.hashCode();
        }
        int i31 = (i30 + i19) * 31;
        BffNovelEntry bffNovelEntry = this.novelEntry;
        if (bffNovelEntry == null) {
            i20 = 0;
        } else {
            i20 = bffNovelEntry.hashCode();
        }
        int i32 = (i31 + i20) * 31;
        BffFavoriteInfo bffFavoriteInfo = this.favoriteInfo;
        if (bffFavoriteInfo == null) {
            i21 = 0;
        } else {
            i21 = bffFavoriteInfo.hashCode();
        }
        int i33 = (i32 + i21) * 31;
        BffSubscribeInfo bffSubscribeInfo = this.subscribeInfo;
        if (bffSubscribeInfo != null) {
            i22 = bffSubscribeInfo.hashCode();
        }
        return i33 + i22;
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
        return "BffUserProfileData(userInfo=" + bffUserInfo + ", myGroup=" + bffMyGroup + ", mySubject=" + bffMySubject + ", blockInfo=" + bffBlockInfo + ", fissionState=" + bffFissionState + ", vipInfo=" + memberInfo + ", myPost=" + bffCountInfo + ", myLike=" + bffCountInfo2 + ", myComment=" + bffCountInfo3 + ", novelEntry=" + bffNovelEntry + ", favoriteInfo=" + bffFavoriteInfo + ", subscribeInfo=" + bffSubscribeInfo + ")";
    }
}
