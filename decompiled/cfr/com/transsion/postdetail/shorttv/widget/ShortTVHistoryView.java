/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.u;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.tn.lib.widget.TnTextView;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.ShortTVRespData;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.shorttv.adapter.ShortTVHeaderViewAdapter;
import com.transsion.postdetail.shorttv.viewmodel.ShortTVContentViewModel;
import com.transsion.postdetail.shorttv.widget.ShortTVHistoryView$a;
import com.transsion.postdetail.shorttv.widget.ShortTVHistoryView$b;
import com.transsion.postdetail.shorttv.widget.ShortTVHistoryView$c;
import com.transsion.postdetail.shorttv.widget.ShortTVHistoryView$d;
import com.transsion.postdetail.shorttv.widget.ShortTVHistoryView$special$$inlined$viewModels$default$1;
import com.transsion.postdetail.shorttv.widget.ShortTVHistoryView$special$$inlined$viewModels$default$2;
import com.transsion.postdetail.shorttv.widget.ShortTVHistoryView$special$$inlined$viewModels$default$3;
import com.transsion.postdetail.shorttv.widget.i;
import com.transsion.postdetail.shorttv.widget.j;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.DownloadManagerApi$a;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import lg.a$a;
import p6.d;
import sj.a;
import sj.b;
import so.k0;

