/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push;

import android.view.View;
import androidx.appcompat.widget.AppCompatButton;
import com.transsion.push.PushTestActivity;

public final class k
implements View.OnClickListener {
    public final /* synthetic */ PushTestActivity a;
    public final /* synthetic */ AppCompatButton b;

    public /* synthetic */ k(PushTestActivity pushTestActivity, AppCompatButton appCompatButton) {
        this.a = pushTestActivity;
        this.b = appCompatButton;
    }

    public final void onClick(View view) {
        PushTestActivity pushTestActivity = this.a;
        AppCompatButton appCompatButton = this.b;
        PushTestActivity.a0(pushTestActivity, appCompatButton, view);
    }
}

