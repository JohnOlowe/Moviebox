/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import bq.k;
import com.google.android.material.bottomsheet.c;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.util.a;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.room.R$layout;
import com.transsion.room.dialog.RequestCacheRoomDialog$a;
import dq.b;
import hj.i;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import sm.f;

public final class RequestCacheRoomDialog
extends BaseDialog {
    public static final RequestCacheRoomDialog$a g;
    private Function0 c;
    private Function0 d;
    private k e;
    private boolean f;

    static {
        RequestCacheRoomDialog$a requestCacheRoomDialog$a;
        g = requestCacheRoomDialog$a = new RequestCacheRoomDialog$a(null);
    }

    public RequestCacheRoomDialog() {
        int n8 = R$layout.dialog_request_cache_room_list;
        super(n8);
    }

    public static /* synthetic */ void n0(RequestCacheRoomDialog requestCacheRoomDialog, View view) {
        RequestCacheRoomDialog.r0(requestCacheRoomDialog, view);
    }

    public static /* synthetic */ void o0(RequestCacheRoomDialog requestCacheRoomDialog, View view) {
        RequestCacheRoomDialog.q0(requestCacheRoomDialog, view);
    }

    private final void p0(View object) {
        int n8;
        Object object2 = sm.f.c.a();
        Object object3 = "room_cache_dialog_desc";
        boolean bl = true;
        object2 = ((f)object2).c((String)object3, bl);
        this.e = object = k.a((View)object);
        object = null;
        if (object2 != null) {
            object3 = ((ConfigBean)object2).getValue();
        } else {
            n8 = 0;
            object3 = null;
        }
        if (object3 != null && (n8 = object3.length()) != 0 && (object3 = this.e) != null && (object3 = ((k)object3).f) != null) {
            if (object2 != null && (object2 = ((ConfigBean)object2).getValue()) != null) {
                object = ((String)object2).toString();
            }
            ((TextView)object3).setText((CharSequence)object);
        }
        if ((object = this.e) != null && (object = ((k)object).b) != null) {
            object2 = new dq.a(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = this.e) != null && (object = ((k)object).c) != null) {
            object2 = new b(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
    }

    private static final void q0(RequestCacheRoomDialog requestCacheRoomDialog, View object) {
        object = requestCacheRoomDialog.d;
        if (object != null) {
            object.invoke();
        }
        object = new Object();
        object.put("type", "allow");
        requestCacheRoomDialog.s0((Map)object);
        requestCacheRoomDialog.f = true;
        requestCacheRoomDialog.dismissAllowingStateLoss();
    }

    private static final void r0(RequestCacheRoomDialog requestCacheRoomDialog, View hashMap) {
        hashMap = new HashMap<String, String>();
        hashMap.put("type", "back");
        requestCacheRoomDialog.s0(hashMap);
        requestCacheRoomDialog.f = true;
        requestCacheRoomDialog.dismissAllowingStateLoss();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.BottomDialogTheme;
        this.setStyle(0, n8);
    }

    public Dialog onCreateDialog(Bundle object) {
        int n8;
        object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        int n9 = this.getTheme();
        c c9 = new c((Context)object, n9);
        Window window = c9.getWindow();
        if (window != null) {
            n8 = R$style.BaseBottomDialogAnimation;
            window.setWindowAnimations(n8);
        }
        if ((window = c9.getWindow()) != null) {
            int n10;
            window.setGravity(80);
            n8 = 0x3F000000;
            float f9 = 0.5f;
            window.setDimAmount(f9);
            WindowManager.LayoutParams layoutParams = window.getAttributes();
            if (layoutParams == null) {
                layoutParams = new WindowManager.LayoutParams();
            }
            a a9 = a.a;
            layoutParams.width = n10 = a9.b((Context)object);
            n10 = 0;
            object = null;
            window.setBackgroundDrawable(null);
            window.setAttributes(layoutParams);
        }
        return c9;
    }

    public void onDestroyView() {
        super.onDestroyView();
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("type", "others");
        this.s0(hashMap);
        this.f = false;
    }

    public void onDismiss(DialogInterface object) {
        String string2 = "dialog";
        Intrinsics.h(object, string2);
        super.onDismiss((DialogInterface)object);
        object = this.c;
        if (object != null) {
            object = (Unit)object.invoke();
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        super.onViewCreated(view, bundle);
        this.p0(view);
    }

    public final void s0(Map map2) {
        String string2 = "map";
        Intrinsics.h(map2, string2);
        boolean bl = this.f;
        if (bl) {
            return;
        }
        i.a.p("request_room_cache", map2);
    }

    public void show(FragmentManager hashMap, String string2) {
        Intrinsics.h(hashMap, "manager");
        super.show((FragmentManager)((Object)hashMap), string2);
        hashMap = new HashMap<String, String>();
        hashMap.put("action", "show");
        i.a.D("request_room_cache", hashMap);
    }

    public final void t0(Function0 function0) {
        Intrinsics.h(function0, "call");
        this.d = function0;
    }
}

