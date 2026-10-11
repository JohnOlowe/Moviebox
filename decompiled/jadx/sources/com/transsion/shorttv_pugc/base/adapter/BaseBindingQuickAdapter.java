package com.transsion.shorttv_pugc.base.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import g4.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00050\u0004:\u0001#B\u0019\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00028\u00012\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00012\u0006\u0010\u0011\u001a\u00028\u0000H&¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00012\u0006\u0010\u0011\u001a\u00028\u00002\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010\u001f\u001a\u00020\u00122\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\u0006\u0010\u0011\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u001f\u0010 J3\u0010!\u001a\u00020\u00122\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\u0006\u0010\u0011\u001a\u00028\u00002\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0014¢\u0006\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/transsion/shorttv_pugc/base/adapter/BaseBindingQuickAdapter;", "T", "Lg4/a;", "VB", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/shorttv_pugc/base/adapter/BaseBindingQuickAdapter$BindingHolder;", "", "data", "<init>", "(Ljava/util/List;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "parent", "E1", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lg4/a;", "binding", "item", "", "F1", "(Lg4/a;Ljava/lang/Object;)V", "", "", "payloads", "G1", "(Lg4/a;Ljava/lang/Object;Ljava/util/List;)V", "", "viewType", "D1", "(Landroid/view/ViewGroup;I)Lcom/transsion/shorttv_pugc/base/adapter/BaseBindingQuickAdapter$BindingHolder;", "holder", "B1", "(Lcom/transsion/shorttv_pugc/base/adapter/BaseBindingQuickAdapter$BindingHolder;Ljava/lang/Object;)V", "C1", "(Lcom/transsion/shorttv_pugc/base/adapter/BaseBindingQuickAdapter$BindingHolder;Ljava/lang/Object;Ljava/util/List;)V", "BindingHolder", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public abstract class BaseBindingQuickAdapter<T, VB extends a> extends BaseQuickAdapter {

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00028\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00028\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/transsion/shorttv_pugc/base/adapter/BaseBindingQuickAdapter$BindingHolder;", "Lg4/a;", "VB", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "binding", "<init>", "(Lg4/a;)V", "a", "Lg4/a;", "f", "()Lg4/a;", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class BindingHolder<VB extends a> extends BaseViewHolder {

        /* renamed from: a  reason: collision with root package name */
        private final a f65950a;

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public BindingHolder(VB r3) {
            /*
                r2 = this;
                java.lang.String r0 = "binding"
                kotlin.jvm.internal.Intrinsics.h(r3, r0)
                android.view.View r0 = r3.getRoot()
                java.lang.String r1 = "getRoot(...)"
                kotlin.jvm.internal.Intrinsics.g(r0, r1)
                r2.<init>(r0)
                r2.f65950a = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv_pugc.base.adapter.BaseBindingQuickAdapter.BindingHolder.<init>(g4.a):void");
        }

        public final a f() {
            return this.f65950a;
        }
    }

    public BaseBindingQuickAdapter() {
        this((List) null, 1, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(BindingHolder<VB> bindingHolder, T t11) {
        Intrinsics.h(bindingHolder, "holder");
        F1(bindingHolder.f(), t11);
    }

    /* access modifiers changed from: protected */
    /* renamed from: C1 */
    public void G(BindingHolder<VB> bindingHolder, T t11, List<? extends Object> list) {
        Intrinsics.h(bindingHolder, "holder");
        Intrinsics.h(list, "payloads");
        G1(bindingHolder.f(), t11, list);
    }

    /* access modifiers changed from: protected */
    /* renamed from: D1 */
    public BindingHolder<VB> J(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
        Intrinsics.e(from);
        return new BindingHolder<>(E1(from, viewGroup));
    }

    public abstract VB E1(LayoutInflater layoutInflater, ViewGroup viewGroup);

    public abstract void F1(VB vb2, T t11);

    public void G1(VB vb2, T t11, List<? extends Object> list) {
        Intrinsics.h(vb2, "binding");
        Intrinsics.h(list, "payloads");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BaseBindingQuickAdapter(List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : list);
    }

    public BaseBindingQuickAdapter(List<T> list) {
        super(0, list);
    }
}
