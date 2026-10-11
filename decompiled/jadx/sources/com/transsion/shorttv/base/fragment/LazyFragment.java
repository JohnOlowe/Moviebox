package com.transsion.shorttv.base.fragment;

import g4.a;
import kotlin.Metadata;
import nh.m;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0005J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u0006H&¢\u0006\u0004\b\u0010\u0010\u0005R\u0016\u0010\u0013\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0012R\u0016\u0010\u0018\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0012¨\u0006\u0019"}, d2 = {"Lcom/transsion/shorttv/base/fragment/LazyFragment;", "Lg4/a;", "T", "Lcom/transsion/shorttv/base/fragment/PageStatusFragment;", "<init>", "()V", "", "f0", "onResume", "onDestroyView", "", "isVisibleToUser", "setUserVisibleHint", "(Z)V", "hidden", "onHiddenChanged", "lazyLoadData", "i", "Z", "isLoaded", "j", "k", "isCallResume", "l", "isCallUserVisibleHint", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public abstract class LazyFragment<T extends a> extends PageStatusFragment<T> {

    /* renamed from: i  reason: collision with root package name */
    private boolean f64970i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f64971j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f64972k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f64973l;

    private final void f0() {
        if (!this.f64970i && this.f64971j && this.f64972k) {
            this.f64970i = true;
            if (m.f34545a.e()) {
                lazyLoadData();
            }
            String simpleName = getClass().getSimpleName();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("TraditionLazyFragment --> ");
            sb2.append(simpleName);
            sb2.append(" lazyInit:!!!!!!!");
        }
    }

    public abstract void lazyLoadData();

    public void onDestroyView() {
        super.onDestroyView();
        this.f64970i = false;
        this.f64971j = false;
        this.f64973l = false;
        this.f64972k = false;
    }

    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        this.f64971j = !z10;
        f0();
    }

    public void onResume() {
        super.onResume();
        this.f64972k = true;
        if (!this.f64973l) {
            this.f64971j = true ^ isHidden();
        }
        f0();
    }

    public void setUserVisibleHint(boolean z10) {
        super.setUserVisibleHint(z10);
        this.f64971j = z10;
        this.f64973l = true;
        f0();
    }
}
