package com.transsion.rewardscenterapi;

import androidx.annotation.Keep;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BI\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u000bHÆ\u0003JK\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006$"}, d2 = {"Lcom/transsion/rewardscenterapi/Lottery;", "Ljava/io/Serializable;", "activityId", "", "prizeFlows", "", "Lcom/transsion/rewardscenterapi/PrizeFlow;", "banner", "Lcom/transsion/rewardscenterapi/Banner;", "bgImage", "userPrize", "Lcom/transsion/rewardscenterapi/UserPrize;", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/transsion/rewardscenterapi/Banner;Ljava/lang/String;Lcom/transsion/rewardscenterapi/UserPrize;)V", "getActivityId", "()Ljava/lang/String;", "getPrizeFlows", "()Ljava/util/List;", "getBanner", "()Lcom/transsion/rewardscenterapi/Banner;", "getBgImage", "getUserPrize", "()Lcom/transsion/rewardscenterapi/UserPrize;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RewardsCenterApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class Lottery implements Serializable {
    private final String activityId;
    private final Banner banner;
    private final String bgImage;
    private final List<PrizeFlow> prizeFlows;
    private final UserPrize userPrize;

    public Lottery() {
        this((String) null, (List) null, (Banner) null, (String) null, (UserPrize) null, 31, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ Lottery copy$default(Lottery lottery, String str, List<PrizeFlow> list, Banner banner2, String str2, UserPrize userPrize2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = lottery.activityId;
        }
        if ((i11 & 2) != 0) {
            list = lottery.prizeFlows;
        }
        List<PrizeFlow> list2 = list;
        if ((i11 & 4) != 0) {
            banner2 = lottery.banner;
        }
        Banner banner3 = banner2;
        if ((i11 & 8) != 0) {
            str2 = lottery.bgImage;
        }
        String str3 = str2;
        if ((i11 & 16) != 0) {
            userPrize2 = lottery.userPrize;
        }
        return lottery.copy(str, list2, banner3, str3, userPrize2);
    }

    public final String component1() {
        return this.activityId;
    }

    public final List<PrizeFlow> component2() {
        return this.prizeFlows;
    }

    public final Banner component3() {
        return this.banner;
    }

    public final String component4() {
        return this.bgImage;
    }

    public final UserPrize component5() {
        return this.userPrize;
    }

    public final Lottery copy(String str, List<PrizeFlow> list, Banner banner2, String str2, UserPrize userPrize2) {
        return new Lottery(str, list, banner2, str2, userPrize2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Lottery)) {
            return false;
        }
        Lottery lottery = (Lottery) obj;
        if (Intrinsics.c(this.activityId, lottery.activityId) && Intrinsics.c(this.prizeFlows, lottery.prizeFlows) && Intrinsics.c(this.banner, lottery.banner) && Intrinsics.c(this.bgImage, lottery.bgImage) && Intrinsics.c(this.userPrize, lottery.userPrize)) {
            return true;
        }
        return false;
    }

    public final String getActivityId() {
        return this.activityId;
    }

    public final Banner getBanner() {
        return this.banner;
    }

    public final String getBgImage() {
        return this.bgImage;
    }

    public final List<PrizeFlow> getPrizeFlows() {
        return this.prizeFlows;
    }

    public final UserPrize getUserPrize() {
        return this.userPrize;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        String str = this.activityId;
        int i15 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i16 = i11 * 31;
        List<PrizeFlow> list = this.prizeFlows;
        if (list == null) {
            i12 = 0;
        } else {
            i12 = list.hashCode();
        }
        int i17 = (i16 + i12) * 31;
        Banner banner2 = this.banner;
        if (banner2 == null) {
            i13 = 0;
        } else {
            i13 = banner2.hashCode();
        }
        int i18 = (i17 + i13) * 31;
        String str2 = this.bgImage;
        if (str2 == null) {
            i14 = 0;
        } else {
            i14 = str2.hashCode();
        }
        int i19 = (i18 + i14) * 31;
        UserPrize userPrize2 = this.userPrize;
        if (userPrize2 != null) {
            i15 = userPrize2.hashCode();
        }
        return i19 + i15;
    }

    public String toString() {
        String str = this.activityId;
        List<PrizeFlow> list = this.prizeFlows;
        Banner banner2 = this.banner;
        String str2 = this.bgImage;
        UserPrize userPrize2 = this.userPrize;
        return "Lottery(activityId=" + str + ", prizeFlows=" + list + ", banner=" + banner2 + ", bgImage=" + str2 + ", userPrize=" + userPrize2 + ")";
    }

    public Lottery(String str, List<PrizeFlow> list, Banner banner2, String str2, UserPrize userPrize2) {
        this.activityId = str;
        this.prizeFlows = list;
        this.banner = banner2;
        this.bgImage = str2;
        this.userPrize = userPrize2;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ Lottery(java.lang.String r5, java.util.List r6, com.transsion.rewardscenterapi.Banner r7, java.lang.String r8, com.transsion.rewardscenterapi.UserPrize r9, int r10, kotlin.jvm.internal.DefaultConstructorMarker r11) {
        /*
            r4 = this;
            r11 = r10 & 1
            r0 = 0
            if (r11 == 0) goto L_0x0007
            r11 = r0
            goto L_0x0008
        L_0x0007:
            r11 = r5
        L_0x0008:
            r5 = r10 & 2
            if (r5 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r6
        L_0x000f:
            r5 = r10 & 4
            if (r5 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r7
        L_0x0016:
            r5 = r10 & 8
            if (r5 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r8
        L_0x001d:
            r5 = r10 & 16
            if (r5 == 0) goto L_0x0023
            r10 = r0
            goto L_0x0024
        L_0x0023:
            r10 = r9
        L_0x0024:
            r5 = r4
            r6 = r11
            r7 = r1
            r8 = r2
            r9 = r3
            r5.<init>(r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.rewardscenterapi.Lottery.<init>(java.lang.String, java.util.List, com.transsion.rewardscenterapi.Banner, java.lang.String, com.transsion.rewardscenterapi.UserPrize, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
