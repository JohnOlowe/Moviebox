/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment.ad;

import android.view.LayoutInflater;
import com.transsion.baseui.fragment.LazyFragment;
import com.transsion.wrapperad.view.NativeSlideshowView;
import hj.b;
import kotlin.jvm.internal.Intrinsics;
import py.k0;

public final class TopCardAdFragment
extends LazyFragment {
    private final String l0() {
        return "DownloadListScene";
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
    }

    public void initViewData() {
    }

    public void initViewModel() {
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isMonitorNetworkState() {
        return false;
    }

    public final void k0() {
        Object object = (k0)this.getMViewBinding();
        if (object != null && (object = ((k0)object).c) != null) {
            ((NativeSlideshowView)object).affirm();
        }
    }

    public void lazyLoadData() {
    }

    public void loadDefaultData() {
        super.loadDefaultData();
        Object object = (k0)this.getMViewBinding();
        if (object != null && (object = ((k0)object).c) != null) {
            String string2 = this.l0();
            ((NativeSlideshowView)object).setSceneId(string2);
        }
        if ((object = (k0)this.getMViewBinding()) != null && (object = ((k0)object).c) != null) {
            ((NativeSlideshowView)object).initAd();
        }
    }

    public k0 m0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = k0.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public b newLogViewConfig() {
        b b9 = new b("TopCardAdFragment", false, 2, null);
        return b9;
    }

    public void onDestroy() {
        super.onDestroy();
        Object object = (k0)this.getMViewBinding();
        if (object != null && (object = ((k0)object).c) != null) {
            ((NativeSlideshowView)object).destroy();
        }
    }

    public void retryLoadData() {
    }
}

