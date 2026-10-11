/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.fragment;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.palette.graphics.a;
import androidx.palette.graphics.a$b;
import androidx.palette.graphics.a$e;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.transsion.usercenter.profile.fragment.UserProfileFragment;
import com.transsion.usercenter.profile.fragment.q;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class UserProfileFragment$f
extends CustomTarget {
    final /* synthetic */ Function1 a;
    final /* synthetic */ UserProfileFragment b;
    final /* synthetic */ int c;

    UserProfileFragment$f(Function1 function1, UserProfileFragment userProfileFragment, int n8) {
        this.a = function1;
        this.b = userProfileFragment;
        this.c = n8;
    }

    public static /* synthetic */ void a(int n8, Function1 function1, UserProfileFragment userProfileFragment, a a9) {
        UserProfileFragment$f.b(n8, function1, userProfileFragment, a9);
    }

    private static final void b(int n8, Function1 function1, UserProfileFragment userProfileFragment, a a9) {
        a$e a$e;
        if (a9 == null || (a$e = a9.i()) == null) {
            a$e = null;
            a$e a$e2 = a9 != null ? a9.o() : null;
            if (a$e2 == null && (a$e2 = a9 != null ? a9.m() : null) == null && (a$e2 = a9 != null ? a9.g() : null) == null && (a$e2 = a9 != null ? a9.k() : null) == null && (a$e2 = a9 != null ? a9.f() : null) == null) {
                if (a9 != null) {
                    a$e = a9.j();
                }
            } else {
                a$e = a$e2;
            }
        }
        if (a$e != null) {
            n8 = a$e.e();
        } else if (a9 != null) {
            n8 = a9.h(n8);
        }
        Integer n9 = UserProfileFragment.y0(userProfileFragment, n8);
        function1.invoke(n9);
    }

    public void onLoadCleared(Drawable drawable2) {
    }

    public void onLoadFailed(Drawable object) {
        object = this.a;
        Object object2 = this.b;
        int n8 = this.c;
        object2 = UserProfileFragment.y0((UserProfileFragment)object2, n8);
        object.invoke(object2);
    }

    public void onResourceReady(Bitmap object, Transition object2) {
        object2 = "resource";
        Intrinsics.h(object, (String)object2);
        object = androidx.palette.graphics.a.b((Bitmap)object);
        object = ((a$b)object).a();
        int n8 = this.c;
        Function1 function1 = this.a;
        UserProfileFragment userProfileFragment = this.b;
        q q8 = new q(n8, function1, userProfileFragment);
        object = ((a$b)object).b(q8);
        try {
            Intrinsics.e(object);
        }
        catch (Exception exception) {
            object = this.a;
            object2 = this.b;
            int n9 = this.c;
            n8 = UserProfileFragment.y0((UserProfileFragment)object2, n9);
            object2 = n8;
            object.invoke(object2);
        }
    }
}

