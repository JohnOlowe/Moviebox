package com.transsion.moviedetail.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.widget.R$string;
import com.transsion.baseui.util.c;
import com.transsion.moviedetailapi.bean.ResourcesSeason;
import dk.a;
import ig.d;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nh.m;
import uh.b;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0014\u001a\u00020\f2\u000e\u0010\u0010\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000f2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u001a\u001a\u00020\f2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001e\u001a\u00020\f2\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\f0\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020\f2\u0006\u0010 \u001a\u00020\t¢\u0006\u0004\b!\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%R*\u0010(\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\f\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010'R\u0016\u0010+\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/transsion/moviedetail/view/DetailSeasonTabView;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "res", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "b", "()V", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "adapter", "position", "", "isClick", "d", "(Lcom/chad/library/adapter/base/BaseQuickAdapter;IZ)V", "", "Lcom/transsion/moviedetailapi/bean/ResourcesSeason;", "list", "subjectType", "setContentData", "(Ljava/util/List;Ljava/lang/Integer;)V", "Lkotlin/Function2;", "listener", "setItemClickListener", "(Lkotlin/jvm/functions/Function2;)V", "season", "selectSeason", "(I)V", "Lcom/transsion/moviedetail/view/u;", "a", "Lcom/transsion/moviedetail/view/u;", "resolutionTabAdapter", "Lkotlin/jvm/functions/Function2;", "itemClickListener", "c", "I", "curPosition", "MovieDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class DetailSeasonTabView extends RecyclerView {

    /* renamed from: a  reason: collision with root package name */
    private u f56276a;

    /* renamed from: b  reason: collision with root package name */
    private Function2 f56277b;

    /* renamed from: c  reason: collision with root package name */
    private int f56278c;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public DetailSeasonTabView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    private final void b() {
        u uVar = new u();
        uVar.w1(new a(this));
        this.f56276a = uVar;
        setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        addItemDecoration(new d(a.b(12)));
        setAdapter(this.f56276a);
    }

    /* access modifiers changed from: private */
    public static final void c(DetailSeasonTabView detailSeasonTabView, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (c.f52699a.a(999001, 500) || i11 == detailSeasonTabView.f56278c) {
            return;
        }
        if (!m.f34545a.e()) {
            b.f35468a.d(R$string.no_network_tips);
            return;
        }
        detailSeasonTabView.d(baseQuickAdapter, i11, true);
        detailSeasonTabView.smoothScrollToPosition(i11);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: com.transsion.moviedetailapi.bean.ResourcesSeason} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void d(com.chad.library.adapter.base.BaseQuickAdapter r4, int r5, boolean r6) {
        /*
            r3 = this;
            r0 = 0
            int r1 = r3.f56278c     // Catch:{ all -> 0x000e }
            java.lang.Object r1 = r4.getItem(r1)     // Catch:{ all -> 0x000e }
            boolean r2 = r1 instanceof com.transsion.moviedetailapi.bean.ResourcesSeason     // Catch:{ all -> 0x000e }
            if (r2 == 0) goto L_0x0010
            com.transsion.moviedetailapi.bean.ResourcesSeason r1 = (com.transsion.moviedetailapi.bean.ResourcesSeason) r1     // Catch:{ all -> 0x000e }
            goto L_0x0011
        L_0x000e:
            r1 = move-exception
            goto L_0x001f
        L_0x0010:
            r1 = r0
        L_0x0011:
            if (r1 == 0) goto L_0x0017
            r2 = 0
            r1.setSelected(r2)     // Catch:{ all -> 0x000e }
        L_0x0017:
            int r1 = r3.f56278c     // Catch:{ all -> 0x000e }
            java.lang.Boolean r2 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x000e }
            r4.notifyItemChanged(r1, r2)     // Catch:{ all -> 0x000e }
            goto L_0x0022
        L_0x001f:
            r1.printStackTrace()
        L_0x0022:
            java.lang.Object r1 = r4.getItem(r5)
            boolean r2 = r1 instanceof com.transsion.moviedetailapi.bean.ResourcesSeason
            if (r2 == 0) goto L_0x002d
            r0 = r1
            com.transsion.moviedetailapi.bean.ResourcesSeason r0 = (com.transsion.moviedetailapi.bean.ResourcesSeason) r0
        L_0x002d:
            if (r0 == 0) goto L_0x0033
            r1 = 1
            r0.setSelected(r1)
        L_0x0033:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r4.notifyItemChanged(r5, r1)
            if (r0 == 0) goto L_0x0049
            r3.f56278c = r5
            if (r6 == 0) goto L_0x0049
            kotlin.jvm.functions.Function2 r4 = r3.f56277b
            if (r4 == 0) goto L_0x0049
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r4.invoke(r5, r0)
        L_0x0049:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.moviedetail.view.DetailSeasonTabView.d(com.chad.library.adapter.base.BaseQuickAdapter, int, boolean):void");
    }

    public final void selectSeason(int i11) {
        u uVar;
        List<Object> data;
        u uVar2 = this.f56276a;
        if (uVar2 != null) {
            int i12 = -1;
            if (uVar2 != null && (data = uVar2.getData()) != null) {
                Iterator<Object> it = data.iterator();
                int i13 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (((ResourcesSeason) it.next()).getSe() == i11) {
                        i12 = i13;
                        break;
                    } else {
                        i13++;
                    }
                }
            }
            if (i12 >= 0 && (uVar = this.f56276a) != null) {
                d(uVar, i12, false);
            }
        }
    }

    public final void setContentData(List<ResourcesSeason> list, Integer num) {
        Unit unit;
        Intrinsics.h(list, "list");
        this.f56278c = 0;
        Iterator it = list.iterator();
        if (it.hasNext()) {
            ((ResourcesSeason) it.next()).setSelected(true);
            unit = Unit.f74408a;
        } else {
            unit = null;
        }
        if (unit != null) {
            u uVar = this.f56276a;
            if (uVar != null) {
                uVar.E1(num);
            }
            u uVar2 = this.f56276a;
            if (uVar2 != null) {
                uVar2.n1(list);
                return;
            }
            return;
        }
        throw new NoSuchElementException("No element of the collection was transformed to a non-null value.");
    }

    public final void setItemClickListener(Function2<? super Integer, ? super ResourcesSeason, Unit> function2) {
        Intrinsics.h(function2, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f56277b = function2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public DetailSeasonTabView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DetailSeasonTabView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f56278c = -1;
        b();
    }
}
