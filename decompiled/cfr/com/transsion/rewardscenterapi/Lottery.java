/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenterapi;

import com.transsion.rewardscenterapi.Banner;
import com.transsion.rewardscenterapi.UserPrize;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class Lottery
implements Serializable {
    private final String activityId;
    private final Banner banner;
    private final String bgImage;
    private final List prizeFlows;
    private final UserPrize userPrize;

    public Lottery() {
        this(null, null, null, null, null, 31, null);
    }

    public Lottery(String string2, List list2, Banner banner, String string3, UserPrize userPrize) {
        this.activityId = string2;
        this.prizeFlows = list2;
        this.banner = banner;
        this.bgImage = string3;
        this.userPrize = userPrize;
    }

    public /* synthetic */ Lottery(String object, List object2, Banner object3, String object4, UserPrize object5, int n8, DefaultConstructorMarker object6) {
        UserPrize userPrize;
        int n9 = n8 & 1;
        if (n9 != 0) {
            n9 = 0;
            object6 = null;
        } else {
            object6 = object;
        }
        int n10 = n8 & 2;
        Object object7 = n10 != 0 ? null : object2;
        n10 = n8 & 4;
        Object object8 = n10 != 0 ? null : object3;
        n10 = n8 & 8;
        Object object9 = n10 != 0 ? null : object4;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            n8 = 0;
            userPrize = null;
        } else {
            userPrize = object5;
        }
        object = this;
        object2 = object6;
        object3 = object7;
        object4 = object8;
        object5 = object9;
        this((String)object6, (List)object7, (Banner)object8, (String)object9, userPrize);
    }

    public static /* synthetic */ Lottery copy$default(Lottery lottery, String string2, List object, Banner object2, String object3, UserPrize serializable, int n8, Object object4) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = lottery.activityId;
        }
        if ((n9 = n8 & 2) != 0) {
            object = lottery.prizeFlows;
        }
        object4 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            object2 = lottery.banner;
        }
        Banner banner = object2;
        n10 = n8 & 8;
        if (n10 != 0) {
            object3 = lottery.bgImage;
        }
        String string3 = object3;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            serializable = lottery.userPrize;
        }
        UserPrize userPrize = serializable;
        object = lottery;
        object2 = string2;
        object3 = object4;
        serializable = banner;
        object4 = userPrize;
        return lottery.copy(string2, (List)object3, banner, string3, userPrize);
    }

    public final String component1() {
        return this.activityId;
    }

    public final List component2() {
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

    public final Lottery copy(String string2, List list2, Banner banner, String string3, UserPrize userPrize) {
        Lottery lottery = new Lottery(string2, list2, banner, string3, userPrize);
        return lottery;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof Lottery;
        if (!bl2) {
            return false;
        }
        object = (Lottery)object;
        Object object2 = this.activityId;
        Object object3 = ((Lottery)object).activityId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.prizeFlows;
        object3 = ((Lottery)object).prizeFlows;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.banner;
        object3 = ((Lottery)object).banner;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.bgImage;
        object3 = ((Lottery)object).bgImage;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.userPrize;
        object = ((Lottery)object).userPrize;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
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

    public final List getPrizeFlows() {
        return this.prizeFlows;
    }

    public final UserPrize getUserPrize() {
        return this.userPrize;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.activityId;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.prizeFlows;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.banner;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((Banner)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.bgImage;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.userPrize;
        if (object != null) {
            n10 = ((UserPrize)object).hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.activityId;
        List list2 = this.prizeFlows;
        Banner banner = this.banner;
        String string3 = this.bgImage;
        UserPrize userPrize = this.userPrize;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Lottery(activityId=");
        stringBuilder.append(string2);
        stringBuilder.append(", prizeFlows=");
        stringBuilder.append(list2);
        stringBuilder.append(", banner=");
        stringBuilder.append(banner);
        stringBuilder.append(", bgImage=");
        stringBuilder.append(string3);
        stringBuilder.append(", userPrize=");
        stringBuilder.append(userPrize);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

