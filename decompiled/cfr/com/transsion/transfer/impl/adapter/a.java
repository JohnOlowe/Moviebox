/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl.adapter;

import android.view.View;
import com.transsion.transfer.impl.adapter.b;
import com.transsion.transfer.impl.entity.FileData;

public final class a
implements View.OnClickListener {
    public final /* synthetic */ b a;
    public final /* synthetic */ FileData b;

    public /* synthetic */ a(b b9, FileData fileData) {
        this.a = b9;
        this.b = fileData;
    }

    public final void onClick(View view) {
        b b9 = this.a;
        FileData fileData = this.b;
        com.transsion.transfer.impl.adapter.b.B1(b9, fileData, view);
    }
}

