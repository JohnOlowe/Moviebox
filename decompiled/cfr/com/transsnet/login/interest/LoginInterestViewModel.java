/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.interest;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.transsnet.login.interest.LoginInterestViewModel$postInterest$1$1;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

public final class LoginInterestViewModel
extends b {
    private final b0 b;

    public LoginInterestViewModel(Application object) {
        Intrinsics.h(object, "application");
        super((Application)object);
        this.b = object = new b0();
    }

    public static final /* synthetic */ b0 c(LoginInterestViewModel loginInterestViewModel) {
        return loginInterestViewModel.b;
    }

    public final LiveData d() {
        return this.b;
    }

    public final void e(List list2) {
        if (list2 != null) {
            n0 n02 = u0.a(this);
            i0 i02 = y0.b();
            LoginInterestViewModel$postInterest$1$1 loginInterestViewModel$postInterest$1$1 = new LoginInterestViewModel$postInterest$1$1(this, list2, null);
            int n8 = 2;
            i.d(n02, i02, null, loginInterestViewModel$postInterest$1$1, n8, null);
        }
    }
}

