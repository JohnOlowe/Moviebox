/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.laboratory;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.report.launch.b;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$style;
import com.transsion.usercenter.laboratory.LabWebTestDialog$a;
import com.transsion.usercenter.laboratory.j0;
import fw.c0;
import kotlin.jvm.internal.Intrinsics;

public final class LabWebTestDialog
extends BaseDialog {
    public static final LabWebTestDialog$a c;

    static {
        LabWebTestDialog$a labWebTestDialog$a;
        c = labWebTestDialog$a = new LabWebTestDialog$a(null);
    }

    public LabWebTestDialog() {
        int n8 = R$layout.dialog_lab_web;
        super(n8);
    }

    public static /* synthetic */ void n0(c0 c02, LabWebTestDialog labWebTestDialog, View view) {
        LabWebTestDialog.o0(c02, labWebTestDialog, view);
    }

    private static final void o0(c0 object, LabWebTestDialog labWebTestDialog, View view) {
        int n8;
        object = ((c0)object).c.getText();
        object = object != null ? object.toString() : null;
        if (object != null && (n8 = object.length()) != 0) {
            b.a.b().putString("key_web_test_url", (String)object);
            object = TheRouter.c("/web/web").K("url", (String)object);
            Context context = labWebTestDialog.getContext();
            Navigator.x((Navigator)object, context, null, 2, null);
            labWebTestDialog.dismiss();
            return;
        }
        Toast.makeText(labWebTestDialog.getContext(), "url is empty", 1).show();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.BaseDialogStyle;
        this.setStyle(0, n8);
    }

    public void onViewCreated(View object, Bundle object2) {
        Intrinsics.h(object, "view");
        super.onViewCreated((View)object, (Bundle)object2);
        object = c0.a((View)object);
        Intrinsics.g(object, "bind(...)");
        object2 = b.a.b();
        Object object3 = "key_web_test_url";
        Object object4 = "";
        object2 = ((MMKV)object2).getString((String)object3, (String)object4);
        if (object2 != null) {
            object4 = object2;
        }
        ((c0)object).c.setText((CharSequence)object4);
        object2 = ((c0)object).b;
        object3 = new j0((c0)object, this);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
    }
}

