/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.helper;

import com.google.android.gms.tasks.OnFailureListener;
import com.transsion.room.helper.e;

public final class d
implements OnFailureListener {
    public final /* synthetic */ e a;

    public /* synthetic */ d(e e9) {
        this.a = e9;
    }

    public final void onFailure(Exception exception) {
        e.e(this.a, exception);
    }
}

