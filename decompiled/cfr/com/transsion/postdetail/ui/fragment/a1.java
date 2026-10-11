/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.postdetail.ui.fragment.LocalVideoMiddleSeriesListFragment;
import kotlin.jvm.functions.Function1;

public final class a1
implements Function1 {
    public final /* synthetic */ LocalVideoMiddleSeriesListFragment a;

    public /* synthetic */ a1(LocalVideoMiddleSeriesListFragment localVideoMiddleSeriesListFragment) {
        this.a = localVideoMiddleSeriesListFragment;
    }

    public final Object invoke(Object object) {
        LocalVideoMiddleSeriesListFragment localVideoMiddleSeriesListFragment = this.a;
        object = (DownloadBean)object;
        return LocalVideoMiddleSeriesListFragment.e0(localVideoMiddleSeriesListFragment, (DownloadBean)object);
    }
}

