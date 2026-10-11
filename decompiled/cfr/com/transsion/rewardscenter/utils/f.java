/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.utils;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageButton;
import androidx.fragment.app.Fragment;
import com.transsion.rewardscenter.R$id;
import com.transsion.rewardscenter.R$layout;
import com.transsion.rewardscenter.ui.RewardsCenterFragment;
import com.transsion.rewardscenter.utils.d;
import com.transsion.rewardscenter.utils.e;
import com.transsion.rewardscenterapi.SkuPoint;
import com.transsion.rewardscenterapi.TopUpType;
import kotlin.jvm.internal.Intrinsics;
import wp.a;

public abstract class f {
    public static /* synthetic */ void a(AlertDialog alertDialog, View view) {
        f.e(alertDialog, view);
    }

    public static /* synthetic */ void b(AlertDialog alertDialog, a a9, TopUpType topUpType, SkuPoint skuPoint, View view) {
        f.d(alertDialog, a9, topUpType, skuPoint, view);
    }

    public static final void c(a object, TopUpType object2, SkuPoint skuPoint) {
        Intrinsics.h(object, "config");
        Intrinsics.h(object2, "topUpType");
        Object object3 = (RewardsCenterFragment)((a)object).a().get();
        if (object3 == null) {
            return;
        }
        if ((object3 = ((Fragment)object3).getContext()) == null) {
            return;
        }
        Object object4 = LayoutInflater.from((Context)object3);
        int n8 = R$layout.dialog_payment_required;
        int n9 = 0;
        d d9 = null;
        object4 = ((LayoutInflater)object4).inflate(n8, null, false);
        Object object5 = new AlertDialog.Builder((Context)object3);
        Object object6 = ((Dialog)(object5 = ((AlertDialog.Builder)object5).setView((View)object4).create())).getWindow();
        if (object6 != null) {
            ColorDrawable colorDrawable = new ColorDrawable(0);
            ((Window)object6).setBackgroundDrawable(colorDrawable);
        }
        n9 = R$id.btn_complete_now;
        object6 = (Button)((View)object4).findViewById(n9);
        d9 = new d((AlertDialog)object5, (a)object, (TopUpType)((Object)object2), skuPoint);
        ((View)object6).setOnClickListener(d9);
        int n10 = R$id.iv_close;
        object = (ImageButton)((View)object4).findViewById(n10);
        object2 = new e((AlertDialog)object5);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        ((Dialog)object5).show();
        object = ((Dialog)object5).getWindow();
        if (object != null) {
            object2 = ((Context)object3).getResources().getDisplayMetrics();
            double d10 = ((DisplayMetrics)object2).widthPixels;
            double d11 = 0.8;
            int n11 = (int)(d10 *= d11);
            int n12 = -2;
            ((Window)object).setLayout(n11, n12);
        }
    }

    private static final void d(AlertDialog onCreateContextMenuListener, a a9, TopUpType topUpType, SkuPoint skuPoint, View view) {
        ((Dialog)onCreateContextMenuListener).dismiss();
        onCreateContextMenuListener = (RewardsCenterFragment)a9.a().get();
        if (onCreateContextMenuListener != null) {
            ((RewardsCenterFragment)onCreateContextMenuListener).J1(topUpType, skuPoint);
        }
    }

    private static final void e(AlertDialog alertDialog, View view) {
        alertDialog.dismiss();
    }
}

