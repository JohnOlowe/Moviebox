package com.transsnet.downloader.adapter;

import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.adapter.u0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import n6.a;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/transsnet/downloader/adapter/DownloadAllEpBtnHolder;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lcom/transsnet/downloader/adapter/u0;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "", "position", "Ln6/a;", "item", "", "c", "(ILn6/a;)V", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class DownloadAllEpBtnHolder extends BaseViewHolder implements u0 {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DownloadAllEpBtnHolder(View view) {
        super(view);
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
    }

    public void a(u0.b bVar) {
        u0.a.b(this, bVar);
    }

    public void b(int i11, a aVar) {
        u0.a.a(this, i11, aVar);
    }

    public void c(int i11, a aVar) {
        if (aVar instanceof DownloadBean) {
            ((TextView) getView(R$id.tv_all_episodes)).setText(((DownloadBean) aVar).getName());
        }
    }
}
