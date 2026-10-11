package com.transsion.ugcvideodetail.adapter;

import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.gslb.Utils;
import com.transsion.ugcvideodetail.R$layout;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import com.transsion.web.api.WebConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001f\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/transsion/ugcvideodetail/adapter/i;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideoHashTag;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "dataList", "", "isImmVideo", "<init>", "(Ljava/util/List;Z)V", "holder", "item", "", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/ugcvideodetail/api/bean/UGCVideoHashTag;)V", "UGCVideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class i extends BaseQuickAdapter {
    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(List list, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i11 & 2) != 0 ? false : z10);
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(BaseViewHolder baseViewHolder, UGCVideoHashTag uGCVideoHashTag) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(uGCVideoHashTag, WebConstants.FIELD_ITEM);
        View view = baseViewHolder.itemView;
        Intrinsics.f(view, "null cannot be cast to non-null type android.widget.TextView");
        String title = uGCVideoHashTag.getTitle();
        ((TextView) view).setText(Utils.SEPARATOR + title);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i(List<UGCVideoHashTag> list, boolean z10) {
        super(z10 ? R$layout.item_ugc_imm_video_detail_tag : R$layout.item_ugc_video_detail_tag, list);
        Intrinsics.h(list, "dataList");
    }
}
