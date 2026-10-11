/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.ui.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentManager;
import com.blankj.utilcode.util.y;
import com.tn.lib.dialog.BaseDialog;
import com.transsion.baseui.R$style;
import com.transsion.player.longvideo.R$id;
import com.transsion.player.longvideo.R$layout;
import com.transsion.player.longvideo.ui.dialog.LongVodTvProDialog$a;
import com.transsion.player.longvideo.ui.dialog.f;
import com.transsion.player.longvideo.view.LongVodTvProPanelView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class LongVodTvProDialog
extends BaseDialog {
    public static final LongVodTvProDialog$a e;
    private String a;
    private LongVodTvProPanelView b;
    private Function0 c;
    private int d;

    static {
        LongVodTvProDialog$a longVodTvProDialog$a;
        e = longVodTvProDialog$a = new LongVodTvProDialog$a(null);
    }

    public LongVodTvProDialog() {
        int n8 = R$layout.long_vod_tv_pro_dialog;
        super(n8);
    }

    public static /* synthetic */ Unit Z(LongVodTvProDialog longVodTvProDialog) {
        return LongVodTvProDialog.a0(longVodTvProDialog);
    }

    private static final Unit a0(LongVodTvProDialog longVodTvProDialog) {
        longVodTvProDialog.dismissAllowingStateLoss();
        return Unit.a;
    }

    public final LongVodTvProDialog b0(Function0 function0) {
        Intrinsics.h(function0, "callback");
        this.c = function0;
        return this;
    }

    public final LongVodTvProDialog c0(String string2) {
        this.a = string2;
        return this;
    }

    public final LongVodTvProDialog d0(int n8) {
        this.d = n8;
        return this;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.BottomDialogTheme;
        this.setStyle(0, n8);
    }

    public void onDestroy() {
        Function0 function0 = this.c;
        if (function0 != null) {
            function0.invoke();
        }
        this.c = null;
        super.onDestroy();
    }

    public void onDestroyView() {
        LongVodTvProPanelView longVodTvProPanelView = this.b;
        if (longVodTvProPanelView != null) {
            longVodTvProPanelView.destroyWebFragment();
        }
        this.b = null;
        super.onDestroyView();
    }

    public void onResume() {
        super.onResume();
        Object object = this.getDialog();
        if (object != null && (object = ((Dialog)object).getWindow()) != null) {
            ((Window)object).setGravity(80);
            ((Window)object).clearFlags(2);
            WindowManager.LayoutParams layoutParams = ((Window)object).getAttributes();
            layoutParams.dimAmount = 0.0f;
            ((Window)object).setAttributes(layoutParams);
            float f9 = y.c();
            float f10 = 0.75f;
            int n8 = (int)(f9 *= f10);
            int n9 = this.d;
            if (n9 > 0) {
                n8 = Math.min(n8, n9);
            }
            n9 = -1;
            f10 = 0.0f / 0.0f;
            ((Window)object).setLayout(n9, n8);
            n8 = 0;
            f9 = 0.0f;
            layoutParams = null;
            ((Window)object).setBackgroundDrawable(null);
        }
    }

    public void onViewCreated(View view, Bundle object) {
        Intrinsics.h(view, "view");
        super.onViewCreated(view, (Bundle)object);
        int n8 = R$id.tvProPanel;
        view = (LongVodTvProPanelView)view.findViewById(n8);
        object = this.getChildFragmentManager();
        Intrinsics.g(object, "getChildFragmentManager(...)");
        String string2 = this.a;
        f f9 = new f(this);
        ((LongVodTvProPanelView)view).bind((FragmentManager)object, string2, f9);
        this.b = view;
    }
}

