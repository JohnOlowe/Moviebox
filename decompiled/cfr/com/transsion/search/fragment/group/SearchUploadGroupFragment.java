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
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.u;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import com.blankj.utilcode.util.KeyboardUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$mipmap;
import com.tn.lib.widget.dialog.TRBaseDialog;
import com.tn.lib.widget.dialog.TRDialog;
import com.tn.lib.widget.dialog.TRDialog$a;
import com.tn.lib.widget.dialog.TRDialogListener;
import com.transsion.baseui.R$color;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.publish.api.GroupBean;
import com.transsion.search.R$drawable;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search.R$string;
import com.transsion.search.SearchManager;
import com.transsion.search.bean.Pager;
import com.transsion.search.bean.PagerEntity;
import com.transsion.search.bean.SearchGroupEntity;
import com.transsion.search.bean.SearchSubject;
import com.transsion.search.bean.SearchWorkEntity;
import com.transsion.search.dialog.CheckTipsDialog;
import com.transsion.search.fragment.group.SearchUploadGroupFragment$a;
import com.transsion.search.fragment.group.SearchUploadGroupFragment$b;
import com.transsion.search.fragment.group.SearchUploadGroupFragment$c;
import com.transsion.search.fragment.group.SearchUploadGroupFragment$d;
import com.transsion.search.fragment.group.SearchUploadGroupFragment$e;
import com.transsion.search.fragment.group.SearchUploadGroupFragment$f;
import com.transsion.search.fragment.group.SearchUploadGroupFragment$g;
import com.transsion.search.fragment.group.SearchUploadGroupFragment$h;
import com.transsion.search.fragment.group.a;
import com.transsion.search.fragment.group.b;
import com.transsion.search.fragment.group.c;
import com.transsion.search.fragment.group.d;
import com.transsion.search.fragment.group.e;
import com.transsion.search.fragment.group.f;
import com.transsion.search.fragment.group.g;
import com.transsion.search.fragment.group.h;
import com.transsion.search.fragment.group.i;
import com.transsion.search.fragment.group.j;
import com.transsion.search.fragment.group.k;
import com.transsion.search.fragment.group.l;
import com.transsion.search.fragment.group.m;
import com.transsion.search.fragment.group.n;
import com.transsion.search.fragment.group.o;
import com.transsion.search.fragment.group.p;
import com.transsion.search.fragment.group.q;
import com.transsion.search.fragment.group.r;
import com.transsion.search.viewmodel.SearchViewModel;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import uh.b$a;

