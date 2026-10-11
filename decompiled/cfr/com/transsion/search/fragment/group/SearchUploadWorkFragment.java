/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.group;

import android.app.Activity;
import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import com.blankj.utilcode.util.KeyboardUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tn.lib.widget.R$mipmap;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.baselib.helper.a;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search.R$string;
import com.transsion.search.SearchManager;
import com.transsion.search.bean.Pager;
import com.transsion.search.bean.PagerEntity;
import com.transsion.search.bean.SearchGroupEntity;
import com.transsion.search.bean.SearchSubject;
import com.transsion.search.bean.SearchWorkEntity;
import com.transsion.search.fragment.group.SearchUploadWorkFragment$a;
import com.transsion.search.fragment.group.SearchUploadWorkFragment$b;
import com.transsion.search.fragment.group.SearchUploadWorkFragment$c;
import com.transsion.search.fragment.group.SearchUploadWorkFragment$d;
import com.transsion.search.fragment.group.SearchUploadWorkFragment$e;
import com.transsion.search.fragment.group.SearchUploadWorkFragment$f;
import com.transsion.search.fragment.group.SearchUploadWorkFragment$special$$inlined$viewModels$default$1;
import com.transsion.search.fragment.group.SearchUploadWorkFragment$special$$inlined$viewModels$default$2;
import com.transsion.search.fragment.group.SearchUploadWorkFragment$special$$inlined$viewModels$default$3;
import com.transsion.search.fragment.group.a0;
import com.transsion.search.fragment.group.adapter.c;
import com.transsion.search.fragment.group.b0;
import com.transsion.search.fragment.group.c0;
import com.transsion.search.fragment.group.d0;
import com.transsion.search.fragment.group.e0;
import com.transsion.search.fragment.group.f0;
import com.transsion.search.fragment.group.g0;
import com.transsion.search.fragment.group.t;
import com.transsion.search.fragment.group.u;
import com.transsion.search.fragment.group.v;
import com.transsion.search.fragment.group.w;
import com.transsion.search.fragment.group.x;
import com.transsion.search.fragment.group.y;
import com.transsion.search.fragment.group.z;
import com.transsion.search.viewmodel.SearchViewModel;
import com.transsion.search.viewmodel.SearchWorkViewModel;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import hj.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import nh.m;
import nh.n;
import p6.d;
import r6.f;
import rq.e;
import uh.b$a;

