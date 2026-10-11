/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.photoview;

import android.widget.ImageView;
import com.transsion.photoview.n;

public final class m
implements Runnable {
    public final /* synthetic */ n a;
    public final /* synthetic */ ImageView b;

    public /* synthetic */ m(n n8, ImageView imageView) {
        this.a = n8;
        this.b = imageView;
    }

    public final void run() {
        n n8 = this.a;
        ImageView imageView = this.b;
        n.b(n8, imageView);
    }
}