public final class ShortTVHistoryView
extends LinearLayout {
    public static final ShortTVHistoryView$a Companion;
    public static final String TYPE_HISTORY = "history";
    private final Fragment a;
    private final String b;
    private final com.transsion.postdetail.shorttv.j c;
    private final boolean d;
    private final int e;
    private final k0 f;
    private final Lazy g;
    private ShortTVHeaderViewAdapter h;
    private b i;
    private String j;

    static {
        ShortTVHistoryView$a shortTVHistoryView$a;
        Companion = shortTVHistoryView$a = new ShortTVHistoryView$a(null);
    }

    public ShortTVHistoryView(Fragment fragment, String string2, com.transsion.postdetail.shorttv.j j8, Context context) {
        Intrinsics.h(fragment, "fragment");
        Intrinsics.h(string2, "type");
        Intrinsics.h(j8, "recReport");
        Intrinsics.h(context, "context");
        this(fragment, string2, j8, context, null);
    }

    public ShortTVHistoryView(Fragment fragment, String string2, com.transsion.postdetail.shorttv.j j8, Context context, AttributeSet attributeSet) {
        Intrinsics.h(fragment, "fragment");
        Intrinsics.h(string2, "type");
        Intrinsics.h(j8, "recReport");
        Intrinsics.h(context, "context");
        this(fragment, string2, j8, context, attributeSet, 0);
    }

    public ShortTVHistoryView(Fragment object, String object2, com.transsion.postdetail.shorttv.j j8, Context context, AttributeSet object3, int n8) {
        Intrinsics.h(object, "fragment");
        Intrinsics.h(object2, "type");
        Intrinsics.h(j8, "recReport");
        Object object4 = "context";
        Intrinsics.h(context, (String)object4);
        super(context, (AttributeSet)object3, n8);
        this.a = object;
        this.b = object2;
        this.c = j8;
        object2 = Locale.getDefault();
        int n9 = TextUtils.getLayoutDirectionFromLocale((Locale)object2);
        int n10 = 1;
        if (n9 == n10) {
            n9 = n10;
        } else {
            n9 = 0;
            object2 = null;
        }
        this.d = n9;
        this.e = n9 = a0.a(8.0f);
        object2 = new ShortTVHistoryView$special$$inlined$viewModels$default$1((Fragment)object);
        object3 = Reflection.b(ShortTVContentViewModel.class);
        ShortTVHistoryView$special$$inlined$viewModels$default$2 shortTVHistoryView$special$$inlined$viewModels$default$2 = new ShortTVHistoryView$special$$inlined$viewModels$default$2((Function0)object2);
        object4 = new ShortTVHistoryView$special$$inlined$viewModels$default$3((Function0)object2, (Fragment)object);
        this.g = object = FragmentViewModelLazyKt.a((Fragment)object, (KClass)object3, shortTVHistoryView$special$$inlined$viewModels$default$2, (Function0)object4);
        this.j = "0";
        int n11 = R$layout.layout_short_tv_history;
        View.inflate(context, n11, this);
        object = k0.a(this);
        Intrinsics.g(object, "bind(...)");
        this.f = object;
        this.setOrientation(n10);
        this.c();
        this.e();
    }

    public static /* synthetic */ void a(ShortTVHistoryView shortTVHistoryView, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        ShortTVHistoryView.d(shortTVHistoryView, baseQuickAdapter, view, n8);
    }

    public static final /* synthetic */ int access$getDp8$p(ShortTVHistoryView shortTVHistoryView) {
        return shortTVHistoryView.e;
    }

    public static final /* synthetic */ ShortTVHeaderViewAdapter access$getHeaderAdapter$p(ShortTVHistoryView shortTVHistoryView) {
        return shortTVHistoryView.h;
    }

    public static final /* synthetic */ String access$getItemOptType(ShortTVHistoryView shortTVHistoryView) {
        return shortTVHistoryView.getItemOptType();
    }

    public static final /* synthetic */ com.transsion.postdetail.shorttv.j access$getRecReport$p(ShortTVHistoryView shortTVHistoryView) {
        return shortTVHistoryView.c;
    }

    public static final /* synthetic */ boolean access$isRTL$p(ShortTVHistoryView shortTVHistoryView) {
        return shortTVHistoryView.d;
    }

    public static /* synthetic */ Unit b(ShortTVHistoryView shortTVHistoryView, ShortTVRespData shortTVRespData) {
        return ShortTVHistoryView.f(shortTVHistoryView, shortTVRespData);
    }

    private final void c() {
        b b9;
        Object object = new ShortTVHistoryView$b(this);
        Object object2 = b9;
        this.i = b9 = new b(0.6f, (a)object, false, 4, null);
        object2 = new ShortTVHeaderViewAdapter(null, 1, null);
        Object object3 = new i(this);
        ((BaseQuickAdapter)object2).w1((d)object3);
        this.h = object2;
        object2 = this.f.b;
        object = ((View)object2).getContext();
        object3 = new NpaLinearLayoutManager((Context)object, 0, false);
        ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object3);
        object3 = new ShortTVHistoryView$c(this);
        ((RecyclerView)object2).addItemDecoration((RecyclerView$l)object3);
        object3 = this.h;
        ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object3);
        object3 = this.i;
        Intrinsics.e(object3);
        ((RecyclerView)object2).addOnScrollListener((RecyclerView$r)object3);
    }

    private static final void d(ShortTVHistoryView shortTVHistoryView, BaseQuickAdapter object, View object2, int n8) {
        Intrinsics.h(object, "adapter");
        String string2 = "<unused var>";
        Intrinsics.h(object2, string2);
        object = ((BaseQuickAdapter)object).getItem(n8);
        boolean bl = object instanceof Subject;
        if (bl) {
            object2 = shortTVHistoryView.c;
            object = (Subject)object;
            string2 = shortTVHistoryView.getItemOptType();
            String string3 = "minitv_explore";
            ((com.transsion.postdetail.shorttv.j)object2).b(string3, (Subject)object, n8, string2);
            shortTVHistoryView.g((Subject)object);
        }
    }

    private final void e() {
        Object object = this.b;
        Object object2 = TYPE_HISTORY;
        boolean bl = Intrinsics.c(object, object2);
        if (bl) {
            object = this.f.d;
            Intrinsics.g(object, "tvTitleTrending");
            int n8 = 8;
            ((View)object).setVisibility(n8);
            object = this.f.c;
            object2 = this.getContext();
            int n9 = R$string.short_tv_history_title;
            object2 = ((Context)object2).getString(n9);
            ((TextView)object).setText((CharSequence)object2);
            object = this.f.c;
            object2 = this.getContext();
            n9 = R$string.short_tv_history_title;
            object2 = ((Context)object2).getString(n9);
            ((TnTextView)object).setTextWithString((CharSequence)object2);
            object = this.getViewModel().i();
            object2 = this.a;
            j j8 = new j(this);
            ShortTVHistoryView$d shortTVHistoryView$d = new ShortTVHistoryView$d(j8);
            ((LiveData)object).j((u)object2, shortTVHistoryView$d);
        }
    }

    private static final Unit f(ShortTVHistoryView shortTVHistoryView, ShortTVRespData object) {
        if (object == null) {
            return Unit.a;
        }
        Object object2 = ((ShortTVRespData)object).getPager();
        if (object2 == null || (object2 = ((Pager)object2).getNextPage()) == null) {
            object2 = "0";
        }
        shortTVHistoryView.j = object2;
        object = ((ShortTVRespData)object).getItems();
        shortTVHistoryView.h((List)object);
        return Unit.a;
    }

    private final void g(Subject subject) {
        Object object;
        Object object2;
        boolean bl;
        Context context = this.getContext();
        if (context != null && (bl = Intrinsics.c(object2 = this.getItemOptType(), object = "new_release"))) {
            object2 = DownloadManagerApi.j;
            object = ((DownloadManagerApi$a)object2).a();
            Context context2 = context;
            context2 = (FragmentActivity)context;
            String string2 = subject.getOps();
            int n8 = 384;
            String string3 = "minitv_explore";
            String string4 = "";
            String string5 = "download_subject";
            DownloadManagerApi.e0((DownloadManagerApi)object, (FragmentActivity)context2, string3, string4, string2, string5, false, subject, null, null, n8, null);
        }
    }

    private final String getItemOptType() {
        String string2 = this.b;
        String string3 = TYPE_HISTORY;
        boolean bl = Intrinsics.c(string2, string3);
        string2 = bl ? "continue_watching" : "new_release";
        return string2;
    }

    private final ShortTVContentViewModel getViewModel() {
        return (ShortTVContentViewModel)this.g.getValue();
    }

    private final void h(List collection) {
        boolean bl;
        Object object;
        Object object2 = lg.a.a;
        String string2 = this.b;
        if (collection != null) {
            int n8 = collection.size();
            object = n8;
        } else {
            boolean bl2 = false;
            object = null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "updateList, type:";
        stringBuilder.append(string3);
        stringBuilder.append(string2);
        stringBuilder.append("\uff0csize:");
        stringBuilder.append(object);
        object = stringBuilder.toString();
        int n9 = 4;
        string2 = "ShortTVHistoryView";
        stringBuilder = null;
        a$a.f((a$a)object2, string2, (String)object, false, n9, null);
        collection = collection;
        if (collection != null && !(bl = collection.isEmpty())) {
            object2 = this.h;
            if (object2 != null) {
                ((BaseQuickAdapter)object2).n1(collection);
            }
            return;
        }
        collection = (List)this.getViewModel().j().f();
        if (collection != null) {
            object2 = collection;
            object2 = collection;
            bl = object2.isEmpty();
            boolean bl3 = true;
            if ((bl ^= bl3) == bl3 && (object2 = this.h) != null) {
                ((BaseQuickAdapter)object2).n1(collection);
            }
        }
    }

    public final void clearExposureCache() {
        b b9 = this.i;
        if (b9 != null) {
            b9.f();
        }
    }
}

