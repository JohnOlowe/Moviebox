/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import com.transsion.postdetail.ui.view.ImmVideoItemView;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import kotlin.jvm.functions.Function1;

public final class e
implements Function1 {
    public final /* synthetic */ ImmVideoItemView a;

    public /* synthetic */ e(ImmVideoItemView immVideoItemView) {
        this.a = immVideoItemView;
    }

    public final Object invoke(Object object) {
        ImmVideoItemView immVideoItemView = this.a;
        object = (AddToDownloadEvent)object;
        return ImmVideoItemView.k(immVideoItemView, (AddToDownloadEvent)object);
    }
}

