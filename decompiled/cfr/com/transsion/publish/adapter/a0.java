/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.adapter;

import android.view.View;
import com.transsion.publish.adapter.b0;
import com.transsion.publish.api.AudioEntity;

public final class a0
implements View.OnClickListener {
    public final /* synthetic */ b0 a;
    public final /* synthetic */ AudioEntity b;

    public /* synthetic */ a0(b0 b02, AudioEntity audioEntity) {
        this.a = b02;
        this.b = audioEntity;
    }

    public final void onClick(View view) {
        b0 b02 = this.a;
        AudioEntity audioEntity = this.b;
        b0.g(b02, audioEntity, view);
    }
}

