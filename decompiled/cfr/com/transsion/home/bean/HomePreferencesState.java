/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class HomePreferencesState {
    public static final int $stable = 8;
    private final List allConfigs;
    private final List enterPopConfigs;
    private final List optInsertConfigs;
    private final List popupConfigs;

    public HomePreferencesState(List list2, List list3, List list4, List list5) {
        Intrinsics.h(list2, "allConfigs");
        Intrinsics.h(list3, "optInsertConfigs");
        Intrinsics.h(list4, "popupConfigs");
        Intrinsics.h(list5, "enterPopConfigs");
        this.allConfigs = list2;
        this.optInsertConfigs = list3;
        this.popupConfigs = list4;
        this.enterPopConfigs = list5;
    }

    public /* synthetic */ HomePreferencesState(List list2, List list3, List list4, List list5, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 8) != 0) {
            list5 = CollectionsKt.l();
        }
        this(list2, list3, list4, list5);
    }

    public static /* synthetic */ HomePreferencesState copy$default(HomePreferencesState homePreferencesState, List list2, List list3, List list4, List list5, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = homePreferencesState.allConfigs;
        }
        if ((n9 = n8 & 2) != 0) {
            list3 = homePreferencesState.optInsertConfigs;
        }
        if ((n9 = n8 & 4) != 0) {
            list4 = homePreferencesState.popupConfigs;
        }
        if ((n8 &= 8) != 0) {
            list5 = homePreferencesState.enterPopConfigs;
        }
        return homePreferencesState.copy(list2, list3, list4, list5);
    }

    public final List component1() {
        return this.allConfigs;
    }

    public final List component2() {
        return this.optInsertConfigs;
    }

    public final List component3() {
        return this.popupConfigs;
    }

    public final List component4() {
        return this.enterPopConfigs;
    }

    public final HomePreferencesState copy(List list2, List list3, List list4, List list5) {
        Intrinsics.h(list2, "allConfigs");
        Intrinsics.h(list3, "optInsertConfigs");
        Intrinsics.h(list4, "popupConfigs");
        Intrinsics.h(list5, "enterPopConfigs");
        HomePreferencesState homePreferencesState = new HomePreferencesState(list2, list3, list4, list5);
        return homePreferencesState;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof HomePreferencesState;
        if (!bl2) {
            return false;
        }
        object = (HomePreferencesState)object;
        List list2 = this.allConfigs;
        List list3 = ((HomePreferencesState)object).allConfigs;
        bl2 = Intrinsics.c(list2, list3);
        if (!bl2) {
            return false;
        }
        list2 = this.optInsertConfigs;
        list3 = ((HomePreferencesState)object).optInsertConfigs;
        bl2 = Intrinsics.c(list2, list3);
        if (!bl2) {
            return false;
        }
        list2 = this.popupConfigs;
        list3 = ((HomePreferencesState)object).popupConfigs;
        bl2 = Intrinsics.c(list2, list3);
        if (!bl2) {
            return false;
        }
        list2 = this.enterPopConfigs;
        object = ((HomePreferencesState)object).enterPopConfigs;
        boolean bl3 = Intrinsics.c(list2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getAllConfigs() {
        return this.allConfigs;
    }

    public final List getEnterPopConfigs() {
        return this.enterPopConfigs;
    }

    public final List getOptInsertConfigs() {
        return this.optInsertConfigs;
    }

    public final List getPopupConfigs() {
        return this.popupConfigs;
    }

    public int hashCode() {
        int n8 = ((Object)this.allConfigs).hashCode() * 31;
        int n9 = ((Object)this.optInsertConfigs).hashCode();
        n8 = (n8 + n9) * 31;
        n9 = ((Object)this.popupConfigs).hashCode();
        n8 = (n8 + n9) * 31;
        n9 = ((Object)this.enterPopConfigs).hashCode();
        return n8 + n9;
    }

    public String toString() {
        List list2 = this.allConfigs;
        List list3 = this.optInsertConfigs;
        List list4 = this.popupConfigs;
        List list5 = this.enterPopConfigs;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("HomePreferencesState(allConfigs=");
        stringBuilder.append(list2);
        stringBuilder.append(", optInsertConfigs=");
        stringBuilder.append(list3);
        stringBuilder.append(", popupConfigs=");
        stringBuilder.append(list4);
        stringBuilder.append(", enterPopConfigs=");
        stringBuilder.append(list5);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

