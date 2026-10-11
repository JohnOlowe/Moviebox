/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.google.android.material.bottomsheet.c;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.util.a;
import com.transsion.publish.R$id;
import com.transsion.publish.R$layout;
import com.transsion.publish.R$style;
import com.transsion.publish.ui.OpertaionVerticalDialogFragment$a;
import com.transsion.publish.ui.OpertaionVerticalDialogFragment$b;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import op.b;
import op.i;

public final class OpertaionVerticalDialogFragment
extends BaseDialog {
    public static final OpertaionVerticalDialogFragment$a g;
    private List c;
    private RecyclerView d;
    private i e;
    private com.transsion.publish.adapter.a f;

    static {
        OpertaionVerticalDialogFragment$a opertaionVerticalDialogFragment$a;
        g = opertaionVerticalDialogFragment$a = new OpertaionVerticalDialogFragment$a(null);
    }

    public OpertaionVerticalDialogFragment() {
        ArrayList arrayList;
        int n8 = R$layout.opertaion_vertical_layout;
        super(n8);
        this.c = arrayList = new ArrayList();
    }

    public static final /* synthetic */ com.transsion.publish.adapter.a n0(OpertaionVerticalDialogFragment opertaionVerticalDialogFragment) {
        return opertaionVerticalDialogFragment.f;
    }

    private final void o0(View view) {
        int n8 = R$id.rv;
        Object object = (RecyclerView)view.findViewById(n8);
        this.d = object;
        this.e = object = new i();
        Object object2 = this.c;
        ((i)object).setData((List)object2);
        object = this.d;
        if (object != null) {
            Context context = view.getContext();
            int n9 = 1;
            object2 = new LinearLayoutManager(context, n9, false);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
            object2 = this.e;
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
        }
        if ((object = this.e) != null) {
            object2 = new OpertaionVerticalDialogFragment$b(this, view);
            ((i)object).l((b)object2);
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.BottomDialogThemes;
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
            n8 = R$style.bottom_dialog_animations;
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
            layoutParams.height = -2;
            layoutParams.flags = 32;
            n10 = 0;
            object = null;
            window.setBackgroundDrawable(null);
            window.setAttributes(layoutParams);
        }
        return c9;
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        super.onViewCreated(view, bundle);
        this.o0(view);
    }
}

