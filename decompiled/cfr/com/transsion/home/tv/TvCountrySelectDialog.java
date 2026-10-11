/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextWatcher;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsCompat$Type;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.noober.background.view.BLConstraintLayout;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseViewBindingDialog;
import com.transsion.home.tv.TvCountrySelectDialog$a;
import com.transsion.home.tv.TvCountrySelectDialog$b;
import com.transsion.home.tv.TvCountrySelectDialog$bindingInflater$1;
import com.transsion.home.tv.adapter.l;
import com.transsion.home.tv.b;
import com.transsion.home.tv.bean.CountryItem;
import com.transsion.home.tv.c;
import com.transsion.home.tv.d;
import com.transsion.home.tv.e;
import gl.i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;
import lg.a$a;

public final class TvCountrySelectDialog
extends BaseViewBindingDialog {
    public static final TvCountrySelectDialog$a j;
    public static final int k;
    private Function1 d;
    private Function0 e;
    private final l f;
    private List g;
    private int h;
    private String i;

    static {
        TvCountrySelectDialog$a tvCountrySelectDialog$a;
        j = tvCountrySelectDialog$a = new TvCountrySelectDialog$a(null);
        k = 8;
    }

    public TvCountrySelectDialog() {
        Object object = new l();
        this.f = object;
        this.g = object = CollectionsKt.l();
    }

    private final void A0(i i8) {
        RecyclerView recyclerView = i8.g;
        Intrinsics.g(recyclerView, "rvCountries");
        int n8 = recyclerView.getPaddingBottom();
        BLConstraintLayout bLConstraintLayout = i8.b();
        e e9 = new e(recyclerView, n8);
        ViewCompat.setOnApplyWindowInsetsListener(bLConstraintLayout, e9);
        ViewCompat.requestApplyInsets(i8.b());
    }

    private static final WindowInsetsCompat B0(RecyclerView recyclerView, int n8, View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.h(view, "<unused var>");
        Intrinsics.h(windowInsetsCompat, "insets");
        int n9 = WindowInsetsCompat$Type.navigationBars();
        n9 = windowInsetsCompat.getInsets((int)n9).d;
        int n10 = recyclerView.getPaddingLeft();
        int n11 = recyclerView.getPaddingTop();
        int n12 = recyclerView.getPaddingRight();
        recyclerView.setPadding(n10, n11, n12, n8 += n9);
        return windowInsetsCompat;
    }

    private final void C0(i object) {
        object = ((i)object).g;
        Context context = ((View)object).getContext();
        Object object2 = new NpaLinearLayoutManager(context);
        ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
        ((RecyclerView)object).setItemAnimator(null);
        object2 = this.f;
        ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
        ((RecyclerView)object).setClipToPadding(true);
        object = this.f;
        object2 = this.i;
        ((l)object).D1((String)object2);
        object = this.f;
        object2 = this.g;
        ((BaseQuickAdapter)object).n1((Collection)object2);
        object = this.f;
        object2 = new d(this);
        ((BaseQuickAdapter)object).w1((p6.d)object2);
    }

    private static final void D0(TvCountrySelectDialog tvCountrySelectDialog, BaseQuickAdapter object, View object2, int n8) {
        CharSequence charSequence = "<unused var>";
        Intrinsics.h(object, (String)charSequence);
        Intrinsics.h(object2, (String)charSequence);
        object = (CountryItem)tvCountrySelectDialog.f.f0(n8);
        if (object == null) {
            return;
        }
        object2 = a.a;
        String string2 = ((CountryItem)object).getCountryName();
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("country selected: ");
        ((StringBuilder)charSequence).append(string2);
        string2 = ((StringBuilder)charSequence).toString();
        charSequence = null;
        String string3 = "TvCountrySelectDialog";
        ((a$a)object2).c(string3, string2, false);
        object2 = tvCountrySelectDialog.d;
        if (object2 != null) {
            object2.invoke(object);
        }
        tvCountrySelectDialog.dismissAllowingStateLoss();
    }

    private final void E0(i i8) {
        View view = i8.b;
        Object object = new TvCountrySelectDialog$b(i8, this);
        ((TextView)view).addTextChangedListener((TextWatcher)object);
        view = i8.d;
        object = new c(i8);
        view.setOnClickListener((View.OnClickListener)object);
    }

    private static final void F0(i i8, View view) {
        i8.b.setText("");
    }

    public static /* synthetic */ void p0(i i8, View view) {
        TvCountrySelectDialog.F0(i8, view);
    }

    public static /* synthetic */ void q0(TvCountrySelectDialog tvCountrySelectDialog, View view) {
        TvCountrySelectDialog.w0(tvCountrySelectDialog, view);
    }

    public static /* synthetic */ void r0(TvCountrySelectDialog tvCountrySelectDialog, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        TvCountrySelectDialog.D0(tvCountrySelectDialog, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ WindowInsetsCompat s0(RecyclerView recyclerView, int n8, View view, WindowInsetsCompat windowInsetsCompat) {
        return TvCountrySelectDialog.B0(recyclerView, n8, view, windowInsetsCompat);
    }

    public static final /* synthetic */ List t0(TvCountrySelectDialog tvCountrySelectDialog, String string2) {
        return tvCountrySelectDialog.v0(string2);
    }

    public static final /* synthetic */ l u0(TvCountrySelectDialog tvCountrySelectDialog) {
        return tvCountrySelectDialog.f;
    }

    private final List v0(String string2) {
        boolean bl;
        int n8 = string2.length();
        if (n8 == 0) {
            return this.g;
        }
        Object object = Locale.ROOT;
        string2 = string2.toLowerCase((Locale)object);
        object = "toLowerCase(...)";
        Intrinsics.g(string2, (String)object);
        Object object2 = this.g;
        ArrayList arrayList = new ArrayList();
        object2 = object2.iterator();
        while (bl = object2.hasNext()) {
            boolean bl2;
            boolean bl3;
            Object object3;
            Object e9 = object2.next();
            Object object4 = e9;
            object4 = (CountryItem)e9;
            Object object5 = ((CountryItem)object4).getCountryName();
            if (object5 != null) {
                object3 = Locale.ROOT;
                object5 = ((String)object5).toLowerCase((Locale)object3);
                Intrinsics.g(object5, (String)object);
            } else {
                bl3 = false;
                object5 = null;
            }
            object3 = "";
            if (object5 == null) {
                object5 = object3;
            }
            if ((object4 = ((CountryItem)object4).getCountryCode()) != null) {
                Locale locale = Locale.ROOT;
                object4 = ((String)object4).toLowerCase(locale);
                Intrinsics.g(object4, (String)object);
            } else {
                bl2 = false;
                object4 = null;
            }
            if (object4 != null) {
                object3 = object4;
            }
            bl2 = false;
            object4 = null;
            int n9 = 2;
            boolean bl4 = StringsKt.W((String)object5, string2, false, n9, null);
            if (!bl4 && !(bl3 = Intrinsics.c(object5, string2)) && !(bl2 = StringsKt.W((String)object3, string2, false, n9, null)) && !(bl2 = Intrinsics.c(object3, string2))) continue;
            arrayList.add(e9);
        }
        return arrayList;
    }

    private static final void w0(TvCountrySelectDialog tvCountrySelectDialog, View view) {
        tvCountrySelectDialog.dismissAllowingStateLoss();
    }

    private final void z0() {
        int n8 = this.h;
        if (n8 <= 0) {
            return;
        }
        Object object = this.getDialog();
        if (object != null && (object = ((Dialog)object).getWindow()) != null) {
            int n9 = this.h;
            ((Window)object).setLayout(-1, n9);
            int n10 = 80;
            ((Window)object).setGravity(n10);
        }
    }

    public Function3 n0() {
        return TvCountrySelectDialog$bindingInflater$1.INSTANCE;
    }

    public void onCreate(Bundle object) {
        int n8 = R$style.BottomDialogTheme;
        this.setStyle(0, n8);
        super.onCreate((Bundle)object);
        object = this.getArguments();
        if (object != null) {
            ArrayList arrayList = ((Bundle)object).getParcelableArrayList("arg_countries");
            if (arrayList == null) {
                arrayList = CollectionsKt.l();
            }
            this.g = arrayList;
            this.h = n8 = ((BaseBundle)object).getInt("arg_height", 0);
            arrayList = "arg_selected_code";
            this.i = object = ((BaseBundle)object).getString((String)((Object)arrayList));
        }
    }

    public void onDismiss(DialogInterface object) {
        String string2 = "dialog";
        Intrinsics.h(object, string2);
        super.onDismiss((DialogInterface)object);
        object = this.e;
        if (object != null) {
            object.invoke();
        }
    }

    public void onViewCreated(View object, Bundle object2) {
        String string2 = "view";
        Intrinsics.h(object, string2);
        super.onViewCreated((View)object, (Bundle)object2);
        object = (i)this.o0();
        if (object == null) {
            return;
        }
        this.z0();
        this.C0((i)object);
        this.A0((i)object);
        this.E0((i)object);
        object = ((i)object).e;
        object2 = new b(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }

    public final void x0(Function1 function1) {
        this.d = function1;
    }

    public final void y0(Function0 function0) {
        this.e = function0;
    }
}

