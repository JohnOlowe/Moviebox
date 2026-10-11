/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.view;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.moviedetail.view.HeaderExtensionFragment;
import kotlin.jvm.functions.Function1;

public final class k
implements Function1 {
    public final /* synthetic */ HeaderExtensionFragment a;

    public /* synthetic */ k(HeaderExtensionFragment headerExtensionFragment) {
        this.a = headerExtensionFragment;
    }

    public final Object invoke(Object object) {
        HeaderExtensionFragment headerExtensionFragment = this.a;
        object = (BaseDto)object;
        return HeaderExtensionFragment.j0(headerExtensionFragment, (BaseDto)object);
    }
}

