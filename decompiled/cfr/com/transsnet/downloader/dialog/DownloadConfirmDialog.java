/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.dialog;

import android.os.BaseBundle;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.R$style;
import com.transsnet.downloader.dialog.DownloadConfirmDialog$a;
import com.transsnet.downloader.dialog.e;
import com.transsnet.downloader.dialog.f;
import jg.c;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class DownloadConfirmDialog
extends BaseDialog {
    public static final DownloadConfirmDialog$a i;
    private Function1 c;
    private py.f d;
    private String e;
    private String f;
    private String g;
    private String h;

    static {
        DownloadConfirmDialog$a downloadConfirmDialog$a;
        i = downloadConfirmDialog$a = new DownloadConfirmDialog$a(null);
    }

    public DownloadConfirmDialog() {
        int n8 = R$layout.dialog_download_confirm;
        super(n8);
    }

    public static /* synthetic */ void n0(DownloadConfirmDialog downloadConfirmDialog, View view) {
        DownloadConfirmDialog.r0(downloadConfirmDialog, view);
    }

    public static /* synthetic */ void o0(DownloadConfirmDialog downloadConfirmDialog, View view) {
        DownloadConfirmDialog.q0(downloadConfirmDialog, view);
    }

    private final void p0(View object) {
        int n8;
        Object object2;
        this.d = object = py.f.a((View)object);
        if (object != null && (object = ((py.f)object).b) != null) {
            object2 = this.e;
            ((TextView)object).setText((CharSequence)object2);
        }
        if ((object = this.d) != null && (object = ((py.f)object).c) != null) {
            object2 = this.f;
            ((TextView)object).setText((CharSequence)object2);
        }
        if ((object = this.d) != null && (object = ((py.f)object).b) != null) {
            object2 = new e(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = this.d) != null && (object = ((py.f)object).c) != null) {
            object2 = new f(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = this.g) != null && (n8 = object.length()) != 0) {
            object = this.d;
            if (object != null && (object = ((py.f)object).e) != null) {
                jg.c.k((View)object);
            }
            if ((object = this.d) != null && (object = ((py.f)object).e) != null) {
                object2 = this.g;
                ((TextView)object).setText((CharSequence)object2);
            }
        } else {
            object = this.d;
            if (object != null && (object = ((py.f)object).e) != null) {
                jg.c.g((View)object);
            }
        }
        if ((object = this.h) != null && (n8 = object.length()) != 0) {
            object = this.d;
            if (object != null && (object = ((py.f)object).d) != null) {
                jg.c.k((View)object);
            }
            if ((object = this.d) != null && (object = ((py.f)object).d) != null) {
                object2 = this.h;
                ((TextView)object).setText((CharSequence)object2);
            }
        } else {
            object = this.d;
            if (object != null && (object = ((py.f)object).d) != null) {
                jg.c.g((View)object);
            }
        }
    }

    private static final void q0(DownloadConfirmDialog object, View object2) {
        ((DialogFragment)object).dismissAllowingStateLoss();
        object = ((DownloadConfirmDialog)object).c;
        if (object != null) {
            object2 = Boolean.FALSE;
            object.invoke(object2);
        }
    }

    private static final void r0(DownloadConfirmDialog object, View object2) {
        ((DialogFragment)object).dismissAllowingStateLoss();
        object = ((DownloadConfirmDialog)object).c;
        if (object != null) {
            object2 = Boolean.TRUE;
            object.invoke(object2);
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.BaseDialogStyle;
        this.setStyle(0, n8);
    }

    public void onViewCreated(View view, Bundle object) {
        String string2 = "view";
        Intrinsics.h(view, string2);
        super.onViewCreated(view, (Bundle)object);
        object = this.getArguments();
        if (object != null) {
            int n8 = R$string.cancel;
            string2 = this.getString(n8);
            this.e = string2 = ((BaseBundle)object).getString("no_text", string2);
            n8 = R$string.confirm;
            string2 = this.getString(n8);
            String string3 = "yes_text";
            this.f = string2 = ((BaseBundle)object).getString(string3, string2);
            this.g = string2 = ((BaseBundle)object).getString("title");
            string2 = "tips";
            this.h = object = ((BaseBundle)object).getString(string2);
        }
        this.p0(view);
    }

    public final void s0(Function1 function1) {
        Intrinsics.h(function1, "call");
        this.c = function1;
    }
}