public final class SearchUploadGroupFragment
extends BaseFragment
implements TRDialogListener {
    public static final SearchUploadGroupFragment$a Companion;
    private boolean isRefreshing;
    private final Lazy mCheckTipsDialog$delegate;
    private List mHistoryList;
    private String mKeyword;
    private com.transsion.search.fragment.group.adapter.a mSearchGroupAdapter;
    private com.transsion.search.fragment.group.adapter.b mSearchKeywordAdapter;
    private SearchViewModel mSearchViewModel;
    private com.transsion.search.adapter.b mSearchWorkAdapter;
    private int mType;
    private int page;
    private int perPage;
    private GroupBean selectGroup;

    static {
        SearchUploadGroupFragment$a searchUploadGroupFragment$a;
        Companion = searchUploadGroupFragment$a = new SearchUploadGroupFragment$a(null);
    }

    public SearchUploadGroupFragment() {
        Object object = new ArrayList();
        this.mHistoryList = object;
        this.page = 1;
        this.perPage = 10;
        this.mKeyword = "";
        object = new e();
        this.mCheckTipsDialog$delegate = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ void a0(SearchUploadGroupFragment searchUploadGroupFragment, View view) {
        SearchUploadGroupFragment.onViewCreated$lambda$11(searchUploadGroupFragment, view);
    }

    public static final /* synthetic */ com.transsion.search.fragment.group.adapter.a access$getMSearchGroupAdapter$p(SearchUploadGroupFragment searchUploadGroupFragment) {
        return searchUploadGroupFragment.mSearchGroupAdapter;
    }

    public static final /* synthetic */ com.transsion.search.fragment.group.adapter.b access$getMSearchKeywordAdapter$p(SearchUploadGroupFragment searchUploadGroupFragment) {
        return searchUploadGroupFragment.mSearchKeywordAdapter;
    }

    public static final /* synthetic */ SearchViewModel access$getMSearchViewModel$p(SearchUploadGroupFragment searchUploadGroupFragment) {
        return searchUploadGroupFragment.mSearchViewModel;
    }

    public static final /* synthetic */ com.transsion.search.adapter.b access$getMSearchWorkAdapter$p(SearchUploadGroupFragment searchUploadGroupFragment) {
        return searchUploadGroupFragment.mSearchWorkAdapter;
    }

    public static final /* synthetic */ GroupBean access$getSelectGroup$p(SearchUploadGroupFragment searchUploadGroupFragment) {
        return searchUploadGroupFragment.selectGroup;
    }

    public static final /* synthetic */ void access$resetContent(SearchUploadGroupFragment searchUploadGroupFragment, boolean bl) {
        searchUploadGroupFragment.resetContent(bl);
    }

    public static final /* synthetic */ void access$searchJob(SearchUploadGroupFragment searchUploadGroupFragment) {
        searchUploadGroupFragment.searchJob();
    }

    public static final /* synthetic */ void access$setMHistoryList$p(SearchUploadGroupFragment searchUploadGroupFragment, List list2) {
        searchUploadGroupFragment.mHistoryList = list2;
    }

    public static final /* synthetic */ void access$setMKeyword$p(SearchUploadGroupFragment searchUploadGroupFragment, String string2) {
        searchUploadGroupFragment.mKeyword = string2;
    }

    public static /* synthetic */ void b0(SearchUploadGroupFragment searchUploadGroupFragment) {
        SearchUploadGroupFragment.onViewCreated$lambda$10$lambda$7$lambda$6(searchUploadGroupFragment);
    }

    public static /* synthetic */ void c0(SearchUploadGroupFragment searchUploadGroupFragment, View view) {
        SearchUploadGroupFragment.onViewCreated$lambda$19(searchUploadGroupFragment, view);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final void clearTipsDialog() {
        int n8;
        Object object;
        Object object2 = "getString(...)";
        try {
            object = new TRDialog$a();
            n8 = R$string.search_clear_title;
        }
        catch (Exception exception) {
            return;
        }
        String string2 = this.getString(n8);
        Intrinsics.g(string2, (String)object2);
        object = ((TRDialog$a)object).k(string2);
        n8 = R$string.search_clear_des;
        string2 = this.getString(n8);
        Intrinsics.g(string2, (String)object2);
        object = ((TRDialog$a)object).g(string2);
        n8 = R$string.search_clear_cancel;
        string2 = this.getString(n8);
        Intrinsics.g(string2, (String)object2);
        object = ((TRDialog$a)object).e(string2);
        n8 = R$string.search_clear_clear;
        string2 = this.getString(n8);
        Intrinsics.g(string2, (String)object2);
        object2 = ((TRDialog$a)object).j(string2);
        int n9 = R$drawable.btn_bg_dialog_edit_selector;
        object2 = ((TRDialog$a)object2).h(n9);
        n9 = R$drawable.btn_bg_dialog_edit_selector;
        object2 = ((TRDialog$a)object2).c(n9);
        n9 = R$color.base_color_black;
        n9 = com.blankj.utilcode.util.h.a(n9);
        object2 = ((TRDialog$a)object2).i(n9);
        object2 = ((TRDialog$a)object2).f(this);
        object2 = ((TRDialog$a)object2).a();
        object = "clear_tips";
        ((TRBaseDialog)object2).d0(this, (String)object);
    }

    public static /* synthetic */ void d0(SearchUploadGroupFragment searchUploadGroupFragment) {
        SearchUploadGroupFragment.onViewCreated$lambda$5$lambda$2(searchUploadGroupFragment);
    }

    public static /* synthetic */ CheckTipsDialog e0() {
        return SearchUploadGroupFragment.mCheckTipsDialog_delegate$lambda$0();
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
        Object object3 = nh.m.a;
        boolean n12 = ((nh.m)object3).e();
        if (n12) {
            object3 = (rq.d)this.getMViewBinding();
            if (object3 != null && (object3 = ((rq.d)object3).b) != null) {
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
            n9 = com.transsion.baseui.R$string.base_net_err;
            ((TextView)object2).setText(n9);
            n8 = R$mipmap.ic_no_network;
            imageView.setImageResource(n8);
            n8 = 0;
            appCompatTextView.setVisibility(0);
            object2 = new d(this);
            appCompatTextView.setOnClickListener((View.OnClickListener)object2);
        }
        Intrinsics.e(object);
        return object;
    }

    private static final void emptyView$lambda$29(SearchUploadGroupFragment searchUploadGroupFragment, View view) {
        searchUploadGroupFragment.searchJob();
    }

    public static /* synthetic */ void f0(SearchUploadGroupFragment searchUploadGroupFragment, com.transsion.search.adapter.b b9, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        SearchUploadGroupFragment.onViewCreated$lambda$5$lambda$4(searchUploadGroupFragment, b9, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void g0(SearchUploadGroupFragment searchUploadGroupFragment, View view) {
        SearchUploadGroupFragment.onViewCreated$lambda$17(searchUploadGroupFragment, view);
    }

    private final CheckTipsDialog getMCheckTipsDialog() {
        return (CheckTipsDialog)this.mCheckTipsDialog$delegate.getValue();
    }

    public static /* synthetic */ void h0(SearchUploadGroupFragment searchUploadGroupFragment) {
        SearchUploadGroupFragment.onViewCreated$lambda$10$lambda$7(searchUploadGroupFragment);
    }

    public static /* synthetic */ Unit i0(SearchUploadGroupFragment searchUploadGroupFragment, SearchWorkEntity searchWorkEntity) {
        return SearchUploadGroupFragment.initViewModel$lambda$28$lambda$26(searchUploadGroupFragment, searchWorkEntity);
    }

    private final void initViewModel() {
        Object object = this.requireActivity();
        Intrinsics.g(object, "requireActivity(...)");
        Object object2 = new v0((y0)object);
        object2 = (SearchViewModel)((v0)object2).a(SearchViewModel.class);
        object = ((SearchViewModel)object2).o();
        u u8 = this.getViewLifecycleOwner();
        Function1 function1 = new f(this);
        SearchUploadGroupFragment$h searchUploadGroupFragment$h = new SearchUploadGroupFragment$h(function1);
        ((LiveData)object).j(u8, searchUploadGroupFragment$h);
        object = ((SearchViewModel)object2).q();
        u8 = this.getViewLifecycleOwner();
        function1 = new g(this);
        searchUploadGroupFragment$h = new SearchUploadGroupFragment$h(function1);
        ((LiveData)object).j(u8, searchUploadGroupFragment$h);
        object = ((SearchViewModel)object2).m();
        u8 = this.getViewLifecycleOwner();
        function1 = new h(this);
        searchUploadGroupFragment$h = new SearchUploadGroupFragment$h(function1);
        ((LiveData)object).j(u8, searchUploadGroupFragment$h);
        this.mSearchViewModel = object2;
    }

    private static final Unit initViewModel$lambda$28$lambda$24(SearchUploadGroupFragment object, SearchGroupEntity searchGroupEntity) {
        Object object2;
        boolean bl;
        PagerEntity pagerEntity;
        boolean bl2;
        Object object3;
        boolean bl3 = false;
        Object object4 = null;
        if (searchGroupEntity != null) {
            object3 = searchGroupEntity.getItems();
        } else {
            bl2 = false;
            object3 = null;
        }
        if (searchGroupEntity != null && (pagerEntity = searchGroupEntity.getPager()) != null) {
            bl = pagerEntity.getHasMore();
        } else {
            bl = false;
            pagerEntity = null;
        }
        int n8 = 1;
        int n9 = searchGroupEntity != null && (object2 = searchGroupEntity.getPager()) != null && (object2 = ((PagerEntity)object2).getNextPage()) != null && (object2 = StringsKt.v((String)object2)) != null ? (Integer)object2 : n8;
        ((SearchUploadGroupFragment)object).page = n9;
        n9 = searchGroupEntity != null && (object2 = searchGroupEntity.getPager()) != null ? ((PagerEntity)object2).getPerPage() : 10;
        ((SearchUploadGroupFragment)object).perPage = n9;
        object2 = (rq.d)((BaseFragment)object).getMViewBinding();
        if (object2 != null && (object2 = ((rq.d)object2).f) != null) {
            jg.c.g((View)object2);
        }
        if ((object2 = ((SearchUploadGroupFragment)object).mSearchGroupAdapter) != null) {
            Object object5;
            Object object6;
            boolean bl4;
            ((BaseQuickAdapter)object2).h0().s();
            Object object7 = object3;
            object7 = (Collection)object3;
            if (object7 == null || (bl4 = object7.isEmpty())) {
                object6 = ((SearchUploadGroupFragment)object).mSearchGroupAdapter;
                if (object6 != null) {
                    ArrayList arrayList = new ArrayList();
                    ((BaseQuickAdapter)object6).q1(arrayList);
                }
                object6 = ((SearchUploadGroupFragment)object).emptyView();
                ((BaseQuickAdapter)object2).Y0((View)object6);
                ((BaseQuickAdapter)object2).z1(n8 != 0);
            }
            if ((object5 = (rq.d)((BaseFragment)object).getMViewBinding()) != null && (object5 = ((rq.d)object5).h) != null) {
                object4 = ((RecyclerView)object5).getAdapter();
            }
            if (bl3 = object4 instanceof com.transsion.search.fragment.group.adapter.b) {
                object4 = (rq.d)((BaseFragment)object).getMViewBinding();
                if (object4 != null && (object4 = ((rq.d)object4).g) != null) {
                    n8 = 8;
                    ((View)object4).setVisibility(n8);
                }
                if ((object4 = (rq.d)((BaseFragment)object).getMViewBinding()) != null && (object4 = ((rq.d)object4).h) != null) {
                    object5 = ((SearchUploadGroupFragment)object).mSearchGroupAdapter;
                    ((RecyclerView)object4).setAdapter((RecyclerView$Adapter)object5);
                }
            }
            if (object7 != null && !(bl3 = object7.isEmpty())) {
                object3 = (Iterable)object3;
                object4 = new ArrayList();
                object3 = object3.iterator();
                while ((n8 = (int)(object3.hasNext() ? 1 : 0)) != 0) {
                    boolean bl5;
                    object7 = object5 = object3.next();
                    object7 = (GroupBean)object5;
                    object6 = ((SearchUploadGroupFragment)object).mSearchGroupAdapter;
                    if (object6 == null || (object6 = ((BaseQuickAdapter)object6).getData()) == null || (bl5 = object6.contains(object7))) continue;
                    object4.add(object5);
                }
                bl2 = object4.isEmpty();
                if (!bl2) {
                    bl2 = ((SearchUploadGroupFragment)object).isRefreshing;
                    if (bl2) {
                        ((SearchUploadGroupFragment)object).isRefreshing = false;
                        object = ((SearchUploadGroupFragment)object).mSearchGroupAdapter;
                        if (object != null) {
                            ((BaseQuickAdapter)object).n1((Collection)object4);
                        }
                    } else {
                        object = ((SearchUploadGroupFragment)object).mSearchGroupAdapter;
                        if (object != null) {
                            ((BaseQuickAdapter)object).q((Collection)object4);
                        }
                    }
                } else {
                    object = ((BaseQuickAdapter)object2).h0();
                    ((r6.f)object).t(false);
                }
            }
            if (!bl) {
                object = ((BaseQuickAdapter)object2).h0();
                ((r6.f)object).t(false);
            }
            if (searchGroupEntity == null) {
                object = ((BaseQuickAdapter)object2).h0();
                ((r6.f)object).v();
            }
        }
        return Unit.a;
    }

    private static final Unit initViewModel$lambda$28$lambda$26(SearchUploadGroupFragment object, SearchWorkEntity searchWorkEntity) {
        Object object2;
        boolean bl;
        Pager pager;
        boolean bl2 = false;
        Object object3 = null;
        Object object4 = searchWorkEntity != null ? searchWorkEntity.getItems() : null;
        if (searchWorkEntity != null && (pager = searchWorkEntity.getPager()) != null) {
            bl = pager.getHasMore();
        } else {
            bl = false;
            pager = null;
        }
        int n8 = 1;
        int n9 = searchWorkEntity != null && (object2 = searchWorkEntity.getPager()) != null ? ((Pager)object2).getNextPage() : n8;
        ((SearchUploadGroupFragment)object).page = n9;
        n9 = searchWorkEntity != null && (object2 = searchWorkEntity.getPager()) != null ? ((Pager)object2).getPerPage() : 10;
        ((SearchUploadGroupFragment)object).perPage = n9;
        object2 = (rq.d)((BaseFragment)object).getMViewBinding();
        if (object2 != null && (object2 = ((rq.d)object2).f) != null) {
            jg.c.g((View)object2);
        }
        if ((object2 = ((SearchUploadGroupFragment)object).mSearchWorkAdapter) != null) {
            Serializable serializable;
            boolean bl3;
            int n10;
            ((BaseQuickAdapter)object2).h0().s();
            Object object5 = ((SearchUploadGroupFragment)object).mSearchWorkAdapter;
            if (object5 != null && (object5 = ((BaseQuickAdapter)object5).getData()) != null) {
                n10 = object5.isEmpty();
                object5 = n10 != 0;
            } else {
                n10 = 0;
                object5 = null;
            }
            object4 = (Collection)object4;
            if ((object4 == null || (bl3 = object4.isEmpty())) && (n10 = Intrinsics.c(object5, serializable = Boolean.TRUE)) != 0 && ((n10 = ((SearchUploadGroupFragment)object).page) == n8 || searchWorkEntity != null && (object5 = searchWorkEntity.getPager()) != null && (n10 = ((Pager)object5).getPage()) == n8)) {
                object5 = ((SearchUploadGroupFragment)object).mSearchWorkAdapter;
                if (object5 != null) {
                    serializable = new ArrayList();
                    ((BaseQuickAdapter)object5).q1((List)((Object)serializable));
                }
                object5 = ((SearchUploadGroupFragment)object).emptyView();
                ((BaseQuickAdapter)object2).Y0((View)object5);
                ((BaseQuickAdapter)object2).z1(n8 != 0);
            }
            if ((object5 = (rq.d)((BaseFragment)object).getMViewBinding()) != null && (object5 = ((rq.d)object5).h) != null) {
                object3 = ((RecyclerView)object5).getAdapter();
            }
            if (bl2 = object3 instanceof com.transsion.search.fragment.group.adapter.b) {
                object3 = (rq.d)((BaseFragment)object).getMViewBinding();
                if (object3 != null && (object3 = ((rq.d)object3).g) != null) {
                    n10 = 8;
                    ((View)object3).setVisibility(n10);
                }
                if ((object3 = (rq.d)((BaseFragment)object).getMViewBinding()) != null && (object3 = ((rq.d)object3).h) != null) {
                    object5 = ((SearchUploadGroupFragment)object).mSearchWorkAdapter;
                    ((RecyclerView)object3).setAdapter((RecyclerView$Adapter)object5);
                }
            }
            if (object4 != null && !(bl2 = object4.isEmpty())) {
                bl2 = ((SearchUploadGroupFragment)object).isRefreshing;
                if (bl2) {
                    ((SearchUploadGroupFragment)object).isRefreshing = false;
                    object3 = ((SearchUploadGroupFragment)object).mSearchWorkAdapter;
                    if (object3 != null) {
                        ((BaseQuickAdapter)object3).n1((Collection)object4);
                    }
                } else {
                    object3 = ((SearchUploadGroupFragment)object).mSearchWorkAdapter;
                    if (object3 != null) {
                        ((BaseQuickAdapter)object3).q((Collection)object4);
                    }
                }
                if ((object3 = ((BaseFragment)object).getLogViewConfig()) != null) {
                    ((hj.b)object3).k(n8 != 0);
                }
                if ((object3 = ((BaseFragment)object).getLogViewConfig()) != null && (object3 = ((hj.b)object3).g()) != null) {
                    int n11 = ((SearchUploadGroupFragment)object).mType;
                    object = String.valueOf(n11);
                    object4 = "type";
                    object3.put(object4, object);
                }
            } else {
                object = ((BaseQuickAdapter)object2).h0();
                ((r6.f)object).t(false);
            }
            if (!bl) {
                object = ((BaseQuickAdapter)object2).h0();
                ((r6.f)object).t(false);
            }
            if (searchWorkEntity == null) {
                object = ((BaseQuickAdapter)object2).h0();
                ((r6.f)object).v();
            }
        }
        return Unit.a;
    }

    private static final Unit initViewModel$lambda$28$lambda$27(SearchUploadGroupFragment e9, String object) {
        boolean bl = TextUtils.isEmpty((CharSequence)object);
        if (bl) {
            return Unit.a;
        }
        object = ((SearchUploadGroupFragment)e9).selectGroup;
        if (object == null) {
            return Unit.a;
        }
        ((SearchUploadGroupFragment)e9).postFinsh();
        object = ((SearchUploadGroupFragment)e9).selectGroup;
        ((SearchUploadGroupFragment)e9).postGroup((GroupBean)object);
        e9 = ((Fragment)e9).getActivity();
        if (e9 != null) {
            ((Activity)((Object)e9)).finish();
        }
        return Unit.a;
    }

    public static /* synthetic */ void j0(SearchUploadGroupFragment searchUploadGroupFragment) {
        SearchUploadGroupFragment.onViewCreated$lambda$5$lambda$2$lambda$1(searchUploadGroupFragment);
    }

    public static /* synthetic */ Unit k0(SearchUploadGroupFragment searchUploadGroupFragment, String string2) {
        return SearchUploadGroupFragment.initViewModel$lambda$28$lambda$27(searchUploadGroupFragment, string2);
    }

    public static /* synthetic */ void l0(SearchUploadGroupFragment searchUploadGroupFragment, View view, boolean bl) {
        SearchUploadGroupFragment.onViewCreated$lambda$16(searchUploadGroupFragment, view, bl);
    }

    public static /* synthetic */ void m0(SearchUploadGroupFragment searchUploadGroupFragment, View view) {
        SearchUploadGroupFragment.emptyView$lambda$29(searchUploadGroupFragment, view);
    }

    private static final CheckTipsDialog mCheckTipsDialog_delegate$lambda$0() {
        return CheckTipsDialog.g.a();
    }

    public static /* synthetic */ void n0(SearchUploadGroupFragment searchUploadGroupFragment, View view) {
        SearchUploadGroupFragment.onViewCreated$lambda$15(searchUploadGroupFragment, view);
    }

    public static /* synthetic */ void o0(SearchUploadGroupFragment searchUploadGroupFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        SearchUploadGroupFragment.onViewCreated$lambda$10$lambda$9(searchUploadGroupFragment, baseQuickAdapter, view, n8);
    }

    private static final void onViewCreated$lambda$10$lambda$7(SearchUploadGroupFragment object) {
        Object object2 = nh.m.a;
        boolean bl = ((nh.m)object2).e();
        if (bl) {
            object2 = ((SearchUploadGroupFragment)object).mSearchViewModel;
            if (object2 != null) {
                int n8 = ((SearchUploadGroupFragment)object).page;
                int n9 = ((SearchUploadGroupFragment)object).perPage;
                object = ((SearchUploadGroupFragment)object).mKeyword;
                ((SearchViewModel)object2).C(n8, n9, (String)object);
            }
        } else {
            object2 = uh.b.a;
            int n10 = com.tn.lib.widget.R$string.no_network_toast;
            ((b$a)object2).d(n10);
            object2 = (rq.d)((BaseFragment)object).getMViewBinding();
            if (object2 != null && (object2 = ((rq.d)object2).h) != null) {
                a a9 = new a((SearchUploadGroupFragment)object);
                long l8 = 300L;
                ((View)object2).postDelayed(a9, l8);
            }
        }
    }

    private static final void onViewCreated$lambda$10$lambda$7$lambda$6(SearchUploadGroupFragment object) {
        object = ((SearchUploadGroupFragment)object).mSearchWorkAdapter;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((r6.f)object).v();
        }
    }

    private static final void onViewCreated$lambda$10$lambda$9(SearchUploadGroupFragment e9, BaseQuickAdapter object, View object2, int n8) {
        String string2 = "<unused var>";
        Intrinsics.h(object, string2);
        Intrinsics.h(object2, "view");
        object = ((SearchUploadGroupFragment)e9).mSearchGroupAdapter;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (object = (GroupBean)object.get(n8)) != null) {
            ((SearchUploadGroupFragment)e9).selectGroup = object;
            object2 = ((GroupBean)object).getGroupId();
            string2 = "";
            object = ((GroupBean)object).getOps();
            ((SearchUploadGroupFragment)e9).reportClick((String)object2, string2, (String)object, n8);
            ((SearchUploadGroupFragment)e9).postFinsh();
            object = ((SearchUploadGroupFragment)e9).selectGroup;
            ((SearchUploadGroupFragment)e9).postGroup((GroupBean)object);
            e9 = ((Fragment)e9).getActivity();
            if (e9 != null) {
                ((Activity)((Object)e9)).finish();
            }
        }
    }

    private static final void onViewCreated$lambda$11(SearchUploadGroupFragment searchUploadGroupFragment, View view) {
        searchUploadGroupFragment.clearTipsDialog();
    }

    private static final void onViewCreated$lambda$14(SearchUploadGroupFragment object, BaseQuickAdapter object2, View object3, int n8) {
        block6: {
            block9: {
                int n9;
                block7: {
                    block8: {
                        String string2 = "adapter";
                        Intrinsics.h(object2, string2);
                        object2 = "view";
                        Intrinsics.h(object3, (String)object2);
                        int n10 = ((View)object3).getId();
                        n9 = R$id.tv_keyword;
                        if (n10 != n9) break block6;
                        object2 = ((Fragment)object).getActivity();
                        if (object2 != null) {
                            KeyboardUtils.d((Activity)object2);
                        }
                        if ((object2 = ((SearchUploadGroupFragment)object).mSearchKeywordAdapter) != null) {
                            object2 = (String)((BaseQuickAdapter)object2).getItem(n8);
                        } else {
                            n10 = 0;
                            object2 = null;
                        }
                        ((SearchUploadGroupFragment)object).mKeyword = object2 = String.valueOf(object2);
                        object2 = (rq.d)((BaseFragment)object).getMViewBinding();
                        if (object2 != null && (object2 = ((rq.d)object2).b) != null) {
                            object3 = ((SearchUploadGroupFragment)object).mKeyword;
                            ((TextView)object2).setText((CharSequence)object3);
                        }
                        object2 = ((SearchUploadGroupFragment)object).mKeyword;
                        n10 = ((String)object2).length();
                        object3 = (rq.d)((BaseFragment)object).getMViewBinding();
                        if (object3 != null && (object3 = ((rq.d)object3).b) != null) {
                            ((EditText)object3).setSelection(n10);
                        }
                        if ((object2 = (rq.d)((BaseFragment)object).getMViewBinding()) != null && (object2 = ((rq.d)object2).f) != null) {
                            n9 = 0;
                            object3 = null;
                            ((View)object2).setVisibility(0);
                        }
                        if ((n10 = ((SearchUploadGroupFragment)object).mType) == (n9 = 1)) break block7;
                        n8 = 2;
                        if (n10 == n8) break block8;
                        n8 = 3;
                        if (n10 == n8) break block7;
                        break block9;
                    }
                    ((SearchUploadGroupFragment)object).page = n9;
                    ((SearchUploadGroupFragment)object).searchJob();
                    break block9;
                }
                ((SearchUploadGroupFragment)object).page = n9;
                ((SearchUploadGroupFragment)object).searchJob();
            }
            object2 = SearchManager.f.a();
            object = ((SearchUploadGroupFragment)object).mKeyword;
            ((SearchManager)object2).g((String)object);
        }
    }

    private static final void onViewCreated$lambda$15(SearchUploadGroupFragment object, View view) {
        if ((object = (rq.d)((BaseFragment)object).getMViewBinding()) != null && (object = ((rq.d)object).j) != null) {
            jg.c.k((View)object);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final void onViewCreated$lambda$16(SearchUploadGroupFragment object, View object2, boolean bl) {
        Object object3;
        block7: {
            int n8;
            int n9;
            block8: {
                block9: {
                    ((View)object2).dispatchWindowFocusChanged(bl);
                    if (!bl) break block7;
                    n9 = ((SearchUploadGroupFragment)object).mType;
                    bl = false;
                    object3 = null;
                    n8 = 1;
                    if (n9 == n8) break block8;
                    int n10 = 2;
                    if (n9 == n10) break block9;
                    n10 = 3;
                    if (n9 == n10) break block8;
                    break block7;
                }
                object2 = ((SearchUploadGroupFragment)object).mSearchGroupAdapter;
                if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null && (n9 = (int)((object2 = (Collection)object2).isEmpty() ? 1 : 0)) == n8) {
                    object2 = (rq.d)((BaseFragment)object).getMViewBinding();
                    if (object2 != null && (object2 = ((rq.d)object2).g) != null) {
                        ((View)object2).setVisibility(0);
                    }
                    if ((object2 = ((SearchUploadGroupFragment)object).mSearchKeywordAdapter) != null) {
                        object3 = ((SearchUploadGroupFragment)object).mHistoryList;
                        ((BaseQuickAdapter)object2).q1((List)object3);
                    }
                }
                break block7;
            }
            if ((object2 = ((SearchUploadGroupFragment)object).mSearchWorkAdapter) != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null && (n9 = (int)((object2 = (Collection)object2).isEmpty() ? 1 : 0)) == n8) {
                object2 = (rq.d)((BaseFragment)object).getMViewBinding();
                if (object2 != null && (object2 = ((rq.d)object2).g) != null) {
                    ((View)object2).setVisibility(0);
                }
                if ((object2 = ((SearchUploadGroupFragment)object).mSearchKeywordAdapter) != null) {
                    object3 = ((SearchUploadGroupFragment)object).mHistoryList;
                    ((BaseQuickAdapter)object2).q1((List)object3);
                }
            }
        }
        object2 = com.blankj.utilcode.util.o.j(((SearchUploadGroupFragment)object).mHistoryList);
        if ((object = ((BaseFragment)object).getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            object3 = "keyword";
            object.put(object3, object2);
        }
    }

    private static final void onViewCreated$lambda$17(SearchUploadGroupFragment searchUploadGroupFragment, View view) {
        searchUploadGroupFragment.searchJob();
    }

    private static final void onViewCreated$lambda$18(SearchUploadGroupFragment searchUploadGroupFragment, View view) {
        searchUploadGroupFragment.resetContent(false);
    }

    private static final void onViewCreated$lambda$19(SearchUploadGroupFragment e9, View view) {
        ((SearchUploadGroupFragment)e9).postFinsh();
        e9 = ((Fragment)e9).getActivity();
        if (e9 != null) {
            ((Activity)((Object)e9)).finish();
        }
    }

    private static final void onViewCreated$lambda$5$lambda$2(SearchUploadGroupFragment object) {
        Object object2 = nh.m.a;
        boolean bl = ((nh.m)object2).e();
        if (bl) {
            object2 = ((SearchUploadGroupFragment)object).mSearchViewModel;
            if (object2 != null) {
                int n8 = ((SearchUploadGroupFragment)object).page;
                int n9 = ((SearchUploadGroupFragment)object).perPage;
                object = ((SearchUploadGroupFragment)object).mKeyword;
                ((SearchViewModel)object2).D(n8, n9, (String)object);
            }
        } else {
            object2 = uh.b.a;
            int n10 = com.tn.lib.widget.R$string.no_network_toast;
            ((b$a)object2).d(n10);
            object2 = (rq.d)((BaseFragment)object).getMViewBinding();
            if (object2 != null && (object2 = ((rq.d)object2).h) != null) {
                i i8 = new i((SearchUploadGroupFragment)object);
                long l8 = 300L;
                ((View)object2).postDelayed(i8, l8);
            }
        }
    }

    private static final void onViewCreated$lambda$5$lambda$2$lambda$1(SearchUploadGroupFragment object) {
        object = ((SearchUploadGroupFragment)object).mSearchWorkAdapter;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((r6.f)object).v();
        }
    }

    private static final void onViewCreated$lambda$5$lambda$4(SearchUploadGroupFragment searchUploadGroupFragment, com.transsion.search.adapter.b b9, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        Object object = searchUploadGroupFragment;
        int n9 = n8;
        Object object2 = baseQuickAdapter;
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        object2 = view;
        Intrinsics.h(view, "view");
        Object object3 = searchUploadGroupFragment.mSearchWorkAdapter;
        if (object3 != null && (object3 = ((BaseQuickAdapter)object3).getData()) != null) {
            Object object4 = object3 = object3.get(n8);
            object4 = (SearchSubject)object3;
            if (object4 != null) {
                object3 = ((Subject)object4).getSubjectId();
                object2 = ((Subject)object4).getOps();
                Object object5 = "";
                searchUploadGroupFragment.reportClick((String)object5, (String)object3, (String)object2, n8);
                n9 = searchUploadGroupFragment.mType;
                int n10 = 3;
                if (n9 == n10) {
                    Object object6 = ((Subject)object4).getSubjectType();
                    object3 = SubjectType.SHORT_TV;
                    n10 = ((SubjectType)((Object)object3)).getValue();
                    if (object6 != null && (n9 = ((Integer)object6).intValue()) == n10) {
                        object2 = DownloadManagerApi.j.a();
                        object = b9.getContext();
                        object6 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity";
                        Intrinsics.f(object, (String)object6);
                        object5 = object;
                        object5 = (FragmentActivity)object;
                        String string2 = ((Subject)object4).getOps();
                        int n11 = 384;
                        String string3 = "searchpage";
                        String string4 = "";
                        String string5 = "download_subject";
                        DownloadManagerApi.e0((DownloadManagerApi)object2, (FragmentActivity)object5, string3, string4, string2, string5, false, (Subject)object4, null, null, n11, null);
                    } else {
                        object6 = TheRouter.c("/movie/detail");
                        object3 = ((Subject)object4).getSubjectType();
                        if (object3 != null) {
                            n10 = (Integer)object3;
                        } else {
                            object3 = SubjectType.MOVIE;
                            n10 = ((SubjectType)((Object)object3)).getValue();
                        }
                        object6 = ((Navigator)object6).F("subject_type", n10);
                        object2 = ((Subject)object4).getSubjectId();
                        object6 = ((Navigator)object6).K("id", (String)object2);
                        object3 = "ops";
                        object2 = ((Subject)object4).getOps();
                        object6 = ((Navigator)object6).K((String)object3, (String)object2);
                        object = searchUploadGroupFragment.requireContext();
                        n10 = 2;
                        object2 = null;
                        Navigator.x((Navigator)object6, (Context)object, null, n10, null);
                    }
                } else {
                    fp.a a9 = new fp.a();
                    object3 = n10;
                    a9.o((Integer)object3);
                    n10 = 1;
                    object3 = n10;
                    a9.n((Integer)object3);
                    a9.s((Subject)object4);
                    object3 = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
                    object2 = fp.a.class.getName();
                    object5 = "getName(...)";
                    Intrinsics.g(object2, (String)object5);
                    long l8 = 0L;
                    ((FlowEventBus)object3).postEvent((String)object2, a9, l8);
                    object = searchUploadGroupFragment.getActivity();
                    if (object != null) {
                        ((Activity)object).finish();
                    }
                }
            }
        }
    }

    public static /* synthetic */ void p0(SearchUploadGroupFragment searchUploadGroupFragment, View view) {
        SearchUploadGroupFragment.onViewCreated$lambda$18(searchUploadGroupFragment, view);
    }

    private final void postFinsh() {
        pq.a a9 = new pq.a();
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = pq.a.class.getName();
        Intrinsics.g(string2, "getName(...)");
        flowEventBus.postEvent(string2, a9, 0L);
    }

    private final void postGroup(GroupBean object) {
        fp.a a9 = new fp.a();
        Object object2 = 6;
        a9.o((Integer)object2);
        object2 = 1;
        a9.n((Integer)object2);
        a9.m((GroupBean)object);
        object = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        object2 = fp.a.class.getName();
        Intrinsics.g(object2, "getName(...)");
        ((FlowEventBus)object).postEvent((String)object2, a9, 0L);
    }

    public static /* synthetic */ void q0(SearchUploadGroupFragment searchUploadGroupFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        SearchUploadGroupFragment.onViewCreated$lambda$14(searchUploadGroupFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ Unit r0(SearchUploadGroupFragment searchUploadGroupFragment, SearchGroupEntity searchGroupEntity) {
        return SearchUploadGroupFragment.initViewModel$lambda$28$lambda$24(searchUploadGroupFragment, searchGroupEntity);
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

    private final void resetContent(boolean n8) {
        Object object;
        block15: {
            int n9;
            Object object2;
            block13: {
                block14: {
                    if (n8 == 0) {
                        object = (rq.d)this.getMViewBinding();
                        object2 = "";
                        if (object != null && (object = ((rq.d)object).b) != null) {
                            ((TextView)object).setText((CharSequence)object2);
                        }
                        this.mKeyword = object2;
                    }
                    if ((n8 = this.mType) == (n9 = 1)) break block13;
                    n9 = 2;
                    if (n8 == n9) break block14;
                    n9 = 3;
                    if (n8 == n9) break block13;
                    break block15;
                }
                object = this.mSearchGroupAdapter;
                if (object != null) {
                    object2 = new ArrayList();
                    ((BaseQuickAdapter)object).q1((List)object2);
                }
                if ((object = this.mSearchWorkAdapter) != null) {
                    ((BaseQuickAdapter)object).H0();
                }
                break block15;
            }
            if ((object = this.mSearchWorkAdapter) != null) {
                object2 = new ArrayList();
                ((BaseQuickAdapter)object).q1((List)object2);
            }
            if ((object = this.mSearchWorkAdapter) != null) {
                ((BaseQuickAdapter)object).H0();
            }
            object = new ArrayList();
            object2 = SearchManager.f.a().l();
            object.addAll(object2);
            CollectionsKt.Y((List)object);
            this.mHistoryList = object;
            object2 = this.mSearchKeywordAdapter;
            if (object2 != null) {
                ((BaseQuickAdapter)object2).q1((List)object);
            }
            if ((object2 = (rq.d)this.getMViewBinding()) != null && (object2 = ((rq.d)object2).h) != null) {
                com.transsion.search.fragment.group.adapter.b b9 = this.mSearchKeywordAdapter;
                ((RecyclerView)object2).setAdapter(b9);
            }
            if ((n8 = (int)(object.isEmpty() ? 1 : 0)) == 0) {
                object = (rq.d)this.getMViewBinding();
                if (object != null && (object = ((rq.d)object).g) != null) {
                    n9 = 0;
                    object2 = null;
                    ((View)object).setVisibility(0);
                }
            } else {
                object = (rq.d)this.getMViewBinding();
                if (object != null && (object = ((rq.d)object).g) != null) {
                    n9 = 8;
                    ((View)object).setVisibility(n9);
                }
            }
        }
        object = (rq.d)this.getMViewBinding();
        if (object != null && (object = ((rq.d)object).b) != null) {
            KeyboardUtils.i((View)object);
        }
    }

    private final void searchJob() {
        Object object;
        Object object2;
        Object object3;
        block19: {
            String string2;
            int n9;
            block17: {
                block18: {
                    int n8;
                    int n10;
                    int n11;
                    block13: {
                        block16: {
                            ArrayList arrayList;
                            block14: {
                                ArrayList arrayList2;
                                block15: {
                                    object3 = this.mKeyword;
                                    n9 = TextUtils.isEmpty((CharSequence)object3);
                                    n11 = 2;
                                    if (n9 != 0) {
                                        n9 = this.mType;
                                        int n12 = 16;
                                        if (n9 == n11) {
                                            object3 = com.tn.lib.widget.toast.core.h.a;
                                            ((com.tn.lib.widget.toast.core.h)object3).e(n12);
                                            n11 = R$string.tips_room;
                                            String string3 = this.getString(n11);
                                            ((com.tn.lib.widget.toast.core.h)object3).l(string3);
                                        } else {
                                            object3 = com.tn.lib.widget.toast.core.h.a;
                                            ((com.tn.lib.widget.toast.core.h)object3).e(n12);
                                            n11 = R$string.tips_movie;
                                            String string4 = this.getString(n11);
                                            ((com.tn.lib.widget.toast.core.h)object3).l(string4);
                                        }
                                        return;
                                    }
                                    n9 = 1;
                                    this.isRefreshing = n9;
                                    object2 = SearchManager.f.a();
                                    string2 = this.mKeyword;
                                    ((SearchManager)object2).g(string2);
                                    object2 = (rq.d)this.getMViewBinding();
                                    if (object2 != null) {
                                        object2 = ((rq.d)object2).b;
                                    } else {
                                        boolean n82 = false;
                                        object2 = null;
                                    }
                                    Intrinsics.e(object2);
                                    KeyboardUtils.e((View)object2);
                                    object2 = nh.m.a;
                                    boolean bl = ((nh.m)object2).e();
                                    n10 = 3;
                                    if (bl) break block13;
                                    int n12 = this.mType;
                                    if (n12 == n9) break block14;
                                    if (n12 == n11) break block15;
                                    if (n12 == n10) break block14;
                                    break block16;
                                }
                                object3 = this.mSearchGroupAdapter;
                                if (object3 != null) {
                                    arrayList2 = this.emptyView();
                                    ((BaseQuickAdapter)object3).Y0((View)((Object)arrayList2));
                                }
                                if ((object3 = this.mSearchGroupAdapter) != null) {
                                    arrayList2 = new ArrayList();
                                    ((BaseQuickAdapter)object3).q1(arrayList2);
                                }
                                break block16;
                            }
                            if ((object3 = this.mSearchWorkAdapter) != null) {
                                arrayList = this.emptyView();
                                ((BaseQuickAdapter)object3).Y0((View)((Object)arrayList));
                            }
                            if ((object3 = this.mSearchWorkAdapter) != null) {
                                arrayList = new ArrayList();
                                ((BaseQuickAdapter)object3).q1(arrayList);
                            }
                        }
                        return;
                    }
                    object2 = (rq.d)this.getMViewBinding();
                    if (object2 != null && (object2 = ((rq.d)object2).f) != null) {
                        jg.c.k((View)object2);
                    }
                    if ((object2 = (rq.d)this.getMViewBinding()) != null && (object2 = ((rq.d)object2).j) != null) {
                        jg.c.g((View)object2);
                    }
                    if ((n8 = this.mType) == n9) break block17;
                    if (n8 == n11) break block18;
                    if (n8 == n10) break block17;
                    break block19;
                }
                this.page = n9;
                object = this.mSearchViewModel;
                if (object != null) {
                    int n13 = this.perPage;
                    string2 = this.mKeyword;
                    ((SearchViewModel)object).C(n9, n13, string2);
                }
                break block19;
            }
            this.page = n9;
            object = this.mSearchViewModel;
            if (object != null) {
                int n14 = this.perPage;
                string2 = this.mKeyword;
                ((SearchViewModel)object).D(n9, n14, string2);
            }
        }
        object3 = new Object();
        object3.put("module_name", "search");
        object2 = this.mKeyword;
        object3.put("key_word", object2);
        object = String.valueOf(this.mType);
        object3.put("type", object);
        com.transsion.baselib.helper.a.a.f("searchpage", (Map)object3);
    }

    private final void showCheckDialog() {
        this.getMCheckTipsDialog().l0(this, "mCheckTipsDialog");
    }

    public rq.d getViewBinding(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = rq.d.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void initView(View object, Bundle bundle) {
        Intrinsics.h(object, "view");
        object = new SearchUploadGroupFragment$b(this);
        this.setNetListener((nh.n)object);
    }

    public void lazyLoadData() {
    }

    public hj.b newLogViewConfig() {
        hj.b b9 = new hj.b("searchpage", false, 2, null);
        return b9;
    }

    public void onDestroyView() {
        Object object = (rq.d)this.getMViewBinding();
        if (object != null && (object = ((rq.d)object).f) != null) {
            jg.c.g((View)object);
        }
        super.onDestroyView();
    }

    public void onLeftButtonClick(TRDialog tRDialog) {
        Intrinsics.h(tRDialog, "dialog");
    }

    public void onRightButtonClick(TRDialog object) {
        Intrinsics.h(object, "dialog");
        object = ((Fragment)object).getTag();
        ArrayList arrayList = "clear_tips";
        boolean bl = TextUtils.equals((CharSequence)object, (CharSequence)((Object)arrayList));
        if (bl) {
            SearchManager.f.a().j();
            object = (rq.d)this.getMViewBinding();
            if (object != null && (object = ((rq.d)object).g) != null) {
                int n8 = 8;
                ((View)object).setVisibility(n8);
            }
            if ((object = this.mSearchKeywordAdapter) != null) {
                arrayList = new ArrayList();
                ((BaseQuickAdapter)object).q1(arrayList);
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    public void onViewCreated(View object, Bundle object2) {
        Object object3;
        SearchUploadGroupFragment$f searchUploadGroupFragment$f;
        int n8;
        boolean bl;
        Object object4;
        block25: {
            block23: {
                block24: {
                    void var5_7;
                    object4 = "view";
                    Intrinsics.h(object, (String)object4);
                    super.onViewCreated((View)object, (Bundle)object2);
                    object = this.getArguments();
                    bl = true;
                    if (object != null) {
                        object4 = "type";
                        int bl3 = ((BaseBundle)object).getInt((String)object4);
                    } else {
                        boolean bl2 = bl;
                    }
                    this.mType = var5_7;
                    n8 = 0;
                    object4 = null;
                    searchUploadGroupFragment$f = null;
                    if (var5_7 == bl) break block23;
                    int n9 = 2;
                    if (var5_7 == n9) break block24;
                    int n10 = 3;
                    if (var5_7 == n10) break block23;
                    break block25;
                }
                object = (rq.d)this.getMViewBinding();
                if (object != null && (object = ((rq.d)object).b) != null) {
                    int n11 = R$string.search_hint_input_group;
                    ((TextView)object).setHint(n11);
                }
                object = new com.transsion.search.fragment.group.adapter.a(0, bl ? 1 : 0, null);
                object3 = ((BaseQuickAdapter)object).h0();
                Object object5 = new m(this);
                ((r6.f)object3).D((p6.f)object5);
                object3 = new n(this);
                ((BaseQuickAdapter)object).w1((p6.d)object3);
                this.mSearchGroupAdapter = object;
                object = (rq.d)this.getMViewBinding();
                if (object != null && (object = ((rq.d)object).h) != null) {
                    object5 = this.mSearchGroupAdapter;
                    object5 = object5 != null ? ((BaseQuickAdapter)object5).h0() : null;
                    object3 = new fk.a((r6.f)object5);
                    ((RecyclerView)object).addOnScrollListener((RecyclerView$r)object3);
                }
                break block25;
            }
            object3 = this.requireContext();
            Intrinsics.g(object3, "requireContext(...)");
            Object object6 = new ArrayList();
            object = new com.transsion.search.adapter.b((Context)object3, (List)object6);
            object3 = ((BaseQuickAdapter)object).h0();
            object6 = new j(this);
            ((r6.f)object3).D((p6.f)object6);
            object3 = new l(this, (com.transsion.search.adapter.b)object);
            ((BaseQuickAdapter)object).w1((p6.d)object3);
            this.mSearchWorkAdapter = object;
            object = (rq.d)this.getMViewBinding();
            if (object != null && (object = ((rq.d)object).h) != null) {
                object6 = this.requireContext();
                object3 = new LinearLayoutManager((Context)object6, bl ? 1 : 0, false);
                ((RecyclerView)object).setLayoutManager((RecyclerView$m)object3);
            }
            if ((object = (rq.d)this.getMViewBinding()) != null && (object = ((rq.d)object).h) != null) {
                object3 = this.mSearchWorkAdapter;
                ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object3);
            }
            if ((object = (rq.d)this.getMViewBinding()) != null && (object = ((rq.d)object).h) != null) {
                object6 = this.mSearchWorkAdapter;
                object6 = object6 != null ? ((BaseQuickAdapter)object6).h0() : null;
                object3 = new fk.a((r6.f)object6);
                ((RecyclerView)object).addOnScrollListener((RecyclerView$r)object3);
            }
        }
        object = (rq.d)this.getMViewBinding();
        if (object != null && (object = ((rq.d)object).i) != null) {
            object3 = new o(this);
            ((View)object).setOnClickListener((View.OnClickListener)object3);
        }
        this.mSearchKeywordAdapter = object = new com.transsion.search.fragment.group.adapter.b(0, bl ? 1 : 0, null);
        n8 = R$id.tv_keyword;
        object4 = new int[]{n8};
        ((BaseQuickAdapter)object).l((int[])object4);
        object = this.mSearchKeywordAdapter;
        if (object != null) {
            object4 = new p(this);
            ((BaseQuickAdapter)object).s1((p6.b)object4);
        }
        if ((object = (rq.d)this.getMViewBinding()) != null && (object = ((rq.d)object).h) != null) {
            object3 = this.requireContext();
            object4 = new LinearLayoutManager((Context)object3, bl ? 1 : 0, false);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object4);
        }
        if ((object = (rq.d)this.getMViewBinding()) != null && (object = ((rq.d)object).h) != null) {
            object4 = this.mSearchKeywordAdapter;
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object4);
        }
        object = SearchManager.f.a();
        n8 = this.mType;
        searchUploadGroupFragment$f = new SearchUploadGroupFragment$f(this);
        ((SearchManager)object).m(n8, searchUploadGroupFragment$f);
        this.initViewModel();
        object = (rq.d)this.getMViewBinding();
        if (object != null && (object = ((rq.d)object).b) != null) {
            object4 = new q(this);
            ((View)object).setOnClickListener((View.OnClickListener)object4);
        }
        if ((object = (rq.d)this.getMViewBinding()) != null && (object = ((rq.d)object).b) != null) {
            object4 = new r(this);
            ((View)object).setOnFocusChangeListener((View.OnFocusChangeListener)object4);
        }
        if ((object = (rq.d)this.getMViewBinding()) != null && (object = ((rq.d)object).j) != null) {
            object4 = new b(this);
            ((View)object).setOnClickListener((View.OnClickListener)object4);
        }
        if ((object = (rq.d)this.getMViewBinding()) != null && (object = ((rq.d)object).b) != null) {
            object4 = new SearchUploadGroupFragment$g(this);
            ((TextView)object).addTextChangedListener((TextWatcher)object4);
        }
        if ((object = (rq.d)this.getMViewBinding()) != null && (object = ((rq.d)object).b) != null) {
            object4 = new SearchUploadGroupFragment$c(this);
            ((TextView)object).setOnEditorActionListener((TextView.OnEditorActionListener)object4);
        }
        if ((object = (rq.d)this.getMViewBinding()) != null && (object = ((rq.d)object).d) != null) {
            object4 = new c(this);
            ((View)object).setOnClickListener((View.OnClickListener)object4);
        }
        if ((object = (rq.d)this.getMViewBinding()) != null && (object = ((rq.d)object).f) != null) {
            jg.c.g((View)object);
        }
        object = this.getMCheckTipsDialog();
        object4 = new SearchUploadGroupFragment$d(this);
        ((CheckTipsDialog)object).s0((sq.a)object4);
        object = (rq.d)this.getMViewBinding();
        if (object != null && (object = ((rq.d)object).c) != null) {
            object4 = new k(this);
            ((View)object).setOnClickListener((View.OnClickListener)object4);
        }
        if ((object = (rq.d)this.getMViewBinding()) != null && (object = ((rq.d)object).b) != null) {
            ((View)object).requestFocus();
        }
        if ((object = (rq.d)this.getMViewBinding()) != null && (object = ((rq.d)object).b) != null) {
            KeyboardUtils.i((View)object);
        }
        if ((object = this.getLogViewConfig()) != null) {
            ((hj.b)object).k(bl);
        }
        if ((object = (rq.d)this.getMViewBinding()) != null && (object = ((rq.d)object).h) != null) {
            object2 = new SearchUploadGroupFragment$e(this);
            ((RecyclerView)object).addOnScrollListener((RecyclerView$r)object2);
        }
    }
}

