/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import android.net.Uri;
import androidx.activity.result.a;
import com.transsion.publish.ui.SelectImageActivity;

public final class q0
implements a {
    public final /* synthetic */ SelectImageActivity a;

    public /* synthetic */ q0(SelectImageActivity selectImageActivity) {
        this.a = selectImageActivity;
    }

    public final void a(Object object) {
        SelectImageActivity selectImageActivity = this.a;
        object = (Uri)object;
        SelectImageActivity.e0(selectImageActivity, (Uri)object);
    }
}

