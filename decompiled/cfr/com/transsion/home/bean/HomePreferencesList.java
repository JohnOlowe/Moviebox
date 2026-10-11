/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class HomePreferencesList {
    public static final int $stable = 8;
    private final List preferences;

    public HomePreferencesList(List list2) {
        Intrinsics.h(list2, "preferences");
        this.preferences = list2;
    }

    public static /* synthetic */ HomePreferencesList copy$default(HomePreferencesList homePreferencesList, List list2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            list2 = homePreferencesList.preferences;
        }
        return homePreferencesList.copy(list2);
    }

    public final List component1() {
        return this.preferences;
    }

    public final HomePreferencesList copy(List list2) {
        Intrinsics.h(list2, "preferences");
        HomePreferencesList homePreferencesList = new HomePreferencesList(list2);
        return homePreferencesList;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof HomePreferencesList;
        if (!bl2) {
            return false;
        }
        object = (HomePreferencesList)object;
        List list2 = this.preferences;
        object = ((HomePreferencesList)object).preferences;
        boolean bl3 = Intrinsics.c(list2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getPreferences() {
        return this.preferences;
    }

    public int hashCode() {
        return ((Object)this.preferences).hashCode();
    }

    public String toString() {
        List list2 = this.preferences;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("HomePreferencesList(preferences=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

