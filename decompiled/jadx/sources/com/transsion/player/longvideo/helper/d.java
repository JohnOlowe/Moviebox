package com.transsion.player.longvideo.helper;

import fo.a;
import ho.j;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public abstract class d {

    /* renamed from: a  reason: collision with root package name */
    private j f56873a;

    /* renamed from: b  reason: collision with root package name */
    private String f56874b;

    /* renamed from: c  reason: collision with root package name */
    private a.b f56875c;

    /* access modifiers changed from: protected */
    public final a.b a() {
        return this.f56875c;
    }

    /* access modifiers changed from: protected */
    public final j b() {
        return this.f56873a;
    }

    public void c(String str, j jVar) {
        Intrinsics.h(jVar, "viewBinding");
        this.f56874b = str;
        this.f56873a = jVar;
    }

    public final void d(a.b bVar) {
        this.f56875c = bVar;
    }
}
