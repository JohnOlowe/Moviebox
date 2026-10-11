/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.a0;
import com.gyf.immersionbar.BarHide;
import com.gyf.immersionbar.ImmersionBar;
import com.tn.lib.view.SwitchButton;
import com.tn.lib.view.SwitchButton$d;
import com.transsion.baselib.report.launch.b;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.player.longvideo.ui.dialog.g;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$layout;
import com.transsnet.downloader.R$style;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import ox.e;
import ox.e$a;
import ox.e$b;

public final class PlayerSettingDialog
extends BaseDialog {
    public static /* synthetic */ void n0(PlayerSettingDialog playerSettingDialog, SwitchButton switchButton, boolean bl) {
        PlayerSettingDialog.o0(playerSettingDialog, switchButton, bl);
    }

    private static final void o0(PlayerSettingDialog playerSettingDialog, SwitchButton switchButton, boolean bl) {
        b.a.b().putBoolean("k_pip_enable", bl);
        playerSettingDialog.p0(bl);
    }

    private final void p0(boolean bl) {
        int n8;
        e$a e$a;
        e e9;
        int n9;
        Context context = this.getContext();
        boolean bl2 = context instanceof FragmentActivity;
        if (bl2 && (n9 = (e9 = (e$a = e.a).b()).g()) != 0 && (n9 = Build.VERSION.SDK_INT) >= (n8 = 31)) {
            e e10 = e$a.b();
            Context context2 = context;
            context2 = (FragmentActivity)context;
            int n10 = 8;
            e$b.c(e10, (FragmentActivity)context2, false, bl, null, n10, null);
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.DownloadBottomDialogTheme;
        this.setStyle(0, n8);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.h(layoutInflater, "inflater");
        int n8 = R$layout.dialog_player_setting_layout;
        return layoutInflater.inflate(n8, viewGroup, false);
    }

    public void onViewCreated(View view, Bundle object) {
        Object object2 = "view";
        Intrinsics.h(view, object2);
        super.onViewCreated(view, (Bundle)object);
        object = this.getDialog();
        if (object != null && (object = ((Dialog)object).getWindow()) != null) {
            float f9;
            int n8 = c.f();
            n8 = n8 != 0 ? com.tn.lib.widget.R$style.ActionSheetDialogLeft : com.tn.lib.widget.R$style.ActionSheetDialogRight;
            ((Window)object).setWindowAnimations(n8);
            n8 = c.f() ? 1 : 0;
            if (n8 != 0) {
                n8 = 0x800003;
                f9 = 1.1754948E-38f;
            } else {
                n8 = 0x800005;
                f9 = 1.175495E-38f;
            }
            ((Window)object).setGravity(n8);
            ((Window)object).setDimAmount(0.0f);
            ((Window)object).setBackgroundDrawable(null);
            f9 = 260.0f;
            n8 = a0.a(f9);
            int n9 = -1;
            ((Window)object).setLayout(n8, n9);
            object = ImmersionBar.with(this);
            object2 = BarHide.FLAG_HIDE_BAR;
            ((ImmersionBar)object).hideBar((BarHide)((Object)object2));
            ((ImmersionBar)object).init();
        }
        int bl = R$id.switchBtn;
        view = (SwitchButton)view.findViewById(bl);
        boolean bl2 = b.a.b().getBoolean("k_pip_enable", true);
        ((SwitchButton)view).setChecked(bl2);
        object = new g(this);
        ((SwitchButton)view).setOnCheckedChangeListener((SwitchButton$d)object);
    }
}

