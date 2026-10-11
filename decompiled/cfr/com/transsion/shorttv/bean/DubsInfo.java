/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.bean;

import androidx.compose.foundation.e;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ts.b;

public final class DubsInfo
implements Serializable {
    private transient boolean isSelected;
    private transient boolean isSubtitle;
    private final String lanCode;
    private final String lanName;
    private final boolean original;
    private transient b subInfo;
    private final String subjectId;

    public DubsInfo() {
        this(null, null, null, false, 15, null);
    }

    public DubsInfo(String string2, String string3, String string4, boolean bl) {
        this.subjectId = string2;
        this.lanName = string3;
        this.lanCode = string4;
        this.original = bl;
    }

    public /* synthetic */ DubsInfo(String string2, String string3, String string4, boolean bl, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = null;
        }
        if ((n9 = n8 & 4) != 0) {
            string4 = null;
        }
        if ((n8 &= 8) != 0) {
            bl = false;
        }
        this(string2, string3, string4, bl);
    }

    public static /* synthetic */ DubsInfo copy$default(DubsInfo dubsInfo, String string2, String string3, String string4, boolean bl, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = dubsInfo.subjectId;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = dubsInfo.lanName;
        }
        if ((n9 = n8 & 4) != 0) {
            string4 = dubsInfo.lanCode;
        }
        if ((n8 &= 8) != 0) {
            bl = dubsInfo.original;
        }
        return dubsInfo.copy(string2, string3, string4, bl);
    }

    public final String component1() {
        return this.subjectId;
    }

    public final String component2() {
        return this.lanName;
    }

    public final String component3() {
        return this.lanCode;
    }

    public final boolean component4() {
        return this.original;
    }

    public final DubsInfo copy(String string2, String string3, String string4, boolean bl) {
        DubsInfo dubsInfo = new DubsInfo(string2, string3, string4, bl);
        return dubsInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof DubsInfo;
        if (!bl2) {
            return false;
        }
        object = (DubsInfo)object;
        String string2 = this.subjectId;
        String string3 = ((DubsInfo)object).subjectId;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.lanName;
        string3 = ((DubsInfo)object).lanName;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.lanCode;
        string3 = ((DubsInfo)object).lanCode;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        bl2 = this.original;
        boolean bl3 = ((DubsInfo)object).original;
        if (bl2 != bl3) {
            return false;
        }
        return bl;
    }

    public final String getLanCode() {
        return this.lanCode;
    }

    public final String getLanName() {
        return this.lanName;
    }

    public final boolean getOriginal() {
        return this.original;
    }

    public final b getSubInfo() {
        return this.subInfo;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.subjectId;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        String string3 = this.lanName;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.lanCode;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        n9 = (n9 + n10) * 31;
        n10 = e.a(this.original);
        return n9 + n10;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final boolean isSubtitle() {
        return this.isSubtitle;
    }

    public final void setSelected(boolean bl) {
        this.isSelected = bl;
    }

    public final void setSubInfo(b b9) {
        this.subInfo = b9;
    }

    public final void setSubtitle(boolean bl) {
        this.isSubtitle = bl;
    }

    public String toString() {
        String string2 = this.subjectId;
        String string3 = this.lanName;
        String string4 = this.lanCode;
        boolean bl = this.original;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DubsInfo(subjectId=");
        stringBuilder.append(string2);
        stringBuilder.append(", lanName=");
        stringBuilder.append(string3);
        stringBuilder.append(", lanCode=");
        stringBuilder.append(string4);
        stringBuilder.append(", original=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

