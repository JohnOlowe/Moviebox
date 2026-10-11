/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.manager;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.blankj.utilcode.util.c;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.report.launch.b;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.fissionapi.IFissionProvider;
import com.transsnet.downloader.fragment.DownloadedShortsDialog;
import com.transsnet.downloader.fragment.DownloadedShortsDialog$a;
import com.transsnet.downloader.manager.FinishDownloadHelper$onDownloadSuccess$1;
import com.transsnet.downloader.manager.v;
import com.transsnet.downloader.manager.w;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import qy.a;

public final class FinishDownloadHelper
extends lj.a {
    private final String a;
    private final Lazy b;
    private final Lazy c;

    public FinishDownloadHelper() {
        this.a = "FinishDownloadHelper";
        Object object = new v();
        this.b = object = LazyKt.b((Function0)object);
        object = new w();
        this.c = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ IFissionProvider h() {
        return FinishDownloadHelper.l();
    }

    public static /* synthetic */ a i() {
        return FinishDownloadHelper.o();
    }

    public static final /* synthetic */ a j(FinishDownloadHelper finishDownloadHelper) {
        return finishDownloadHelper.n();
    }

    public static final /* synthetic */ String k(FinishDownloadHelper finishDownloadHelper) {
        return finishDownloadHelper.a;
    }

    private static final IFissionProvider l() {
        Object[] objectArray = new Object[]{};
        return (IFissionProvider)TheRouter.d(IFissionProvider.class, objectArray);
    }

    private final IFissionProvider m() {
        return (IFissionProvider)this.c.getValue();
    }

    private final a n() {
        return (a)this.b.getValue();
    }

    private static final a o() {
        return (a)zg.c.e.a().h(a.class);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void p(DownloadBean object) {
        Exception exception2;
        block7: {
            String string2;
            Object object2 = ((DownloadBean)object).getResourceId();
            if (object2 == null && (object2 = ((DownloadBean)object).getPostId()) == null) {
                object2 = ((DownloadBean)object).getUrl();
            }
            if (object2 == null) return;
            int n8 = object2.length();
            if (n8 == 0) {
                return;
            }
            object = new StringBuilder();
            ((StringBuilder)object).append("SHORTS_DIALOG_SHOWN_");
            ((StringBuilder)object).append((String)object2);
            object = ((StringBuilder)object).toString();
            b b9 = com.transsion.baselib.report.launch.b.a;
            Object object3 = b9.b();
            boolean bl = false;
            Object object4 = null;
            boolean bl2 = ((MMKV)object3).getBoolean((String)object, false);
            if (bl2) {
                return;
            }
            object3 = com.blankj.utilcode.util.a.b();
            bl = com.blankj.utilcode.util.c.l();
            if (!bl) return;
            bl = object3 instanceof FragmentActivity;
            if (!bl) return;
            object4 = object3;
            object4 = (FragmentActivity)object3;
            boolean bl3 = ((Activity)object4).isFinishing();
            if (bl3) return;
            bl = ((Activity)object4).isDestroyed();
            if (bl) return;
            object4 = object3;
            try {
                object4 = (FragmentActivity)object3;
                object4 = ((FragmentActivity)object4).getSupportFragmentManager();
                string2 = "getSupportFragmentManager(...)";
                Intrinsics.g(object4, string2);
                string2 = "DownloadedShortsDialog";
                object4 = ((FragmentManager)object4).k0(string2);
            }
            catch (Exception exception2) {
                break block7;
            }
            boolean bl4 = object4 instanceof DialogFragment;
            if (bl4) {
                object4 = (DialogFragment)object4;
                ((DialogFragment)object4).dismissAllowingStateLoss();
            }
            object4 = DownloadedShortsDialog.e;
            object2 = ((DownloadedShortsDialog$a)object4).a((String)object2);
            ((BaseDialog)object2).k0((Context)object3, string2);
            object2 = com.transsion.baselib.helper.a.a;
            object3 = "";
            object4 = "short_download_view";
            ((com.transsion.baselib.helper.a)object2).c((String)object3, (String)object4);
            object2 = b9.b();
            boolean bl5 = true;
            ((MMKV)object2).putBoolean((String)object, bl5);
            return;
        }
        exception2.printStackTrace();
    }

    public void e(DownloadBean downloadBean, String object) {
        boolean bl;
        boolean bl2;
        Object object2 = "bean";
        Intrinsics.h(downloadBean, (String)object2);
        super.e(downloadBean, (String)object);
        object = this.m();
        if (object != null && (bl2 = object.enable()) == (bl = true)) {
            object2 = o0.a(y0.b());
            bl2 = false;
            object = null;
            FinishDownloadHelper$onDownloadSuccess$1 finishDownloadHelper$onDownloadSuccess$1 = new FinishDownloadHelper$onDownloadSuccess$1(downloadBean, this, null);
            int n8 = 3;
            i.d((n0)object2, null, null, finishDownloadHelper$onDownloadSuccess$1, n8, null);
        }
        if (bl2 = downloadBean.isShorts()) {
            this.p(downloadBean);
        }
    }
}

