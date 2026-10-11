/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.layer.local;

import androidx.fragment.app.FragmentActivity;
import com.transsion.postdetail.layer.SystemTimeManager$a;
import com.transsion.postdetail.layer.local.a0;
import com.transsion.postdetail.layer.local.b0;

public final class a0$d
implements SystemTimeManager$a {
    final /* synthetic */ a0 a;

    a0$d(a0 a02) {
        this.a = a02;
    }

    public static /* synthetic */ void b(a0 a02) {
        a0$d.c(a02);
    }

    private static final void c(a0 a02) {
        a0.y0(a02);
    }

    public long a() {
        FragmentActivity fragmentActivity = a0.q0(this.a).getActivity();
        if (fragmentActivity != null) {
            a0 a02 = this.a;
            b0 b02 = new b0(a02);
            fragmentActivity.runOnUiThread(b02);
        }
        return 30000L;
    }
}

