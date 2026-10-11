/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.os.Bundle;
import com.transsion.postdetail.ui.fragment.RoomPostPopularFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class RoomPostPopularFragment$a {
    private RoomPostPopularFragment$a() {
    }

    public /* synthetic */ RoomPostPopularFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final RoomPostPopularFragment a(String string2) {
        RoomPostPopularFragment roomPostPopularFragment = new RoomPostPopularFragment();
        Bundle bundle = new Bundle();
        bundle.putString("id", string2);
        roomPostPopularFragment.setArguments(bundle);
        return roomPostPopularFragment;
    }
}

