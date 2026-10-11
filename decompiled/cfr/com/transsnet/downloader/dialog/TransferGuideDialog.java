/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.dialog;

import android.app.Dialog;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.viewpager2.widget.ViewPager2;
import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.blankj.utilcode.util.a0;
import com.tn.lib.view.indicator.BaseIndicator;
import com.tn.lib.view.indicator.a;
import com.tn.lib.widget.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.R$mipmap;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.dialog.TransferGuideDialog$a;
import com.transsnet.downloader.dialog.TransferGuideDialog$b;
import com.transsnet.downloader.dialog.TransferGuideDialog$c;
import com.transsnet.downloader.dialog.i0;
import com.transsnet.downloader.dialog.j0;
import com.transsnet.downloader.dialog.k0;
import kotlin.jvm.internal.Intrinsics;
import py.o;

public final class TransferGuideDialog
extends BaseDialog {
    public static final TransferGuideDialog$a f;
    private o c;
    private final Integer[] d;
    private final Integer[] e;

    static {
        TransferGuideDialog$a transferGuideDialog$a;
        f = transferGuideDialog$a = new TransferGuideDialog$a(null);
    }

    public TransferGuideDialog() {
        int n8 = R$layout.dialog_transfer_tips_layout;
        super(n8);
        Integer n9 = R$mipmap.image_transfer_tips_step1;
        Integer n10 = R$mipmap.image_transfer_tips_step2;
        Integer n11 = R$mipmap.image_transfer_tips_step3;
        int n12 = 3;
        Object object = new Integer[n12];
        object[0] = n9;
        n8 = 1;
        object[n8] = n10;
        int n13 = 2;
        object[n13] = n11;
        this.d = object;
        n11 = R$string.download_tab_transfer_tips_desc_1;
        object = R$string.download_tab_transfer_tips_desc_2;
        Integer n14 = R$string.download_tab_transfer_tips_desc_3;
        Integer[] integerArray = new Integer[n12];
        integerArray[0] = n11;
        integerArray[n8] = object;
        integerArray[n13] = n14;
        this.e = integerArray;
    }

    private final void initView() {
        float f9;
        int n8;
        Integer[] integerArray;
        Object object = this.c;
        if (object != null && (object = ((o)object).c) != null) {
            integerArray = new TransferGuideDialog$c(this);
            ((ViewPager2)object).registerOnPageChangeCallback((ViewPager2$OnPageChangeCallback)integerArray);
            Integer[] integerArray2 = this.d;
            integerArray = new TransferGuideDialog$b(integerArray2);
            ((ViewPager2)object).setAdapter((RecyclerView$Adapter)integerArray);
            n8 = 0;
            f9 = 0.0f;
            integerArray = null;
            ((ViewPager2)object).setCurrentItem(0);
        }
        if ((object = this.c) != null && (object = ((o)object).f) != null) {
            integerArray = new i0(this);
            ((View)object).setOnClickListener((View.OnClickListener)integerArray);
        }
        if ((object = this.c) != null && (object = ((o)object).e) != null) {
            integerArray = new j0(this);
            ((View)object).setOnClickListener((View.OnClickListener)integerArray);
        }
        if ((object = this.c) != null && (object = ((o)object).d) != null && (object = ((BaseIndicator)object).getIndicatorConfig()) != null) {
            n8 = Color.parseColor("#10A84D");
            ((a)object).s(n8);
            n8 = Color.parseColor("#66FFFFFF");
            ((a)object).q(n8);
            f9 = 8.0f;
            int n9 = a0.a(f9);
            ((a)object).r(n9);
            n8 = a0.a(f9);
            ((a)object).t(n8);
            integerArray = this.d;
            n8 = integerArray.length;
            ((a)object).n(n8);
        }
        if ((object = this.c) != null && (object = ((o)object).d) != null) {
            integerArray = new k0(this);
            ((View)object).post((Runnable)integerArray);
        }
    }

    public static /* synthetic */ void n0(TransferGuideDialog transferGuideDialog) {
        TransferGuideDialog.v0(transferGuideDialog);
    }

    public static /* synthetic */ void o0(TransferGuideDialog transferGuideDialog, View view) {
        TransferGuideDialog.t0(transferGuideDialog, view);
    }

    public static /* synthetic */ void p0(TransferGuideDialog transferGuideDialog, View view) {
        TransferGuideDialog.u0(transferGuideDialog, view);
    }

    public static final /* synthetic */ o q0(TransferGuideDialog transferGuideDialog) {
        return transferGuideDialog.c;
    }

    public static final /* synthetic */ Integer[] r0(TransferGuideDialog transferGuideDialog) {
        return transferGuideDialog.e;
    }

    public static final /* synthetic */ Integer[] s0(TransferGuideDialog transferGuideDialog) {
        return transferGuideDialog.d;
    }

    private static final void t0(TransferGuideDialog object, View object2) {
        int n8;
        object2 = ((TransferGuideDialog)object).c;
        if (object2 != null && (object2 = ((o)object2).c) != null) {
            n8 = ((ViewPager2)object2).getCurrentItem();
        } else {
            n8 = 0;
            object2 = null;
        }
        Integer[] integerArray = ((TransferGuideDialog)object).d;
        int n9 = integerArray.length + -1;
        if (n8 == n9) {
            ((DialogFragment)object).dismissAllowingStateLoss();
        } else {
            ++n8;
            object = ((TransferGuideDialog)object).c;
            if (object != null && (object = ((o)object).c) != null) {
                ((ViewPager2)object).setCurrentItem(n8);
            }
        }
    }

    private static final void u0(TransferGuideDialog transferGuideDialog, View view) {
        transferGuideDialog.dismissAllowingStateLoss();
    }

    private static final void v0(TransferGuideDialog object) {
        object = ((TransferGuideDialog)object).c;
        if (object != null && (object = ((o)object).d) != null) {
            ((View)object).requestLayout();
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.center_DialogStyle;
        this.setStyle(0, n8);
    }

    public void onViewCreated(View object, Bundle object2) {
        String string2 = "view";
        Intrinsics.h(object, string2);
        super.onViewCreated((View)object, (Bundle)object2);
        object2 = this.getDialog();
        if (object2 != null && (object2 = ((Dialog)object2).getWindow()) != null) {
            int bl = -1;
            int n8 = -2;
            ((Window)object2).setLayout(bl, n8);
        }
        if ((object2 = this.getDialog()) != null && (object2 = ((Dialog)object2).getWindow()) != null) {
            int n9 = 17;
            ((Window)object2).setGravity(n9);
        }
        if ((object2 = this.getDialog()) != null) {
            boolean bl = true;
            ((Dialog)object2).setCancelable(bl);
        }
        if ((object2 = this.getDialog()) != null) {
            boolean bl = false;
            string2 = null;
            ((Dialog)object2).setCanceledOnTouchOutside(false);
        }
        this.c = object = o.a((View)object);
        this.initView();
    }
}

