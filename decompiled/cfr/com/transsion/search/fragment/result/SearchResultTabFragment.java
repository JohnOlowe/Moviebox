/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.result;

import android.content.Context;
import android.content.res.Resources;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.u;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.GridLayoutManager$c;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.tn.lib.widget.R$mipmap;
import com.transsion.baseui.widget.ResourcesRequestView;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.publish.model.PostEntity;
import com.transsion.pushapi.NoticePermissionFrom;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search.R$string;
import com.transsion.search.bean.Pager;
import com.transsion.search.bean.SearchResultEntity;
import com.transsion.search.bean.TabItem;
import com.transsion.search.bean.VerticalRank;
import com.transsion.search.fragment.BaseSearchMainFragment;
import com.transsion.search.fragment.result.ResultWrapData;
import com.transsion.search.fragment.result.SearchResultFragment;
import com.transsion.search.fragment.result.SearchResultTabFragment$a;
import com.transsion.search.fragment.result.SearchResultTabFragment$b;
import com.transsion.search.fragment.result.SearchResultTabFragment$c;
import com.transsion.search.fragment.result.SearchResultTabFragment$d;
import com.transsion.search.fragment.result.SearchResultTabFragment$e;
import com.transsion.search.fragment.result.SearchResultTabFragment$f;
import com.transsion.search.fragment.result.SearchResultViewModel;
import com.transsion.search.fragment.result.adapter.a;
import com.transsion.search.fragment.result.adapter.b;
import com.transsion.search.fragment.result.f;
import com.transsion.search.fragment.result.g;
import com.transsion.search.fragment.result.h;
import com.transsion.search.fragment.result.i;
import com.transsion.search.fragment.result.j;
import com.transsion.search.fragment.result.k;
import com.transsion.search.fragment.result.l;
import com.transsion.search.fragment.result.m;
import com.transsion.search.fragment.result.n;
import com.transsion.search.fragment.result.o;
import com.transsion.search.viewmodel.SearchViewModel;
import com.transsion.search.widget.d$a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import p6.d;
import tp.e;

