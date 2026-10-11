package com.transsion.memberapi;

import androidx.annotation.Keep;
import com.hisavana.common.tracking.TrackingKey;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/transsion/memberapi/MemberRight;", "Ljava/io/Serializable;", "icon", "", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getIcon", "()Ljava/lang/String;", "setIcon", "(Ljava/lang/String;)V", "getDescription", "setDescription", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "MemberApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class MemberRight implements Serializable {
    private String description;
    private String icon;

    public MemberRight(String str, String str2) {
        Intrinsics.h(str, RewardPlus.ICON);
        Intrinsics.h(str2, TrackingKey.DESCRIPTION);
        this.icon = str;
        this.description = str2;
    }

    public static /* synthetic */ MemberRight copy$default(MemberRight memberRight, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = memberRight.icon;
        }
        if ((i11 & 2) != 0) {
            str2 = memberRight.description;
        }
        return memberRight.copy(str, str2);
    }

    public final String component1() {
        return this.icon;
    }

    public final String component2() {
        return this.description;
    }

    public final MemberRight copy(String str, String str2) {
        Intrinsics.h(str, RewardPlus.ICON);
        Intrinsics.h(str2, TrackingKey.DESCRIPTION);
        return new MemberRight(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MemberRight)) {
            return false;
        }
        MemberRight memberRight = (MemberRight) obj;
        if (Intrinsics.c(this.icon, memberRight.icon) && Intrinsics.c(this.description, memberRight.description)) {
            return true;
        }
        return false;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getIcon() {
        return this.icon;
    }

    public int hashCode() {
        return (this.icon.hashCode() * 31) + this.description.hashCode();
    }

    public final void setDescription(String str) {
        Intrinsics.h(str, "<set-?>");
        this.description = str;
    }

    public final void setIcon(String str) {
        Intrinsics.h(str, "<set-?>");
        this.icon = str;
    }

    public String toString() {
        String str = this.icon;
        String str2 = this.description;
        return "MemberRight(icon=" + str + ", description=" + str2 + ")";
    }
}
