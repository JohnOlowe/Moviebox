/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.view;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import com.blankj.utilcode.util.d;
import com.blankj.utilcode.util.y;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.home.view.SearchGuideDialog$a;
import com.transsion.home.view.SearchGuideDialog$b;
import com.transsion.home.view.f;
import gl.h;
import hj.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class SearchGuideDialog
extends BaseDialog {
    public static final SearchGuideDialog$a f;
    public static final int g;
    private static boolean h;
    private h c;
    private Function0 d;
    private ConstraintLayout$b e;

    static {
        SearchGuideDialog$a searchGuideDialog$a;
        f = searchGuideDialog$a = new SearchGuideDialog$a(null);
        g = 8;
    }

    private final void initView() {
        int n8;
        ViewGroup.LayoutParams layoutParams;
        Object object = this.getDialog();
        Object object2 = null;
        if (object != null && (object = ((Dialog)object).getWindow()) != null) {
            ((Window)object).setBackgroundDrawable(null);
            layoutParams = ((Window)object).getAttributes();
            if (layoutParams != null) {
                ((WindowManager.LayoutParams)layoutParams).gravity = n8 = 17;
            }
            if ((layoutParams = ((Window)object).getAttributes()) != null) {
                ((WindowManager.LayoutParams)layoutParams).width = n8 = y.e();
            }
            if ((layoutParams = ((Window)object).getAttributes()) != null) {
                ((WindowManager.LayoutParams)layoutParams).height = n8 = y.c();
            }
            float f9 = 0.5f;
            ((Window)object).setDimAmount(f9);
        }
        if ((object = this.c) != null && (object = ((h)object).e) != null) {
            layoutParams = ((View)object).getLayoutParams();
            Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            layoutParams = (ConstraintLayout$b)layoutParams;
            Object object3 = this.e;
            if (object3 != null) {
                Intrinsics.e(object3);
                n8 = ((ViewGroup.MarginLayoutParams)object3).topMargin;
                int n9 = com.blankj.utilcode.util.d.c();
                ((ViewGroup.MarginLayoutParams)layoutParams).topMargin = n8 -= n9;
                object3 = this.e;
                Intrinsics.e(object3);
                ((ViewGroup.MarginLayoutParams)layoutParams).width = n8 = ((ViewGroup.MarginLayoutParams)object3).width;
                object3 = this.e;
                Intrinsics.e(object3);
                ((ViewGroup.MarginLayoutParams)layoutParams).height = n8 = ((ViewGroup.MarginLayoutParams)object3).height;
                object3 = this.e;
                Intrinsics.e(object3);
                n8 = ((ViewGroup.MarginLayoutParams)object3).getMarginStart();
                ((ViewGroup.MarginLayoutParams)layoutParams).setMarginStart(n8);
                object3 = a.a;
                Object object4 = this.e;
                Intrinsics.e(object4);
                n9 = ((ViewGroup.MarginLayoutParams)object4).getMarginStart();
                StringBuilder stringBuilder = new StringBuilder();
                String string2 = "the searchLayoutParam.marginStart is ";
                stringBuilder.append(string2);
                stringBuilder.append(n9);
                object4 = stringBuilder.toString();
                stringBuilder = null;
                int n10 = 2;
                a$a.g((a$a)object3, (String)object4, false, n10, null);
            }
            ((View)object).setLayoutParams(layoutParams);
        }
        if ((object = this.c) != null && (object = ((h)object).c) != null && (object = ((View)object).getViewTreeObserver()) != null) {
            object2 = new SearchGuideDialog$b(this);
            ((ViewTreeObserver)object).addOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener)object2);
        }
        if ((object = this.c) != null && (object = ((h)object).e) != null) {
            object2 = new f(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
    }

    public static /* synthetic */ void n0(SearchGuideDialog searchGuideDialog, View view) {
        SearchGuideDialog.p0(searchGuideDialog, view);
    }

    public static final /* synthetic */ h o0(SearchGuideDialog searchGuideDialog) {
        return searchGuideDialog.c;
    }

    private static final void p0(SearchGuideDialog searchGuideDialog, View object) {
        object = a.a;
        int n8 = 2;
        String string2 = "the search button is clicked";
        a$a.g((a$a)object, string2, false, n8, null);
        object = searchGuideDialog.d;
        if (object != null) {
            object = (Unit)object.invoke();
        }
        searchGuideDialog.dismiss();
    }

    public String d0() {
        return "POSITION_SEARCH";
    }

    public b newLogViewConfig() {
        b b9 = new b("OneClickToDownloadDialog", false, 2, null);
        return b9;
    }

    public View onCreateView(LayoutInflater object, ViewGroup object2, Bundle bundle) {
        boolean bl;
        object2 = "inflater";
        Intrinsics.h(object, (String)object2);
        this.c = object = gl.h.c((LayoutInflater)object);
        h = bl = true;
        object = object != null ? ((h)object).b() : null;
        return object;
    }

    public void onResume() {
        super.onResume();
        Dialog dialog = this.getDialog();
        if (dialog != null) {
            dialog.setCancelable(false);
        }
    }

    public void onViewCreated(View object, Bundle bundle) {
        Intrinsics.h(object, "view");
        super.onViewCreated((View)object, bundle);
        this.initView();
        object = a.a;
        String string2 = this.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> onCreate()");
        string2 = stringBuilder.toString();
        int n8 = 2;
        a$a.g((a$a)object, string2, false, n8, null);
        if (bundle != null) {
            this.dismissAllowingStateLoss();
        }
    }
}

