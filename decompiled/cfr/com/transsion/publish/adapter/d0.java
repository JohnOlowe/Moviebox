/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.adapter;

import android.view.View;
import com.transsion.publish.adapter.e0;
import com.transsion.publish.adapter.f0;
import com.transsion.publish.api.PhotoEntity;

public final class d0
implements View.OnClickListener {
    public final /* synthetic */ f0 a;
    public final /* synthetic */ e0 b;
    public final /* synthetic */ PhotoEntity c;
    public final /* synthetic */ int d;

    public /* synthetic */ d0(f0 f02, e0 e02, PhotoEntity photoEntity, int n8) {
        this.a = f02;
        this.b = e02;
        this.c = photoEntity;
        this.d = n8;
    }

    public final void onClick(View view) {
        f0 f02 = this.a;
        e0 e02 = this.b;
        PhotoEntity photoEntity = this.c;
        int n8 = this.d;
        e0.g(f02, e02, photoEntity, n8, view);
    }
}

