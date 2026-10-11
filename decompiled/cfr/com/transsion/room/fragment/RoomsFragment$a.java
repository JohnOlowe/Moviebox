/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import android.os.Bundle;
import com.transsion.room.fragment.RoomsFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class RoomsFragment$a {
    private RoomsFragment$a() {
    }

    public /* synthetic */ RoomsFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final RoomsFragment a(String string2, boolean bl) {
        RoomsFragment roomsFragment = new RoomsFragment();
        Bundle bundle = new Bundle();
        bundle.putString("m_User_Id", string2);
        bundle.putBoolean("is_Self", bl);
        roomsFragment.setArguments(bundle);
        return roomsFragment;
    }
}

