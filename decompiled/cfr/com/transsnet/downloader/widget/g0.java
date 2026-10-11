/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.widget;

import com.transsnet.downloader.widget.TransferBottomToolsView;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class g0
implements Function1 {
    public final /* synthetic */ TransferBottomToolsView a;
    public final /* synthetic */ long b;

    public /* synthetic */ g0(TransferBottomToolsView transferBottomToolsView, long l8) {
        this.a = transferBottomToolsView;
        this.b = l8;
    }

    public final Object invoke(Object object) {
        TransferBottomToolsView transferBottomToolsView = this.a;
        long l8 = this.b;
        object = (List)object;
        return TransferBottomToolsView.q(transferBottomToolsView, l8, (List)object);
    }
}

