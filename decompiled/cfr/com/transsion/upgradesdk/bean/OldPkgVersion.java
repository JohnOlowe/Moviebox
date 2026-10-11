/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upgradesdk.bean;

import androidx.collection.s;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class OldPkgVersion
implements Serializable {
    private final long oldPkgVersionEnd;
    private final List oldPkgVersionExclude;
    private final long oldPkgVersionStart;

    public OldPkgVersion(long l8, List list2, long l9) {
        this.oldPkgVersionEnd = l8;
        this.oldPkgVersionExclude = list2;
        this.oldPkgVersionStart = l9;
    }

    public /* synthetic */ OldPkgVersion(long l8, List list2, long l9, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 2) != 0) {
            list2 = null;
        }
        this(l8, list2, l9);
    }

    public static /* synthetic */ OldPkgVersion copy$default(OldPkgVersion oldPkgVersion, long l8, List list2, long l9, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            l8 = oldPkgVersion.oldPkgVersionEnd;
        }
        long l10 = l8;
        int n10 = n8 & 2;
        if (n10 != 0) {
            list2 = oldPkgVersion.oldPkgVersionExclude;
        }
        List list3 = list2;
        n10 = n8 & 4;
        if (n10 != 0) {
            l9 = oldPkgVersion.oldPkgVersionStart;
        }
        return oldPkgVersion.copy(l10, list3, l9);
    }

    public final long component1() {
        return this.oldPkgVersionEnd;
    }

    public final List component2() {
        return this.oldPkgVersionExclude;
    }

    public final long component3() {
        return this.oldPkgVersionStart;
    }

    public final OldPkgVersion copy(long l8, List list2, long l9) {
        OldPkgVersion oldPkgVersion = new OldPkgVersion(l8, list2, l9);
        return oldPkgVersion;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof OldPkgVersion;
        if (!n8) {
            return false;
        }
        object = (OldPkgVersion)object;
        long l8 = this.oldPkgVersionEnd;
        long l9 = ((OldPkgVersion)object).oldPkgVersionEnd;
        long l10 = l8 - l9;
        n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n8) {
            return false;
        }
        List list2 = this.oldPkgVersionExclude;
        List list3 = ((OldPkgVersion)object).oldPkgVersionExclude;
        n8 = Intrinsics.c(list2, list3);
        if (!n8) {
            return false;
        }
        l8 = this.oldPkgVersionStart;
        l9 = ((OldPkgVersion)object).oldPkgVersionStart;
        long l11 = l8 - l9;
        long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (l12 != false) {
            return false;
        }
        return bl;
    }

    public final long getOldPkgVersionEnd() {
        return this.oldPkgVersionEnd;
    }

    public final List getOldPkgVersionExclude() {
        return this.oldPkgVersionExclude;
    }

    public final long getOldPkgVersionStart() {
        return this.oldPkgVersionStart;
    }

    public int hashCode() {
        int n8;
        long l8 = this.oldPkgVersionEnd;
        int n9 = s.a(l8) * 31;
        List list2 = this.oldPkgVersionExclude;
        if (list2 == null) {
            n8 = 0;
            list2 = null;
        } else {
            n8 = ((Object)list2).hashCode();
        }
        n9 = (n9 + n8) * 31;
        return s.a(this.oldPkgVersionStart) + n9;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder("OldPkgVersion(oldPkgVersionEnd=");
        long l8 = this.oldPkgVersionEnd;
        stringBuilder.append(l8);
        stringBuilder.append(", oldPkgVersionExclude=");
        List list2 = this.oldPkgVersionExclude;
        stringBuilder.append(list2);
        stringBuilder.append(", oldPkgVersionStart=");
        l8 = this.oldPkgVersionStart;
        stringBuilder.append(l8);
        stringBuilder.append(')');
        return stringBuilder.toString();
    }
}

