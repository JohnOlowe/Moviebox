package com.transsion.shorttv.ui.adapter;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment;
import java.util.Iterator;
import java.util.List;
import js.e;
import js.k;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import r6.f;
import r6.i;

@SourceDebugExtension
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001#BC\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0014\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0016\u001a\u00020\u00122\b\b\u0002\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00122\b\b\u0002\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u001f2\u000e\u0010\u001e\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u001dH\u0016¢\u0006\u0004\b \u0010!¨\u0006$"}, d2 = {"Lcom/transsion/shorttv/ui/adapter/g;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "Ljs/k;", "Lr6/i;", "", "dataList", "Lcom/transsion/shorttv/ui/fragment/ShortTvDetailListFragment;", "fragment", "", "videoLoadMore", "", "basePostId", "baseItemType", "fromTrending", "<init>", "(Ljava/util/List;Lcom/transsion/shorttv/ui/fragment/ShortTvDetailListFragment;ZLjava/lang/String;Ljava/lang/String;Z)V", "", "data", "", "position", "N1", "(Ljava/util/List;I)I", "ep", "hasTrailer", "Ljs/e;", "Q1", "(IZ)Ljs/e;", "S1", "(IZ)I", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "baseQuickAdapter", "Lr6/f;", "b", "(Lcom/chad/library/adapter/base/BaseQuickAdapter;)Lr6/f;", "G", "a", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class g extends BaseProviderMultiAdapter<k> implements i {
    public static final a G = new a((DefaultConstructorMarker) null);
    public static final int H = 1;
    public static final int I = 2;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(List list, ShortTvDetailListFragment shortTvDetailListFragment, boolean z10, String str, String str2, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, shortTvDetailListFragment, z10, str, str2, (i11 & 32) != 0 ? false : z11);
    }

    public static /* synthetic */ e R1(g gVar, int i11, boolean z10, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            z10 = false;
        }
        return gVar.Q1(i11, z10);
    }

    public static /* synthetic */ int T1(g gVar, int i11, boolean z10, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            z10 = false;
        }
        return gVar.S1(i11, z10);
    }

    /* access modifiers changed from: protected */
    public int N1(List<? extends k> list, int i11) {
        Intrinsics.h(list, "data");
        if (CollectionsKt.l0(list, i11) instanceof e) {
            return 1;
        }
        return 2;
    }

    public final e Q1(int i11, boolean z10) {
        Object obj;
        k kVar;
        if (getData().size() >= i11) {
            if (z10 || i11 == 0) {
                kVar = (k) CollectionsKt.l0(getData(), i11);
            } else {
                kVar = (k) CollectionsKt.l0(getData(), i11 - 1);
            }
            if (kVar instanceof e) {
                e eVar = (e) kVar;
                if (eVar.c() == i11) {
                    return eVar;
                }
            }
        }
        Iterator it = getData().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            k kVar2 = (k) obj;
            if ((kVar2 instanceof e) && ((e) kVar2).c() == i11) {
                break;
            }
        }
        return (e) obj;
    }

    public final int S1(int i11, boolean z10) {
        if (getData().size() >= i11) {
            if (z10 || i11 == 0) {
                k kVar = (k) CollectionsKt.l0(getData(), i11);
                if ((kVar instanceof e) && ((e) kVar).c() == i11) {
                    return i11;
                }
            } else {
                int i12 = i11 - 1;
                k kVar2 = (k) CollectionsKt.l0(getData(), i12);
                if ((kVar2 instanceof e) && ((e) kVar2).c() == i11) {
                    return i12;
                }
            }
        }
        Iterator<Object> it = getData().iterator();
        int i13 = 0;
        while (it.hasNext()) {
            k kVar3 = (k) it.next();
            if ((kVar3 instanceof e) && ((e) kVar3).c() == i11) {
                return i13;
            }
            i13++;
        }
        return -1;
    }

    public f b(BaseQuickAdapter baseQuickAdapter) {
        Intrinsics.h(baseQuickAdapter, "baseQuickAdapter");
        return new f(baseQuickAdapter);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g(List<k> list, ShortTvDetailListFragment shortTvDetailListFragment, boolean z10, String str, String str2, boolean z11) {
        super(CollectionsKt.U0(list));
        Intrinsics.h(list, "dataList");
        Intrinsics.h(shortTvDetailListFragment, "fragment");
        F1(new j(shortTvDetailListFragment, z10, str, str2, z11));
        F1(new f());
    }
}
