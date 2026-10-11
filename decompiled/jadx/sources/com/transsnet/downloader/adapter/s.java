package com.transsnet.downloader.adapter;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.bean.SeasonListBean;
import java.util.List;
import jn.f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00022\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/transsnet/downloader/adapter/s;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsnet/downloader/bean/SeasonListBean;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "subjectType", "<init>", "(Ljava/lang/Integer;)V", "holder", "", "isSelected", "", "D1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Z)V", "item", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsnet/downloader/bean/SeasonListBean;)V", "", "", "payloads", "C1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsnet/downloader/bean/SeasonListBean;Ljava/util/List;)V", "F", "Ljava/lang/Integer;", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class s extends BaseQuickAdapter {
    private final Integer F;

    public s(Integer num) {
        super(R$layout.item_download_sel_dialog, (List) null, 2, (DefaultConstructorMarker) null);
        this.F = num;
    }

    private final void D1(BaseViewHolder baseViewHolder, boolean z10) {
        int i11;
        baseViewHolder.itemView.setSelected(z10);
        View view = baseViewHolder.getView(R$id.tv_name);
        int i12 = 8;
        if (!z10) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        view.setVisibility(i11);
        View view2 = baseViewHolder.getView(R$id.tv_name_selected);
        if (z10) {
            i12 = 0;
        }
        view2.setVisibility(i12);
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(BaseViewHolder baseViewHolder, SeasonListBean seasonListBean) {
        String str;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(seasonListBean, WebConstants.FIELD_ITEM);
        D1(baseViewHolder, seasonListBean.isSelected());
        Integer num = this.F;
        int value = SubjectType.EDUCATION.getValue();
        if (num != null && num.intValue() == value) {
            str = getContext().getString(R$string.download_video_detail_unit_index, new Object[]{f.a(seasonListBean.getSeason())});
            Intrinsics.e(str);
        } else {
            str = getContext().getString(R$string.download_video_detail_season_index, new Object[]{f.a(seasonListBean.getSeason())});
            Intrinsics.e(str);
        }
        baseViewHolder.setText(R$id.tv_name, (CharSequence) str);
        baseViewHolder.setText(R$id.tv_name_selected, (CharSequence) str);
    }

    /* access modifiers changed from: protected */
    /* renamed from: C1 */
    public void G(BaseViewHolder baseViewHolder, SeasonListBean seasonListBean, List<? extends Object> list) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(seasonListBean, WebConstants.FIELD_ITEM);
        Intrinsics.h(list, "payloads");
        super.G(baseViewHolder, seasonListBean, list);
        if (!list.isEmpty()) {
            Object obj = list.get(list.size() - 1);
            if (obj instanceof Boolean) {
                D1(baseViewHolder, ((Boolean) obj).booleanValue());
            }
        }
    }
}
