/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.kids;

import android.os.Bundle;
import com.transsion.usercenter.kids.PinManagementFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class PinManagementFragment$a {
    private PinManagementFragment$a() {
    }

    public /* synthetic */ PinManagementFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final PinManagementFragment a(String string2) {
        Intrinsics.h(string2, "kidsId");
        PinManagementFragment pinManagementFragment = new PinManagementFragment();
        Bundle bundle = new Bundle();
        bundle.putString("arg_kids_id", string2);
        pinManagementFragment.setArguments(bundle);
        return pinManagementFragment;
    }
}

