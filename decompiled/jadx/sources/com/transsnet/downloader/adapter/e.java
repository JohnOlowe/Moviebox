package com.transsnet.downloader.adapter;

import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.moviedetailapi.bean.DubsInfo;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$layout;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00022\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0014¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/transsnet/downloader/adapter/e;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/moviedetailapi/bean/DubsInfo;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "<init>", "()V", "holder", "", "isSelected", "", "D1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Z)V", "item", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/moviedetailapi/bean/DubsInfo;)V", "", "", "payloads", "C1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/moviedetailapi/bean/DubsInfo;Ljava/util/List;)V", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class e extends BaseQuickAdapter {
    public e() {
        super(R$layout.item_download_sel_dialog, (List) null, 2, (DefaultConstructorMarker) null);
    }

    private final void D1(BaseViewHolder baseViewHolder, boolean z10) {
        int i11;
        View view = baseViewHolder.getView(R$id.tv_name_selected);
        int i12 = 8;
        if (z10) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        view.setVisibility(i11);
        View view2 = baseViewHolder.getView(R$id.tv_name);
        if (!z10) {
            i12 = 0;
        }
        view2.setVisibility(i12);
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(BaseViewHolder baseViewHolder, DubsInfo dubsInfo) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(dubsInfo, WebConstants.FIELD_ITEM);
        baseViewHolder.itemView.setSelected(dubsInfo.isSelected());
        TextView textView = (TextView) baseViewHolder.getView(R$id.tv_name);
        String lanName = dubsInfo.getLanName();
        String str = "";
        if (lanName == null) {
            lanName = str;
        }
        textView.setText(lanName);
        TextView textView2 = (TextView) baseViewHolder.getView(R$id.tv_name_selected);
        String lanName2 = dubsInfo.getLanName();
        if (lanName2 != null) {
            str = lanName2;
        }
        textView2.setText(str);
        D1(baseViewHolder, dubsInfo.isSelected());
    }

    /* access modifiers changed from: protected */
    /* renamed from: C1 */
    public void G(BaseViewHolder baseViewHolder, DubsInfo dubsInfo, List<? extends Object> list) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(dubsInfo, WebConstants.FIELD_ITEM);
        Intrinsics.h(list, "payloads");
        super.G(baseViewHolder, dubsInfo, list);
        if (!list.isEmpty()) {
            Object obj = list.get(0);
            if (obj instanceof Boolean) {
                D1(baseViewHolder, ((Boolean) obj).booleanValue());
            }
        }
    }
}
