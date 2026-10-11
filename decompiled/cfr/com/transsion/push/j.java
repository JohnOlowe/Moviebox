/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push;

import android.view.View;
import com.transsion.push.PushTestActivity;

public final class j
implements View.OnClickListener {
    public final /* synthetic */ PushTestActivity a;

    public /* synthetic */ j(PushTestActivity pushTestActivity) {
        this.a = pushTestActivity;
    }

    public final void onClick(View view) {
        PushTestActivity.T(this.a, view);
    }
}

