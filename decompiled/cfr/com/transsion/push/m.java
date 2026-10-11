/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push;

import android.view.View;
import com.transsion.push.PushTestActivity;

public final class m
implements View.OnClickListener {
    public final /* synthetic */ PushTestActivity a;

    public /* synthetic */ m(PushTestActivity pushTestActivity) {
        this.a = pushTestActivity;
    }

    public final void onClick(View view) {
        PushTestActivity.X(this.a, view);
    }
}

