package com.transsion.http.impl;

import android.graphics.Bitmap;

/* compiled from: source */
class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ Bitmap f54992a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ b f54993b;

    a(b bVar, Bitmap bitmap) {
        this.f54993b = bVar;
        this.f54992a = bitmap;
    }

    public void run() {
        b bVar = this.f54993b;
        bVar.f54996c.z(bVar.f54995b, this.f54992a);
    }
}
