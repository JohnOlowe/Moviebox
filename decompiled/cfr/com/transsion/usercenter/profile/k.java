/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile;

import com.transsion.usercenter.profile.ProfileFragment;
import com.transsion.usercenterapi.UpdateResultEvent;
import fw.m0;
import kotlin.jvm.functions.Function1;

public final class k
implements Function1 {
    public final /* synthetic */ m0 a;
    public final /* synthetic */ ProfileFragment b;

    public /* synthetic */ k(m0 m02, ProfileFragment profileFragment) {
        this.a = m02;
        this.b = profileFragment;
    }

    public final Object invoke(Object object) {
        m0 m02 = this.a;
        ProfileFragment profileFragment = this.b;
        object = (UpdateResultEvent)object;
        return ProfileFragment.p0(m02, profileFragment, (UpdateResultEvent)object);
    }
}

