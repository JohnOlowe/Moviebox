/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import com.transsion.postdetail.ui.view.PostBaseItemView;

public final class r0
implements Runnable {
    public final /* synthetic */ PostBaseItemView a;
    public final /* synthetic */ String b;

    public /* synthetic */ r0(PostBaseItemView postBaseItemView, String string2) {
        this.a = postBaseItemView;
        this.b = string2;
    }

    public final void run() {
        PostBaseItemView postBaseItemView = this.a;
        String string2 = this.b;
        PostBaseItemView.v(postBaseItemView, string2);
    }
}

