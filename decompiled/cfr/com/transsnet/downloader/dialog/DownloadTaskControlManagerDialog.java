/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.blankj.utilcode.util.Utils;
import com.therouter.TheRouter;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.commercializationapi.IInterceptReportApi;
import com.transsion.commercializationapi.ITaskCenterApi;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.MemberSceneType;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.dialog.DownloadTaskControlManagerDialog$a;
import com.transsnet.downloader.dialog.a0;
import com.transsnet.downloader.dialog.b0;
import com.transsnet.downloader.dialog.c0;
import com.transsnet.downloader.dialog.z;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.manager.p$a;
import com.transsnet.downloader.util.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import py.l;
import uh.b;
import uh.b$a;

public final class DownloadTaskControlManagerDialog
extends BaseDialog {
    private boolean c;
    private boolean d;
    private l e;
    private Function0 f;

    public DownloadTaskControlManagerDialog() {
        this(false, false);
    }

    public DownloadTaskControlManagerDialog(boolean bl, boolean bl2) {
        int n8 = R$layout.dialog_download_task_control_manager_layout;
        super(n8);
        this.c = bl;
        this.d = bl2;
    }

    private final void initView() {
        int n8;
        Object object = this.e;
        int n9 = 8;
        if (object != null && (object = ((l)object).c) != null) {
            n8 = this.d;
            n8 = n8 != 0 ? 0 : n9;
            ((View)object).setVisibility(n8);
        }
        if ((object = this.e) != null && (object = ((l)object).b) != null) {
            n8 = this.c ? 1 : 0;
            if (n8 == 0) {
                n9 = 0;
            }
            ((View)object).setVisibility(n9);
        }
    }

    public static /* synthetic */ void n0(DownloadTaskControlManagerDialog downloadTaskControlManagerDialog, View view) {
        DownloadTaskControlManagerDialog.x0(downloadTaskControlManagerDialog, view);
    }

    public static /* synthetic */ void o0(DownloadTaskControlManagerDialog downloadTaskControlManagerDialog, View view) {
        DownloadTaskControlManagerDialog.w0(downloadTaskControlManagerDialog, view);
    }

    public static /* synthetic */ void p0(DownloadTaskControlManagerDialog downloadTaskControlManagerDialog, View view) {
        DownloadTaskControlManagerDialog.v0(downloadTaskControlManagerDialog, view);
    }

    public static /* synthetic */ void q0(DownloadTaskControlManagerDialog downloadTaskControlManagerDialog, View view) {
        DownloadTaskControlManagerDialog.u0(downloadTaskControlManagerDialog, view);
    }

    private final void r0() {
        Integer n8 = null;
        Object object = new Object[]{};
        Class<ITaskCenterApi> clazz = ITaskCenterApi.class;
        if ((object = (ITaskCenterApi)TheRouter.d(clazz, (Object[])object)) != null) {
            n8 = 0;
            clazz = new DownloadTaskControlManagerDialog$a(this);
            MemberSceneType memberSceneType = MemberSceneType.SCENE_MULTIDL;
            String string2 = "";
            object.f(n8, string2, (ok.b)((Object)clazz), memberSceneType);
        }
    }

    private final void t0() {
        Object object;
        Object object2;
        Object object3;
        Object object4 = null;
        int n8 = 1;
        Object object5 = this.e;
        if (object5 != null && (object5 = ((l)object5).f) != null) {
            object3 = new z(this);
            ((View)object5).setOnClickListener((View.OnClickListener)object3);
        }
        object5 = this.e;
        int n9 = 0;
        object3 = null;
        if (object5 != null && (object5 = ((l)object5).i) != null) {
            object2 = new a0(this);
            ((View)object5).setOnClickListener((View.OnClickListener)object2);
            object2 = p$a.b(p.a, null, n8, null);
            int n10 = object2.i();
            if (n10 != 0) {
                n10 = R$string.download_pause_all;
                object2 = this.getString(n10);
            } else {
                n10 = R$string.download_resume_all;
                object2 = this.getString(n10);
            }
            ((TextView)object5).setText((CharSequence)object2);
        }
        if ((object5 = this.e) != null && (object5 = ((l)object5).g) != null) {
            object2 = Utils.a();
            int n11 = R$string.download_xx_size_at_once;
            Object object6 = new Object[]{};
            Class<IMemberApi> clazz = IMemberApi.class;
            if ((object6 = (IMemberApi)TheRouter.d(clazz, (Object[])object6)) != null) {
                n9 = object6.D();
                object3 = n9;
            }
            object3 = String.valueOf(object3);
            object = new Object[n8];
            object[0] = object3;
            object4 = ((Context)object2).getString(n11, object);
            object = "getString(...)";
            Intrinsics.g(object4, (String)object);
            ((TextView)object5).setText((CharSequence)object4);
            object4 = new b0(this);
            ((View)object5).setOnClickListener((View.OnClickListener)object4);
        }
        if ((object4 = this.e) != null && (object4 = ((l)object4).e) != null) {
            object = new c0(this);
            ((View)object4).setOnClickListener((View.OnClickListener)object);
        }
    }

    private static final void u0(DownloadTaskControlManagerDialog downloadTaskControlManagerDialog, View view) {
        downloadTaskControlManagerDialog.dismissAllowingStateLoss();
    }

    private static final void v0(DownloadTaskControlManagerDialog downloadTaskControlManagerDialog, View object) {
        object = p.a;
        int n8 = 0;
        Object[] objectArray = null;
        int n9 = 1;
        g g9 = p$a.b((p$a)object, null, n9, null);
        boolean bl = g9.i();
        Class<IInterceptReportApi> clazz = IInterceptReportApi.class;
        boolean bl2 = false;
        if (bl) {
            p$a.b((p$a)object, null, n9, null).m();
            object = new Object[]{};
            object = (IInterceptReportApi)TheRouter.d(clazz, (Object[])object);
            if (object != null) {
                object.f();
            }
        } else {
            p$a.b((p$a)object, null, n9, null).w();
            object = new Object[]{};
            object = (IInterceptReportApi)TheRouter.d(clazz, (Object[])object);
            if (object != null) {
                object.e();
            }
            if ((object = (IMemberApi)TheRouter.d(IMemberApi.class, objectArray = new Object[0])) != null) {
                bl2 = object.g();
            }
            if (bl2) {
                object = b.a;
                n8 = R$string.download_task_control_manager_start_mul;
                ((b$a)object).d(n8);
            } else {
                object = b.a;
                n8 = R$string.download_task_control_manager_start;
                ((b$a)object).d(n8);
            }
        }
        downloadTaskControlManagerDialog.dismissAllowingStateLoss();
    }

    private static final void w0(DownloadTaskControlManagerDialog downloadTaskControlManagerDialog, View object) {
        object = new Object[]{};
        Class<IInterceptReportApi> clazz = IInterceptReportApi.class;
        if ((object = (IInterceptReportApi)TheRouter.d(clazz, (Object[])object)) != null) {
            object.g();
        }
        downloadTaskControlManagerDialog.r0();
    }

    private static final void x0(DownloadTaskControlManagerDialog downloadTaskControlManagerDialog, View callback) {
        boolean bl;
        callback = downloadTaskControlManagerDialog.getActivity();
        if (callback != null && !(bl = ((Activity)callback).isFinishing()) && !(bl = ((Activity)callback).isDestroyed())) {
            d d9 = com.transsnet.downloader.util.d.a;
            String string2 = "download_manager_dialog";
            Function0 function0 = downloadTaskControlManagerDialog.f;
            d9.l((Context)((Object)callback), string2, function0);
        }
        downloadTaskControlManagerDialog.dismissAllowingStateLoss();
    }

    public void onViewCreated(View object, Bundle object2) {
        String string2 = "view";
        Intrinsics.h(object, string2);
        super.onViewCreated((View)object, (Bundle)object2);
        object2 = this.getDialog();
        if (object2 != null && (object2 = ((Dialog)object2).getWindow()) != null) {
            ((Window)object2).setGravity(80);
            ((Window)object2).setDimAmount(0.5f);
            string2 = null;
            ((Window)object2).setBackgroundDrawable(null);
            int n8 = R$style.BaseBottomDialogAnimation;
            ((Window)object2).setWindowAnimations(n8);
            n8 = -1;
            int n9 = -2;
            ((Window)object2).setLayout(n8, n9);
        }
        this.e = object = l.a((View)object);
        this.initView();
        this.t0();
    }

    public final void s0(Function0 function0) {
        Intrinsics.h(function0, "callback");
        this.f = function0;
    }
}

