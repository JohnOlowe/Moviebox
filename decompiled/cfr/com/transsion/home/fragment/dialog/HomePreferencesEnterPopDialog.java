/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.noober.background.view.BLTextView;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.preferences.b;
import com.transsion.home.bean.HomePreferencesConfig;
import com.transsion.home.bean.HomePreferencesSelectType;
import com.transsion.home.fragment.dialog.HomePreferencesEnterPopDialog$a;
import com.transsion.home.fragment.dialog.l;
import com.transsion.home.fragment.dialog.m;
import com.transsion.home.fragment.dialog.n;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class HomePreferencesEnterPopDialog
extends BaseDialog {
    public static final HomePreferencesEnterPopDialog$a g;
    public static final int h;
    private HomePreferencesConfig c;
    private final Set d;
    private Function0 e;
    private Function1 f;

    static {
        HomePreferencesEnterPopDialog$a homePreferencesEnterPopDialog$a;
        g = homePreferencesEnterPopDialog$a = new HomePreferencesEnterPopDialog$a(null);
        h = 8;
    }

    public HomePreferencesEnterPopDialog() {
        LinkedHashSet linkedHashSet;
        int n8 = R$layout.dialog_home_preferences_enter_pop;
        super(n8);
        this.d = linkedHashSet = new LinkedHashSet();
    }

    public static /* synthetic */ void n0(HomePreferencesEnterPopDialog homePreferencesEnterPopDialog, View view) {
        HomePreferencesEnterPopDialog.r0(homePreferencesEnterPopDialog, view);
    }

    public static /* synthetic */ void o0(HomePreferencesEnterPopDialog homePreferencesEnterPopDialog, View view) {
        HomePreferencesEnterPopDialog.s0(homePreferencesEnterPopDialog, view);
    }

    public static /* synthetic */ Unit p0(HomePreferencesEnterPopDialog homePreferencesEnterPopDialog, BLTextView bLTextView) {
        return HomePreferencesEnterPopDialog.q0(homePreferencesEnterPopDialog, bLTextView);
    }

    private static final Unit q0(HomePreferencesEnterPopDialog homePreferencesEnterPopDialog, BLTextView bLTextView) {
        homePreferencesEnterPopDialog.w0(bLTextView);
        return Unit.a;
    }

    private static final void r0(HomePreferencesEnterPopDialog homePreferencesEnterPopDialog, View object) {
        object = homePreferencesEnterPopDialog.d;
        boolean bl = object.isEmpty();
        if (bl) {
            return;
        }
        object = homePreferencesEnterPopDialog.f;
        if (object != null) {
            List list2 = CollectionsKt.R0(homePreferencesEnterPopDialog.d);
            object.invoke(list2);
        }
        homePreferencesEnterPopDialog.dismissAllowingStateLoss();
    }

    private static final void s0(HomePreferencesEnterPopDialog homePreferencesEnterPopDialog, View object) {
        object = homePreferencesEnterPopDialog.e;
        if (object != null) {
            object.invoke();
        }
        homePreferencesEnterPopDialog.dismissAllowingStateLoss();
    }

    private final void w0(BLTextView bLTextView) {
        if (bLTextView != null) {
            float f9;
            Set set = this.d;
            int n8 = set.isEmpty();
            if (n8 != 0) {
                n8 = 0x3F000000;
                f9 = 0.5f;
            } else {
                n8 = 1065353216;
                f9 = 1.0f;
            }
            bLTextView.setAlpha(f9);
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.BottomDialogTheme;
        this.setStyle(0, n8);
    }

    public void onViewCreated(View view, Bundle object) {
        boolean bl;
        int n8;
        Intrinsics.h(view, "view");
        super.onViewCreated(view, (Bundle)object);
        object = this.getDialog();
        if (object != null) {
            ((Dialog)object).setCancelable(false);
        }
        if ((object = this.getDialog()) != null && (object = ((Dialog)object).getWindow()) != null) {
            int bl2 = -2;
            ((Window)object).setLayout(-1, bl2);
            n8 = 80;
            ((Window)object).setGravity(n8);
        }
        if ((object = this.c) == null) {
            return;
        }
        n8 = R$id.tvTitle;
        TextView textView = (TextView)view.findViewById(n8);
        Object object2 = ((HomePreferencesConfig)object).getTitle();
        textView.setText((CharSequence)object2);
        n8 = R$id.tvSubtitle;
        textView = (TextView)view.findViewById(n8);
        object2 = ((HomePreferencesConfig)object).getSubTitle();
        if (object2 != null && !(bl = StringsKt.q0((CharSequence)object2))) {
            object2 = ((HomePreferencesConfig)object).getSubTitle();
            textView.setText((CharSequence)object2);
            textView.setVisibility(0);
        } else {
            int n9 = 8;
            textView.setVisibility(n9);
        }
        n8 = R$id.btnConfirm;
        textView = (BLTextView)view.findViewById(n8);
        this.w0((BLTextView)textView);
        object2 = ((HomePreferencesConfig)object).getSelectType();
        Object object3 = HomePreferencesSelectType.SINGLE.getValue();
        boolean bl3 = Intrinsics.c(object2, object3);
        Object object4 = this.d;
        int n10 = ((HomePreferencesConfig)object).getMaxSelectNum();
        l l8 = new l(this, (BLTextView)textView);
        object3 = new b((Set)object4, bl3, n10, l8);
        object = CollectionsKt.U0(((HomePreferencesConfig)object).getOptions());
        ((BaseQuickAdapter)object3).p1((List)object);
        int n11 = R$id.rvTags;
        object = (RecyclerView)view.findViewById(n11);
        object4 = view.getContext();
        object2 = new FlexboxLayoutManager((Context)object4);
        ((FlexboxLayoutManager)object2).c0(0);
        ((FlexboxLayoutManager)object2).d0(1);
        ((FlexboxLayoutManager)object2).e0(2);
        ((FlexboxLayoutManager)object2).b0(0);
        ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
        ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object3);
        ((RecyclerView)object).setNestedScrollingEnabled(false);
        object = new m(this);
        textView.setOnClickListener((View.OnClickListener)object);
        n11 = R$id.btnSkip;
        view = view.findViewById(n11);
        object = new n(this);
        view.setOnClickListener((View.OnClickListener)object);
    }

    public final void t0(HomePreferencesConfig homePreferencesConfig) {
        Intrinsics.h(homePreferencesConfig, "config");
        this.c = homePreferencesConfig;
        this.d.clear();
    }

    public final void u0(Function1 function1) {
        this.f = function1;
    }

    public final void v0(Function0 function0) {
        this.e = function0;
    }
}

