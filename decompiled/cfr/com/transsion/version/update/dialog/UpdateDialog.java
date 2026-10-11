/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.version.update.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.blankj.utilcode.util.i;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.version.update.NoticeConfig;
import com.transsion.version.update.R$layout;
import com.transsion.version.update.R$string;
import com.transsion.version.update.R$style;
import com.transsion.version.update.RemoteVersionInfo;
import com.transsion.version.update.UpdateManager;
import com.transsion.version.update.dialog.UpdateDialog$a;
import fx.b;
import fx.c;
import gk.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;

public final class UpdateDialog
extends BaseDialog {
    public static final UpdateDialog$a h;
    private ex.a c;
    private Boolean d;
    private Function1 e;
    private RemoteVersionInfo f;
    private String g;

    static {
        UpdateDialog$a updateDialog$a;
        h = updateDialog$a = new UpdateDialog$a(null);
    }

    public UpdateDialog() {
        Boolean bl;
        int n8 = R$layout.dialog_update_layout_white_theme;
        super(n8);
        this.d = bl = Boolean.FALSE;
        this.g = "";
    }

    public static /* synthetic */ void n0(UpdateDialog updateDialog, View view) {
        UpdateDialog.r0(updateDialog, view);
    }

    public static /* synthetic */ void o0(boolean bl, UpdateDialog updateDialog, View view) {
        UpdateDialog.s0(bl, updateDialog, view);
    }

    public static /* synthetic */ void p0(UpdateDialog updateDialog, DialogInterface dialogInterface) {
        UpdateDialog.q0(updateDialog, dialogInterface);
    }

    private static final void q0(UpdateDialog object, DialogInterface object2) {
        Object object3 = lg.a.a;
        object2 = ((UpdateDialog)object).d;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("manual=");
        charSequence.append(object2);
        charSequence.append(" onShow Listener  ");
        charSequence.append(object);
        String string2 = charSequence.toString();
        int n8 = 4;
        charSequence = "update";
        a$a.f((a$a)object3, (String)charSequence, string2, false, n8, null);
        object2 = ((UpdateDialog)object).d;
        object3 = Boolean.TRUE;
        boolean bl = Intrinsics.c(object2, object3);
        if (bl) {
            return;
        }
        object2 = UpdateManager.f.a();
        object = ((UpdateDialog)object).g;
        ((UpdateManager)object2).h((String)object);
    }

    private static final void r0(UpdateDialog object, View object2) {
        ((DialogFragment)object).dismissAllowingStateLoss();
        object = ((UpdateDialog)object).e;
        if (object != null) {
            object2 = Boolean.FALSE;
            object.invoke(object2);
        }
    }

    private static final void s0(boolean bl, UpdateDialog object, View view) {
        Function1 function1;
        if (!bl) {
            ((DialogFragment)object).dismissAllowingStateLoss();
        }
        if ((function1 = ((UpdateDialog)object).e) != null) {
            object = Boolean.TRUE;
            function1.invoke(object);
        }
    }

    public boolean b0() {
        Comparable<Boolean> comparable = this.d;
        Object object = Boolean.TRUE;
        boolean bl = Intrinsics.c(comparable, object);
        if (bl) {
            return true;
        }
        object = lg.a.a;
        comparable = new Comparable<Boolean>();
        ((StringBuilder)comparable).append("\u88ab\u5f39\u7a97\u62e6\u622a\u7b56\u7565\u62e6\u622a ");
        ((StringBuilder)comparable).append(this);
        String string2 = ((StringBuilder)comparable).toString();
        a$a.f((a$a)object, "update", string2, false, 4, null);
        return false;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.BottomDialogTheme;
        this.setStyle(0, n8);
        if (bundle != null) {
            this.dismissAllowingStateLoss();
        }
    }

    public Dialog onCreateDialog(Bundle object) {
        object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        int n8 = this.getTheme();
        com.google.android.material.bottomsheet.c c9 = new com.google.android.material.bottomsheet.c((Context)object, n8);
        n8 = 0;
        ((Dialog)c9).setCanceledOnTouchOutside(false);
        Window window = c9.getWindow();
        if (window != null) {
            int n9;
            window.setGravity(17);
            float f9 = 0.5f;
            window.setDimAmount(f9);
            WindowManager.LayoutParams layoutParams = window.getAttributes();
            if (layoutParams == null) {
                layoutParams = new WindowManager.LayoutParams();
            }
            a a9 = a.a;
            layoutParams.width = n9 = a9.a((Context)object);
            n9 = 0;
            object = null;
            window.setBackgroundDrawable(null);
            window.setAttributes(layoutParams);
        }
        object = new c(this);
        c9.setOnShowListener((DialogInterface.OnShowListener)object);
        return c9;
    }

    public void onResume() {
        super.onResume();
    }

    public void onViewCreated(View object, Bundle object2) {
        Object object3;
        int n8;
        Object[] objectArray;
        String string2;
        Object object4;
        Object object5;
        Object object6;
        int n9;
        Object object7;
        int n10;
        int n11;
        int n12;
        Object object8;
        int n13;
        block25: {
            Object object9;
            n13 = 1;
            object8 = "view";
            Intrinsics.h(object, (String)object8);
            super.onViewCreated((View)object, (Bundle)object2);
            this.c = object = ex.a.a((View)object);
            object = this.f;
            n12 = 0;
            object2 = null;
            if (object != null && (n11 = ((RemoteVersionInfo)object).getForceUpdate()) == n13) {
                n11 = n13;
            } else {
                n11 = 0;
                object = null;
            }
            object8 = this.f;
            n10 = 0;
            object7 = null;
            if (object8 != null && (object8 = ((RemoteVersionInfo)object8).getNoticeConfig()) != null) {
                object8 = ((NoticeConfig)object8).getUpdateTitle();
            } else {
                n9 = 0;
                object8 = null;
            }
            object6 = this.f;
            object6 = object6 != null && (object6 = ((RemoteVersionInfo)object6).getNoticeConfig()) != null ? ((NoticeConfig)object6).getUpdateDesc() : null;
            object5 = this.f;
            long l8 = object5 != null ? ((RemoteVersionInfo)object5).getInstallPkgSize() : 0L;
            int n14 = 0x100000;
            i.f(l8, n14);
            object5 = this.f;
            if (object5 != null && (object5 = ((RemoteVersionInfo)object5).getNoticeConfig()) != null) {
                ((NoticeConfig)object5).getUpdateVersionCode();
            }
            if ((object5 = this.getArguments()) != null) {
                object9 = "key_manual";
                boolean bl = ((BaseBundle)object5).getBoolean((String)object9);
                object5 = bl;
            } else {
                boolean bl = false;
                object5 = null;
            }
            this.d = object5;
            object9 = lg.a.a;
            object4 = new StringBuilder();
            ((StringBuilder)object4).append("manual=");
            ((StringBuilder)object4).append(object5);
            ((StringBuilder)object4).append(" onViewCreated  ");
            ((StringBuilder)object4).append(this);
            string2 = ((StringBuilder)object4).toString();
            int n15 = 4;
            object4 = "update";
            objectArray = null;
            a$a.f((a$a)object9, (String)object4, string2, false, n15, null);
            object5 = this.getContext();
            n8 = 8;
            if (object5 != null) {
                object4 = ((Context)object5).getPackageManager();
                object5 = ((Context)object5).getPackageName();
                object5 = ((PackageManager)object4).getApplicationIcon((String)object5);
                object4 = "getApplicationIcon(...)";
                Intrinsics.g(object5, (String)object4);
                object4 = this.c;
                if (object4 == null) break block25;
                object4 = ((ex.a)object4).d;
                if (object4 == null) break block25;
                try {
                    ((ImageView)object4).setImageDrawable((Drawable)object5);
                    object5 = Unit.a;
                }
                catch (Exception exception) {
                    object5 = this.c;
                    if (object5 == null || (object5 = ((ex.a)object5).d) == null) break block25;
                    ((ImageView)object5).setVisibility(n8);
                    object5 = Unit.a;
                }
            }
        }
        if ((object5 = this.c) != null && (object5 = ((ex.a)object5).k) != null) {
            object4 = this.getContext();
            if (object4 != null) {
                n10 = R$string.version;
                string2 = this.g;
                objectArray = new Object[n13];
                objectArray[0] = string2;
                object7 = ((Context)object4).getString(n10, objectArray);
            }
            ((TextView)object5).setText((CharSequence)object7);
        }
        if (object8 != null && (n10 = object8.length()) != 0 && (object7 = this.c) != null && (object7 = ((ex.a)object7).j) != null) {
            ((TextView)object7).setText((CharSequence)object8);
        }
        if (object6 != null && (n9 = object6.length()) != 0 && (object8 = this.c) != null && (object8 = ((ex.a)object8).g) != null) {
            ((TextView)object8).setText((CharSequence)object6);
        }
        if ((object8 = this.getDialog()) != null) {
            n10 = n11 ^ 1;
            ((Dialog)object8).setCancelable(n10 != 0);
        }
        if ((object8 = this.getDialog()) != null) {
            ((Dialog)object8).setCanceledOnTouchOutside((n13 ^= n11) != 0);
        }
        if ((object3 = this.c) != null && (object3 = ((ex.a)object3).b) != null) {
            if (n11 != 0) {
                n12 = n8;
            }
            ((View)object3).setVisibility(n12);
        }
        if ((object2 = this.c) != null && (object2 = ((ex.a)object2).b) != null) {
            object3 = new fx.a(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object3);
        }
        if ((object2 = this.c) != null && (object2 = ((ex.a)object2).c) != null) {
            object3 = new b(n11 != 0, this);
            ((View)object2).setOnClickListener((View.OnClickListener)object3);
        }
    }

    public void show(FragmentManager fragmentManager, String string2) {
        Intrinsics.h(fragmentManager, "manager");
        super.show(fragmentManager, string2);
    }

    public final void t0(Function1 function1) {
        Intrinsics.h(function1, "callback");
        this.e = function1;
    }

    public final void u0(RemoteVersionInfo object, boolean bl) {
        this.f = object;
        if (object == null || (object = ((RemoteVersionInfo)object).getNoticeConfig()) == null || (object = ((NoticeConfig)object).getUpdateVersionName()) == null) {
            object = "";
        }
        this.g = object;
        this.d = object = Boolean.valueOf(bl);
    }
}

