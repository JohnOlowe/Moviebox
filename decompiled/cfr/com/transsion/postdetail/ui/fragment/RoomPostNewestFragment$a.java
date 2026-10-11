/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.os.Bundle;
import com.transsion.postdetail.ui.fragment.RoomPostNewestFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class RoomPostNewestFragment$a {
    private RoomPostNewestFragment$a() {
    }

    public /* synthetic */ RoomPostNewestFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final RoomPostNewestFragment a(String string2) {
        RoomPostNewestFragment roomPostNewestFragment = new RoomPostNewestFragment();
        Bundle bundle = new Bundle();
        bundle.putString("id", string2);
        roomPostNewestFragment.setArguments(bundle);
        return roomPostNewestFragment;
    }
}

