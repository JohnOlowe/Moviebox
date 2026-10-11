/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.RequestListener;
import com.tn.lib.widget.R$style;
import com.transsion.ad.strategy.b;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.bean.HomePopupEntity;
import com.transsion.bean.HomePopupInfo;
import com.transsion.commercialization.R$layout;
import com.transsion.commercialization.dialog.TaskCommonDialog$a;
import com.transsion.commercialization.dialog.TaskCommonDialog$b;
import hj.i;
import java.util.HashMap;
import kk.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;
import lg.a$a;
import lk.f;
import lk.g;

public final class TaskCommonDialog
extends BaseDialog {
    public static final TaskCommonDialog$a f;
    private Function1 c;
    private c d;
    private HomePopupEntity e;

    static {
        TaskCommonDialog$a taskCommonDialog$a;
        f = taskCommonDialog$a = new TaskCommonDialog$a(null);
    }

    public TaskCommonDialog() {
        int n8 = R$layout.dialog_common_task_layout;
        super(n8);
    }

    private final void init() {
        Object object;
        Object object2 = this.d;
        if (object2 != null && (object2 = ((c)object2).d) != null) {
            object = new f(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        if ((object2 = this.getContext()) != null && (object = this.d) != null && (object = ((c)object).c) != null) {
            Object object3 = a.a;
            Object object4 = this.getClassTag();
            Object object5 = this.e;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object4);
            stringBuilder.append(" --> init() --> mHomePopupEntity = ");
            stringBuilder.append(object5);
            object5 = stringBuilder.toString();
            int n8 = 4;
            stringBuilder = null;
            a$a.f((a$a)object3, "zxb_popup", (String)object5, false, n8, null);
            object3 = Glide.with((Context)object2);
            object4 = this.e;
            object4 = object4 != null && (object4 = ((HomePopupEntity)object4).getPopup()) != null ? ((HomePopupInfo)object4).getImg() : null;
            object3 = ((RequestManager)object3).load((String)object4);
            object4 = new TaskCommonDialog$b(this);
            ((RequestBuilder)object3).listener((RequestListener)object4).into((ImageView)object);
            object3 = new g(this, (Context)object2);
            ((View)object).setOnClickListener((View.OnClickListener)object3);
        }
    }

    public static /* synthetic */ void n0(TaskCommonDialog taskCommonDialog, View view) {
        TaskCommonDialog.r0(taskCommonDialog, view);
    }

    public static /* synthetic */ void o0(TaskCommonDialog taskCommonDialog, Context context, View view) {
        TaskCommonDialog.s0(taskCommonDialog, context, view);
    }

    public static final /* synthetic */ Function1 p0(TaskCommonDialog taskCommonDialog) {
        return taskCommonDialog.c;
    }

    public static final /* synthetic */ void q0(TaskCommonDialog taskCommonDialog) {
        taskCommonDialog.v0();
    }

    private static final void r0(TaskCommonDialog taskCommonDialog, View view) {
        taskCommonDialog.t0(true);
        taskCommonDialog.dismissAllowingStateLoss();
    }

    private static final void s0(TaskCommonDialog taskCommonDialog, Context context, View view) {
        boolean bl;
        TaskCommonDialog taskCommonDialog2 = taskCommonDialog;
        Object object = b.a;
        Object object2 = taskCommonDialog.e;
        if (object2 != null && (object2 = ((HomePopupEntity)object2).getPopup()) != null) {
            object2 = ((HomePopupInfo)object2).getExternalUrl();
        } else {
            bl = false;
            object2 = null;
        }
        bl = ((b)object).g((String)object2);
        if (!bl) {
            int n8;
            Object object3;
            object2 = taskCommonDialog2.e;
            Object object4 = "";
            if (object2 != null && (object2 = ((HomePopupEntity)object2).getPopup()) != null && (object2 = ((HomePopupInfo)object2).getInnerUrl()) != null && !(bl = StringsKt.W((String)object2, (String)(object3 = "oneroom://com.community.oneroom?type="), false, n8 = 2, null))) {
                object2 = taskCommonDialog2.e;
                if (object2 == null || (object2 = ((HomePopupEntity)object2).getPopup()) == null || (object2 = ((HomePopupInfo)object2).getExternalUrl()) == null) {
                    object2 = object4;
                }
                if ((object3 = taskCommonDialog2.e) != null && (object3 = ((HomePopupEntity)object3).getPopup()) != null && (object3 = ((HomePopupInfo)object3).getInnerUrl()) != null) {
                    object4 = object3;
                }
                n8 = 4;
                object3 = null;
                b.b((b)object, (String)object2, (String)object4, null, n8, null);
            } else {
                zj.b b9 = zj.b.a;
                object = taskCommonDialog2.e;
                Object object5 = object != null && (object = ((HomePopupEntity)object).getPopup()) != null && (object = ((HomePopupInfo)object).getInnerUrl()) != null ? object : object4;
                int n9 = 4;
                zj.b.d(b9, context, (String)object5, null, n9, null);
            }
        }
        TaskCommonDialog.u0(taskCommonDialog, false, 1, null);
        taskCommonDialog.dismissAllowingStateLoss();
    }

    private final void t0(boolean bl) {
        int n8;
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        Object object = this.e;
        String string2 = null;
        if (object != null && (object = ((HomePopupEntity)object).getPopup()) != null) {
            long l8 = ((HomePopupInfo)object).getId();
            object = l8;
        } else {
            n8 = 0;
            object = null;
        }
        object = String.valueOf(object);
        String string3 = "dialog_id";
        hashMap.put(string3, object);
        object = this.e;
        if (object != null && (object = ((HomePopupEntity)object).getPopup()) != null) {
            n8 = ((HomePopupInfo)object).getType();
            object = n8;
        } else {
            n8 = 0;
            object = null;
        }
        object = String.valueOf(object);
        string3 = "dialog_type";
        hashMap.put(string3, object);
        object = this.e;
        if (object != null && (object = ((HomePopupEntity)object).getPopup()) != null) {
            string2 = ((HomePopupInfo)object).getName();
        }
        object = String.valueOf(string2);
        string2 = "dialog_name";
        hashMap.put(string2, object);
        if (bl) {
            String string4 = "dialog_close";
            object = "close";
            hashMap.put(string4, object);
        }
        i.a.p("task_common_dialog", hashMap);
    }

    static /* synthetic */ void u0(TaskCommonDialog taskCommonDialog, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        taskCommonDialog.t0(bl);
    }

    private final void v0() {
        int n8;
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        Object object = this.e;
        String string2 = null;
        if (object != null && (object = ((HomePopupEntity)object).getPopup()) != null) {
            long l8 = ((HomePopupInfo)object).getId();
            object = l8;
        } else {
            n8 = 0;
            object = null;
        }
        object = String.valueOf(object);
        String string3 = "dialog_id";
        hashMap.put(string3, object);
        object = this.e;
        if (object != null && (object = ((HomePopupEntity)object).getPopup()) != null) {
            n8 = ((HomePopupInfo)object).getType();
            object = n8;
        } else {
            n8 = 0;
            object = null;
        }
        object = String.valueOf(object);
        string3 = "dialog_type";
        hashMap.put(string3, object);
        object = this.e;
        if (object != null && (object = ((HomePopupEntity)object).getPopup()) != null) {
            string2 = ((HomePopupInfo)object).getName();
        }
        object = String.valueOf(string2);
        hashMap.put("dialog_name", object);
        i.a.D("task_common_dialog", hashMap);
    }

    public void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        int n8 = R$style.center_DialogStyle;
        this.setStyle(0, n8);
        a$a a$a = a.a;
        object = this.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(" --> onCreate() --> \u89c2\u770b\u5e7f\u544a\u5f39\u7a97");
        String string2 = stringBuilder.toString();
        a$a.f(a$a, "zxb_popup", string2, false, 4, null);
    }

    public void onDismiss(DialogInterface object) {
        Object object2 = "dialog";
        Intrinsics.h(object, (String)object2);
        super.onDismiss((DialogInterface)object);
        object = this.c;
        if (object != null) {
            object2 = Boolean.FALSE;
            object = (Unit)object.invoke(object2);
        }
    }

    public void onViewCreated(View object, Bundle object2) {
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
        if ((object2 = this.getDialog()) != null) {
            n8 = 0;
            string2 = null;
            ((Dialog)object2).setCancelable(false);
        }
        this.d = object = kk.c.a((View)object);
        this.init();
    }

    public final TaskCommonDialog w0(Function1 function1) {
        Intrinsics.h(function1, "callback");
        this.c = function1;
        return this;
    }

    public final TaskCommonDialog x0(HomePopupEntity homePopupEntity) {
        this.e = homePopupEntity;
        return this;
    }
}

