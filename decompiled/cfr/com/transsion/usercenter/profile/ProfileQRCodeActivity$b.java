/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile;

import com.transsion.usercenter.profile.ProfileQRCodeActivity;
import fw.m;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import xe.a;
import xe.c;

public final class ProfileQRCodeActivity$b
implements a {
    final /* synthetic */ ProfileQRCodeActivity a;

    ProfileQRCodeActivity$b(ProfileQRCodeActivity profileQRCodeActivity) {
        this.a = profileQRCodeActivity;
    }

    public void a(List list2) {
        Intrinsics.h(list2, "resultPoints");
    }

    public void b(c object) {
        Intrinsics.h(object, "result");
        Object object2 = ((c)object).e();
        if (object2 != null) {
            ((m)this.a.getMViewBinding()).e.pause();
            object = ((c)object).e();
            object2 = this.a;
            Intrinsics.e(object);
            ProfileQRCodeActivity.J0((ProfileQRCodeActivity)object2, (String)object);
        }
    }
}

