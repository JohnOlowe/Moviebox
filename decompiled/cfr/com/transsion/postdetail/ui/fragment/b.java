/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.postdetail.ui.fragment.CommentFragment;
import kotlin.jvm.functions.Function1;

public final class b
implements Function1 {
    public final /* synthetic */ CommentFragment a;

    public /* synthetic */ b(CommentFragment commentFragment) {
        this.a = commentFragment;
    }

    public final Object invoke(Object object) {
        CommentFragment commentFragment = this.a;
        object = (BaseDto)object;
        return CommentFragment.l0(commentFragment, (BaseDto)object);
    }
}