public final class SearchResultTabFragment
extends BaseSearchMainFragment {
    public static final SearchResultTabFragment$a n;
    private a a;
    private final Lazy b;
    private SearchViewModel c;
    private String d;
    private TabItem e;
    private String f;
    private sj.b g;
    private long h;
    private String i;
    private SearchResultEntity j;
    private ResourcesRequestView k;
    private Integer l;
    private boolean m;

    static {
        SearchResultTabFragment$a searchResultTabFragment$a;
        n = searchResultTabFragment$a = new SearchResultTabFragment$a(null);
    }

    public SearchResultTabFragment() {
        Object object = new i(this);
        this.b = object = LazyKt.b((Function0)object);
    }

    private static final void A0(SearchResultTabFragment object, b object2, BaseQuickAdapter object3, View object4, int n8) {
        Object object5 = "<unused var>";
        Intrinsics.h(object3, (String)object5);
        Intrinsics.h(object4, (String)object5);
        object3 = ((SearchResultTabFragment)object).e;
        object4 = null;
        object3 = object3 != null && (object3 = ((TabItem)object3).getSubs()) != null ? (TabItem)object3.get(n8) : null;
        String string2 = ((SearchResultTabFragment)object).i;
        object5 = object3 != null ? ((TabItem)object3).getTabId() : null;
        n8 = Intrinsics.c(string2, object5) ? 1 : 0;
        if (n8 == 0) {
            if (object3 != null) {
                object4 = ((TabItem)object3).getTabId();
            }
            ((SearchResultTabFragment)object).i = object4;
            object4 = "";
            if (object3 == null || (object3 = ((TabItem)object3).getTabId()) == null) {
                object3 = object4;
            }
            ((b)object2).C1((String)object3);
            int n9 = 1;
            ((SearchResultTabFragment)object).H0(n9 != 0);
            object3 = ((SearchResultTabFragment)object).s0();
            ((SearchResultViewModel)object3).r(n9);
            object5 = ((SearchResultTabFragment)object).s0();
            object2 = ((SearchResultTabFragment)object).d;
            Object object6 = object2 == null ? object4 : object2;
            String string3 = ((SearchResultTabFragment)object).i;
            int n10 = 4;
            SearchResultViewModel.p((SearchResultViewModel)object5, (String)object6, string3, false, n10, null);
            object2 = ((SearchResultTabFragment)object).g;
            if (object2 != null) {
                ((sj.b)object2).g();
            }
            object2 = com.transsion.search.widget.d.a;
            object3 = ((SearchResultTabFragment)object).d;
            object4 = ((SearchResultTabFragment)object).i;
            object = ((SearchResultTabFragment)object).c;
            if (object == null || (object = ((SearchViewModel)object).s()) == null) {
                object = "mb_sug";
            }
            ((d$a)object2).x((String)object3, (String)object4, (String)object);
        }
    }

    private static final void B0(SearchResultTabFragment object) {
        SearchResultViewModel searchResultViewModel = ((SearchResultTabFragment)object).s0();
        String string2 = ((SearchResultTabFragment)object).d;
        Object object2 = "";
        if (string2 == null) {
            string2 = object2;
        }
        if ((object = ((SearchResultTabFragment)object).i) != null) {
            object2 = object;
        }
        searchResultViewModel.o(string2, (String)object2, true);
    }

    private static final void C0(SearchResultTabFragment searchResultTabFragment, BaseQuickAdapter object, View view, int n8) {
        String string2 = "<unused var>";
        Intrinsics.h(object, string2);
        Intrinsics.h(view, string2);
        object = searchResultTabFragment.a;
        if (object != null && (object = (ResultWrapData)((BaseQuickAdapter)object).getItem(n8)) != null) {
            searchResultTabFragment.G0((ResultWrapData)object, n8);
        }
    }

    private final View D0() {
        boolean bl = true;
        Object object = nh.m.a;
        boolean n8 = ((nh.m)object).e();
        int n9 = 0;
        Object object2 = null;
        Object object3 = null;
        if (n8) {
            CharSequence charSequence;
            int n10;
            int n11;
            ResourcesRequestView resourcesRequestView;
            object = this.getLayoutInflater();
            int n12 = R$layout.view_search_empty;
            Object object4 = (rq.h)this.getMViewBinding();
            if (object4 != null) {
                object4 = ((rq.h)object4).b;
            } else {
                boolean bl2 = false;
                object4 = null;
            }
            object = ((LayoutInflater)object).inflate(n12, (ViewGroup)object4, false);
            n12 = R$id.resources_request;
            this.k = resourcesRequestView = (ResourcesRequestView)((View)object).findViewById(n12);
            object4 = this.d;
            if (object4 == null) {
                object4 = "";
            }
            if ((n11 = ((String)object4).length()) > (n10 = 10)) {
                object4 = ((String)object4).substring(0, n10);
                Intrinsics.g(object4, "substring(...)");
                charSequence = new StringBuilder();
                ((StringBuilder)charSequence).append((String)object4);
                ((StringBuilder)charSequence).append("...");
                object4 = ((StringBuilder)charSequence).toString();
            }
            n11 = R$string.search_value_no_result;
            String string2 = this.d;
            Object[] objectArray = new Object[bl];
            objectArray[0] = string2;
            object3 = this.getString(n11, objectArray);
            charSequence = "getString(...)";
            Intrinsics.g(object3, (String)charSequence);
            resourcesRequestView.set((String)object3);
            resourcesRequestView.setGray(bl);
            object3 = this.s0();
            ((SearchResultViewModel)object3).m((String)object4, bl);
            this.l = null;
            Object object5 = resourcesRequestView.getMViewBinding();
            if (object5 != null && (object5 = ((bk.h)object5).e) != null) {
                object2 = new n(this, (String)object4, resourcesRequestView);
                ((View)object5).setOnClickListener((View.OnClickListener)object2);
            }
            Intrinsics.e(object);
            return object;
        }
        Object object6 = this.getLayoutInflater();
        int n13 = R$layout.view_search_no_network;
        Object object7 = (rq.h)this.getMViewBinding();
        if (object7 != null) {
            object2 = ((rq.h)object7).b;
        }
        object6 = ((LayoutInflater)object6).inflate(n13, (ViewGroup)object2, false);
        int n14 = R$id.tv_empty_tips;
        object = (TextView)((View)object6).findViewById(n14);
        n9 = R$id.iv_tips;
        object2 = (ImageView)((View)object6).findViewById(n9);
        int n15 = R$id.tv_retry;
        object7 = (AppCompatTextView)((View)object6).findViewById(n15);
        int n16 = com.transsion.baseui.R$string.base_net_err;
        ((TextView)object).setText(n16);
        int n17 = R$mipmap.ic_no_network;
        ((ImageView)object2).setImageResource(n17);
        ((View)object7).setVisibility(0);
        object = new o(this);
        ((View)object7).setOnClickListener((View.OnClickListener)object);
        Intrinsics.e(object6);
        return object6;
    }

    private static final void E0(SearchResultTabFragment searchResultTabFragment, String object, ResourcesRequestView resourcesRequestView, View object2) {
        object2 = tp.e.a;
        NoticePermissionFrom noticePermissionFrom = NoticePermissionFrom.DETAIL_NO_RES;
        ((e)object2).e(searchResultTabFragment, noticePermissionFrom);
        object2 = searchResultTabFragment.s0();
        noticePermissionFrom = null;
        int n8 = 2;
        SearchResultViewModel.n((SearchResultViewModel)object2, (String)object, false, n8, null);
        object = searchResultTabFragment.l;
        if (object != null) {
            Intrinsics.e(object);
            int n9 = (Integer)object + 1;
            searchResultTabFragment.l = object = Integer.valueOf(n9);
            Intrinsics.e(object);
            int n10 = (Integer)object;
            ResourcesRequestView.setCount$default(resourcesRequestView, n10, false, n8, null);
        }
    }

    private static final void F0(SearchResultTabFragment searchResultTabFragment, View view) {
        searchResultTabFragment.lazyLoadData();
    }

    private final void G0(ResultWrapData object, int n8) {
        Object object2 = ((ResultWrapData)object).getType();
        Object object3 = SearchResultTabFragment$b.a;
        int n9 = ((Enum)object2).ordinal();
        n9 = object3[n9];
        int n10 = 1;
        String string2 = "mb_sug";
        if (n9 != n10) {
            int n11 = 2;
            Object var9_9 = null;
            if (n9 != n11) {
                int n12 = 3;
                if (n9 != n12) {
                    n11 = 4;
                    if (n9 != n11) {
                        Fragment fragment;
                        n8 = 5;
                        if (n9 == n8 && (n8 = (fragment = this.getParentFragment()) instanceof SearchResultFragment) != 0) {
                            fragment = this.getParentFragment();
                            object2 = "null cannot be cast to non-null type com.transsion.search.fragment.result.SearchResultFragment";
                            Intrinsics.f(fragment, (String)object2);
                            fragment = (SearchResultFragment)fragment;
                            object = ((ResultWrapData)object).getMoreTabId();
                            if (object == null) {
                                object = "";
                            }
                            ((SearchResultFragment)fragment).r0((String)object);
                        }
                    } else {
                        object2 = ((ResultWrapData)object).getVerticalRank();
                        if (object2 != null && (object2 = ((VerticalRank)object2).getDeeplink()) != null) {
                            ak.k.h((String)object2, null, n10, null);
                        }
                        d$a d$a = com.transsion.search.widget.d.a;
                        VerticalRank verticalRank = ((ResultWrapData)object).getVerticalRank();
                        String string3 = this.d;
                        String string4 = this.f;
                        String string5 = this.i;
                        object = this.c;
                        Object object4 = object != null && (object = ((SearchViewModel)object).s()) != null ? object : string2;
                        d$a.k(verticalRank, n8, string3, string4, string5, (String)object4);
                    }
                } else {
                    object2 = TheRouter.c("/room/detail");
                    object3 = ((ResultWrapData)object).getGroups();
                    if (object3 != null) {
                        object3 = object3.getGroupId();
                    } else {
                        n10 = 0;
                        object3 = null;
                    }
                    object2 = ((Navigator)object2).K("id", (String)object3);
                    object3 = this.requireContext();
                    Navigator.x((Navigator)object2, (Context)object3, null, n11, null);
                    d$a d$a = com.transsion.search.widget.d.a;
                    Group group = ((ResultWrapData)object).getGroups();
                    String string6 = this.d;
                    String string7 = this.f;
                    String string8 = this.i;
                    object = this.c;
                    Object object5 = object != null && (object = ((SearchViewModel)object).s()) != null ? object : string2;
                    d$a.b(group, n8, string6, string7, string8, (String)object5);
                }
            } else {
                object2 = TheRouter.c("/movie/staff");
                Object object6 = ((ResultWrapData)object).getStaff();
                object2 = ((Navigator)object2).J("staff", (Serializable)object6);
                object3 = this.requireContext();
                Navigator.x((Navigator)object2, (Context)object3, null, n11, null);
                object6 = com.transsion.search.widget.d.a;
                Staff staff = ((ResultWrapData)object).getStaff();
                String string9 = this.d;
                String string10 = this.f;
                String string11 = this.i;
                object = this.c;
                Object object7 = object != null && (object = ((SearchViewModel)object).s()) != null ? object : string2;
                ((d$a)object6).s(staff, n8, string9, string10, string11, (String)object7);
            }
        } else {
            object2 = ((ResultWrapData)object).getSubject();
            object3 = "search_result";
            com.transsion.search.f.c((Subject)object2, (String)object3);
            d$a d$a = com.transsion.search.widget.d.a;
            Subject subject = ((ResultWrapData)object).getSubject();
            String string12 = this.d;
            String string13 = this.f;
            String string14 = this.i;
            object = this.c;
            Object object8 = object != null && (object = ((SearchViewModel)object).s()) != null ? object : string2;
            int n13 = n8;
            d$a.u(subject, n8, string12, string13, string14, (String)object8);
        }
    }

    private final void H0(boolean bl) {
        int n8;
        Object object;
        Object object2 = (rq.h)this.getMViewBinding();
        if (object2 != null && (object2 = ((rq.h)object2).d) != null) {
            ((View)object2).setVisibility(0);
        }
        if (!bl && (object = (rq.h)this.getMViewBinding()) != null && (object = ((rq.h)object).c) != null) {
            n8 = 8;
            ((View)object).setVisibility(n8);
        }
        if ((object = (rq.h)this.getMViewBinding()) != null && (object = ((rq.h)object).b) != null) {
            n8 = 4;
            ((View)object).setVisibility(n8);
        }
        if ((object = (rq.h)this.getMViewBinding()) != null && (object = ((rq.h)object).c) != null) {
            ((View)object).setEnabled(false);
        }
    }

    private static final SearchResultViewModel I0(SearchResultTabFragment searchResultTabFragment) {
        v0 v02 = new v0(searchResultTabFragment);
        return (SearchResultViewModel)v02.a(SearchResultViewModel.class);
    }

    public static /* synthetic */ void a0(SearchResultTabFragment searchResultTabFragment, b b9, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        SearchResultTabFragment.A0(searchResultTabFragment, b9, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void b0(SearchResultTabFragment searchResultTabFragment, String string2, ResourcesRequestView resourcesRequestView, View view) {
        SearchResultTabFragment.E0(searchResultTabFragment, string2, resourcesRequestView, view);
    }

    public static /* synthetic */ Unit c0(SearchResultTabFragment searchResultTabFragment, PostEntity postEntity) {
        return SearchResultTabFragment.w0(searchResultTabFragment, postEntity);
    }

    public static /* synthetic */ Unit d0(SearchResultTabFragment searchResultTabFragment, SearchResultEntity searchResultEntity) {
        return SearchResultTabFragment.x0(searchResultTabFragment, searchResultEntity);
    }

    public static /* synthetic */ void e0(SearchResultTabFragment searchResultTabFragment) {
        SearchResultTabFragment.B0(searchResultTabFragment);
    }

    public static /* synthetic */ void f0(SearchResultTabFragment searchResultTabFragment, View view) {
        SearchResultTabFragment.F0(searchResultTabFragment, view);
    }

    public static /* synthetic */ SearchResultViewModel g0(SearchResultTabFragment searchResultTabFragment) {
        return SearchResultTabFragment.I0(searchResultTabFragment);
    }

    public static /* synthetic */ void h0(SearchResultTabFragment searchResultTabFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        SearchResultTabFragment.C0(searchResultTabFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void i0(SearchResultTabFragment searchResultTabFragment) {
        SearchResultTabFragment.z0(searchResultTabFragment);
    }

    public static /* synthetic */ Unit j0(SearchResultTabFragment searchResultTabFragment, SearchResultEntity searchResultEntity) {
        return SearchResultTabFragment.v0(searchResultTabFragment, searchResultEntity);
    }

    public static final /* synthetic */ String k0(SearchResultTabFragment searchResultTabFragment) {
        return searchResultTabFragment.i;
    }

    public static final /* synthetic */ String l0(SearchResultTabFragment searchResultTabFragment) {
        return searchResultTabFragment.d;
    }

    public static final /* synthetic */ long m0(SearchResultTabFragment searchResultTabFragment) {
        return searchResultTabFragment.h;
    }

    public static final /* synthetic */ a n0(SearchResultTabFragment searchResultTabFragment) {
        return searchResultTabFragment.a;
    }

    public static final /* synthetic */ String o0(SearchResultTabFragment searchResultTabFragment) {
        return searchResultTabFragment.f;
    }

    public static final /* synthetic */ SearchViewModel p0(SearchResultTabFragment searchResultTabFragment) {
        return searchResultTabFragment.c;
    }

    public static final /* synthetic */ void q0(SearchResultTabFragment searchResultTabFragment, long l8) {
        searchResultTabFragment.h = l8;
    }

    private final SearchResultViewModel s0() {
        return (SearchResultViewModel)this.b.getValue();
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void t0() {
        String string2;
        block12: {
            Object object;
            block11: {
                boolean bl;
                String string3;
                object = this.getArguments();
                string2 = null;
                if (object != null) {
                    string3 = "tabKeyword";
                    object = ((BaseBundle)object).getString(string3);
                } else {
                    bl = false;
                    object = null;
                }
                this.d = object;
                object = this.getArguments();
                if (object != null) {
                    string3 = "tabItem";
                    object = (TabItem)((Bundle)object).getParcelable(string3);
                } else {
                    bl = false;
                    object = null;
                }
                this.e = object;
                object = this.getArguments();
                if (object != null) {
                    string3 = "tabResult";
                    object = (SearchResultEntity)((Bundle)object).getParcelable(string3);
                } else {
                    bl = false;
                    object = null;
                }
                this.j = object;
                object = this.getArguments();
                if (object != null) {
                    string3 = "searchFrom";
                    object = ((BaseBundle)object).getString(string3);
                } else {
                    bl = false;
                    object = null;
                }
                this.f = object;
                object = this.e;
                if (object == null || (object = ((TabItem)object).getSubs()) == null) break block11;
                object = (Collection)object;
                bl = object.isEmpty();
                boolean bl2 = true;
                if ((bl ^= bl2) != bl2) break block11;
                object = this.e;
                if (object != null && (object = ((TabItem)object).getSubs()) != null) {
                    bl2 = false;
                    string3 = null;
                    if ((object = (TabItem)object.get(0)) != null) {
                        string2 = ((TabItem)object).getTabId();
                    }
                }
                break block12;
            }
            if ((object = this.e) != null) {
                string2 = ((TabItem)object).getTabId();
            }
        }
        this.i = string2;
    }

    private final void u0() {
        b0 b02 = this.s0().k();
        Object object = this.getViewLifecycleOwner();
        Object object2 = new k(this);
        SearchResultTabFragment$f searchResultTabFragment$f = new SearchResultTabFragment$f((Function1)object2);
        b02.j((u)object, searchResultTabFragment$f);
        b02 = this.s0().j();
        object = this.getViewLifecycleOwner();
        object2 = new l(this);
        searchResultTabFragment$f = new SearchResultTabFragment$f((Function1)object2);
        b02.j((u)object, searchResultTabFragment$f);
        b02 = this.s0().i();
        object = new m(this);
        object2 = new SearchResultTabFragment$f((Function1)object);
        b02.j(this, (c0)object2);
    }

    private static final Unit v0(SearchResultTabFragment object, SearchResultEntity object2) {
        int n8;
        Object object3;
        if (object2 != null) {
            object3 = ((SearchResultEntity)object2).getTabId();
        } else {
            n8 = 0;
            object3 = null;
        }
        Collection collection = ((SearchResultTabFragment)object).i;
        n8 = Intrinsics.c(object3, collection);
        if (n8 != 0) {
            if (object2 != null) {
                object3 = ((SearchResultEntity)object2).getResults();
            } else {
                n8 = 0;
                object3 = null;
            }
            if (object3 == null) {
                object = ((SearchResultTabFragment)object).a;
                if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                    ((r6.f)object).v();
                }
            } else {
                boolean bl;
                object3 = ((SearchResultTabFragment)object).a;
                if (object3 != null) {
                    collection = ((SearchResultEntity)object2).getConvertData();
                    collection = collection != null ? (Collection)collection : new Collection();
                    ((BaseQuickAdapter)object3).q(collection);
                }
                if ((n8 = ((Pager)(object3 = ((SearchResultEntity)object2).getPager())).getHasMore()) != 0 && (object2 = (Collection)((SearchResultEntity)object2).getConvertData()) != null && !(bl = object2.isEmpty())) {
                    object = ((SearchResultTabFragment)object).a;
                    if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                        ((r6.f)object).s();
                    }
                } else {
                    object = ((SearchResultTabFragment)object).a;
                    if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                        bl = false;
                        object2 = null;
                        n8 = 1;
                        r6.f.u((r6.f)object, false, n8, null);
                    }
                }
            }
        }
        return Unit.a;
    }

    private static final Unit w0(SearchResultTabFragment object, PostEntity object2) {
        Object object3 = lg.a.a;
        Object object4 = object2 != null ? ((PostEntity)object2).getCount() : null;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Post request succeed ");
        stringBuilder.append(object2);
        stringBuilder.append(", ");
        stringBuilder.append(object4);
        object4 = stringBuilder.toString();
        int n8 = 2;
        a$a.g((a$a)object3, (String)object4, false, n8, null);
        if (object2 != null && (object3 = ((SearchResultTabFragment)object).l) == null) {
            object3 = ((PostEntity)object2).getCount();
            if (object3 == null) {
                object3 = 0;
            }
            ((SearchResultTabFragment)object).l = object3;
            object = ((SearchResultTabFragment)object).k;
            if (object != null) {
                int n9;
                if ((object2 = ((PostEntity)object2).getCount()) != null) {
                    n9 = (Integer)object2;
                } else {
                    n9 = 0;
                    object2 = null;
                }
                ((ResourcesRequestView)object).setCount(n9, false);
            }
        }
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     */
    private static final Unit x0(SearchResultTabFragment var0, SearchResultEntity var1_1) {
        var2_2 = var0.a;
        if (var2_2 != null) {
            var3_3 = var1_1 != null && (var3_3 = var1_1.getConvertData()) != null ? (Collection)var3_3 : new ArrayList();
            var2_2.n1((Collection)var3_3);
        }
        if ((var2_2 = var0.a) != null) {
            var3_3 = var0.i;
            if (var3_3 == null) {
                var3_3 = "";
            }
            var2_2.S1((String)var3_3);
        }
        var2_2 = null;
        if (var1_1 != null) {
            var3_3 = var1_1.getConvertData();
        } else {
            var4_4 = false;
            var3_3 = null;
        }
        var3_3 = (Collection)var3_3;
        if (var3_3 == null || (var4_4 = var3_3.isEmpty())) {
            var0.l = null;
            var3_3 = var0.a;
            if (var3_3 != null) {
                var5_5 = var0.D0();
                var3_3.Y0((View)var5_5);
            }
        }
        var4_4 = false;
        var3_3 = null;
        if (var1_1 != null && (var5_5 = var1_1.getPager()) != null && (var6_6 = var5_5.getHasMore()) == 0) ** GOTO lbl-1000
        if (var1_1 != null && (var1_1 = var1_1.getConvertData()) != null) {
            var7_7 = var1_1.size();
        } else {
            var7_7 = 0;
            var1_1 = null;
        }
        var6_6 = 10;
        if (var7_7 < var6_6) lbl-1000:
        // 2 sources

        {
            var1_1 = var0.a;
            var6_6 = 1;
            if (var1_1 != null && (var1_1 = var1_1.h0()) != null) {
                r6.f.u((r6.f)var1_1, false, var6_6, null);
            }
            var0.m = var6_6;
        } else {
            var1_1 = var0.a;
            if (var1_1 != null && (var1_1 = var1_1.h0()) != null) {
                var1_1.s();
            }
        }
        var0.hideLoading();
        return Unit.a;
    }

    private final void y0() {
        Object object;
        sj.b b9;
        SearchResultTabFragment$c searchResultTabFragment$c = new SearchResultTabFragment$c(this);
        int n8 = 4;
        float f9 = 0.6f;
        Object object2 = b9;
        b9 = new sj.b(f9, searchResultTabFragment$c, false, n8, null);
        int n9 = 2;
        b9.n(n9);
        object2 = (rq.h)this.getMViewBinding();
        if (object2 != null && (object2 = ((rq.h)object2).b) != null) {
            ((RecyclerView)object2).addOnScrollListener(b9);
        }
        this.g = b9;
        object2 = (rq.h)this.getMViewBinding();
        if (object2 != null && (object2 = ((rq.h)object2).b) != null) {
            object = new SearchResultTabFragment$d(this);
            ((RecyclerView)object2).addOnScrollListener((RecyclerView$r)object);
        }
        if ((object2 = (rq.h)this.getMViewBinding()) != null && (object2 = ((rq.h)object2).b) != null) {
            object = new j(this);
            ((View)object2).post((Runnable)object);
        }
    }

    private static final void z0(SearchResultTabFragment searchResultTabFragment) {
        long l8 = searchResultTabFragment.h;
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 == false) {
            searchResultTabFragment.h = l8 = System.currentTimeMillis();
        }
    }

    public void hideLoading() {
        Object object = (rq.h)this.getMViewBinding();
        if (object != null && (object = ((rq.h)object).d) != null) {
            int bl = 4;
            ((View)object).setVisibility(bl);
        }
        object = (rq.h)this.getMViewBinding();
        boolean bl = false;
        if (object != null && (object = ((rq.h)object).c) != null) {
            ((View)object).setVisibility(0);
        }
        if ((object = (rq.h)this.getMViewBinding()) != null && (object = ((rq.h)object).b) != null) {
            ((View)object).setVisibility(0);
        }
        if ((object = (rq.h)this.getMViewBinding()) != null && (object = ((rq.h)object).c) != null) {
            boolean bl2 = true;
            ((View)object).setEnabled(bl2);
        }
    }

    public void initView(View object, Bundle object2) {
        Object object3;
        Object object4;
        Intrinsics.h(object, "view");
        this.t0();
        object = (rq.h)this.getMViewBinding();
        int n8 = 0;
        object2 = null;
        if (object != null && (object = ((rq.h)object).c) != null) {
            object4 = ((View)object).getContext();
            object3 = new LinearLayoutManager((Context)object4, 0, false);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object3);
            object4 = this.i;
            object3 = new b((String)object4);
            object4 = this.e;
            object4 = object4 != null && (object4 = ((TabItem)object4).getSubs()) != null ? (Collection)object4 : new ArrayList();
            ((BaseQuickAdapter)object3).n1((Collection)object4);
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object3);
            object = new f(this, (b)object3);
            ((BaseQuickAdapter)object3).w1((d)object);
        }
        if ((object = (rq.h)this.getMViewBinding()) != null && (object = ((rq.h)object).b) != null) {
            object3 = ((View)object).getContext().getResources();
            object4 = "getResources(...)";
            Intrinsics.g(object3, (String)object4);
            int n9 = com.transsion.search.f.e((Resources)object3);
            if (n9 != 0) {
                object4 = ((View)object).getContext();
                int n10 = 2;
                float f9 = 2.8E-45f;
                object3 = new NpaGridLayoutManager((Context)object4, n10);
                object4 = new SearchResultTabFragment$e(this);
                ((GridLayoutManager)object3).d0((GridLayoutManager$c)object4);
                ((RecyclerView)object).setLayoutManager((RecyclerView$m)object3);
                float f10 = 12.0f;
                n9 = a0.a(f10);
                object4 = new ig.b(0, n9, 0, 0);
                ((RecyclerView)object).addItemDecoration((RecyclerView$l)object4);
            } else {
                object4 = ((View)object).getContext();
                int n11 = 1;
                float f11 = Float.MIN_VALUE;
                object3 = new LinearLayoutManager((Context)object4, n11, false);
                ((RecyclerView)object).setLayoutManager((RecyclerView$m)object3);
                object2 = this.i;
                object3 = "All";
                n8 = Intrinsics.c(object2, object3);
                if (n8 == 0 && (n8 = Intrinsics.c(object2 = this.i, object3 = "Movie")) == 0 && (n8 = ((RecyclerView)object).getItemDecorationCount()) == 0) {
                    int n12 = 5;
                    object4 = null;
                    n11 = 0x41000000;
                    f11 = 8.0f;
                    object3 = object2;
                    object2 = new ig.f(0.0f, f11, 0.0f, n12, null);
                    ((RecyclerView)object).addItemDecoration((RecyclerView$l)object2);
                }
            }
            sj.b b9 = this.g;
            String string2 = this.d;
            String string3 = this.f;
            String string4 = this.i;
            object3 = this.c;
            if (object3 == null || (object3 = ((SearchViewModel)object3).s()) == null) {
                object3 = "mb_sug";
            }
            this.a = object2 = new a(b9, string2, string3, string4, (String)object3);
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
            object = this.a;
            if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                object2 = new g(this);
                ((r6.f)object).D((p6.f)object2);
            }
            if ((object = this.a) != null) {
                object2 = new h(this);
                ((BaseQuickAdapter)object).w1((d)object2);
            }
        }
        this.y0();
        this.u0();
    }

    public void lazyLoadData() {
        Object object = this.j;
        if (object != null) {
            boolean bl;
            a a9 = this.a;
            if (a9 != null) {
                object = object != null && (object = ((SearchResultEntity)object).getConvertData()) != null ? (Collection)object : new ArrayList();
                a9.n1((Collection)object);
            }
            if ((object = this.j) != null && (object = ((SearchResultEntity)object).getPager()) != null && !(bl = ((Pager)object).getHasMore())) {
                object = this.a;
                if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                    boolean bl2 = true;
                    ((r6.f)object).t(bl2);
                }
            } else {
                object = this.s0();
                int n8 = 2;
                ((SearchResultViewModel)object).r(n8);
            }
        } else {
            String string2;
            boolean bl = false;
            this.H0(false);
            SearchResultViewModel searchResultViewModel = this.s0();
            object = this.d;
            Object object2 = "";
            if (object == null) {
                object = object2;
            }
            if ((string2 = this.i) == null) {
                string2 = object2;
            }
            int n9 = 4;
            object2 = object;
            SearchResultViewModel.p(searchResultViewModel, (String)object, string2, false, n9, null);
        }
    }

    public void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        object = Result.Companion;
        Class<SearchViewModel> clazz = this.requireActivity();
        String string2 = "requireActivity(...)";
        Intrinsics.g(clazz, string2);
        object = new v0((y0)((Object)clazz));
        clazz = SearchViewModel.class;
        object = ((v0)object).a(clazz);
        object = (SearchViewModel)object;
        try {
            object = Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            clazz = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable));
        }
        boolean bl = Result.isFailure-impl(object);
        if (bl) {
            object = null;
        }
        this.c = object = (SearchViewModel)object;
    }

    public void onHiddenChanged(boolean bl) {
        sj.b b9;
        super.onHiddenChanged(bl);
        if (bl && (b9 = this.g) != null) {
            b9.f();
        }
    }

    public void onPause() {
        super.onPause();
        sj.b b9 = this.g;
        if (b9 != null) {
            b9.f();
        }
    }

    public void onResume() {
        Object object;
        super.onResume();
        boolean bl = this.m;
        if (bl && (object = this.a) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            int n8 = 1;
            r6.f.u((r6.f)object, false, n8, null);
        }
    }

    public rq.h r0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = rq.h.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }
}

