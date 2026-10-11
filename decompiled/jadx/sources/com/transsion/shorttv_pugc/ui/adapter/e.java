package com.transsion.shorttv_pugc.ui.adapter;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.shorttv_pugc.ShorttvModel;
import com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import r6.f;
import r6.g;
import r6.i;
import r6.l;

@SourceDebugExtension
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 %2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001&BC\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0015\u001a\u00020\u00132\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0017\u001a\u00020\u00132\b\b\u0002\u0010\u0018\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00132\b\b\u0002\u0010\u0018\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u001f2\u000e\u0010\u001e\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u001dH\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00020\"2\u000e\u0010\u001e\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u001dH\u0016¢\u0006\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/transsion/shorttv_pugc/ui/adapter/e;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideo;", "Lr6/i;", "Lr6/l;", "", "dataList", "Lcom/transsion/shorttv_pugc/ui/fragment/ShortTvDetailListFragment;", "fragment", "", "videoLoadMore", "", "basePostId", "baseItemType", "fromTrending", "<init>", "(Ljava/util/List;Lcom/transsion/shorttv_pugc/ui/fragment/ShortTvDetailListFragment;ZLjava/lang/String;Ljava/lang/String;Z)V", "", "data", "", "position", "N1", "(Ljava/util/List;I)I", "ep", "hasTrailer", "Q1", "(IZ)Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideo;", "S1", "(IZ)I", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "baseQuickAdapter", "Lr6/f;", "b", "(Lcom/chad/library/adapter/base/BaseQuickAdapter;)Lr6/f;", "Lr6/g;", "f", "(Lcom/chad/library/adapter/base/BaseQuickAdapter;)Lr6/g;", "G", "a", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class e extends BaseProviderMultiAdapter<ShorttvModel.UGCVideo> implements i, l {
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
    public /* synthetic */ e(List list, ShortTvDetailListFragment shortTvDetailListFragment, boolean z10, String str, String str2, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, shortTvDetailListFragment, z10, str, str2, (i11 & 32) != 0 ? false : z11);
    }

    public static /* synthetic */ ShorttvModel.UGCVideo R1(e eVar, int i11, boolean z10, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            z10 = false;
        }
        return eVar.Q1(i11, z10);
    }

    public static /* synthetic */ int T1(e eVar, int i11, boolean z10, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            z10 = false;
        }
        return eVar.S1(i11, z10);
    }

    /* access modifiers changed from: protected */
    public int N1(List<ShorttvModel.UGCVideo> list, int i11) {
        Intrinsics.h(list, "data");
        return 1;
    }

    public final ShorttvModel.UGCVideo Q1(int i11, boolean z10) {
        Object obj;
        ShorttvModel.UGCVideo uGCVideo;
        if (getData().size() >= i11) {
            if (z10 || i11 == 0) {
                uGCVideo = (ShorttvModel.UGCVideo) CollectionsKt.l0(getData(), i11);
            } else {
                uGCVideo = (ShorttvModel.UGCVideo) CollectionsKt.l0(getData(), i11 - 1);
            }
            if (uGCVideo != null && uGCVideo.getEp() == i11) {
                return uGCVideo;
            }
        }
        Iterator it = getData().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((ShorttvModel.UGCVideo) obj).getEp() == i11) {
                break;
            }
        }
        return (ShorttvModel.UGCVideo) obj;
    }

    public final int S1(int i11, boolean z10) {
        if (getData().size() >= i11) {
            if (z10 || i11 == 0) {
                ShorttvModel.UGCVideo uGCVideo = (ShorttvModel.UGCVideo) CollectionsKt.l0(getData(), i11);
                if (uGCVideo != null && uGCVideo.getEp() == i11) {
                    return i11;
                }
            } else {
                int i12 = i11 - 1;
                ShorttvModel.UGCVideo uGCVideo2 = (ShorttvModel.UGCVideo) CollectionsKt.l0(getData(), i12);
                if (uGCVideo2 != null && uGCVideo2.getEp() == i11) {
                    return i12;
                }
            }
        }
        Iterator<Object> it = getData().iterator();
        int i13 = 0;
        while (it.hasNext()) {
            if (((ShorttvModel.UGCVideo) it.next()).getEp() == i11) {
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

    public g f(BaseQuickAdapter baseQuickAdapter) {
        Intrinsics.h(baseQuickAdapter, "baseQuickAdapter");
        return new g(baseQuickAdapter);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e(List<ShorttvModel.UGCVideo> list, ShortTvDetailListFragment shortTvDetailListFragment, boolean z10, String str, String str2, boolean z11) {
        super(CollectionsKt.U0(list));
        Intrinsics.h(list, "dataList");
        Intrinsics.h(shortTvDetailListFragment, "fragment");
        F1(new g(shortTvDetailListFragment, z10, str, str2, z11));
    }
}
