/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.R$style;
import com.transsion.home.bean.HomeTabItem;
import com.transsion.home.fragment.dialog.CategoryDiscoverDialog$a;
import com.transsion.home.fragment.dialog.CategoryDiscoverDialog$b;
import com.transsion.home.fragment.dialog.CategoryDiscoverDialog$c;
import com.transsion.home.fragment.dialog.a;
import com.transsion.home.fragment.dialog.b;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p6.d;

public final class CategoryDiscoverDialog
extends BaseDialog {
    public static final CategoryDiscoverDialog$b f;
    public static final int g;
    private int c;
    private Function1 d;
    private List e;

    static {
        CategoryDiscoverDialog$b categoryDiscoverDialog$b;
        f = categoryDiscoverDialog$b = new CategoryDiscoverDialog$b(null);
        g = 8;
    }

    public CategoryDiscoverDialog() {
        ArrayList arrayList;
        this.e = arrayList = new ArrayList();
    }

    public static /* synthetic */ void n0(CategoryDiscoverDialog categoryDiscoverDialog, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        CategoryDiscoverDialog.u0(categoryDiscoverDialog, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void o0(CategoryDiscoverDialog categoryDiscoverDialog, View view) {
        CategoryDiscoverDialog.p0(categoryDiscoverDialog, view);
    }

    private static final void p0(CategoryDiscoverDialog categoryDiscoverDialog, View view) {
        categoryDiscoverDialog.dismissAllowingStateLoss();
    }

    private final void t0(View view) {
        int n8 = R$id.rvCategories;
        view = (RecyclerView)view.findViewById(n8);
        Object object = view.getContext();
        int n9 = 2;
        Object object2 = new GridLayoutManager((Context)object, n9);
        ((RecyclerView)view).setLayoutManager((RecyclerView$m)object2);
        object = this.e;
        int n10 = this.c;
        object2 = new CategoryDiscoverDialog$a((List)object, n10);
        object = new b(this);
        ((BaseQuickAdapter)object2).w1((d)object);
        ((RecyclerView)view).setAdapter((RecyclerView$Adapter)object2);
        int n11 = a0.a(12.0f);
        object2 = new CategoryDiscoverDialog$c(n9, n11, true);
        ((RecyclerView)view).addItemDecoration((RecyclerView$l)object2);
    }

    private static final void u0(CategoryDiscoverDialog object, BaseQuickAdapter object2, View view, int n8) {
        Intrinsics.h(object2, "adapter");
        String string2 = "<unused var>";
        Intrinsics.h(view, string2);
        ((DialogFragment)object).dismissAllowingStateLoss();
        object = ((CategoryDiscoverDialog)object).d;
        if (object != null) {
            boolean bl = (object2 = CollectionsKt.l0(((BaseQuickAdapter)object2).getData(), n8)) instanceof HomeTabItem;
            object2 = bl ? (HomeTabItem)object2 : null;
            object.invoke(object2);
        }
    }

    public void onActivityCreated(Bundle bundle) {
        String string2;
        boolean bl;
        super.onActivityCreated(bundle);
        if (bundle != null && (bl = bundle.getBoolean(string2 = "category_discover", false))) {
            this.dismissAllowingStateLoss();
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        Intrinsics.h(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        this.dismissAllowingStateLoss();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.FullScreenDialogFromBottom;
        this.setStyle(0, n8);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.h(layoutInflater, "inflater");
        int n8 = R$layout.dialog_category_discover_layout;
        return layoutInflater.inflate(n8, viewGroup, false);
    }

    public void onResume() {
        super.onResume();
    }

    public void onSaveInstanceState(Bundle bundle) {
        Intrinsics.h(bundle, "outState");
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("category_discover", true);
    }

    public void onViewCreated(View view, Bundle object) {
        Object object2 = "view";
        Intrinsics.h(view, (String)object2);
        super.onViewCreated(view, (Bundle)object);
        object = this.getDialog();
        if (object != null && (object = ((Dialog)object).getWindow()) != null) {
            int n8 = -2;
            ((Window)object).setLayout(-1, n8);
            int n9 = 80;
            ((Window)object).setGravity(n9);
        }
        int n10 = R$id.btnClose;
        object = view.findViewById(n10);
        object2 = new a(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        this.t0(view);
    }

    public final void q0(Function1 function1) {
        Intrinsics.h(function1, "callback");
        this.d = function1;
    }

    public final void r0(int n8) {
        this.c = n8;
    }

    public final void s0(List collection) {
        if (collection == null) {
            return;
        }
        List list2 = this.e;
        collection = CollectionsKt.f0(collection);
        list2.addAll(collection);
    }
}

