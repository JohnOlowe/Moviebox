/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.postdetail.ui.fragment.PostDetailCommonFragment;
import so.m0;

public final class z1
implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ m0 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ PostDetailCommonFragment d;

    public /* synthetic */ z1(String string2, m0 m02, String string3, PostDetailCommonFragment postDetailCommonFragment) {
        this.a = string2;
        this.b = m02;
        this.c = string3;
        this.d = postDetailCommonFragment;
    }

    public final void run() {
        String string2 = this.a;
        m0 m02 = this.b;
        String string3 = this.c;
        PostDetailCommonFragment postDetailCommonFragment = this.d;
        PostDetailCommonFragment.t0(string2, m02, string3, postDetailCommonFragment);
    }
}

