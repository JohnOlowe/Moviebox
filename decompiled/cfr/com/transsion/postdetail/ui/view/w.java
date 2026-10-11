/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import com.transsion.postdetail.ui.view.LocalVideoMiddleHeaderView;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class w
implements Function1 {
    public final /* synthetic */ LocalVideoMiddleHeaderView a;

    public /* synthetic */ w(LocalVideoMiddleHeaderView localVideoMiddleHeaderView) {
        this.a = localVideoMiddleHeaderView;
    }

    public final Object invoke(Object object) {
        LocalVideoMiddleHeaderView localVideoMiddleHeaderView = this.a;
        object = (List)object;
        return LocalVideoMiddleHeaderView.l(localVideoMiddleHeaderView, (List)object);
    }
}

