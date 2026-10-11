/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.see.bean;

import com.transsion.moviedetailapi.bean.Pager;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class ProfileSeeMultiItemData
implements Serializable {
    private final List items;
    private final Pager pager;

    public ProfileSeeMultiItemData(Pager pager, List list2) {
        Intrinsics.h(list2, "items");
        this.pager = pager;
        this.items = list2;
    }

    public static /* synthetic */ ProfileSeeMultiItemData copy$default(ProfileSeeMultiItemData profileSeeMultiItemData, Pager pager, List list2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            pager = profileSeeMultiItemData.pager;
        }
        if ((n8 &= 2) != 0) {
            list2 = profileSeeMultiItemData.items;
        }
        return profileSeeMultiItemData.copy(pager, list2);
    }

    public final Pager component1() {
        return this.pager;
    }

    public final List component2() {
        return this.items;
    }

    public final ProfileSeeMultiItemData copy(Pager pager, List list2) {
        Intrinsics.h(list2, "items");
        ProfileSeeMultiItemData profileSeeMultiItemData = new ProfileSeeMultiItemData(pager, list2);
        return profileSeeMultiItemData;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ProfileSeeMultiItemData;
        if (!bl2) {
            return false;
        }
        object = (ProfileSeeMultiItemData)object;
        Object object2 = this.pager;
        Pager pager = ((ProfileSeeMultiItemData)object).pager;
        bl2 = Intrinsics.c(object2, pager);
        if (!bl2) {
            return false;
        }
        object2 = this.items;
        object = ((ProfileSeeMultiItemData)object).items;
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
        if (pager == null) {
            n8 = 0;
            pager = null;
        } else {
            n8 = pager.hashCode();
        }
        int n9 = ((Object)this.items).hashCode();
        return (n8 *= 31) + n9;
    }

    public String toString() {
        Pager pager = this.pager;
        List list2 = this.items;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ProfileSeeMultiItemData(pager=");
        stringBuilder.append(pager);
        stringBuilder.append(", items=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

