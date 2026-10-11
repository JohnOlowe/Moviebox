package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b7\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B¯\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u0010<\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010?\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u0010\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010B\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010-J\u000b\u0010C\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010F\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0013HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0015HÆ\u0003J¶\u0001\u0010H\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÆ\u0001¢\u0006\u0002\u0010IJ\u0006\u0010J\u001a\u00020\u000eJ\u0013\u0010K\u001a\u00020\u00032\b\u0010L\u001a\u0004\u0018\u00010MHÖ\u0003J\t\u0010N\u001a\u00020\u000eHÖ\u0001J\t\u0010O\u001a\u00020\u0005HÖ\u0001J\u0016\u0010P\u001a\u00020Q2\u0006\u0010R\u001a\u00020S2\u0006\u0010T\u001a\u00020\u000eR\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u0002\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001d\"\u0004\b#\u0010\u001fR\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b(\u0010\u0018\"\u0004\b)\u0010\u001aR\u001e\u0010\f\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b*\u0010\u0018\"\u0004\b+\u0010\u001aR\u001e\u0010\r\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u0010\n\u0002\u00100\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u001d\"\u0004\b2\u0010\u001fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u001d\"\u0004\b4\u0010\u001fR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u001d\"\u0004\b6\u0010\u001fR\"\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0013X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010%\"\u0004\b8\u0010'R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:¨\u0006U"}, d2 = {"Lcom/transsion/memberapi/MemberCheckResult;", "Landroid/os/Parcelable;", "isPassed", "", "interceptType", "", "memberPrice", "currency", "memberRights", "", "Lcom/transsion/memberapi/MemberRights;", "vipEnable", "vipPayEnable", "multiDownloadLimit", "", "inviteRewardDays", "inviteH5Url", "pointUrl", "vipAdScenes", "", "threeInOnePopup", "Lcom/transsion/memberapi/ThreeInOnePopup;", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/transsion/memberapi/ThreeInOnePopup;)V", "()Ljava/lang/Boolean;", "setPassed", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getInterceptType", "()Ljava/lang/String;", "setInterceptType", "(Ljava/lang/String;)V", "getMemberPrice", "setMemberPrice", "getCurrency", "setCurrency", "getMemberRights", "()Ljava/util/List;", "setMemberRights", "(Ljava/util/List;)V", "getVipEnable", "setVipEnable", "getVipPayEnable", "setVipPayEnable", "getMultiDownloadLimit", "()Ljava/lang/Integer;", "setMultiDownloadLimit", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getInviteRewardDays", "setInviteRewardDays", "getInviteH5Url", "setInviteH5Url", "getPointUrl", "setPointUrl", "getVipAdScenes", "setVipAdScenes", "getThreeInOnePopup", "()Lcom/transsion/memberapi/ThreeInOnePopup;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/transsion/memberapi/ThreeInOnePopup;)Lcom/transsion/memberapi/MemberCheckResult;", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "MemberApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class MemberCheckResult implements Parcelable {
    public static final Parcelable.Creator<MemberCheckResult> CREATOR = new a();
    private String currency;
    private String interceptType;
    private String inviteH5Url;
    private String inviteRewardDays;
    private Boolean isPassed;
    private String memberPrice;
    private List<MemberRights> memberRights;
    private Integer multiDownloadLimit;
    private String pointUrl;
    private final ThreeInOnePopup threeInOnePopup;
    private List<String> vipAdScenes;
    private Boolean vipEnable;
    private Boolean vipPayEnable;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final MemberCheckResult createFromParcel(Parcel parcel) {
            Boolean bool;
            ArrayList arrayList;
            Boolean bool2;
            Boolean bool3;
            Integer num;
            boolean z10;
            boolean z11;
            Parcel parcel2 = parcel;
            Intrinsics.h(parcel2, "parcel");
            boolean z12 = false;
            ThreeInOnePopup threeInOnePopup = null;
            if (parcel.readInt() == 0) {
                bool = null;
            } else {
                if (parcel.readInt() != 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                bool = Boolean.valueOf(z11);
            }
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(readInt);
                for (int i11 = 0; i11 != readInt; i11++) {
                    arrayList2.add(MemberRights.CREATOR.createFromParcel(parcel2));
                }
                arrayList = arrayList2;
            }
            if (parcel.readInt() == 0) {
                bool2 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                bool2 = Boolean.valueOf(z10);
            }
            if (parcel.readInt() == 0) {
                bool3 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z12 = true;
                }
                bool3 = Boolean.valueOf(z12);
            }
            if (parcel.readInt() == 0) {
                num = null;
            } else {
                num = Integer.valueOf(parcel.readInt());
            }
            String readString4 = parcel.readString();
            String readString5 = parcel.readString();
            String readString6 = parcel.readString();
            ArrayList<String> createStringArrayList = parcel.createStringArrayList();
            if (parcel.readInt() != 0) {
                threeInOnePopup = ThreeInOnePopup.CREATOR.createFromParcel(parcel2);
            }
            return new MemberCheckResult(bool, readString, readString2, readString3, arrayList, bool2, bool3, num, readString4, readString5, readString6, createStringArrayList, threeInOnePopup);
        }

        /* renamed from: b */
        public final MemberCheckResult[] newArray(int i11) {
            return new MemberCheckResult[i11];
        }
    }

    public MemberCheckResult() {
        this((Boolean) null, (String) null, (String) null, (String) null, (List) null, (Boolean) null, (Boolean) null, (Integer) null, (String) null, (String) null, (String) null, (List) null, (ThreeInOnePopup) null, 8191, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ MemberCheckResult copy$default(MemberCheckResult memberCheckResult, Boolean bool, String str, String str2, String str3, List list, Boolean bool2, Boolean bool3, Integer num, String str4, String str5, String str6, List list2, ThreeInOnePopup threeInOnePopup2, int i11, Object obj) {
        MemberCheckResult memberCheckResult2 = memberCheckResult;
        int i12 = i11;
        return memberCheckResult.copy((i12 & 1) != 0 ? memberCheckResult2.isPassed : bool, (i12 & 2) != 0 ? memberCheckResult2.interceptType : str, (i12 & 4) != 0 ? memberCheckResult2.memberPrice : str2, (i12 & 8) != 0 ? memberCheckResult2.currency : str3, (i12 & 16) != 0 ? memberCheckResult2.memberRights : list, (i12 & 32) != 0 ? memberCheckResult2.vipEnable : bool2, (i12 & 64) != 0 ? memberCheckResult2.vipPayEnable : bool3, (i12 & 128) != 0 ? memberCheckResult2.multiDownloadLimit : num, (i12 & 256) != 0 ? memberCheckResult2.inviteRewardDays : str4, (i12 & 512) != 0 ? memberCheckResult2.inviteH5Url : str5, (i12 & 1024) != 0 ? memberCheckResult2.pointUrl : str6, (i12 & 2048) != 0 ? memberCheckResult2.vipAdScenes : list2, (i12 & 4096) != 0 ? memberCheckResult2.threeInOnePopup : threeInOnePopup2);
    }

    public final Boolean component1() {
        return this.isPassed;
    }

    public final String component10() {
        return this.inviteH5Url;
    }

    public final String component11() {
        return this.pointUrl;
    }

    public final List<String> component12() {
        return this.vipAdScenes;
    }

    public final ThreeInOnePopup component13() {
        return this.threeInOnePopup;
    }

    public final String component2() {
        return this.interceptType;
    }

    public final String component3() {
        return this.memberPrice;
    }

    public final String component4() {
        return this.currency;
    }

    public final List<MemberRights> component5() {
        return this.memberRights;
    }

    public final Boolean component6() {
        return this.vipEnable;
    }

    public final Boolean component7() {
        return this.vipPayEnable;
    }

    public final Integer component8() {
        return this.multiDownloadLimit;
    }

    public final String component9() {
        return this.inviteRewardDays;
    }

    public final MemberCheckResult copy(Boolean bool, String str, String str2, String str3, List<MemberRights> list, Boolean bool2, Boolean bool3, Integer num, String str4, String str5, String str6, List<String> list2, ThreeInOnePopup threeInOnePopup2) {
        return new MemberCheckResult(bool, str, str2, str3, list, bool2, bool3, num, str4, str5, str6, list2, threeInOnePopup2);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MemberCheckResult)) {
            return false;
        }
        MemberCheckResult memberCheckResult = (MemberCheckResult) obj;
        if (Intrinsics.c(this.isPassed, memberCheckResult.isPassed) && Intrinsics.c(this.interceptType, memberCheckResult.interceptType) && Intrinsics.c(this.memberPrice, memberCheckResult.memberPrice) && Intrinsics.c(this.currency, memberCheckResult.currency) && Intrinsics.c(this.memberRights, memberCheckResult.memberRights) && Intrinsics.c(this.vipEnable, memberCheckResult.vipEnable) && Intrinsics.c(this.vipPayEnable, memberCheckResult.vipPayEnable) && Intrinsics.c(this.multiDownloadLimit, memberCheckResult.multiDownloadLimit) && Intrinsics.c(this.inviteRewardDays, memberCheckResult.inviteRewardDays) && Intrinsics.c(this.inviteH5Url, memberCheckResult.inviteH5Url) && Intrinsics.c(this.pointUrl, memberCheckResult.pointUrl) && Intrinsics.c(this.vipAdScenes, memberCheckResult.vipAdScenes) && Intrinsics.c(this.threeInOnePopup, memberCheckResult.threeInOnePopup)) {
            return true;
        }
        return false;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final String getInterceptType() {
        return this.interceptType;
    }

    public final String getInviteH5Url() {
        return this.inviteH5Url;
    }

    public final String getInviteRewardDays() {
        return this.inviteRewardDays;
    }

    public final String getMemberPrice() {
        return this.memberPrice;
    }

    public final List<MemberRights> getMemberRights() {
        return this.memberRights;
    }

    public final Integer getMultiDownloadLimit() {
        return this.multiDownloadLimit;
    }

    public final String getPointUrl() {
        return this.pointUrl;
    }

    public final ThreeInOnePopup getThreeInOnePopup() {
        return this.threeInOnePopup;
    }

    public final List<String> getVipAdScenes() {
        return this.vipAdScenes;
    }

    public final Boolean getVipEnable() {
        return this.vipEnable;
    }

    public final Boolean getVipPayEnable() {
        return this.vipPayEnable;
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
        int i22;
        Boolean bool = this.isPassed;
        int i23 = 0;
        if (bool == null) {
            i11 = 0;
        } else {
            i11 = bool.hashCode();
        }
        int i24 = i11 * 31;
        String str = this.interceptType;
        if (str == null) {
            i12 = 0;
        } else {
            i12 = str.hashCode();
        }
        int i25 = (i24 + i12) * 31;
        String str2 = this.memberPrice;
        if (str2 == null) {
            i13 = 0;
        } else {
            i13 = str2.hashCode();
        }
        int i26 = (i25 + i13) * 31;
        String str3 = this.currency;
        if (str3 == null) {
            i14 = 0;
        } else {
            i14 = str3.hashCode();
        }
        int i27 = (i26 + i14) * 31;
        List<MemberRights> list = this.memberRights;
        if (list == null) {
            i15 = 0;
        } else {
            i15 = list.hashCode();
        }
        int i28 = (i27 + i15) * 31;
        Boolean bool2 = this.vipEnable;
        if (bool2 == null) {
            i16 = 0;
        } else {
            i16 = bool2.hashCode();
        }
        int i29 = (i28 + i16) * 31;
        Boolean bool3 = this.vipPayEnable;
        if (bool3 == null) {
            i17 = 0;
        } else {
            i17 = bool3.hashCode();
        }
        int i30 = (i29 + i17) * 31;
        Integer num = this.multiDownloadLimit;
        if (num == null) {
            i18 = 0;
        } else {
            i18 = num.hashCode();
        }
        int i31 = (i30 + i18) * 31;
        String str4 = this.inviteRewardDays;
        if (str4 == null) {
            i19 = 0;
        } else {
            i19 = str4.hashCode();
        }
        int i32 = (i31 + i19) * 31;
        String str5 = this.inviteH5Url;
        if (str5 == null) {
            i20 = 0;
        } else {
            i20 = str5.hashCode();
        }
        int i33 = (i32 + i20) * 31;
        String str6 = this.pointUrl;
        if (str6 == null) {
            i21 = 0;
        } else {
            i21 = str6.hashCode();
        }
        int i34 = (i33 + i21) * 31;
        List<String> list2 = this.vipAdScenes;
        if (list2 == null) {
            i22 = 0;
        } else {
            i22 = list2.hashCode();
        }
        int i35 = (i34 + i22) * 31;
        ThreeInOnePopup threeInOnePopup2 = this.threeInOnePopup;
        if (threeInOnePopup2 != null) {
            i23 = threeInOnePopup2.hashCode();
        }
        return i35 + i23;
    }

    public final Boolean isPassed() {
        return this.isPassed;
    }

    public final void setCurrency(String str) {
        this.currency = str;
    }

    public final void setInterceptType(String str) {
        this.interceptType = str;
    }

    public final void setInviteH5Url(String str) {
        this.inviteH5Url = str;
    }

    public final void setInviteRewardDays(String str) {
        this.inviteRewardDays = str;
    }

    public final void setMemberPrice(String str) {
        this.memberPrice = str;
    }

    public final void setMemberRights(List<MemberRights> list) {
        this.memberRights = list;
    }

    public final void setMultiDownloadLimit(Integer num) {
        this.multiDownloadLimit = num;
    }

    public final void setPassed(Boolean bool) {
        this.isPassed = bool;
    }

    public final void setPointUrl(String str) {
        this.pointUrl = str;
    }

    public final void setVipAdScenes(List<String> list) {
        this.vipAdScenes = list;
    }

    public final void setVipEnable(Boolean bool) {
        this.vipEnable = bool;
    }

    public final void setVipPayEnable(Boolean bool) {
        this.vipPayEnable = bool;
    }

    public String toString() {
        Boolean bool = this.isPassed;
        String str = this.interceptType;
        String str2 = this.memberPrice;
        String str3 = this.currency;
        List<MemberRights> list = this.memberRights;
        Boolean bool2 = this.vipEnable;
        Boolean bool3 = this.vipPayEnable;
        Integer num = this.multiDownloadLimit;
        String str4 = this.inviteRewardDays;
        String str5 = this.inviteH5Url;
        String str6 = this.pointUrl;
        List<String> list2 = this.vipAdScenes;
        ThreeInOnePopup threeInOnePopup2 = this.threeInOnePopup;
        return "MemberCheckResult(isPassed=" + bool + ", interceptType=" + str + ", memberPrice=" + str2 + ", currency=" + str3 + ", memberRights=" + list + ", vipEnable=" + bool2 + ", vipPayEnable=" + bool3 + ", multiDownloadLimit=" + num + ", inviteRewardDays=" + str4 + ", inviteH5Url=" + str5 + ", pointUrl=" + str6 + ", vipAdScenes=" + list2 + ", threeInOnePopup=" + threeInOnePopup2 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        Boolean bool = this.isPassed;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        parcel.writeString(this.interceptType);
        parcel.writeString(this.memberPrice);
        parcel.writeString(this.currency);
        List<MemberRights> list = this.memberRights;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            for (MemberRights writeToParcel : list) {
                writeToParcel.writeToParcel(parcel, i11);
            }
        }
        Boolean bool2 = this.vipEnable;
        if (bool2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.vipPayEnable;
        if (bool3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Integer num = this.multiDownloadLimit;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        parcel.writeString(this.inviteRewardDays);
        parcel.writeString(this.inviteH5Url);
        parcel.writeString(this.pointUrl);
        parcel.writeStringList(this.vipAdScenes);
        ThreeInOnePopup threeInOnePopup2 = this.threeInOnePopup;
        if (threeInOnePopup2 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        threeInOnePopup2.writeToParcel(parcel, i11);
    }

    public MemberCheckResult(Boolean bool, String str, String str2, String str3, List<MemberRights> list, Boolean bool2, Boolean bool3, Integer num, String str4, String str5, String str6, List<String> list2, ThreeInOnePopup threeInOnePopup2) {
        this.isPassed = bool;
        this.interceptType = str;
        this.memberPrice = str2;
        this.currency = str3;
        this.memberRights = list;
        this.vipEnable = bool2;
        this.vipPayEnable = bool3;
        this.multiDownloadLimit = num;
        this.inviteRewardDays = str4;
        this.inviteH5Url = str5;
        this.pointUrl = str6;
        this.vipAdScenes = list2;
        this.threeInOnePopup = threeInOnePopup2;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ MemberCheckResult(java.lang.Boolean r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.util.List r19, java.lang.Boolean r20, java.lang.Boolean r21, java.lang.Integer r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.util.List r26, com.transsion.memberapi.ThreeInOnePopup r27, int r28, kotlin.jvm.internal.DefaultConstructorMarker r29) {
        /*
            r14 = this;
            r0 = r28
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r15
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0012
        L_0x0010:
            r3 = r16
        L_0x0012:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0018
            r4 = r2
            goto L_0x001a
        L_0x0018:
            r4 = r17
        L_0x001a:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x0020
            r5 = r2
            goto L_0x0022
        L_0x0020:
            r5 = r18
        L_0x0022:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0028
            r6 = r2
            goto L_0x002a
        L_0x0028:
            r6 = r19
        L_0x002a:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x0030
            r7 = r2
            goto L_0x0032
        L_0x0030:
            r7 = r20
        L_0x0032:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0038
            r8 = r2
            goto L_0x003a
        L_0x0038:
            r8 = r21
        L_0x003a:
            r9 = r0 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L_0x0040
            r9 = r2
            goto L_0x0042
        L_0x0040:
            r9 = r22
        L_0x0042:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0048
            r10 = r2
            goto L_0x004a
        L_0x0048:
            r10 = r23
        L_0x004a:
            r11 = r0 & 512(0x200, float:7.17E-43)
            if (r11 == 0) goto L_0x0050
            r11 = r2
            goto L_0x0052
        L_0x0050:
            r11 = r24
        L_0x0052:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x0058
            r12 = r2
            goto L_0x005a
        L_0x0058:
            r12 = r25
        L_0x005a:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L_0x0060
            r13 = r2
            goto L_0x0062
        L_0x0060:
            r13 = r26
        L_0x0062:
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L_0x0067
            goto L_0x0069
        L_0x0067:
            r2 = r27
        L_0x0069:
            r15 = r14
            r16 = r1
            r17 = r3
            r18 = r4
            r19 = r5
            r20 = r6
            r21 = r7
            r22 = r8
            r23 = r9
            r24 = r10
            r25 = r11
            r26 = r12
            r27 = r13
            r28 = r2
            r15.<init>(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.memberapi.MemberCheckResult.<init>(java.lang.Boolean, java.lang.String, java.lang.String, java.lang.String, java.util.List, java.lang.Boolean, java.lang.Boolean, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.util.List, com.transsion.memberapi.ThreeInOnePopup, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
