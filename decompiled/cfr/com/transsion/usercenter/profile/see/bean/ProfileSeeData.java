/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.see.bean;

import com.transsion.moviedetailapi.bean.Pager;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class ProfileSeeData
implements Serializable {
    private final List items;
    private final Pager pager;

    public ProfileSeeData(Pager pager, List list2) {
        this.pager = pager;
        this.items = list2;
    }

    public static /* synthetic */ ProfileSeeData copy$default(ProfileSeeData profileSeeData, Pager pager, List list2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            pager = profileSeeData.pager;
        }
        if ((n8 &= 2) != 0) {
            list2 = profileSeeData.items;
        }
        return profileSeeData.copy(pager, list2);
    }

    public final Pager component1() {
        return this.pager;
    }

    public final List component2() {
        return this.items;
    }

    public final ProfileSeeData copy(Pager pager, List list2) {
        ProfileSeeData profileSeeData = new ProfileSeeData(pager, list2);
        return profileSeeData;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ProfileSeeData;
        if (!bl2) {
            return false;
        }
        object = (ProfileSeeData)object;
        Object object2 = this.pager;
        Pager pager = ((ProfileSeeData)object).pager;
        bl2 = Intrinsics.c(object2, pager);
        if (!bl2) {
            return false;
        }
        object2 = this.items;
        object = ((ProfileSeeData)object).items;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getItems() {
        return this.items;
    }

    public final Pager getPager() {
        return this.pager;
    }

    public int hashCode() {
        int n8;
        Pager pager = this.pager;
        int n9 = 0;
        if (pager == null) {
            n8 = 0;
            pager = null;
        } else {
            n8 = pager.hashCode();
        }
        n8 *= 31;
        List list2 = this.items;
        if (list2 != null) {
            n9 = ((Object)list2).hashCode();
        }
        return n8 + n9;
    }

    public String toString() {
        Pager pager = this.pager;
        List list2 = this.items;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ProfileSeeData(pager=");
        stringBuilder.append(pager);
        stringBuilder.append(", items=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

