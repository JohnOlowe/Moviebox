/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.activity;

import ak.x;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import com.therouter.TheRouter;
import com.tn.lib.view.TitleLayout;
import com.tn.lib.widget.R$mipmap;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.activity.a;
import com.transsnet.downloader.activity.b;
import com.transsnet.downloader.dialog.TransferGuideDialog;
import com.transsnet.downloader.fragment.TransferMainFragment;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import py.e;

public final class TransferActivity
extends BaseNewActivity {
    public static /* synthetic */ void F0(TransferActivity transferActivity, View view) {
        TransferActivity.I0(transferActivity, view);
    }

    public static /* synthetic */ void G0(TransferActivity transferActivity, View view) {
        TransferActivity.J0(transferActivity, view);
    }

    private static final void I0(TransferActivity transferActivity, View view) {
        transferActivity.finish();
    }

    private static final void J0(TransferActivity transferActivity, View view) {
        TransferGuideDialog.f.b().k0(transferActivity, "TransferGuideDialog");
    }

    public e H0() {
        e e9 = e.c(this.getLayoutInflater());
        Intrinsics.g(e9, "inflate(...)");
        return e9;
    }

    public String i0() {
        return "";
    }

    public boolean isStatusDark() {
        return x.a.a() ^ true;
    }

    public boolean isTranslucent() {
        return true;
    }

    public void n0() {
    }

    public void o0() {
        TitleLayout titleLayout = ((e)this.getMViewBinding()).c;
        titleLayout.setBackVisible(true);
        Object object = new a(this);
        titleLayout.setLeftOnclick((View.OnClickListener)object);
        int n8 = R$mipmap.ic_transfer_tips_hint;
        titleLayout.setRightView(n8);
        object = titleLayout.getRightImageView();
        if (object != null) {
            b b9 = new b(this);
            ((View)object).setOnClickListener(b9);
        }
        Intrinsics.e(titleLayout);
        c.e(titleLayout);
    }

    protected void onCreate(Bundle object) {
        TheRouter.l(this);
        super.onCreate((Bundle)object);
        if (object == null) {
            object = TransferMainFragment.k.a();
            w w8 = this.getSupportFragmentManager().p();
            int n8 = R$id.fl_container;
            object = w8.s(n8, (Fragment)object);
            ((w)object).l();
        }
    }

    public void p0() {
    }

    public boolean q0() {
        return false;
    }

    public boolean r0() {
        return false;
    }

    public void retryLoadData() {
    }

    public void s0() {
    }
}

