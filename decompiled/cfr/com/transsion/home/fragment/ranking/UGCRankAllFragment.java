/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.ranking;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tn.lib.view.NoNetworkBigView;
import com.tn.lib.view.StateView;
import com.tn.lib.view.TitleLayout;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.tn.lib.view.r;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.home.R$id;
import com.transsion.home.bean.CategoryType;
import com.transsion.home.bean.UGCRankAllData;
import com.transsion.home.fragment.film.UGCFilmListFragment;
import com.transsion.home.fragment.film.UGCFilmListFragment$a;
import com.transsion.home.fragment.ranking.UGCRankAllFragment$a;
import com.transsion.home.fragment.ranking.UGCRankAllFragment$b;
import com.transsion.home.fragment.ranking.UGCRankAllFragment$c;
import com.transsion.home.viewmodel.UGCRankingViewModel;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.ugcvideodetail.api.bean.UGCCollection;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import ej.f$a;
import ej.f$b;
import gl.d0;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import jg.c;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a$a;
import ll.a;
import ll.b;
import ll.d;
import ll.e;
import ll.f;
import ll.g;
import nh.m;
import oh.h;

public final class UGCRankAllFragment
extends BaseFragment {
    public static final UGCRankAllFragment$a l;
    public static final int m;
    private UGCRankingViewModel a;
    private UGCFilmListFragment b;
    private boolean c;
    private View d;
    private String e = "0";
    private com.transsion.home.adapter.f f;
    private nl.a g;
    private String h;
    private String i;
    private long j;
    private boolean k;

    static {
        UGCRankAllFragment$a uGCRankAllFragment$a;
        l = uGCRankAllFragment$a = new UGCRankAllFragment$a(null);
        m = 8;
    }

    public UGCRankAllFragment() {
        String string2;
        this.h = string2 = "";
        this.i = string2;
    }

    public static /* synthetic */ Unit a0(UGCRankAllFragment uGCRankAllFragment) {
        return UGCRankAllFragment.k0(uGCRankAllFragment);
    }

    public static /* synthetic */ void b0(UGCRankAllFragment uGCRankAllFragment, View view) {
        UGCRankAllFragment.r0(uGCRankAllFragment, view);
    }

    public static /* synthetic */ Unit c0(UGCRankAllFragment uGCRankAllFragment, UGCRankAllData uGCRankAllData) {
        return UGCRankAllFragment.q0(uGCRankAllFragment, uGCRankAllData);
    }

    public static /* synthetic */ void d0(UGCRankAllFragment uGCRankAllFragment) {
        UGCRankAllFragment.w0(uGCRankAllFragment);
    }

    public static /* synthetic */ Unit e0(NoNetworkBigView noNetworkBigView, UGCRankAllFragment uGCRankAllFragment) {
        return UGCRankAllFragment.l0(noNetworkBigView, uGCRankAllFragment);
    }

    public static /* synthetic */ Unit f0(UGCRankAllFragment uGCRankAllFragment) {
        return UGCRankAllFragment.m0(uGCRankAllFragment);
    }

    public static /* synthetic */ void g0(UGCRankAllFragment uGCRankAllFragment, com.transsion.home.adapter.f f9, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        UGCRankAllFragment.p0(uGCRankAllFragment, f9, baseQuickAdapter, view, n8);
    }

    private final View getNoNetworkView() {
        Object object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        NoNetworkBigView noNetworkBigView = new NoNetworkBigView((Context)object);
        int n8 = -1;
        object = new ViewGroup.LayoutParams(n8, n8);
        noNetworkBigView.setLayoutParams((ViewGroup.LayoutParams)object);
        NoNetworkBigView.showTitle$default(noNetworkBigView, false, null, 2, null);
        object = new f(noNetworkBigView, this);
        noNetworkBigView.retry((Function0)object);
        object = new g(this);
        noNetworkBigView.goToSetting((Function0)object);
        r.a(this.getPageName());
        return noNetworkBigView;
    }

    private final String getPageName() {
        return "/home/ugc_ranking";
    }

    public static final /* synthetic */ View h0(UGCRankAllFragment uGCRankAllFragment) {
        return uGCRankAllFragment.d;
    }

    public static final /* synthetic */ boolean i0(UGCRankAllFragment uGCRankAllFragment) {
        return uGCRankAllFragment.c;
    }

    private final View j0() {
        Object object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        StateView stateView = new StateView((Context)object);
        object = stateView;
        stateView.showData(3, 1, false, "", "");
        object = new e(this);
        stateView.retry((Function0)object);
        return stateView;
    }

    private static final Unit k0(UGCRankAllFragment uGCRankAllFragment) {
        uGCRankAllFragment.lazyLoadData();
        return Unit.a;
    }

    private static final Unit l0(NoNetworkBigView noNetworkBigView, UGCRankAllFragment uGCRankAllFragment) {
        jg.c.g(noNetworkBigView);
        uGCRankAllFragment.lazyLoadData();
        r.b(uGCRankAllFragment.getPageName());
        return Unit.a;
    }

    private static final Unit m0(UGCRankAllFragment uGCRankAllFragment) {
        r.c(uGCRankAllFragment.getPageName());
        return Unit.a;
    }

    private final void o0() {
        Object object = lg.a.a;
        int n8 = 4;
        Object object2 = "UGCRankAllFragment";
        Object object3 = "initCategoryRecyclerView: start";
        a$a.f((a$a)object, (String)object2, (String)object3, false, n8, null);
        object = (d0)this.getMViewBinding();
        if (object != null && (object = ((d0)object).d) != null) {
            object3 = ((View)object).getContext();
            object2 = new NpaLinearLayoutManager((Context)object3);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
            ((RecyclerView)object).setItemAnimator(null);
            object2 = new com.transsion.home.adapter.f();
            object3 = new ll.c(this, (com.transsion.home.adapter.f)object2);
            ((BaseQuickAdapter)object2).w1((p6.d)object3);
            this.f = object2;
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
        }
    }

    private static final void p0(UGCRankAllFragment uGCRankAllFragment, com.transsion.home.adapter.f object, BaseQuickAdapter object2, View object3, int n8) {
        Intrinsics.h(object2, "adapter");
        Intrinsics.h(object3, "view");
        object3 = lg.a.a;
        Object object4 = new StringBuilder();
        ((StringBuilder)object4).append("category clicked: position=");
        ((StringBuilder)object4).append(n8);
        String string2 = ((StringBuilder)object4).toString();
        int n9 = 4;
        String string3 = "UGCRankAllFragment";
        a$a.f((a$a)object3, string3, string2, false, n9, null);
        object4 = ((BaseQuickAdapter)object2).getItem(n8);
        boolean bl = object4 instanceof CategoryType;
        if (bl) {
            int n10;
            bl = object2 instanceof com.transsion.home.adapter.f;
            if (bl) {
                object2 = (com.transsion.home.adapter.f)object2;
            } else {
                n10 = 0;
                object2 = null;
            }
            n10 = object2 != null ? ((com.transsion.home.adapter.f)object2).D1() : -1;
            if (n8 == n10) {
                object = new StringBuilder();
                ((StringBuilder)object).append("category clicked same as selected: position=");
                ((StringBuilder)object).append(n8);
                string2 = ((StringBuilder)object).toString();
                a$a.f((a$a)object3, "UGCRankAllFragment", string2, false, 4, null);
                object4 = (CategoryType)object4;
                uGCRankAllFragment.u0((CategoryType)object4, n8);
                return;
            }
            ((com.transsion.home.adapter.f)object).E1(n8);
            object = uGCRankAllFragment.b;
            if (object != null) {
                ((UGCFilmListFragment)object).startLoading();
            }
            if ((object = uGCRankAllFragment.a) != null) {
                object2 = object4;
                object2 = ((CategoryType)object4).getType();
                object3 = uGCRankAllFragment.e;
                ((UGCRankingViewModel)object).l((String)object2, (String)object3);
            }
            object4 = (CategoryType)object4;
            uGCRankAllFragment.u0((CategoryType)object4, n8);
        }
    }

    private static final Unit q0(UGCRankAllFragment uGCRankAllFragment, UGCRankAllData uGCRankAllData) {
        int n8;
        Object object;
        Object object2;
        Object object3;
        Object object4;
        long l8;
        long l9;
        long l10;
        Object object5 = uGCRankAllFragment;
        Object object6 = uGCRankAllData;
        int n9 = uGCRankAllFragment.k;
        boolean bl = true;
        if (n9 == 0 && (n9 = (l10 = (l9 = uGCRankAllFragment.j) - (l8 = 0L)) == 0L ? 0 : (l10 < 0L ? -1 : 1)) > 0 && (n9 = (int)(uGCRankAllFragment.c ? 1 : 0)) == 0) {
            l9 = System.currentTimeMillis();
            l8 = uGCRankAllFragment.j;
            l9 -= l8;
            object4 = uGCRankAllFragment.getLogViewConfig();
            if (object4 != null && (object4 = ((hj.b)object4).g()) != null) {
                object3 = "load_duration";
                object2 = String.valueOf(l9);
                ((HashMap)object4).put(object3, object2);
            }
            ((UGCRankAllFragment)object5).k = bl;
        }
        object4 = uGCRankAllFragment.getLogViewConfig();
        object2 = "";
        if (object4 != null && (object4 = ((hj.b)object4).g()) != null) {
            if (object6 == null || (object = uGCRankAllData.getOps()) == null) {
                object = object2;
            }
            object3 = "ops";
            ((HashMap)object4).put(object3, object);
        }
        object4 = lg.a.a;
        int n10 = 0;
        object = null;
        if (object6 != null && (object3 = uGCRankAllData.getItems()) != null) {
            n8 = object3.size();
            object3 = n8;
        } else {
            n8 = 0;
            object3 = null;
        }
        int n11 = ((UGCRankAllFragment)object5).c;
        Object object7 = new StringBuilder();
        ((StringBuilder)object7).append("rankAllLiveData: data received, items size=");
        ((StringBuilder)object7).append(object3);
        object3 = ", hasRenderFirst=";
        ((StringBuilder)object7).append((String)object3);
        ((StringBuilder)object7).append(n11 != 0);
        String string2 = ((StringBuilder)object7).toString();
        int n12 = 4;
        String string3 = null;
        object7 = "UGCRankAllFragment";
        boolean bl2 = false;
        Object object8 = null;
        Object object9 = object4;
        a$a.f((a$a)object4, (String)object7, string2, false, n12, null);
        n8 = ((UGCRankAllFragment)object5).c ? 1 : 0;
        if (n8 != 0) {
            object3 = ((UGCRankAllFragment)object5).b;
            if (object3 != null) {
                ((UGCFilmListFragment)object3).hideLoading();
            }
        } else {
            uGCRankAllFragment.hideLoading();
        }
        n8 = 0;
        object3 = null;
        if (object6 != null && (object9 = uGCRankAllData.getCategoryList()) != null) {
            n11 = object9.size();
        } else {
            n11 = 0;
            object9 = null;
        }
        if (n11 <= 0) {
            object9 = object4;
            a$a.z((a$a)object4, "UGCRankAllFragment", "rankAllLiveData: no items, show error", false, 4, null);
            uGCRankAllFragment.v0();
            return Unit.a;
        }
        object9 = (d0)uGCRankAllFragment.getMViewBinding();
        if (object9 != null && (object9 = ((d0)object9).e) != null) {
            jg.c.g((View)object9);
        }
        if ((object9 = (d0)uGCRankAllFragment.getMViewBinding()) != null && (object9 = ((d0)object9).d) != null) {
            jg.c.k((View)object9);
        }
        if ((n11 = (int)(((UGCRankAllFragment)object5).c ? 1 : 0)) == 0) {
            n12 = 4;
            string3 = null;
            object7 = "UGCRankAllFragment";
            string2 = "rankAllLiveData: first render, setup category list";
            bl2 = false;
            object8 = null;
            object9 = object4;
            a$a.f((a$a)object4, (String)object7, string2, false, n12, null);
            object4 = ((UGCRankAllFragment)object5).f;
            if (object4 != null) {
                if (object6 != null) {
                    object9 = uGCRankAllData.getCategoryList();
                } else {
                    n11 = 0;
                    object9 = null;
                }
                object9 = (Collection)object9;
                ((BaseQuickAdapter)object4).n1((Collection)object9);
            }
            if (object6 != null && (object4 = uGCRankAllData.getCategoryList()) != null) {
                boolean bl3;
                object4 = ((Iterable)object4).iterator();
                n11 = 0;
                object9 = null;
                while (bl3 = object4.hasNext()) {
                    Object object10;
                    object7 = object4.next();
                    int n13 = n11 + 1;
                    if (n11 < 0) {
                        CollectionsKt.u();
                    }
                    if (bl2 = Intrinsics.c(object8 = ((CategoryType)(object7 = (CategoryType)object7)).getType(), object10 = uGCRankAllData.getCurrentCategoryType())) {
                        object8 = ((UGCRankAllFragment)object5).f;
                        if (object8 != null) {
                            ((com.transsion.home.adapter.f)object8).E1(n11);
                        }
                        object10 = lg.a.a;
                        object7 = ((CategoryType)object7).getType();
                        object8 = new StringBuilder();
                        ((StringBuilder)object8).append("rankAllLiveData: set initial selected position=");
                        ((StringBuilder)object8).append(n11);
                        object9 = ", category=";
                        ((StringBuilder)object8).append((String)object9);
                        ((StringBuilder)object8).append((String)object7);
                        String string4 = ((StringBuilder)object8).toString();
                        int n14 = 4;
                        string3 = "UGCRankAllFragment";
                        a$a.f((a$a)object10, string3, string4, false, n14, null);
                    }
                    n11 = n13;
                }
            }
            ((UGCRankAllFragment)object5).c = bl;
        }
        if ((object4 = ((UGCRankAllFragment)object5).b) != null) {
            object9 = ((UGCRankAllFragment)object5).f;
            if (object9 == null || (object9 = ((com.transsion.home.adapter.f)object9).C1()) == null || (object9 = ((CategoryType)object9).getName()) == null) {
                object9 = object2;
            }
            ((UGCFilmListFragment)object4).L0((UGCRankAllData)object6, (String)object9);
        }
        if (object6 == null || (object4 = uGCRankAllData.getItems()) == null || (object4 = (UGCContent)CollectionsKt.k0((List)object4)) == null || (object4 = ((UGCContent)object4).getVideo()) == null || (object4 = ((UGCVideo)object4).getCover()) == null || (object4 = ((Cover)object4).getUrl()) == null) {
            if (object6 != null && (object4 = uGCRankAllData.getItems()) != null && (object4 = (UGCContent)CollectionsKt.k0((List)object4)) != null && (object4 = ((UGCContent)object4).getCollection()) != null && (object4 = ((UGCCollection)object4).getCover()) != null) {
                object4 = ((Cover)object4).getUrl();
            } else {
                n9 = 0;
                object4 = null;
            }
            if (object4 == null) {
                object4 = object2;
            }
        }
        if ((n9 = object4.length()) == 0) {
            n8 = bl ? 1 : 0;
        }
        if (n8 != 0) {
            object6 = (d0)uGCRankAllFragment.getMViewBinding();
            if (object6 != null && (object6 = ((d0)object6).g) != null) {
                object4 = uGCRankAllFragment.getResources();
                n10 = R$color.gray_dark_10;
                n9 = ((Resources)object4).getColor(n10);
                ((View)object6).setBackgroundColor(n9);
            }
            if ((object6 = (d0)uGCRankAllFragment.getMViewBinding()) != null && (object6 = ((d0)object6).b) != null) {
                object4 = uGCRankAllFragment.getResources();
                n10 = R$color.gray_dark_10;
                n9 = ((Resources)object4).getColor(n10);
                ((View)object6).setBackgroundColor(n9);
            }
        } else {
            if (object6 != null && (object4 = uGCRankAllData.getItems()) != null && (object4 = (UGCContent)CollectionsKt.k0((List)object4)) != null && (object4 = ((UGCContent)object4).getVideo()) != null && (object4 = ((UGCVideo)object4).getCover()) != null) {
                object = object4;
            } else if (object6 != null && (object6 = uGCRankAllData.getItems()) != null && (object6 = (UGCContent)CollectionsKt.k0((List)object6)) != null && (object6 = ((UGCContent)object6).getCollection()) != null) {
                object = ((UGCCollection)object6).getCover();
            }
            ((UGCRankAllFragment)object5).s0((Cover)object);
        }
        if ((object6 = ((UGCRankAllFragment)object5).b) != null) {
            object4 = uGCRankAllFragment.getChildFragmentManager().p();
            object6 = ((w)object4).y((Fragment)object6);
            ((w)object6).l();
        }
        if ((object6 = uGCRankAllFragment.getLogViewConfig()) != null) {
            ((hj.b)object6).k(bl);
        }
        if ((object6 = uGCRankAllFragment.getLogViewConfig()) != null && (object6 = ((hj.b)object6).g()) != null) {
            object5 = ((UGCRankAllFragment)object5).f;
            if (object5 != null && (object5 = ((com.transsion.home.adapter.f)object5).C1()) != null && (object5 = ((CategoryType)object5).getName()) != null) {
                object2 = object5;
            }
            object5 = "rank_category";
            ((HashMap)object6).put(object5, object2);
        }
        return Unit.a;
    }

    private static final void r0(UGCRankAllFragment y02, View view) {
        if ((y02 = ((Fragment)y02).getActivity()) != null) {
            ((Activity)((Object)y02)).finish();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void s0(Cover object) {
        block10: {
            Unit unit;
            int n8;
            Object object2;
            Object object3;
            Object object4;
            Object object5;
            block11: {
                Throwable throwable2;
                block9: {
                    block8: {
                        boolean bl;
                        object5 = this.getActivity();
                        if (object5 == null) {
                            return;
                        }
                        object4 = (d0)this.getMViewBinding();
                        object3 = "";
                        if (object4 != null && (object4 = ((d0)object4).g) != null) {
                            object2 = ej.f.a;
                            object5 = ((f$a)object2).m((Context)object5);
                            if (object == null || (object2 = ((Cover)object).getUrl()) == null) {
                                object2 = object3;
                            }
                            object5 = ((f$b)object5).g((String)object2);
                            if (object == null || (object2 = ((Cover)object).getThumbnail()) == null) {
                                object2 = object3;
                            }
                            object5 = ((f$b)object5).l((String)object2);
                            ((f$b)object5).d((ImageView)object4);
                        }
                        if (object == null || (object5 = ((Cover)object).getAverageHueDark()) == null) break block10;
                        object4 = null;
                        n8 = 2;
                        String string2 = "#";
                        unit = null;
                        boolean bl2 = StringsKt.c0((CharSequence)object5, string2, false, n8, null);
                        if (bl2 != (bl = true)) return;
                        try {
                            object5 = Result.Companion;
                            object = ((Cover)object).getAverageHueDark();
                            if (object != null) {
                                object3 = object;
                            }
                            int n9 = Color.parseColor((String)object3);
                            object5 = this.g;
                            if (object5 == null) break block8;
                            object = n9;
                            ((nl.a)object5).a((Integer)object);
                            unit = Unit.a;
                        }
                        catch (Throwable throwable2) {
                            break block9;
                        }
                    }
                    object = Result.constructor-impl(unit);
                    break block11;
                }
                object5 = Result.Companion;
                object = Result.constructor-impl(ResultKt.a(throwable2));
            }
            object = Result.exceptionOrNull-impl(object);
            if (object != null) {
                object5 = lg.a.a;
                int n10 = 4;
                unit = null;
                object4 = "UGCRankAllFragment";
                object3 = "initRecyclerView: parseColor failed, use default color";
                n8 = 0;
                object2 = null;
                a$a.l((a$a)object5, (String)object4, (String)object3, false, n10, null);
            }
        }
    }

    private final void t0() {
        UGCRankAllFragment$b uGCRankAllFragment$b = new UGCRankAllFragment$b(this);
        this.setNetListener(uGCRankAllFragment$b);
    }

    private final void u0(CategoryType object, int n8) {
        LinkedHashMap<String, Object> linkedHashMap = new LinkedHashMap<String, Object>();
        String string2 = "rec_list";
        linkedHashMap.put("module_name", string2);
        Object object2 = "";
        if (object == null || (object = ((CategoryType)object).getName()) == null) {
            object = object2;
        }
        string2 = "rank_category";
        linkedHashMap.put(string2, object);
        linkedHashMap.put("belong_to_collection_id", object2);
        linkedHashMap.put("refer_subject_id", object2);
        object = this.a;
        if (object != null && (object = ((UGCRankingViewModel)object).k()) != null && (object = (UGCRankAllData)((LiveData)object).f()) != null && (object = ((UGCRankAllData)object).getItems()) != null && (object = (UGCContent)CollectionsKt.k0((List)object)) != null && (object = ((UGCContent)object).getVideo()) != null && (object = ((UGCVideo)object).getOps()) != null) {
            object2 = object;
        }
        linkedHashMap.put("ops", object2);
        object = com.transsion.baselib.helper.a.a;
        object2 = this.getPageName();
        ((com.transsion.baselib.helper.a)object).f((String)object2, linkedHashMap);
    }

    private final void v0() {
        Object object = Looper.getMainLooper();
        Handler handler = new Handler((Looper)object);
        object = new d(this);
        handler.postDelayed((Runnable)object, 200L);
    }

    private static final void w0(UGCRankAllFragment uGCRankAllFragment) {
        Object object;
        boolean bl = uGCRankAllFragment.isDetached();
        if (!bl && (bl = uGCRankAllFragment.isAdded()) && (object = uGCRankAllFragment.getContext()) != null) {
            boolean bl2;
            object = nh.m.a;
            bl = ((m)object).e();
            object = bl ? uGCRankAllFragment.j0() : uGCRankAllFragment.getNoNetworkView();
            Object object2 = lg.a.a;
            boolean bl3 = uGCRankAllFragment.c;
            CharSequence charSequence = new StringBuilder();
            charSequence.append("showError: show error in outer container, hasRenderFirst=");
            charSequence.append(bl3);
            charSequence = charSequence.toString();
            int n8 = 4;
            Object object3 = "UGCRankAllFragment";
            a$a.f((a$a)object2, (String)object3, (String)charSequence, false, n8, null);
            object2 = (d0)uGCRankAllFragment.getMViewBinding();
            if (object2 != null && (object2 = ((d0)object2).e) != null) {
                ((ViewGroup)object2).removeAllViews();
                ((ViewGroup)object2).addView((View)object);
                bl3 = false;
                object3 = null;
                ((View)object2).setVisibility(0);
            }
            if ((bl2 = uGCRankAllFragment.c) && (object2 = (d0)uGCRankAllFragment.getMViewBinding()) != null && (object2 = ((d0)object2).d) != null) {
                jg.c.g((View)object2);
            }
            if ((object2 = uGCRankAllFragment.b) != null) {
                object3 = uGCRankAllFragment.getChildFragmentManager().p();
                object2 = ((w)object3).p((Fragment)object2);
                ((w)object2).l();
            }
            uGCRankAllFragment.d = object;
        }
    }

    public void hideLoading() {
        Object object = (d0)this.getMViewBinding();
        if (object != null && (object = ((d0)object).h) != null) {
            jg.c.h((View)object);
        }
    }

    public void initView(View object, Bundle object2) {
        int n8;
        int n9;
        Object object3;
        Object object4;
        object2 = "view";
        Intrinsics.h(object, (String)object2);
        object = (d0)this.getMViewBinding();
        if (object != null && (object = ((d0)object).i) != null) {
            object2 = new a(this);
            ((TitleLayout)object).setLeftOnclick((View.OnClickListener)object2);
            object2 = oh.h.a;
            object4 = ((View)object).getContext();
            object3 = "getContext(...)";
            Intrinsics.g(object4, (String)object3);
            n9 = ((h)object2).d((Context)object4);
            n8 = 0;
            object4 = null;
            ((View)object).setPadding(0, n9, 0, 0);
        }
        object2 = (d0)this.getMViewBinding();
        n8 = 0;
        object4 = null;
        if (object2 != null) {
            object2 = ((d0)object2).g;
        } else {
            n9 = 0;
            object2 = null;
        }
        object3 = (d0)this.getMViewBinding();
        if (object3 != null) {
            object4 = ((d0)object3).b;
        }
        this.g = object = new nl.a((ImageView)object2, (View)object4);
        object = this.getArguments();
        object2 = "";
        if (object == null || (object = ((BaseBundle)object).getString((String)(object4 = "videoType"), (String)object2)) == null) {
            object = object2;
        }
        this.h = object;
        object = this.getArguments();
        Object object5 = object != null && (object = ((BaseBundle)object).getString((String)(object4 = "fromOptId"), (String)object2)) != null ? object : object2;
        this.i = object5;
        object4 = UGCFilmListFragment.p;
        object3 = this.e;
        int n10 = 1;
        String string2 = this.h;
        String string3 = "";
        String string4 = "";
        this.b = object = ((UGCFilmListFragment$a)object4).a((String)object3, string3, string4, n10 != 0, string2, (String)object5);
        if (object != null) {
            object2 = this.getChildFragmentManager().p();
            n8 = R$id.ranking_list_container;
            object3 = "ranking_list_fragment";
            object = ((w)object2).c(n8, (Fragment)object, (String)object3);
            ((w)object).l();
        }
        object = lg.a.a;
        n10 = 4;
        string2 = null;
        object3 = "UGCRankAllFragment";
        string3 = "initView: listFragment dynamically added to container";
        string4 = null;
        object4 = object;
        a$a.f((a$a)object, (String)object3, string3, false, n10, null);
        object2 = this.a;
        if (object2 != null) {
            object4 = this.b;
            if (object4 != null) {
                ((UGCFilmListFragment)object4).H0((UGCRankingViewModel)object2);
            }
            n10 = 4;
            string2 = null;
            object3 = "UGCRankAllFragment";
            string3 = "initView: setupRankingViewModel completed";
            string4 = null;
            object4 = object;
            a$a.f((a$a)object, (String)object3, string3, false, n10, null);
        }
        if ((object = this.a) != null && (object = ((UGCRankingViewModel)object).k()) != null) {
            ((LiveData)object).p(this);
        }
        if ((object = this.a) != null && (object = ((UGCRankingViewModel)object).k()) != null) {
            object2 = new b(this);
            object4 = new UGCRankAllFragment$c((Function1)object2);
            ((LiveData)object).j(this, (c0)object4);
        }
        this.t0();
        this.o0();
    }

    public void lazyLoadData() {
        long l8;
        long l9;
        long l10;
        String string2;
        Object object;
        boolean bl = this.c;
        if (bl) {
            object = this.b;
            if (object != null) {
                ((UGCFilmListFragment)object).startLoading();
            }
        } else {
            this.startLoading();
        }
        object = this.getArguments();
        Object object2 = "0";
        if (object != null && (object = ((BaseBundle)object).getString(string2 = "tabId", (String)object2)) != null) {
            object2 = object;
        }
        this.e = object2;
        object = this.getArguments();
        if (object != null) {
            object2 = "category";
            object = ((BaseBundle)object).getString((String)object2);
        } else {
            bl = false;
            object = null;
        }
        object2 = lg.a.a;
        string2 = this.e;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("lazyLoadData: start loading, category=");
        charSequence.append((String)object);
        charSequence.append(", tabId=");
        charSequence.append(string2);
        charSequence = charSequence.toString();
        int n8 = 4;
        string2 = "UGCRankAllFragment";
        a$a.f((a$a)object2, string2, (String)charSequence, false, n8, null);
        boolean bl2 = this.k;
        if (!bl2 && !(bl2 = (l10 = (l9 = this.j) - (l8 = 0L)) == 0L ? 0 : (l10 < 0L ? -1 : 1))) {
            this.j = l9 = System.currentTimeMillis();
        }
        if ((object2 = this.a) != null) {
            string2 = this.e;
            ((UGCRankingViewModel)object2).l((String)object, string2);
        }
    }

    public d0 n0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        Object object2 = this.getActivity();
        if (object2 != null) {
            v0 v02 = new v0((y0)object2);
            this.a = object2 = (UGCRankingViewModel)v02.a(UGCRankingViewModel.class);
        }
        object = d0.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public hj.b newLogViewConfig() {
        String string2 = this.getPageName();
        hj.b b9 = new hj.b(string2, false, 2, null);
        return b9;
    }

    public void startLoading() {
        Object object = (d0)this.getMViewBinding();
        if (object != null && (object = ((d0)object).h) != null) {
            jg.c.k((View)object);
        }
        if ((object = (d0)this.getMViewBinding()) != null && (object = ((d0)object).e) != null) {
            jg.c.g((View)object);
        }
    }
}

