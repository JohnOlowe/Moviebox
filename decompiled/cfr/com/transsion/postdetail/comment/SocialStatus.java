/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.comment;

import androidx.compose.foundation.e;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class SocialStatus
implements Serializable {
    private boolean showDownload;
    private boolean showLike;
    private boolean showShare;
    private boolean showTint;

    public SocialStatus() {
        this(false, false, false, false, 15, null);
    }

    public SocialStatus(boolean bl, boolean bl2, boolean bl3, boolean bl4) {
        this.showTint = bl;
        this.showLike = bl2;
        this.showShare = bl3;
        this.showDownload = bl4;
    }

    public /* synthetic */ SocialStatus(boolean bl, boolean bl2, boolean bl3, boolean bl4, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        boolean bl5 = true;
        if (n9 != 0) {
            bl = bl5;
        }
        if ((n9 = n8 & 2) != 0) {
            bl2 = bl5;
        }
        if ((n9 = n8 & 4) != 0) {
            bl3 = bl5;
        }
        if ((n8 &= 8) != 0) {
            bl4 = bl5;
        }
        this(bl, bl2, bl3, bl4);
    }

    public static /* synthetic */ SocialStatus copy$default(SocialStatus socialStatus, boolean bl, boolean bl2, boolean bl3, boolean bl4, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            bl = socialStatus.showTint;
        }
        if ((n9 = n8 & 2) != 0) {
            bl2 = socialStatus.showLike;
        }
        if ((n9 = n8 & 4) != 0) {
            bl3 = socialStatus.showShare;
        }
        if ((n8 &= 8) != 0) {
            bl4 = socialStatus.showDownload;
        }
        return socialStatus.copy(bl, bl2, bl3, bl4);
    }

    public final boolean component1() {
        return this.showTint;
    }

    public final boolean component2() {
        return this.showLike;
    }

    public final boolean component3() {
        return this.showShare;
    }

    public final boolean component4() {
        return this.showDownload;
    }

    public final SocialStatus copy(boolean bl, boolean bl2, boolean bl3, boolean bl4) {
        SocialStatus socialStatus = new SocialStatus(bl, bl2, bl3, bl4);
        return socialStatus;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SocialStatus;
        if (!bl2) {
            return false;
        }
        object = (SocialStatus)object;
        bl2 = this.showTint;
        boolean bl3 = ((SocialStatus)object).showTint;
        if (bl2 != bl3) {
            return false;
        }
        bl2 = this.showLike;
        bl3 = ((SocialStatus)object).showLike;
        if (bl2 != bl3) {
            return false;
        }
        bl2 = this.showShare;
        bl3 = ((SocialStatus)object).showShare;
        if (bl2 != bl3) {
            return false;
        }
        bl2 = this.showDownload;
        boolean bl4 = ((SocialStatus)object).showDownload;
        if (bl2 != bl4) {
            return false;
        }
        return bl;
    }

    public final boolean getShowDownload() {
        return this.showDownload;
    }

    public final boolean getShowLike() {
        return this.showLike;
    }

    public final boolean getShowShare() {
        return this.showShare;
    }

    public final boolean getShowTint() {
        return this.showTint;
    }

    public int hashCode() {
        int n8 = e.a(this.showTint) * 31;
        int n9 = e.a(this.showLike);
        n8 = (n8 + n9) * 31;
        n9 = e.a(this.showShare);
        n8 = (n8 + n9) * 31;
        n9 = e.a(this.showDownload);
        return n8 + n9;
    }

    public final void setShowDownload(boolean bl) {
        this.showDownload = bl;
    }

    public final void setShowLike(boolean bl) {
        this.showLike = bl;
    }

    public final void setShowShare(boolean bl) {
        this.showShare = bl;
    }

    public final void setShowTint(boolean bl) {
        this.showTint = bl;
    }

    public String toString() {
        boolean bl = this.showTint;
        boolean bl2 = this.showLike;
        boolean bl3 = this.showShare;
        boolean bl4 = this.showDownload;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SocialStatus(showTint=");
        stringBuilder.append(bl);
        stringBuilder.append(", showLike=");
        stringBuilder.append(bl2);
        stringBuilder.append(", showShare=");
        stringBuilder.append(bl3);
        stringBuilder.append(", showDownload=");
        stringBuilder.append(bl4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

