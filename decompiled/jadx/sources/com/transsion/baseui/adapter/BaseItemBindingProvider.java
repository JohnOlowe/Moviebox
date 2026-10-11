package com.transsion.baseui.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import g4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public abstract class BaseItemBindingProvider extends BaseItemProvider {

    /* renamed from: f  reason: collision with root package name */
    public static final int f52606f = 8;

    /* renamed from: e  reason: collision with root package name */
    private final int f52607e;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00028\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00028\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/transsion/baseui/adapter/BaseItemBindingProvider$BindingViewHolder;", "Lg4/a;", "VB", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "binding", "<init>", "(Lg4/a;)V", "a", "Lg4/a;", "f", "()Lg4/a;", "BaseUI_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class BindingViewHolder<VB extends a> extends BaseViewHolder {

        /* renamed from: a  reason: collision with root package name */
        private final a f52608a;

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public BindingViewHolder(VB r3) {
            /*
                r2 = this;
                java.lang.String r0 = "binding"
                kotlin.jvm.internal.Intrinsics.h(r3, r0)
                android.view.View r0 = r3.getRoot()
                java.lang.String r1 = "getRoot(...)"
                kotlin.jvm.internal.Intrinsics.g(r0, r1)
                r2.<init>(r0)
                r2.f52608a = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.baseui.adapter.BaseItemBindingProvider.BindingViewHolder.<init>(g4.a):void");
        }

        public final a f() {
            return this.f52608a;
        }
    }

    public void b(BaseViewHolder baseViewHolder, Object obj) {
        Intrinsics.h(baseViewHolder, "helper");
        y(((BindingViewHolder) baseViewHolder).f(), baseViewHolder, obj);
    }

    public final int m() {
        return this.f52607e;
    }

    public BaseViewHolder r(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
        Intrinsics.e(from);
        return new BindingViewHolder(z(from, viewGroup));
    }

    public abstract void y(a aVar, BaseViewHolder baseViewHolder, Object obj);

    public abstract a z(LayoutInflater layoutInflater, ViewGroup viewGroup);
}
