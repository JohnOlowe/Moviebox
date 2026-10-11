/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.see.bean;

import com.transsion.usercenter.profile.see.bean.ProfileSeeStaffItem;
import com.transsion.usercenter.profile.see.bean.ProfileSeeSubjectItem;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n6.a;

public final class ProfileSeeItem
implements Serializable {
    private final ProfileSeeStaffItem staff;
    private final ProfileSeeSubjectItem subject;
    private final Integer type;

    public ProfileSeeItem(Integer n8, ProfileSeeSubjectItem profileSeeSubjectItem, ProfileSeeStaffItem profileSeeStaffItem) {
        this.type = n8;
        this.subject = profileSeeSubjectItem;
        this.staff = profileSeeStaffItem;
    }

    public /* synthetic */ ProfileSeeItem(Integer n8, ProfileSeeSubjectItem profileSeeSubjectItem, ProfileSeeStaffItem profileSeeStaffItem, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            profileSeeSubjectItem = null;
        }
        if ((n9 &= 4) != 0) {
            profileSeeStaffItem = null;
        }
        this(n8, profileSeeSubjectItem, profileSeeStaffItem);
    }

    public static /* synthetic */ ProfileSeeItem copy$default(ProfileSeeItem profileSeeItem, Integer n8, ProfileSeeSubjectItem profileSeeSubjectItem, ProfileSeeStaffItem profileSeeStaffItem, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = profileSeeItem.type;
        }
        if ((n10 = n9 & 2) != 0) {
            profileSeeSubjectItem = profileSeeItem.subject;
        }
        if ((n9 &= 4) != 0) {
            profileSeeStaffItem = profileSeeItem.staff;
        }
        return profileSeeItem.copy(n8, profileSeeSubjectItem, profileSeeStaffItem);
    }

    public final Integer component1() {
        return this.type;
    }

    public final ProfileSeeSubjectItem component2() {
        return this.subject;
    }

    public final ProfileSeeStaffItem component3() {
        return this.staff;
    }

    public final ProfileSeeItem copy(Integer n8, ProfileSeeSubjectItem profileSeeSubjectItem, ProfileSeeStaffItem profileSeeStaffItem) {
        ProfileSeeItem profileSeeItem = new ProfileSeeItem(n8, profileSeeSubjectItem, profileSeeStaffItem);
        return profileSeeItem;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ProfileSeeItem;
        if (!bl2) {
            return false;
        }
        object = (ProfileSeeItem)object;
        Serializable serializable = this.type;
        Serializable serializable2 = ((ProfileSeeItem)object).type;
        bl2 = Intrinsics.c(serializable, serializable2);
        if (!bl2) {
            return false;
        }
        serializable = this.subject;
        serializable2 = ((ProfileSeeItem)object).subject;
        bl2 = Intrinsics.c(serializable, serializable2);
        if (!bl2) {
            return false;
        }
        serializable = this.staff;
        object = ((ProfileSeeItem)object).staff;
        boolean bl3 = Intrinsics.c(serializable, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final ProfileSeeStaffItem getStaff() {
        return this.staff;
    }

    public final ProfileSeeSubjectItem getSubject() {
        return this.subject;
    }

    public final Integer getType() {
        return this.type;
    }

    public int hashCode() {
        int n8;
        int n9;
        Integer n10 = this.type;
        int n11 = 0;
        if (n10 == null) {
            n9 = 0;
            n10 = null;
        } else {
            n9 = ((Object)n10).hashCode();
        }
        n9 *= 31;
        a a9 = this.subject;
        if (a9 == null) {
            n8 = 0;
            a9 = null;
        } else {
            n8 = a9.hashCode();
        }
        n9 = (n9 + n8) * 31;
        a9 = this.staff;
        if (a9 != null) {
            n11 = a9.hashCode();
        }
        return n9 + n11;
    }

    public String toString() {
        Integer n8 = this.type;
        ProfileSeeSubjectItem profileSeeSubjectItem = this.subject;
        ProfileSeeStaffItem profileSeeStaffItem = this.staff;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ProfileSeeItem(type=");
        stringBuilder.append(n8);
        stringBuilder.append(", subject=");
        stringBuilder.append(profileSeeSubjectItem);
        stringBuilder.append(", staff=");
        stringBuilder.append(profileSeeStaffItem);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

