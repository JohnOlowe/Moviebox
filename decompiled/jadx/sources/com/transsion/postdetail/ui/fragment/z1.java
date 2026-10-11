package com.transsion.postdetail.ui.fragment;

import so.m0;

/* compiled from: source */
public final /* synthetic */ class z1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f58754a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ m0 f58755b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f58756c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ PostDetailCommonFragment f58757d;

    public /* synthetic */ z1(String str, m0 m0Var, String str2, PostDetailCommonFragment postDetailCommonFragment) {
        this.f58754a = str;
        this.f58755b = m0Var;
        this.f58756c = str2;
        this.f58757d = postDetailCommonFragment;
    }

    public final void run() {
        PostDetailCommonFragment.W0(this.f58754a, this.f58755b, this.f58756c, this.f58757d);
    }
}
