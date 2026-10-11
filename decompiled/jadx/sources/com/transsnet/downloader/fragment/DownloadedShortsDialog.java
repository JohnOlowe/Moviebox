package com.transsnet.downloader.fragment;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.core.os.d;
import bg.c;
import com.blankj.utilcode.util.a0;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$layout;
import hj.i;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import oh.h;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0003R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/transsnet/downloader/fragment/DownloadedShortsDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "", "r0", "", "b0", "()Z", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "onResume", "onPause", "Landroid/os/Handler;", "c", "Landroid/os/Handler;", "handler", "Ljava/lang/Runnable;", "d", "Ljava/lang/Runnable;", "dismissRunnable", "e", "a", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class DownloadedShortsDialog extends BaseDialog {

    /* renamed from: e  reason: collision with root package name */
    public static final a f71112e = new a((DefaultConstructorMarker) null);

    /* renamed from: c  reason: collision with root package name */
    private final Handler f71113c = new Handler(Looper.getMainLooper());

    /* renamed from: d  reason: collision with root package name */
    private final Runnable f71114d = new n5(this);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DownloadedShortsDialog a(String str) {
            DownloadedShortsDialog downloadedShortsDialog = new DownloadedShortsDialog();
            downloadedShortsDialog.setArguments(d.b(TuplesKt.a("extra_target_resource_id", str)));
            return downloadedShortsDialog;
        }

        private a() {
        }
    }

    public DownloadedShortsDialog() {
        super(R$layout.dialog_download_shorts_downloaded);
    }

    /* access modifiers changed from: private */
    public static final void p0(DownloadedShortsDialog downloadedShortsDialog) {
        try {
            if (downloadedShortsDialog.isAdded() && downloadedShortsDialog.isResumed()) {
                downloadedShortsDialog.dismissAllowingStateLoss();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* access modifiers changed from: private */
    public static final void q0(DownloadedShortsDialog downloadedShortsDialog, View view) {
        String str;
        downloadedShortsDialog.r0();
        Bundle arguments = downloadedShortsDialog.getArguments();
        if (arguments != null) {
            str = arguments.getString("extra_target_resource_id");
        } else {
            str = null;
        }
        Navigator.x(TheRouter.c("/download/panel_activity").F("extra_page_index", 0).K("extra_target_resource_id", str), downloadedShortsDialog.getContext(), (c) null, 2, (Object) null);
        downloadedShortsDialog.dismissAllowingStateLoss();
    }

    private final void r0() {
        HashMap hashMap = new HashMap();
        hashMap.put("dialog_name", "short_download_view");
        hashMap.put("module_name", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        i.f61672a.p("", hashMap);
    }

    public boolean b0() {
        return true;
    }

    public void onPause() {
        super.onPause();
        this.f71113c.removeCallbacks(this.f71114d);
    }

    public void onResume() {
        super.onResume();
        this.f71113c.removeCallbacks(this.f71114d);
        this.f71113c.postDelayed(this.f71114d, 5000);
    }

    public void onStart() {
        Window window;
        float f11;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            boolean z10 = false;
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.clearFlags(2);
            window.addFlags(8);
            window.addFlags(32);
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 49;
            DisplayMetrics displayMetrics = new DisplayMetrics();
            Object systemService = requireContext().getSystemService("window");
            Intrinsics.f(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
            attributes.width = a0.a(336.0f);
            attributes.height = -2;
            if (getResources().getConfiguration().orientation == 2) {
                z10 = true;
            }
            h hVar = h.f34729a;
            Context requireContext = requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            if (z10) {
                f11 = 24.0f;
            } else {
                f11 = 10.0f;
            }
            attributes.y = hVar.a(requireContext, f11);
            window.setAttributes(attributes);
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        TextView textView = (TextView) view.findViewById(R$id.btn_view);
        if (textView != null) {
            textView.setOnClickListener(new o5(this));
        }
    }
}
