/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenterapi;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class PrizeFlow
implements Serializable {
    private final String avatar;
    private final String prizeName;
    private final String userName;

    public PrizeFlow() {
        this(null, null, null, 7, null);
    }

    public PrizeFlow(String string2, String string3, String string4) {
        this.userName = string2;
        this.avatar = string3;
        this.prizeName = string4;
    }

    public /* synthetic */ PrizeFlow(String string2, String string3, String string4, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = null;
        }
        if ((n8 &= 4) != 0) {
            string4 = null;
        }
        this(string2, string3, string4);
    }

    public static /* synthetic */ PrizeFlow copy$default(PrizeFlow prizeFlow, String string2, String string3, String string4, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = prizeFlow.userName;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = prizeFlow.avatar;
        }
        if ((n8 &= 4) != 0) {
            string4 = prizeFlow.prizeName;
        }
        return prizeFlow.copy(string2, string3, string4);
    }

    public final String component1() {
        return this.userName;
    }

    public final String component2() {
        return this.avatar;
    }

    public final String component3() {
        return this.prizeName;
    }

    public final PrizeFlow copy(String string2, String string3, String string4) {
        PrizeFlow prizeFlow = new PrizeFlow(string2, string3, string4);
        return prizeFlow;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof PrizeFlow;
        if (!bl2) {
            return false;
        }
        object = (PrizeFlow)object;
        String string2 = this.userName;
        String string3 = ((PrizeFlow)object).userName;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.avatar;
        string3 = ((PrizeFlow)object).avatar;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.prizeName;
        object = ((PrizeFlow)object).prizeName;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getPrizeName() {
        return this.prizeName;
    }

    public final String getUserName() {
        return this.userName;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.userName;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        String string3 = this.avatar;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.prizeName;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.userName;
        String string3 = this.avatar;
        String string4 = this.prizeName;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PrizeFlow(userName=");
        stringBuilder.append(string2);
        stringBuilder.append(", avatar=");
        stringBuilder.append(string3);
        stringBuilder.append(", prizeName=");
        stringBuilder.append(string4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

