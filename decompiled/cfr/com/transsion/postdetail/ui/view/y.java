/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.postdetail.ui.view.LocalVideoMiddleHeaderView;
import kotlin.jvm.functions.Function1;

public final class y
implements Function1 {
    public final /* synthetic */ LocalVideoMiddleHeaderView a;

    public /* synthetic */ y(LocalVideoMiddleHeaderView localVideoMiddleHeaderView) {
        this.a = localVideoMiddleHeaderView;
    }

    public final Object invoke(Object object) {
        LocalVideoMiddleHeaderView localVideoMiddleHeaderView = this.a;
        object = (DownloadBean)object;
        return LocalVideoMiddleHeaderView.o(localVideoMiddleHeaderView, (DownloadBean)object);
    }
}

