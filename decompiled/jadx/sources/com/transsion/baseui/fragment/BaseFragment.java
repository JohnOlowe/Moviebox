package com.transsion.baseui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baselib.report.g;
import g4.a;
import hj.b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import nh.m;
import nh.n;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u0019\u0010\r\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00132\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00132\b\u0010\f\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\u001b\u0010\u001aJ!\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00132\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u001c\u0010\u001aJ\u000f\u0010\u001d\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001d\u0010\u0006J\u000f\u0010\u001e\u001a\u00020\u0007H&¢\u0006\u0004\b\u001e\u0010\u0006J\u000f\u0010\u001f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001f\u0010\u0006J\u000f\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010\u0006J\u000f\u0010!\u001a\u00020\u0007H\u0016¢\u0006\u0004\b!\u0010\u0006J\u0019\u0010$\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0007H\u0016¢\u0006\u0004\b&\u0010\u0006J\u000f\u0010'\u001a\u00020\u0007H\u0016¢\u0006\u0004\b'\u0010\u0006J\u000f\u0010(\u001a\u00020\u0007H\u0016¢\u0006\u0004\b(\u0010\u0006J\u000f\u0010)\u001a\u00020\u0007H\u0016¢\u0006\u0004\b)\u0010\u0006R$\u0010+\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u00101\u001a\u0004\u0018\u00018\u00008\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u00108\u001a\u0002078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b8\u0010\n\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001d\u0010A\u001a\u0004\u0018\u00010<8VX\u0002¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@¨\u0006B"}, d2 = {"Lcom/transsion/baseui/fragment/BaseFragment;", "Lg4/a;", "T", "Landroidx/fragment/app/Fragment;", "Lcom/transsion/baselib/report/g;", "<init>", "()V", "", "X", "Y", "Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "getViewBinding", "(Landroid/view/LayoutInflater;)Lg4/a;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "initView", "initData", "initListener", "lazyLoadData", "startLoading", "hideLoading", "onDestroyView", "Landroid/content/Intent;", "intent", "newIntent", "(Landroid/content/Intent;)V", "onResume", "onPause", "logResume", "logPause", "Lnh/n;", "netListener", "Lnh/n;", "getNetListener", "()Lnh/n;", "setNetListener", "(Lnh/n;)V", "mViewBinding", "Lg4/a;", "getMViewBinding", "()Lg4/a;", "setMViewBinding", "(Lg4/a;)V", "", "isFirst", "()Z", "setFirst", "(Z)V", "Lhj/b;", "logViewConfig$delegate", "Lkotlin/Lazy;", "getLogViewConfig", "()Lhj/b;", "logViewConfig", "BaseUI_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public abstract class BaseFragment<T extends a> extends Fragment implements g {
    public static final int $stable = 8;
    private boolean isFirst = true;
    private final Lazy logViewConfig$delegate = LazyKt.b(new a(this));
    private T mViewBinding;
    private n netListener;

    /* access modifiers changed from: private */
    public static final b W(BaseFragment baseFragment) {
        return baseFragment.newLogViewConfig();
    }

    private final void X() {
        if (this.isFirst) {
            this.isFirst = false;
            lazyLoadData();
        }
    }

    private final void Y() {
        m.f34545a.l(this.netListener);
    }

    private final void Z() {
        m.f34545a.m(this.netListener);
    }

    public b getLogViewConfig() {
        return (b) this.logViewConfig$delegate.getValue();
    }

    public final T getMViewBinding() {
        return this.mViewBinding;
    }

    public final n getNetListener() {
        return this.netListener;
    }

    public abstract a getViewBinding(LayoutInflater layoutInflater);

    public void hideLoading() {
    }

    public void initData(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
    }

    public void initListener() {
    }

    public abstract void initView(View view, Bundle bundle);

    public final boolean isFirst() {
        return this.isFirst;
    }

    public abstract void lazyLoadData();

    public void logPause() {
        g.a.b(this);
    }

    public void logResume() {
        g.a.c(this);
    }

    public void newIntent(Intent intent) {
    }

    public b newLogViewConfig() {
        return g.a.a(this);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.isFirst = true;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.h(layoutInflater, "inflater");
        T viewBinding = getViewBinding(layoutInflater);
        this.mViewBinding = viewBinding;
        if (viewBinding != null) {
            return viewBinding.getRoot();
        }
        return null;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.mViewBinding = null;
        Z();
    }

    public void onPause() {
        super.onPause();
        if (!isHidden()) {
            logPause();
        }
    }

    public void onResume() {
        super.onResume();
        logResume();
        X();
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        initView(view, bundle);
        initData(view, bundle);
        initListener();
        Y();
    }

    public final void setFirst(boolean z10) {
        this.isFirst = z10;
    }

    public final void setMViewBinding(T t11) {
        this.mViewBinding = t11;
    }

    public final void setNetListener(n nVar) {
        this.netListener = nVar;
    }

    public void startLoading() {
    }
}
