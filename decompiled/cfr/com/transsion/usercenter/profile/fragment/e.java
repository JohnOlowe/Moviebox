/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.fragment;

import com.transsion.usercenter.profile.fragment.UserProfileFragment;
import fw.q0;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class e
implements Function1 {
    public final /* synthetic */ UserProfileFragment a;
    public final /* synthetic */ List b;
    public final /* synthetic */ q0 c;

    public /* synthetic */ e(UserProfileFragment userProfileFragment, List list2, q0 q02) {
        this.a = userProfileFragment;
        this.b = list2;
        this.c = q02;
    }

    public final Object invoke(Object object) {
        UserProfileFragment userProfileFragment = this.a;
        List list2 = this.b;
        q0 q02 = this.c;
        int n8 = (Integer)object;
        return UserProfileFragment.o0(userProfileFragment, list2, q02, n8);
    }
}

