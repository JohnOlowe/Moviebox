/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.flow.event.sync.event;

import androidx.compose.foundation.e;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class AddToDownloadEvent
implements Serializable {
    private final boolean add;
    private final boolean isSeries;
    private final String resourceId;
    private final String subjectId;

    public AddToDownloadEvent(String string2, String string3, boolean bl, boolean bl2) {
        this.subjectId = string2;
        this.resourceId = string3;
        this.add = bl;
        this.isSeries = bl2;
    }

    public /* synthetic */ AddToDownloadEvent(String string2, String string3, boolean bl, boolean bl2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 4;
        if (n9 != 0) {
            bl = false;
        }
        if ((n8 &= 8) != 0) {
            bl2 = false;
        }
        this(string2, string3, bl, bl2);
    }

    public static /* synthetic */ AddToDownloadEvent copy$default(AddToDownloadEvent addToDownloadEvent, String string2, String string3, boolean bl, boolean bl2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = addToDownloadEvent.subjectId;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = addToDownloadEvent.resourceId;
        }
        if ((n9 = n8 & 4) != 0) {
            bl = addToDownloadEvent.add;
        }
        if ((n8 &= 8) != 0) {
            bl2 = addToDownloadEvent.isSeries;
        }
        return addToDownloadEvent.copy(string2, string3, bl, bl2);
    }

    public final String component1() {
        return this.subjectId;
    }

    public final String component2() {
        return this.resourceId;
    }

    public final boolean component3() {
        return this.add;
    }

    public final boolean component4() {
        return this.isSeries;
    }

    public final AddToDownloadEvent copy(String string2, String string3, boolean bl, boolean bl2) {
        AddToDownloadEvent addToDownloadEvent = new AddToDownloadEvent(string2, string3, bl, bl2);
        return addToDownloadEvent;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof AddToDownloadEvent;
        if (!bl2) {
            return false;
        }
        object = (AddToDownloadEvent)object;
        String string2 = this.subjectId;
        String string3 = ((AddToDownloadEvent)object).subjectId;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.resourceId;
        string3 = ((AddToDownloadEvent)object).resourceId;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        bl2 = this.add;
        boolean bl3 = ((AddToDownloadEvent)object).add;
        if (bl2 != bl3) {
            return false;
        }
        bl2 = this.isSeries;
        boolean bl4 = ((AddToDownloadEvent)object).isSeries;
        if (bl2 != bl4) {
            return false;
        }
        return bl;
    }

    public final boolean getAdd() {
        return this.add;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public int hashCode() {
        int n8;
        String string2 = this.subjectId;
        int n9 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n8 *= 31;
        String string3 = this.resourceId;
        if (string3 != null) {
            n9 = string3.hashCode();
        }
        n8 = (n8 + n9) * 31;
        n9 = e.a(this.add);
        n8 = (n8 + n9) * 31;
        n9 = e.a(this.isSeries);
        return n8 + n9;
    }

    public final boolean isSeries() {
        return this.isSeries;
    }

    public String toString() {
        String string2 = this.subjectId;
        String string3 = this.resourceId;
        boolean bl = this.add;
        boolean bl2 = this.isSeries;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AddToDownloadEvent(subjectId=");
        stringBuilder.append(string2);
        stringBuilder.append(", resourceId=");
        stringBuilder.append(string3);
        stringBuilder.append(", add=");
        stringBuilder.append(bl);
        stringBuilder.append(", isSeries=");
        stringBuilder.append(bl2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

