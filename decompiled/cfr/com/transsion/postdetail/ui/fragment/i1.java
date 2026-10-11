/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.view.View;
import com.transsion.postdetail.ui.fragment.PostDetailCommentsFragment;
import kotlin.jvm.functions.Function2;

public final class i1
implements Function2 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ PostDetailCommentsFragment b;

    public /* synthetic */ i1(boolean bl, PostDetailCommentsFragment postDetailCommentsFragment) {
        this.a = bl;
        this.b = postDetailCommentsFragment;
    }

    public final Object invoke(Object object, Object object2) {
        boolean bl = this.a;
        PostDetailCommentsFragment postDetailCommentsFragment = this.b;
        object = (View)object;
        object2 = (String)object2;
        return PostDetailCommentsFragment.n0(bl, postDetailCommentsFragment, (View)object, (String)object2);
    }
}

