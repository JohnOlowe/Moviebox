/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.view.View;
import com.transsion.postdetail.ui.fragment.PostDetailCommonFragment;
import kotlin.jvm.functions.Function2;

public final class f2
implements Function2 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ PostDetailCommonFragment b;

    public /* synthetic */ f2(boolean bl, PostDetailCommonFragment postDetailCommonFragment) {
        this.a = bl;
        this.b = postDetailCommonFragment;
    }

    public final Object invoke(Object object, Object object2) {
        boolean bl = this.a;
        PostDetailCommonFragment postDetailCommonFragment = this.b;
        object = (View)object;
        object2 = (String)object2;
        return PostDetailCommonFragment.u0(bl, postDetailCommonFragment, (View)object, (String)object2);
    }
}

