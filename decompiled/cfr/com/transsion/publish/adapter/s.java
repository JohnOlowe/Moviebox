/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.adapter;

import android.view.View;
import com.transsion.publish.adapter.l0;
import com.transsion.publish.adapter.v;
import com.transsion.publish.api.VsMediaInfo;

public final class s
implements View.OnClickListener {
    public final /* synthetic */ l0 a;
    public final /* synthetic */ VsMediaInfo b;

    public /* synthetic */ s(l0 l02, VsMediaInfo vsMediaInfo) {
        this.a = l02;
        this.b = vsMediaInfo;
    }

    public final void onClick(View view) {
        l0 l02 = this.a;
        VsMediaInfo vsMediaInfo = this.b;
        v.g(l02, vsMediaInfo, view);
    }
}

