/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.message;

import android.os.Bundle;
import com.transsion.usercenter.message.UserRoomMessageFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class UserRoomMessageFragment$a {
    private UserRoomMessageFragment$a() {
    }

    public /* synthetic */ UserRoomMessageFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final UserRoomMessageFragment a(String string2) {
        UserRoomMessageFragment userRoomMessageFragment = new UserRoomMessageFragment();
        Bundle bundle = new Bundle();
        bundle.putString("msgType", string2);
        userRoomMessageFragment.setArguments(bundle);
        return userRoomMessageFragment;
    }
}

