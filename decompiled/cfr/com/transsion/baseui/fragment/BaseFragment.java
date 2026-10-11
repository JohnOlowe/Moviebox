/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.transsion.baselib.report.g;
import com.transsion.baselib.report.g$a;
import com.transsion.baseui.fragment.a;
import hj.b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import nh.m;
import nh.n;

public abstract class BaseFragment
extends Fragment
implements g {
    public static final int $stable = 8;
    private boolean isFirst = true;
    private final Lazy logViewConfig$delegate;
    private g4.a mViewBinding;
    private n netListener;

    public BaseFragment() {
        Object object = new a(this);
        this.logViewConfig$delegate = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ b V(BaseFragment baseFragment) {
        return BaseFragment.W(baseFragment);
    }

    private static final b W(BaseFragment baseFragment) {
        return baseFragment.newLogViewConfig();
    }

    private final void X() {
        boolean bl = this.isFirst;
        if (bl) {
            bl = false;
            this.isFirst = false;
            this.lazyLoadData();
        }
    }

    private final void Y() {
        m m8 = m.a;
        n n8 = this.netListener;
        m8.l(n8);
    }

    private final void Z() {
        m m8 = m.a;
        n n8 = this.netListener;
        m8.m(n8);
    }

    public b getLogViewConfig() {
        return (b)this.logViewConfig$delegate.getValue();
    }

    public final g4.a getMViewBinding() {
        return this.mViewBinding;
    }

    public final n getNetListener() {
        return this.netListener;
    }

    public abstract g4.a getViewBinding(LayoutInflater var1);

    public void hideLoading() {
    }

    public void initData(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
    }

    public void initListener() {
    }

    public abstract void initView(View var1, Bundle var2);

    public final boolean isFirst() {
        return this.isFirst;
    }

    public abstract void lazyLoadData();

    public void logPause() {
        g$a.b(this);
    }

    public void logResume() {
        g$a.c(this);
    }

    public void newIntent(Intent intent) {
    }

    public b newLogViewConfig() {
        return g$a.a(this);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.isFirst = true;
    }

    public View onCreateView(LayoutInflater object, ViewGroup object2, Bundle bundle) {
        object2 = "inflater";
        Intrinsics.h(object, (String)object2);
        this.mViewBinding = object = this.getViewBinding((LayoutInflater)object);
        object = object != null ? object.getRoot() : null;
        return object;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.mViewBinding = null;
        this.Z();
    }

    public void onPause() {
        super.onPause();
        boolean bl = this.isHidden();
        if (!bl) {
            this.logPause();
        }
    }

    public void onResume() {
        super.onResume();
        this.logResume();
        this.X();
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        super.onViewCreated(view, bundle);
        this.initView(view, bundle);
        this.initData(view, bundle);
        this.initListener();
        this.Y();
    }

    public final void setFirst(boolean bl) {
        this.isFirst = bl;
    }

    public final void setMViewBinding(g4.a a9) {
        this.mViewBinding = a9;
    }

    public final void setNetListener(n n8) {
        this.netListener = n8;
    }

    public void startLoading() {
    }
}

