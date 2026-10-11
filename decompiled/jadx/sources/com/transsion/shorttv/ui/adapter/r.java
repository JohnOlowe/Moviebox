package com.transsion.shorttv.ui.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.ui.widget.ShortTvDownloadEpItemView;
import com.transsion.web.api.WebConstants;
import java.util.Iterator;
import java.util.List;
import js.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import zr.b;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00022\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/transsion/shorttv/ui/adapter/r;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Ljs/e;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "<init>", "()V", "item", "holder", "", "E1", "(Ljs/e;Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;)V", "Lcom/transsion/shorttv/bean/Subject;", "subject", "F1", "(Lcom/transsion/shorttv/bean/Subject;)V", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Ljs/e;)V", "", "", "payloads", "C1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Ljs/e;Ljava/util/List;)V", "", "ep", "D1", "(I)V", "F", "I", "selectEp", "G", "Lcom/transsion/shorttv/bean/Subject;", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class r extends BaseQuickAdapter {
    private int F = -1;
    private Subject G;

    public r() {
        super(R$layout.short_tv_item_episode, (List) null, 2, (DefaultConstructorMarker) null);
    }

    private final void E1(e eVar, BaseViewHolder baseViewHolder) {
        boolean z10;
        ShortTvDownloadEpItemView shortTvDownloadEpItemView = (ShortTvDownloadEpItemView) baseViewHolder.getView(R$id.v_ep);
        shortTvDownloadEpItemView.showLockedImg(b.f77580a.c(this.G, eVar.d()));
        if (eVar.c() == this.F) {
            z10 = true;
        } else {
            z10 = false;
        }
        shortTvDownloadEpItemView.showPlayingImg(z10);
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(BaseViewHolder baseViewHolder, e eVar) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(eVar, WebConstants.FIELD_ITEM);
        ShortTvDownloadEpItemView shortTvDownloadEpItemView = (ShortTvDownloadEpItemView) baseViewHolder.getView(R$id.v_ep);
        shortTvDownloadEpItemView.useForEpList();
        shortTvDownloadEpItemView.showIndex(eVar.c());
        E1(eVar, baseViewHolder);
    }

    /* access modifiers changed from: protected */
    /* renamed from: C1 */
    public void G(BaseViewHolder baseViewHolder, e eVar, List<? extends Object> list) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(eVar, WebConstants.FIELD_ITEM);
        Intrinsics.h(list, "payloads");
        super.G(baseViewHolder, eVar, list);
        if (!list.isEmpty() && (list.get(0) instanceof e)) {
            E1(eVar, baseViewHolder);
        }
    }

    public final void D1(int i11) {
        int i12;
        if (i11 != this.F) {
            Iterator<Object> it = getData().iterator();
            int i13 = 0;
            int i14 = 0;
            while (true) {
                i12 = -1;
                if (!it.hasNext()) {
                    i14 = -1;
                    break;
                } else if (((e) it.next()).c() == this.F) {
                    break;
                } else {
                    i14++;
                }
            }
            this.F = i11;
            if (i14 >= 0) {
                notifyItemChanged(i14, (e) getData().get(i14));
            }
            Iterator<Object> it2 = getData().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                } else if (((e) it2.next()).c() == i11) {
                    i12 = i13;
                    break;
                } else {
                    i13++;
                }
            }
            if (i12 >= 0) {
                notifyItemChanged(i12, (e) getData().get(i12));
            }
        }
    }

    public final void F1(Subject subject) {
        this.G = subject;
        notifyDataSetChanged();
    }
}
