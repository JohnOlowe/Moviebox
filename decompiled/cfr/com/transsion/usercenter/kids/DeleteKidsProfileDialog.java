/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.kids;

import ak.o;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.View;
import com.tn.lib.dialog.BaseDialog;
import com.transsion.baselib.kids.KidsAccountManager;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$style;
import com.transsion.usercenter.kids.DeleteKidsProfileDialog$a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import pw.q;
import pw.r;

public final class DeleteKidsProfileDialog
extends BaseDialog {
    public static final DeleteKidsProfileDialog$a b;
    private static Function0 c;
    private String a;

    static {
        DeleteKidsProfileDialog$a deleteKidsProfileDialog$a;
        b = deleteKidsProfileDialog$a = new DeleteKidsProfileDialog$a(null);
    }

    public DeleteKidsProfileDialog() {
        int n8 = R$layout.dialog_delete_kids_profile;
        super(n8);
        this.a = "";
    }

    public static /* synthetic */ void Z(DeleteKidsProfileDialog deleteKidsProfileDialog, View view) {
        DeleteKidsProfileDialog.c0(deleteKidsProfileDialog, view);
    }

    public static /* synthetic */ void a0(DeleteKidsProfileDialog deleteKidsProfileDialog, View view) {
        DeleteKidsProfileDialog.d0(deleteKidsProfileDialog, view);
    }

    public static final /* synthetic */ void b0(Function0 function0) {
        c = function0;
    }

    private static final void c0(DeleteKidsProfileDialog deleteKidsProfileDialog, View view) {
        deleteKidsProfileDialog.dismissAllowingStateLoss();
    }

    private static final void d0(DeleteKidsProfileDialog deleteKidsProfileDialog, View object) {
        Object object2 = lg.a.a;
        int n8 = 4;
        String string2 = "DeleteKidsProfileDialog";
        String string3 = "kids account delete success.";
        a$a.f((a$a)object2, string2, string3, false, n8, null);
        object = KidsAccountManager.a;
        ((KidsAccountManager)object).b();
        object2 = o.a;
        boolean bl = ((o)object2).i();
        if (bl) {
            ((KidsAccountManager)object).d();
        }
        object = c;
        bl = false;
        object2 = null;
        c = null;
        deleteKidsProfileDialog.dismissAllowingStateLoss();
        if (object != null) {
            object.invoke();
        }
    }

    public void onCreate(Bundle object) {
        String string2;
        super.onCreate((Bundle)object);
        int n8 = R$style.BaseDialogStyle;
        this.setStyle(0, n8);
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString(string2 = "arg_kids_id")) == null) {
            object = "";
        }
        this.a = object;
    }

    public void onViewCreated(View view, Bundle object) {
        Object object2 = "view";
        Intrinsics.h(view, (String)object2);
        super.onViewCreated(view, (Bundle)object);
        int n8 = R$id.tvCancel;
        object = view.findViewById(n8);
        if (object != null) {
            object2 = new q(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((view = view.findViewById(n8 = R$id.tvDelete)) != null) {
            object = new r(this);
            view.setOnClickListener((View.OnClickListener)object);
        }
    }
}

