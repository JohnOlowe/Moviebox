/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.activate.ui;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.therouter.TheRouter;
import com.transsion.ad.ps.activate.PSActivateManager;
import com.transsion.ad.ps.activate.PsActivateBean;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IMemberApi$a;
import com.transsion.memberapi.MemberSource;
import com.transsion.wrapperad.R$layout;
import com.transsion.wrapperad.R$style;
import com.transsion.wrapperad.activate.ui.LongVodActivateAdView;
import com.transsion.wrapperad.activate.ui.LongVodActivateDialog$a;
import com.transsion.wrapperad.activate.ui.LongVodActivateDialog$b;
import ey.a;
import hj.i;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import zx.c;
import zx.d;
import zx.e;

public final class LongVodActivateDialog
extends BaseDialog {
    private String c;
    private MemberSource d;
    private e e;
    private a f;
    private boolean g;

    public LongVodActivateDialog() {
        MemberSource memberSource;
        int n8 = R$layout.long_vod_dialog_ad_intercept_layout;
        super(n8);
        this.d = memberSource = MemberSource.SOURCE_STREAM_RESOLUTION_START_PLAY_ERROR;
    }

    public static /* synthetic */ void n0(LongVodActivateDialog longVodActivateDialog, View view) {
        LongVodActivateDialog.t0(longVodActivateDialog, view);
    }

    public static /* synthetic */ void o0(LongVodActivateDialog longVodActivateDialog, View view) {
        LongVodActivateDialog.u0(longVodActivateDialog, view);
    }

    public static final /* synthetic */ void p0(LongVodActivateDialog longVodActivateDialog, boolean bl) {
        longVodActivateDialog.g = bl;
    }

    private final void s0() {
        View.OnClickListener onClickListener;
        Object object = this.f;
        if (object != null && (object = ((a)object).d) != null) {
            onClickListener = new c(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = this.f) != null && (object = ((a)object).e) != null) {
            onClickListener = new d(this);
            ((View)object).setOnClickListener(onClickListener);
        }
    }

    private static final void t0(LongVodActivateDialog longVodActivateDialog, View object) {
        object = new Object[]{};
        Object object2 = object = TheRouter.d(IMemberApi.class, object);
        object2 = (IMemberApi)object;
        if (object2 != null) {
            FragmentActivity fragmentActivity = longVodActivateDialog.getActivity();
            MemberSource memberSource = MemberSource.SOURCE_STREAM_RESOLUTION_ACTIVATE_DIALOG;
            LongVodActivateDialog$a longVodActivateDialog$a = new LongVodActivateDialog$a(longVodActivateDialog);
            int n8 = 24;
            IMemberApi$a.c((IMemberApi)object2, fragmentActivity, memberSource, longVodActivateDialog$a, false, null, n8, null);
        }
        object = "vip";
        longVodActivateDialog.q0((String)object, (String)object);
    }

    private static final void u0(LongVodActivateDialog longVodActivateDialog, View object) {
        longVodActivateDialog.dismissAllowingStateLoss();
        object = "close";
        longVodActivateDialog.q0((String)object, (String)object);
    }

    private final void w0() {
        PsActivateBean psActivateBean = PSActivateManager.a.b();
        if (psActivateBean == null) {
            this.dismissAllowingStateLoss();
            return;
        }
        Object object = this.f;
        if (object != null && (object = ((a)object).b) != null) {
            LongVodActivateDialog$b longVodActivateDialog$b = new LongVodActivateDialog$b(this);
            ((LongVodActivateAdView)object).showAd(psActivateBean, this, longVodActivateDialog$b);
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.center_DialogStyle_ad;
        this.setStyle(0, n8);
    }

    public void onDismiss(DialogInterface object) {
        String string2 = "dialog";
        Intrinsics.h(object, string2);
        super.onDismiss((DialogInterface)object);
        object = this.f;
        if (object != null && (object = ((a)object).b) != null) {
            ((LongVodActivateAdView)object).destroy();
        }
        if ((object = this.e) != null) {
            boolean bl = this.g;
            object.a(bl);
        }
    }

    public void onResume() {
        super.onResume();
        boolean bl = this.g;
        if (bl) {
            this.dismissAllowingStateLoss();
        }
    }

    public void onViewCreated(View object, Bundle object2) {
        boolean bl;
        int n8;
        String string2 = "view";
        Intrinsics.h(object, string2);
        super.onViewCreated((View)object, (Bundle)object2);
        object2 = this.getDialog();
        if (object2 != null && (object2 = ((Dialog)object2).getWindow()) != null) {
            n8 = -1;
            int n9 = -2;
            ((Window)object2).setLayout(n8, n9);
        }
        if ((object2 = this.getDialog()) != null && (object2 = ((Dialog)object2).getWindow()) != null) {
            n8 = 17;
            ((Window)object2).setGravity(n8);
        }
        object2 = this.getDialog();
        n8 = 0;
        string2 = null;
        if (object2 != null) {
            ((Dialog)object2).setCancelable(false);
        }
        object = a.a((View)object);
        this.f = object;
        object2 = new Object[0];
        object = (IMemberApi)TheRouter.d(IMemberApi.class, (Object[])object2);
        if (object != null) {
            bl = object.B();
        } else {
            bl = false;
            object = null;
        }
        if (!bl) {
            object = this.f;
            if (object != null && (object = ((a)object).d) != null) {
                int n10 = 8;
                ((View)object).setVisibility(n10);
            }
        } else {
            object = this.f;
            if (object != null && (object = ((a)object).d) != null) {
                ((View)object).setVisibility(0);
            }
        }
        this.s0();
        this.w0();
        object = new Object();
        object.put("dialog_name", "ad_active_hd");
        object2 = i.a;
        string2 = this.c;
        if (string2 == null) {
            string2 = "LongVodActivateDialog";
        }
        ((i)object2).s(string2, "dialog_show", (Map)object);
    }

    public final void q0(String object, String string2) {
        Intrinsics.h(object, "moduleName");
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string3 = "ad_active_hd";
        hashMap.put("dialog_name", string3);
        String string4 = "module_name";
        hashMap.put(string4, (String)object);
        if (string2 == null) {
            string2 = "";
        }
        hashMap.put("package_name", string2);
        object = i.a;
        string2 = this.c;
        if (string2 == null) {
            string2 = "LongVodActivateDialog";
        }
        ((i)object).s(string2, "click", hashMap);
    }

    public final void r0(MemberSource memberSource, String string2) {
        Intrinsics.h(memberSource, "from");
        this.d = memberSource;
        this.c = string2;
    }

    public final void v0(e e9) {
        this.e = e9;
    }
}

