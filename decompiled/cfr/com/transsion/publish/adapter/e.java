/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.adapter;

import android.view.View;
import com.transsion.publish.adapter.g;
import com.transsion.publish.api.PhotoEntity;

public final class e
implements View.OnClickListener {
    public final /* synthetic */ g a;
    public final /* synthetic */ PhotoEntity b;

    public /* synthetic */ e(g g9, PhotoEntity photoEntity) {
        this.a = g9;
        this.b = photoEntity;
    }

    public final void onClick(View view) {
        g g9 = this.a;
        PhotoEntity photoEntity = this.b;
        g.g(g9, photoEntity, view);
    }
}

