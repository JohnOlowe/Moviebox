/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class HomePreferencesSubmitRequest {
    public static final int $stable = 8;
    private final String labelId;
    private final List selectOptions;

    public HomePreferencesSubmitRequest(String string2, List list2) {
        Intrinsics.h(string2, "labelId");
        Intrinsics.h(list2, "selectOptions");
        this.labelId = string2;
        this.selectOptions = list2;
    }

    public static /* synthetic */ HomePreferencesSubmitRequest copy$default(HomePreferencesSubmitRequest homePreferencesSubmitRequest, String string2, List list2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = homePreferencesSubmitRequest.labelId;
        }
        if ((n8 &= 2) != 0) {
            list2 = homePreferencesSubmitRequest.selectOptions;
        }
        return homePreferencesSubmitRequest.copy(string2, list2);
    }

    public final String component1() {
        return this.labelId;
    }

    public final List component2() {
        return this.selectOptions;
    }

    public final HomePreferencesSubmitRequest copy(String string2, List list2) {
        Intrinsics.h(string2, "labelId");
        Intrinsics.h(list2, "selectOptions");
        HomePreferencesSubmitRequest homePreferencesSubmitRequest = new HomePreferencesSubmitRequest(string2, list2);
        return homePreferencesSubmitRequest;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof HomePreferencesSubmitRequest;
        if (!bl2) {
            return false;
        }
        object = (HomePreferencesSubmitRequest)object;
        Object object2 = this.labelId;
        String string2 = ((HomePreferencesSubmitRequest)object).labelId;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.selectOptions;
        object = ((HomePreferencesSubmitRequest)object).selectOptions;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getLabelId() {
        return this.labelId;
    }

    public final List getSelectOptions() {
        return this.selectOptions;
    }

    public int hashCode() {
        int n8 = this.labelId.hashCode() * 31;
        int n9 = ((Object)this.selectOptions).hashCode();
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.labelId;
        List list2 = this.selectOptions;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("HomePreferencesSubmitRequest(labelId=");
        stringBuilder.append(string2);
        stringBuilder.append(", selectOptions=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

