/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.see.bean;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import n6.a;

public final class ProfileSeeTimeItem
implements a,
Serializable {
    private final String date;

    public ProfileSeeTimeItem(String string2) {
        Intrinsics.h(string2, "date");
        this.date = string2;
    }

    public final String getDate() {
        return this.date;
    }

    public int getItemType() {
        return 1;
    }
}

