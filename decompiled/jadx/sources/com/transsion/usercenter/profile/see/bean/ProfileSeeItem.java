package com.transsion.usercenter.profile.see.bean;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J2\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/transsion/usercenter/profile/see/bean/ProfileSeeItem;", "Ljava/io/Serializable;", "type", "", "subject", "Lcom/transsion/usercenter/profile/see/bean/ProfileSeeSubjectItem;", "staff", "Lcom/transsion/usercenter/profile/see/bean/ProfileSeeStaffItem;", "<init>", "(Ljava/lang/Integer;Lcom/transsion/usercenter/profile/see/bean/ProfileSeeSubjectItem;Lcom/transsion/usercenter/profile/see/bean/ProfileSeeStaffItem;)V", "getType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSubject", "()Lcom/transsion/usercenter/profile/see/bean/ProfileSeeSubjectItem;", "getStaff", "()Lcom/transsion/usercenter/profile/see/bean/ProfileSeeStaffItem;", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Lcom/transsion/usercenter/profile/see/bean/ProfileSeeSubjectItem;Lcom/transsion/usercenter/profile/see/bean/ProfileSeeStaffItem;)Lcom/transsion/usercenter/profile/see/bean/ProfileSeeItem;", "equals", "", "other", "", "hashCode", "toString", "", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ProfileSeeItem implements Serializable {
    @SerializedName("staff")
    private final ProfileSeeStaffItem staff;
    @SerializedName("subject")
    private final ProfileSeeSubjectItem subject;
    @SerializedName("type")
    private final Integer type;

    public ProfileSeeItem(Integer num, ProfileSeeSubjectItem profileSeeSubjectItem, ProfileSeeStaffItem profileSeeStaffItem) {
        this.type = num;
        this.subject = profileSeeSubjectItem;
        this.staff = profileSeeStaffItem;
    }

    public static /* synthetic */ ProfileSeeItem copy$default(ProfileSeeItem profileSeeItem, Integer num, ProfileSeeSubjectItem profileSeeSubjectItem, ProfileSeeStaffItem profileSeeStaffItem, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = profileSeeItem.type;
        }
        if ((i11 & 2) != 0) {
            profileSeeSubjectItem = profileSeeItem.subject;
        }
        if ((i11 & 4) != 0) {
            profileSeeStaffItem = profileSeeItem.staff;
        }
        return profileSeeItem.copy(num, profileSeeSubjectItem, profileSeeStaffItem);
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

    public final ProfileSeeItem copy(Integer num, ProfileSeeSubjectItem profileSeeSubjectItem, ProfileSeeStaffItem profileSeeStaffItem) {
        return new ProfileSeeItem(num, profileSeeSubjectItem, profileSeeStaffItem);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileSeeItem)) {
            return false;
        }
        ProfileSeeItem profileSeeItem = (ProfileSeeItem) obj;
        if (Intrinsics.c(this.type, profileSeeItem.type) && Intrinsics.c(this.subject, profileSeeItem.subject) && Intrinsics.c(this.staff, profileSeeItem.staff)) {
            return true;
        }
        return false;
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
        int i11;
        int i12;
        Integer num = this.type;
        int i13 = 0;
        if (num == null) {
            i11 = 0;
        } else {
            i11 = num.hashCode();
        }
        int i14 = i11 * 31;
        ProfileSeeSubjectItem profileSeeSubjectItem = this.subject;
        if (profileSeeSubjectItem == null) {
            i12 = 0;
        } else {
            i12 = profileSeeSubjectItem.hashCode();
        }
        int i15 = (i14 + i12) * 31;
        ProfileSeeStaffItem profileSeeStaffItem = this.staff;
        if (profileSeeStaffItem != null) {
            i13 = profileSeeStaffItem.hashCode();
        }
        return i15 + i13;
    }

    public String toString() {
        Integer num = this.type;
        ProfileSeeSubjectItem profileSeeSubjectItem = this.subject;
        ProfileSeeStaffItem profileSeeStaffItem = this.staff;
        return "ProfileSeeItem(type=" + num + ", subject=" + profileSeeSubjectItem + ", staff=" + profileSeeStaffItem + ")";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ProfileSeeItem(Integer num, ProfileSeeSubjectItem profileSeeSubjectItem, ProfileSeeStaffItem profileSeeStaffItem, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, (i11 & 2) != 0 ? null : profileSeeSubjectItem, (i11 & 4) != 0 ? null : profileSeeStaffItem);
    }
}
