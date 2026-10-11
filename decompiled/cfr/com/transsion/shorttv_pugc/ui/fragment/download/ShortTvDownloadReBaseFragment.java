/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.fragment.download;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import com.transsion.shorttv_pugc.base.fragment.PageStatusFragment;
import com.transsion.shorttv_pugc.ui.dialog.ShortTvDownloadResDialog;
import com.transsion.shorttv_pugc.ui.fragment.download.ShortTvDownloadReBaseFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.shorttv_pugc.ui.fragment.download.ShortTvDownloadReBaseFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.shorttv_pugc.viewmodel.ShortTvDownloadViewModel;
import com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

public abstract class ShortTvDownloadReBaseFragment
extends PageStatusFragment {
    private final String i;
    private ShortTvDownloadViewModel j;
    private final Lazy k;
    private String l;

    public ShortTvDownloadReBaseFragment() {
        Object object = this.getClass().getSimpleName();
        this.i = object;
        object = Reflection.b(ShortTvViewModel.class);
        ShortTvDownloadReBaseFragment$special$$inlined$activityViewModels$default$1 shortTvDownloadReBaseFragment$special$$inlined$activityViewModels$default$1 = new ShortTvDownloadReBaseFragment$special$$inlined$activityViewModels$default$1(this);
        ShortTvDownloadReBaseFragment$special$$inlined$activityViewModels$default$2 shortTvDownloadReBaseFragment$special$$inlined$activityViewModels$default$2 = new ShortTvDownloadReBaseFragment$special$$inlined$activityViewModels$default$2(this);
        this.k = object = FragmentViewModelLazyKt.a(this, (KClass)object, shortTvDownloadReBaseFragment$special$$inlined$activityViewModels$default$1, shortTvDownloadReBaseFragment$special$$inlined$activityViewModels$default$2);
        this.l = "";
    }

    public void f0() {
        Fragment fragment = this.getParentFragment();
        boolean bl = fragment instanceof ShortTvDownloadResDialog;
        fragment = bl ? (ShortTvDownloadResDialog)fragment : null;
        if (fragment != null) {
            ((DialogFragment)fragment).dismissAllowingStateLoss();
        }
    }

    protected final ShortTvViewModel g0() {
        return (ShortTvViewModel)this.k.getValue();
    }

    protected final String getTAG() {
        return this.i;
    }

    protected final ShortTvDownloadViewModel h0() {
        return this.j;
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        Object object = this.getParentFragment();
        boolean bl = object instanceof ShortTvDownloadResDialog;
        object = bl ? (ShortTvDownloadResDialog)object : null;
        if (object != null) {
            v0 v02 = new v0((y0)object);
            this.j = object = (ShortTvDownloadViewModel)v02.a(ShortTvDownloadViewModel.class);
        }
        super.onViewCreated(view, bundle);
    }
}

