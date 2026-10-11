package com.transsion.shorttv_pugc.utils;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.web.api.WebConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/transsion/shorttv_pugc/utils/i;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/shorttv_pugc/utils/ShortTvVideoCtrBean;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "dataList", "<init>", "(Ljava/util/List;)V", "holder", "", "isSelected", "", "C1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Z)V", "item", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/shorttv_pugc/utils/ShortTvVideoCtrBean;)V", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class i extends BaseQuickAdapter {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i(List<ShortTvVideoCtrBean> list) {
        super(R$layout.pugc_short_tv_item_video_pop, list);
        Intrinsics.h(list, "dataList");
    }

    private final void C1(BaseViewHolder baseViewHolder, boolean z10) {
        int i11;
        baseViewHolder.itemView.setSelected(z10);
        View view = baseViewHolder.getView(R$id.tvName);
        int i12 = 8;
        if (!z10) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        view.setVisibility(i11);
        View view2 = baseViewHolder.getView(R$id.tvNameSelected);
        if (z10) {
            i12 = 0;
        }
        view2.setVisibility(i12);
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(BaseViewHolder baseViewHolder, ShortTvVideoCtrBean shortTvVideoCtrBean) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(shortTvVideoCtrBean, WebConstants.FIELD_ITEM);
        C1(baseViewHolder, shortTvVideoCtrBean.isSelect());
        int i11 = R$id.tvName;
        String name = shortTvVideoCtrBean.getName();
        String str = "";
        if (name == null) {
            name = str;
        }
        baseViewHolder.setText(i11, (CharSequence) name);
        int i12 = R$id.tvNameSelected;
        String name2 = shortTvVideoCtrBean.getName();
        if (name2 != null) {
            str = name2;
        }
        baseViewHolder.setText(i12, (CharSequence) str);
    }
}
