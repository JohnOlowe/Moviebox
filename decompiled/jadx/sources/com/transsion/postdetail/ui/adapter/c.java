package com.transsion.postdetail.ui.adapter;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$layout;
import com.transsion.web.api.WebConstants;
import dk.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import oh.b;
import r6.f;
import r6.h;
import r6.i;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u001f\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0016\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00022\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001c¨\u0006 "}, d2 = {"Lcom/transsion/postdetail/ui/adapter/c;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/baselib/db/download/DownloadBean;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lr6/i;", "", "dataList", "", "isSeriesDialog", "<init>", "(Ljava/util/List;Z)V", "holder", "isPlaying", "", "D1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Z)V", "item", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/baselib/db/download/DownloadBean;)V", "", "", "payloads", "C1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/baselib/db/download/DownloadBean;Ljava/util/List;)V", "F", "Z", "", "G", "I", "screenWidth", "H", "dp8", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class c extends BaseQuickAdapter implements i {
    private final boolean F;
    private final int G;
    private final int H;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(List list, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i11 & 2) != 0 ? false : z10);
    }

    private final void D1(BaseViewHolder baseViewHolder, boolean z10) {
        int i11;
        int i12;
        int i13;
        View view = baseViewHolder.getView(R$id.tv_title_selected);
        int i14 = 8;
        if (z10) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        view.setVisibility(i11);
        View view2 = baseViewHolder.getView(R$id.tv_size_selected);
        if (z10) {
            i12 = 0;
        } else {
            i12 = 8;
        }
        view2.setVisibility(i12);
        View view3 = baseViewHolder.getView(R$id.tv_title);
        if (!z10) {
            i13 = 0;
        } else {
            i13 = 8;
        }
        view3.setVisibility(i13);
        View view4 = baseViewHolder.getView(R$id.tv_size);
        if (!z10) {
            i14 = 0;
        }
        view4.setVisibility(i14);
        baseViewHolder.itemView.setSelected(z10);
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(BaseViewHolder baseViewHolder, DownloadBean downloadBean) {
        String str;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(downloadBean, WebConstants.FIELD_ITEM);
        if (!this.F) {
            ViewGroup.LayoutParams layoutParams = baseViewHolder.itemView.getLayoutParams();
            int i11 = this.G;
            int i12 = this.H;
            layoutParams.width = ((i11 - (i12 * 6)) / 3) - i12;
        }
        if (TextUtils.isEmpty(downloadBean.getSizeFormat())) {
            Long size = downloadBean.getSize();
            if (size != null) {
                str = b.a(size.longValue(), 1);
            } else {
                str = null;
            }
        } else {
            str = downloadBean.getSizeFormat();
        }
        ((TextView) baseViewHolder.getView(R$id.tv_size)).setText(str);
        ((TextView) baseViewHolder.getView(R$id.tv_size_selected)).setText(str);
        ((TextView) baseViewHolder.getView(R$id.tv_title)).setText(downloadBean.getEpName());
        ((TextView) baseViewHolder.getView(R$id.tv_title_selected)).setText(downloadBean.getEpName());
        D1(baseViewHolder, downloadBean.isVideoPlaying());
    }

    /* access modifiers changed from: protected */
    /* renamed from: C1 */
    public void G(BaseViewHolder baseViewHolder, DownloadBean downloadBean, List<? extends Object> list) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(downloadBean, WebConstants.FIELD_ITEM);
        Intrinsics.h(list, "payloads");
        super.G(baseViewHolder, downloadBean, list);
        Object obj = list.get(list.size() - 1);
        if (obj instanceof Boolean) {
            D1(baseViewHolder, ((Boolean) obj).booleanValue());
        }
    }

    public /* bridge */ /* synthetic */ f b(BaseQuickAdapter baseQuickAdapter) {
        return h.a(this, baseQuickAdapter);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(List<DownloadBean> list, boolean z10) {
        super(R$layout.item_local_video_middle_ep, list);
        Intrinsics.h(list, "dataList");
        this.F = z10;
        this.G = y.e();
        this.H = a.b(8);
    }
}