public final class SearchUploadWorkFragment
extends BaseFragment {
    public static final SearchUploadWorkFragment$a j;
    private boolean a;
    private g0 b;
    private c c;
    private final Lazy d;
    private SearchViewModel e;
    private int f;
    private int g;
    private int h;
    private String i;

    static {
        SearchUploadWorkFragment$a searchUploadWorkFragment$a;
        j = searchUploadWorkFragment$a = new SearchUploadWorkFragment$a(null);
    }

    public SearchUploadWorkFragment() {
        Object object = new SearchUploadWorkFragment$special$$inlined$viewModels$default$1(this);
        KClass kClass = Reflection.b(SearchWorkViewModel.class);
        SearchUploadWorkFragment$special$$inlined$viewModels$default$2 searchUploadWorkFragment$special$$inlined$viewModels$default$2 = new SearchUploadWorkFragment$special$$inlined$viewModels$default$2((Function0)object);
        SearchUploadWorkFragment$special$$inlined$viewModels$default$3 searchUploadWorkFragment$special$$inlined$viewModels$default$3 = new SearchUploadWorkFragment$special$$inlined$viewModels$default$3((Function0)object, this);
        this.d = object = FragmentViewModelLazyKt.a(this, kClass, searchUploadWorkFragment$special$$inlined$viewModels$default$2, searchUploadWorkFragment$special$$inlined$viewModels$default$3);
        this.g = 1;
        this.h = 10;
        this.i = "";
    }

    private static final Unit A0(SearchUploadWorkFragment object, SearchWorkEntity searchWorkEntity) {
        Object object2;
        int n8;
        int n9;
        Object object3;
        Pager pager;
        boolean bl;
        Object object4;
        Object object5;
        int n10 = 0;
        Object object6 = null;
        if (searchWorkEntity != null && (object5 = searchWorkEntity.getItems()) != null) {
            object5 = (Iterable)object5;
            object4 = new ArrayList();
            object5 = object5.iterator();
            while (bl = object5.hasNext()) {
                pager = object5.next();
                object3 = pager;
                object3 = (SearchSubject)((Object)pager);
                n9 = ((Subject)object3).isJumpBrowser() ? 1 : 0;
                if (n9 != 0) continue;
                object4.add(pager);
            }
        } else {
            n8 = 0;
            object4 = null;
        }
        object5 = null;
        if (searchWorkEntity != null && (pager = searchWorkEntity.getPager()) != null) {
            bl = pager.getHasMore();
        } else {
            bl = false;
            pager = null;
        }
        n9 = 1;
        int n11 = searchWorkEntity != null && (object2 = searchWorkEntity.getPager()) != null ? ((Pager)object2).getNextPage() : n9;
        ((SearchUploadWorkFragment)object).g = n11;
        n11 = searchWorkEntity != null && (object2 = searchWorkEntity.getPager()) != null ? ((Pager)object2).getPerPage() : 10;
        ((SearchUploadWorkFragment)object).h = n11;
        object2 = (e)((BaseFragment)object).getMViewBinding();
        if (object2 != null && (object2 = ((e)object2).f) != null) {
            jg.c.g((View)object2);
        }
        if ((object2 = ((SearchUploadWorkFragment)object).b) != null) {
            boolean bl2;
            ((BaseQuickAdapter)object2).h0().s();
            Object object7 = ((SearchUploadWorkFragment)object).b;
            if (object7 != null && (object7 = ((BaseQuickAdapter)object7).getData()) != null) {
                n10 = object7.isEmpty();
                object6 = n10 != 0;
            }
            if ((object4 == null || (bl2 = object4.isEmpty())) && (n10 = Intrinsics.c(object6, object7 = Boolean.TRUE)) != 0 && ((n10 = ((SearchUploadWorkFragment)object).g) == n9 || searchWorkEntity != null && (object6 = searchWorkEntity.getPager()) != null && (n10 = ((Pager)object6).getPage()) == n9)) {
                object6 = new ArrayList();
                ((BaseQuickAdapter)object2).q1((List)object6);
                object6 = super.emptyView();
                ((BaseQuickAdapter)object2).Y0((View)object6);
                super.L0(false);
                ((BaseQuickAdapter)object2).z1(n9 != 0);
            }
            if (object4 != null && (n10 = object4.isEmpty()) == 0) {
                n10 = ((SearchUploadWorkFragment)object).a ? 1 : 0;
                if (n10 != 0) {
                    ((SearchUploadWorkFragment)object).a = false;
                    object6 = ((SearchUploadWorkFragment)object).b;
                    if (object6 != null) {
                        ((BaseQuickAdapter)object6).n1((Collection)object4);
                    }
                } else {
                    object6 = ((SearchUploadWorkFragment)object).b;
                    if (object6 != null) {
                        ((BaseQuickAdapter)object6).q((Collection)object4);
                    }
                }
                if ((object6 = ((BaseFragment)object).getLogViewConfig()) != null) {
                    ((b)object6).k(n9 != 0);
                }
                if ((object6 = ((BaseFragment)object).getLogViewConfig()) != null && (object6 = ((b)object6).g()) != null) {
                    n8 = ((SearchUploadWorkFragment)object).f;
                    object4 = String.valueOf(n8);
                    object3 = "type";
                    object6.put(object3, object4);
                }
                super.L0(false);
            } else {
                object = ((BaseQuickAdapter)object2).h0();
                ((f)object).t(false);
            }
            if (!bl) {
                object = ((BaseQuickAdapter)object2).h0();
                ((f)object).t(false);
            }
            if (searchWorkEntity == null) {
                object = ((BaseQuickAdapter)object2).h0();
                ((f)object).v();
            }
        }
        return Unit.a;
    }

    private static final void B0(View view, boolean bl) {
        view.dispatchWindowFocusChanged(bl);
    }

    private static final void C0(SearchUploadWorkFragment searchUploadWorkFragment, View view) {
        searchUploadWorkFragment.searchJob();
    }

    private static final void D0(SearchUploadWorkFragment searchUploadWorkFragment, View view) {
        searchUploadWorkFragment.resetContent(false);
    }

    private static final void E0(SearchUploadWorkFragment y02, View view) {
        ((SearchUploadWorkFragment)y02).I0();
        y02 = ((Fragment)y02).getActivity();
        if (y02 != null) {
            ((Activity)((Object)y02)).finish();
        }
    }

    private static final void F0(SearchUploadWorkFragment object) {
        Object object2 = m.a;
        boolean bl = ((m)object2).e();
        if (bl) {
            object2 = ((SearchUploadWorkFragment)object).e;
            if (object2 != null) {
                int n8 = ((SearchUploadWorkFragment)object).g;
                int n9 = ((SearchUploadWorkFragment)object).h;
                object = ((SearchUploadWorkFragment)object).i;
                ((SearchViewModel)object2).D(n8, n9, (String)object);
            }
        } else {
            object2 = uh.b.a;
            int n10 = com.tn.lib.widget.R$string.no_network_toast;
            ((b$a)object2).d(n10);
            object2 = (e)((BaseFragment)object).getMViewBinding();
            if (object2 != null && (object2 = ((e)object2).h) != null) {
                u u8 = new u((SearchUploadWorkFragment)object);
                long l8 = 300L;
                ((View)object2).postDelayed(u8, l8);
            }
        }
    }

    private static final void G0(SearchUploadWorkFragment object) {
        object = ((SearchUploadWorkFragment)object).b;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((f)object).v();
        }
    }

    private static final void H0(SearchUploadWorkFragment y02, BaseQuickAdapter object, View object2, int n8) {
        String string2 = "<unused var>";
        Intrinsics.h(object, string2);
        Intrinsics.h(object2, "view");
        object = ((SearchUploadWorkFragment)y02).b;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (object = (SearchSubject)object.get(n8)) != null) {
            object2 = ((Subject)object).getSubjectId();
            string2 = ((Subject)object).getOps();
            String string3 = "";
            ((SearchUploadWorkFragment)y02).reportClick(string3, (String)object2, string2, n8);
            object2 = new fp.a();
            Object object3 = 3;
            ((fp.a)object2).o((Integer)object3);
            n8 = 1;
            object3 = n8;
            ((fp.a)object2).n((Integer)object3);
            ((fp.a)object2).s((Subject)object);
            object = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
            object3 = fp.a.class.getName();
            string2 = "getName(...)";
            Intrinsics.g(object3, string2);
            long l8 = 0L;
            ((FlowEventBus)object).postEvent((String)object3, object2, l8);
            y02 = ((Fragment)y02).getActivity();
            if (y02 != null) {
                ((Activity)((Object)y02)).finish();
            }
        }
    }

    private final void I0() {
        pq.a a9 = new pq.a();
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = pq.a.class.getName();
        Intrinsics.g(string2, "getName(...)");
        flowEventBus.postEvent(string2, a9, 0L);
    }

    private final void J0(boolean bl) {
        e e9 = (e)this.getMViewBinding();
        if (e9 != null) {
            String string2 = "clearIV";
            String string3 = "searchTV";
            if (bl) {
                View view = e9.i;
                Intrinsics.g(view, string3);
                jg.c.k(view);
                view = e9.b;
                Intrinsics.g(view, string2);
                jg.c.g(view);
            } else {
                View view = e9.i;
                Intrinsics.g(view, string3);
                jg.c.g(view);
                view = e9.b;
                Intrinsics.g(view, string2);
                jg.c.k(view);
            }
        }
    }

    private final void K0() {
        ArrayList arrayList;
        Object object = uh.b.a;
        int n8 = com.tn.lib.widget.R$string.no_network_toast;
        ((b$a)object).d(n8);
        this.L0(false);
        object = this.b;
        if (object != null) {
            arrayList = this.emptyView();
            ((BaseQuickAdapter)object).Y0((View)((Object)arrayList));
        }
        if ((object = this.b) != null) {
            arrayList = new ArrayList();
            ((BaseQuickAdapter)object).q1(arrayList);
        }
    }

    private final void L0(boolean bl) {
        Object object = (e)this.getMViewBinding();
        if (object != null) {
            int n8;
            TextView textView = ((e)object).g;
            String string2 = "recentTV";
            Intrinsics.g(textView, string2);
            if (bl) {
                n8 = 0;
                string2 = null;
            } else {
                n8 = 8;
            }
            textView.setVisibility(n8);
            if (bl) {
                Object object2 = ((e)object).h;
                object = this.c;
                ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object);
                object2 = this.c;
                if (object2 != null) {
                    object = (Collection)this.v0().h().f();
                    ((BaseQuickAdapter)object2).n1((Collection)object);
                }
            } else {
                RecyclerView recyclerView = ((e)object).h;
                object = this.b;
                recyclerView.setAdapter((RecyclerView$Adapter)object);
            }
        }
    }

    public static /* synthetic */ void a0(SearchUploadWorkFragment searchUploadWorkFragment, c c9) {
        SearchUploadWorkFragment.x0(searchUploadWorkFragment, c9);
    }

    public static /* synthetic */ void b0(SearchUploadWorkFragment searchUploadWorkFragment) {
        SearchUploadWorkFragment.G0(searchUploadWorkFragment);
    }

    public static /* synthetic */ void c0(SearchUploadWorkFragment searchUploadWorkFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        SearchUploadWorkFragment.y0(searchUploadWorkFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void d0(SearchUploadWorkFragment searchUploadWorkFragment, View view) {
        SearchUploadWorkFragment.D0(searchUploadWorkFragment, view);
    }

    public static /* synthetic */ void e0(SearchUploadWorkFragment searchUploadWorkFragment, View view) {
        SearchUploadWorkFragment.E0(searchUploadWorkFragment, view);
    }

    private final View emptyView() {
        Object object = this.getLayoutInflater();
        int n8 = R$layout.view_search_manager_empty;
        int n9 = 0;
        CharSequence charSequence = null;
        object = ((LayoutInflater)object).inflate(n8, null);
        n8 = R$id.tv_empty_tips;
        Object object2 = (TextView)((View)object).findViewById(n8);
        int n10 = R$id.iv_tips;
        ImageView imageView = (ImageView)((View)object).findViewById(n10);
        int n11 = R$id.tv_retry;
        AppCompatTextView appCompatTextView = (AppCompatTextView)((View)object).findViewById(n11);
        Object object3 = m.a;
        boolean n12 = ((m)object3).e();
        if (n12) {
            object3 = (e)this.getMViewBinding();
            if (object3 != null && (object3 = ((e)object3).c) != null) {
                charSequence = ((EditText)object3).getText();
            }
            charSequence = String.valueOf(charSequence);
            int n13 = R$string.user_works_empty;
            object3 = this.getString(n13);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object3);
            object3 = " \"";
            stringBuilder.append((String)object3);
            stringBuilder.append((String)charSequence);
            stringBuilder.append("\"");
            charSequence = stringBuilder.toString();
            ((TextView)object2).setText(charSequence);
            appCompatTextView.setVisibility(8);
            n8 = R$mipmap.ic_no_content;
            imageView.setImageResource(n8);
        } else {
            n9 = com.transsion.baseui.R$string.base_network_fail;
            ((TextView)object2).setText(n9);
            n8 = R$mipmap.ic_no_network;
            imageView.setImageResource(n8);
            n8 = 0;
            appCompatTextView.setVisibility(0);
            object2 = new d0(this);
            appCompatTextView.setOnClickListener((View.OnClickListener)object2);
        }
        Intrinsics.e(object);
        return object;
    }

    public static /* synthetic */ void f0(SearchUploadWorkFragment searchUploadWorkFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        SearchUploadWorkFragment.H0(searchUploadWorkFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void g0(View view, boolean bl) {
        SearchUploadWorkFragment.B0(view, bl);
    }

    public static /* synthetic */ Unit h0(SearchUploadWorkFragment searchUploadWorkFragment, List list2) {
        return SearchUploadWorkFragment.u0(searchUploadWorkFragment, list2);
    }

    public static /* synthetic */ Unit i0(SearchUploadWorkFragment searchUploadWorkFragment, SearchWorkEntity searchWorkEntity) {
        return SearchUploadWorkFragment.A0(searchUploadWorkFragment, searchWorkEntity);
    }

    private final void initHistory() {
        Object object = new ArrayList();
        c c9 = new c((List)object);
        object = c9.h0();
        v v8 = new v(this, c9);
        ((f)object).D(v8);
        object = new w(this);
        c9.w1((d)object);
        this.c = c9;
    }

    private final void initViewModel() {
        Object object = this.requireActivity();
        Intrinsics.g(object, "requireActivity(...)");
        Object object2 = new v0((y0)object);
        object2 = (SearchViewModel)((v0)object2).a(SearchViewModel.class);
        object = ((SearchViewModel)object2).o();
        androidx.lifecycle.u u8 = this.getViewLifecycleOwner();
        Function1 function1 = new e0(this);
        SearchUploadWorkFragment$f searchUploadWorkFragment$f = new SearchUploadWorkFragment$f(function1);
        ((LiveData)object).j(u8, searchUploadWorkFragment$f);
        object = ((SearchViewModel)object2).q();
        u8 = this.getViewLifecycleOwner();
        function1 = new f0(this);
        searchUploadWorkFragment$f = new SearchUploadWorkFragment$f(function1);
        ((LiveData)object).j(u8, searchUploadWorkFragment$f);
        this.e = object2;
    }

    public static /* synthetic */ void j0(SearchUploadWorkFragment searchUploadWorkFragment, View view) {
        SearchUploadWorkFragment.C0(searchUploadWorkFragment, view);
    }

    public static /* synthetic */ Unit k0(SearchUploadWorkFragment searchUploadWorkFragment, SearchGroupEntity searchGroupEntity) {
        return SearchUploadWorkFragment.z0(searchUploadWorkFragment, searchGroupEntity);
    }

    public static /* synthetic */ void l0(SearchUploadWorkFragment searchUploadWorkFragment) {
        SearchUploadWorkFragment.F0(searchUploadWorkFragment);
    }

    public static /* synthetic */ void m0(SearchUploadWorkFragment searchUploadWorkFragment, View view) {
        SearchUploadWorkFragment.s0(searchUploadWorkFragment, view);
    }

    public static final /* synthetic */ g0 n0(SearchUploadWorkFragment searchUploadWorkFragment) {
        return searchUploadWorkFragment.b;
    }

    public static final /* synthetic */ void o0(SearchUploadWorkFragment searchUploadWorkFragment, boolean bl) {
        searchUploadWorkFragment.resetContent(bl);
    }

    public static final /* synthetic */ void p0(SearchUploadWorkFragment searchUploadWorkFragment) {
        searchUploadWorkFragment.searchJob();
    }

    public static final /* synthetic */ void q0(SearchUploadWorkFragment searchUploadWorkFragment, boolean bl) {
        searchUploadWorkFragment.J0(bl);
    }

    public static final /* synthetic */ void r0(SearchUploadWorkFragment searchUploadWorkFragment, String string2) {
        searchUploadWorkFragment.i = string2;
    }

    private final void reportClick(String string2, String string3, String string4, int n8) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string5 = "";
        if (string2 == null) {
            string2 = string5;
        }
        String string6 = "group_id";
        hashMap.put(string6, string2);
        if (string3 == null) {
            string3 = string5;
        }
        hashMap.put("subject_id", string3);
        string2 = "sequence";
        string3 = String.valueOf(n8);
        hashMap.put(string2, string3);
        if (string4 == null) {
            string4 = string5;
        }
        hashMap.put("ops", string4);
        com.transsion.baselib.helper.a.a.f("searchresult", hashMap);
    }

    private final void resetContent(boolean bl) {
        ArrayList arrayList;
        Object object;
        if (!bl) {
            object = (e)this.getMViewBinding();
            arrayList = "";
            if (object != null && (object = ((e)object).c) != null) {
                ((TextView)object).setText((CharSequence)((Object)arrayList));
            }
            this.i = arrayList;
        }
        if ((object = this.b) != null) {
            arrayList = new ArrayList();
            ((BaseQuickAdapter)object).q1(arrayList);
        }
        if ((object = this.b) != null) {
            ((BaseQuickAdapter)object).H0();
        }
        if ((object = (e)this.getMViewBinding()) != null) {
            boolean bl2;
            boolean bl3 = true;
            this.L0(bl3);
            TextView textView = ((e)object).g;
            Intrinsics.g(textView, "recentTV");
            Object object2 = this.c;
            if (object2 != null) {
                object2 = ((BaseQuickAdapter)object2).getData();
            } else {
                bl2 = false;
                object2 = null;
            }
            object2 = (Collection)object2;
            int n8 = 0;
            if (object2 != null && !(bl2 = object2.isEmpty())) {
                bl3 = false;
                arrayList = null;
            }
            if (bl3) {
                n8 = 8;
            }
            textView.setVisibility(n8);
            object = ((e)object).c;
            KeyboardUtils.i((View)object);
        }
    }

    private static final void s0(SearchUploadWorkFragment searchUploadWorkFragment, View view) {
        searchUploadWorkFragment.searchJob();
    }

    private final void searchJob() {
        boolean bl;
        Object object = this.i;
        int n8 = TextUtils.isEmpty((CharSequence)object) ? 1 : 0;
        if (n8 != 0) {
            object = com.tn.lib.widget.toast.core.h.a;
            ((h)object).e(16);
            int n9 = R$string.tips_movie;
            String string2 = this.getString(n9);
            ((h)object).l(string2);
            return;
        }
        n8 = 1;
        this.a = n8;
        Object object2 = SearchManager.f.a();
        String string3 = this.i;
        ((SearchManager)object2).g(string3);
        object2 = (e)this.getMViewBinding();
        if (object2 != null) {
            object2 = ((e)object2).c;
        } else {
            bl = false;
            object2 = null;
        }
        Intrinsics.e(object2);
        KeyboardUtils.e((View)object2);
        object2 = m.a;
        bl = ((m)object2).e();
        if (!bl) {
            this.K0();
            return;
        }
        object2 = (e)this.getMViewBinding();
        if (object2 != null && (object2 = ((e)object2).f) != null) {
            jg.c.k((View)object2);
        }
        bl = false;
        this.J0(false);
        this.g = n8;
        object2 = this.e;
        if (object2 != null) {
            int n10 = this.h;
            String string4 = this.i;
            ((SearchViewModel)object2).D(n8, n10, string4);
        }
        object = new Object();
        object.put("module_name", "search");
        string3 = this.i;
        object.put("key_word", string3);
        object2 = String.valueOf(this.f);
        object.put("type", object2);
        com.transsion.baselib.helper.a.a.f("searchpage", (Map)object);
    }

    private final void t0() {
        this.v0().k(true);
        androidx.lifecycle.b0 b02 = this.v0().h();
        t t8 = new t(this);
        SearchUploadWorkFragment$f searchUploadWorkFragment$f = new SearchUploadWorkFragment$f(t8);
        b02.j(this, searchUploadWorkFragment$f);
    }

    private static final Unit u0(SearchUploadWorkFragment object, List collection) {
        Object object2;
        boolean bl;
        if (((collection = (Collection)collection) == null || (bl = collection.isEmpty())) && (object2 = (e)((BaseFragment)object).getMViewBinding()) != null && (object2 = ((e)object2).g) != null) {
            jg.c.g((View)object2);
        }
        if ((object = ((SearchUploadWorkFragment)object).c) != null) {
            ((BaseQuickAdapter)object).n1(collection);
        }
        return Unit.a;
    }

    private final SearchWorkViewModel v0() {
        return (SearchWorkViewModel)this.d.getValue();
    }

    private static final void x0(SearchUploadWorkFragment object, c c9) {
        SearchWorkViewModel searchWorkViewModel = ((SearchUploadWorkFragment)object).v0();
        boolean bl = searchWorkViewModel.g();
        if (!bl) {
            object = c9.h0();
            ((f)object).t(false);
        } else {
            object = ((SearchUploadWorkFragment)object).v0();
            int n8 = 1;
            bl = false;
            searchWorkViewModel = null;
            SearchWorkViewModel.l((SearchWorkViewModel)object, false, n8, null);
        }
    }

    private static final void y0(SearchUploadWorkFragment y02, BaseQuickAdapter object, View object2, int n8) {
        String string2 = "<unused var>";
        Intrinsics.h(object, string2);
        Intrinsics.h(object2, "view");
        object = ((SearchUploadWorkFragment)y02).c;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (object = (VideoDetailPlayBean)object.get(n8)) != null) {
            object2 = ((VideoDetailPlayBean)object).getSubjectId();
            string2 = "";
            ((SearchUploadWorkFragment)y02).reportClick(string2, (String)object2, string2, n8);
            fp.a a9 = new fp.a();
            object2 = 3;
            a9.o((Integer)object2);
            int n9 = 1;
            object2 = n9;
            a9.n((Integer)object2);
            String string3 = ((VideoDetailPlayBean)object).getSubjectId();
            Integer n10 = ((VideoDetailPlayBean)object).getSubjectType();
            String string4 = ((VideoDetailPlayBean)object).getTitle();
            String string5 = ((VideoDetailPlayBean)object).getCoverUrl();
            String string6 = ((VideoDetailPlayBean)object).getThumbnail();
            object = a9.t(string3, n10, string4, string5, string6);
            object2 = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
            String string7 = fp.a.class.getName();
            string2 = "getName(...)";
            Intrinsics.g(string7, string2);
            Intrinsics.e(object);
            long l8 = 0L;
            ((FlowEventBus)object2).postEvent(string7, object, l8);
            y02 = ((Fragment)y02).getActivity();
            if (y02 != null) {
                ((Activity)((Object)y02)).finish();
            }
        }
    }

    private static final Unit z0(SearchUploadWorkFragment object, SearchGroupEntity serializable) {
        Object object2;
        int n8 = serializable != null && (object2 = ((SearchGroupEntity)serializable).getPager()) != null && (object2 = ((PagerEntity)object2).getNextPage()) != null && (object2 = StringsKt.v((String)object2)) != null ? (Integer)object2 : 1;
        ((SearchUploadWorkFragment)object).g = n8;
        int n9 = serializable != null && (serializable = ((SearchGroupEntity)serializable).getPager()) != null ? ((PagerEntity)serializable).getPerPage() : 10;
        ((SearchUploadWorkFragment)object).h = n9;
        object = (e)((BaseFragment)object).getMViewBinding();
        if (object != null && (object = ((e)object).f) != null) {
            jg.c.g((View)object);
        }
        return Unit.a;
    }

    public void initView(View object, Bundle bundle) {
        Intrinsics.h(object, "view");
        object = new SearchUploadWorkFragment$b(this);
        this.setNetListener((n)object);
    }

    public void lazyLoadData() {
        this.t0();
    }

    public b newLogViewConfig() {
        b b9 = new b("searchpage", false, 2, null);
        return b9;
    }

    public void onDestroyView() {
        Object object = (e)this.getMViewBinding();
        if (object != null && (object = ((e)object).f) != null) {
            jg.c.g((View)object);
        }
        super.onDestroyView();
    }

    /*
     * WARNING - void declaration
     */
    public void onViewCreated(View object, Bundle object2) {
        void var5_7;
        Object object3 = "view";
        Intrinsics.h(object, (String)object3);
        super.onViewCreated((View)object, (Bundle)object2);
        object = this.getArguments();
        boolean bl2 = true;
        if (object != null) {
            object3 = "type";
            int bl = ((BaseBundle)object).getInt((String)object3);
        } else {
            boolean bl = bl2;
        }
        this.f = var5_7;
        object3 = new ArrayList();
        object = new g0((List)object3);
        object3 = ((BaseQuickAdapter)object).h0();
        Object object4 = new x(this);
        ((f)object3).D((p6.f)object4);
        object3 = new y(this);
        ((BaseQuickAdapter)object).w1((d)object3);
        this.b = object;
        this.initHistory();
        object = (e)this.getMViewBinding();
        if (object != null) {
            object3 = ((e)object).h;
            Object object5 = this.requireContext();
            object4 = new LinearLayoutManager((Context)object5, bl2 ? 1 : 0, false);
            ((RecyclerView)object3).setLayoutManager((RecyclerView$m)object4);
            object3 = ((e)object).h;
            object4 = this.c;
            ((RecyclerView)object3).setAdapter((RecyclerView$Adapter)object4);
            object3 = ((e)object).h;
            object5 = this.b;
            f f9 = null;
            object5 = object5 != null ? ((BaseQuickAdapter)object5).h0() : null;
            object4 = new fk.a((f)object5);
            ((RecyclerView)object3).addOnScrollListener((RecyclerView$r)object4);
            object3 = ((e)object).h;
            object5 = this.c;
            if (object5 != null) {
                f9 = ((BaseQuickAdapter)object5).h0();
            }
            object4 = new fk.a(f9);
            ((RecyclerView)object3).addOnScrollListener((RecyclerView$r)object4);
            this.initViewModel();
            object3 = ((e)object).c;
            object4 = new z();
            ((View)object3).setOnFocusChangeListener((View.OnFocusChangeListener)object4);
            object3 = ((e)object).i;
            object4 = new a0(this);
            ((View)object3).setOnClickListener((View.OnClickListener)object4);
            object3 = ((e)object).c;
            object4 = new SearchUploadWorkFragment$c(this);
            ((TextView)object3).addTextChangedListener((TextWatcher)object4);
            object3 = ((e)object).c;
            object4 = new SearchUploadWorkFragment$d(this);
            ((TextView)object3).setOnEditorActionListener((TextView.OnEditorActionListener)object4);
            object3 = ((e)object).b;
            object4 = new b0(this);
            ((View)object3).setOnClickListener((View.OnClickListener)object4);
            object3 = ((e)object).f;
            Intrinsics.g(object3, "loadView");
            jg.c.g((View)object3);
            object3 = ((e)object).d;
            object4 = new c0(this);
            ((View)object3).setOnClickListener((View.OnClickListener)object4);
            ((e)object).c.requestFocus();
            KeyboardUtils.i(((e)object).c);
            object3 = this.getLogViewConfig();
            if (object3 != null) {
                ((b)object3).k(bl2);
            }
            object2 = ((e)object).h;
            object3 = new SearchUploadWorkFragment$e(this, (e)object);
            ((RecyclerView)object2).addOnScrollListener((RecyclerView$r)object3);
        }
    }

    public e w0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = rq.e.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }
}

