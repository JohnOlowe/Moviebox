/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.edit;

import android.content.Context;
import android.content.Intent;
import com.transsion.baselib.kids.KidsProfile;
import com.transsion.usercenter.edit.ProfileEditCenterActivity;
import com.transsnet.loginapi.bean.UserInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ProfileEditCenterActivity$a {
    private ProfileEditCenterActivity$a() {
    }

    public /* synthetic */ ProfileEditCenterActivity$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final void a(Context context, UserInfo userInfo) {
        Intrinsics.h(context, "context");
        Object object = ProfileEditCenterActivity.class;
        Intent intent = new Intent(context, (Class<?>)object);
        if (userInfo != null) {
            object = "user";
            intent.putExtra((String)object, userInfo);
        }
        intent.setFlags(0x10000000);
        context.startActivity(intent);
    }

    public final void b(Context context, KidsProfile kidsProfile) {
        Intrinsics.h(context, "context");
        String string2 = "kidsProfile";
        Intrinsics.h(kidsProfile, string2);
        Intent intent = new Intent(context, ProfileEditCenterActivity.class);
        intent.putExtra(string2, kidsProfile);
        intent.setFlags(0x10000000);
        context.startActivity(intent);
    }
}

