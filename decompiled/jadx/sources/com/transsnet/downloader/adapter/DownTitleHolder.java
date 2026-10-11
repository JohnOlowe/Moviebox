package com.transsnet.downloader.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.tn.lib.widget.TnTextView;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.commercializationapi.IInterceptReportApi;
import com.transsion.memberapi.IMemberApi;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.adapter.u0;
import com.transsnet.downloader.dialog.DownloadTaskControlManagerDialog;
import com.transsnet.downloader.fragment.DownloadPanelFragment;
import com.transsnet.downloader.util.d;
import com.transsnet.downloader.viewmodel.DownloadListManager;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import n6.a;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/transsnet/downloader/adapter/DownTitleHolder;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lcom/transsnet/downloader/adapter/u0;", "Landroid/view/View;", "view", "Lcom/transsnet/downloader/fragment/DownloadPanelFragment;", "fragment", "<init>", "(Landroid/view/View;Lcom/transsnet/downloader/fragment/DownloadPanelFragment;)V", "", "position", "Ln6/a;", "item", "", "c", "(ILn6/a;)V", "a", "Lcom/transsnet/downloader/fragment/DownloadPanelFragment;", "getFragment", "()Lcom/transsnet/downloader/fragment/DownloadPanelFragment;", "setFragment", "(Lcom/transsnet/downloader/fragment/DownloadPanelFragment;)V", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class DownTitleHolder extends BaseViewHolder implements u0 {

    /* renamed from: a  reason: collision with root package name */
    private DownloadPanelFragment f70522a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DownTitleHolder(View view, DownloadPanelFragment downloadPanelFragment) {
        super(view);
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Intrinsics.h(downloadPanelFragment, "fragment");
        this.f70522a = downloadPanelFragment;
    }

    /* access modifiers changed from: private */
    public static final CharSequence h(DownTitleHolder downTitleHolder, int i11, a aVar) {
        String string = downTitleHolder.itemView.getResources().getString(i11);
        StringCompanionObject stringCompanionObject = StringCompanionObject.f74635a;
        String string2 = downTitleHolder.itemView.getContext().getString(R$string.str_count);
        Intrinsics.g(string2, "getString(...)");
        String format = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(((DownloadBean) aVar).getCount())}, 1));
        Intrinsics.g(format, "format(...)");
        return string + " " + format;
    }

    /* access modifiers changed from: private */
    public static final void i(boolean z10, boolean z11, View view) {
        new DownloadTaskControlManagerDialog(z10, z11).k0(com.blankj.utilcode.util.a.b(), "DownloadTaskControlManagerDialog");
        IInterceptReportApi iInterceptReportApi = (IInterceptReportApi) TheRouter.d(IInterceptReportApi.class, new Object[0]);
        if (iInterceptReportApi != null) {
            iInterceptReportApi.b();
        }
    }

    public void a(u0.b bVar) {
        u0.a.b(this, bVar);
    }

    public void b(int i11, a aVar) {
        u0.a.a(this, i11, aVar);
    }

    public void c(int i11, a aVar) {
        int i12;
        int i13;
        boolean z10;
        int i14;
        if (aVar instanceof DownloadBean) {
            TnTextView tnTextView = (TnTextView) getView(R$id.tvTitle);
            View view = getView(R$id.vTopSpace);
            DownloadBean downloadBean = (DownloadBean) aVar;
            float f11 = 12.0f;
            if (downloadBean.isMore()) {
                i13 = a0.a(12.0f);
                i12 = R$string.str_downloading_title;
            } else {
                List list = (List) DownloadListManager.f2287m.a().G().f();
                if (list != null) {
                    i14 = list.size();
                } else {
                    i14 = 0;
                }
                if (i14 > 0) {
                    f11 = 8.0f;
                }
                i13 = a0.a(f11);
                i12 = R$string.str_downloaded_title;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = i13;
            view.setLayoutParams(layoutParams);
            if (downloadBean.getCount() > 0) {
                tnTextView.setTextAction(new c(this, i12, aVar));
            }
            TextView textView = (TextView) getView(R$id.tvManager);
            d dVar = d.f71896a;
            Context context = textView.getContext();
            Intrinsics.g(context, "getContext(...)");
            boolean j11 = dVar.j(context);
            IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
            if (iMemberApi != null) {
                z10 = iMemberApi.B();
            } else {
                z10 = false;
            }
            if (!z10 && j11) {
                textView.setVisibility(8);
            } else if (i11 == 0) {
                textView.setVisibility(0);
                textView.setOnClickListener(new d(j11, z10));
            } else {
                textView.setVisibility(8);
            }
        }
    }
}
