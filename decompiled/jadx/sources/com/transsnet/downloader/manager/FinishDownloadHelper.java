package com.transsnet.downloader.manager;

import android.app.Activity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.therouter.TheRouter;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.report.launch.b;
import com.transsion.fissionapi.IFissionProvider;
import com.transsnet.downloader.fragment.DownloadedShortsDialog;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lj.a;
import zg.c;

/* compiled from: source */
public final class FinishDownloadHelper extends a {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final String f2244a = "FinishDownloadHelper";

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f2245b = LazyKt.b(new v());

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f2246c = LazyKt.b(new w());

    /* access modifiers changed from: private */
    public static final IFissionProvider l() {
        return (IFissionProvider) TheRouter.d(IFissionProvider.class, new Object[0]);
    }

    private final IFissionProvider m() {
        return (IFissionProvider) this.f2246c.getValue();
    }

    /* access modifiers changed from: private */
    public final qy.a n() {
        return (qy.a) this.f2245b.getValue();
    }

    /* access modifiers changed from: private */
    public static final qy.a o() {
        return (qy.a) c.f2522e.a().h(qy.a.class);
    }

    private final void p(DownloadBean downloadBean) {
        String resourceId = downloadBean.getResourceId();
        if (resourceId == null && (resourceId = downloadBean.getPostId()) == null) {
            resourceId = downloadBean.getUrl();
        }
        if (resourceId != null && resourceId.length() != 0) {
            String str = "SHORTS_DIALOG_SHOWN_" + resourceId;
            b bVar = b.f1681a;
            if (!bVar.b().getBoolean(str, false)) {
                Activity b11 = com.blankj.utilcode.util.a.b();
                if (com.blankj.utilcode.util.c.l() && (b11 instanceof FragmentActivity)) {
                    FragmentActivity fragmentActivity = (FragmentActivity) b11;
                    if (!fragmentActivity.isFinishing() && !fragmentActivity.isDestroyed()) {
                        try {
                            FragmentManager supportFragmentManager = ((FragmentActivity) b11).getSupportFragmentManager();
                            Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
                            Fragment k02 = supportFragmentManager.k0("DownloadedShortsDialog");
                            if (k02 instanceof DialogFragment) {
                                ((DialogFragment) k02).dismissAllowingStateLoss();
                            }
                            DownloadedShortsDialog.f71112e.a(resourceId).k0(b11, "DownloadedShortsDialog");
                            com.transsion.baselib.helper.a.f52514a.c("", "short_download_view");
                            bVar.b().putBoolean(str, true);
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                    }
                }
            }
        }
    }

    public void e(DownloadBean downloadBean, String str) {
        Intrinsics.h(downloadBean, "bean");
        super.e(downloadBean, str);
        IFissionProvider m11 = m();
        if (m11 != null && m11.enable()) {
            t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new FinishDownloadHelper$onDownloadSuccess$1(downloadBean, this, (Continuation<? super FinishDownloadHelper$onDownloadSuccess$1>) null), 3, (Object) null);
        }
        if (downloadBean.isShorts()) {
            p(downloadBean);
        }
    }
}
