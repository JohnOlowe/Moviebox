/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import android.content.Context;
import android.content.res.Resources;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import cn.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$mipmap;
import com.tn.lib.widget.R$string;
import com.transsion.baselib.helper.a;
import com.transsion.baseui.activity.k;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.moviedetail.R$layout;
import com.transsion.moviedetail.adapter.ForYouEduAdapter;
import com.transsion.moviedetail.fragment.ForYouFragment$a;
import com.transsion.moviedetail.fragment.ForYouFragment$b;
import com.transsion.moviedetail.fragment.ForYouFragment$c;
import com.transsion.moviedetail.fragment.ForYouFragment$d;
import com.transsion.moviedetail.fragment.ForYouFragment$e;
import com.transsion.moviedetail.fragment.ForYouFragment$initData$1;
import com.transsion.moviedetail.fragment.ForYouFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.moviedetail.fragment.ForYouFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.moviedetail.fragment.b;
import com.transsion.moviedetail.fragment.c;
import com.transsion.moviedetail.fragment.d;
import com.transsion.moviedetail.fragment.e;
import com.transsion.moviedetail.fragment.f;
import com.transsion.moviedetail.fragment.g;
import com.transsion.moviedetail.fragment.h;
import com.transsion.moviedetail.view.ForYouLoadMoreView;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.LayoutStyle;
import com.transsion.moviedetailapi.bean.PlayUrl;
import com.transsion.moviedetailapi.bean.RoomEntranceResponse;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.DownloadManagerApi;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import lg.a$a;
import nh.m;

public final class ForYouFragment
extends PageStatusFragment
implements ix.a {
    public static final ForYouFragment$a r;
    private static final String s;
    private sj.b a;
    private ImageView b;
    private ForYouFragment$b c;
    private HashSet d;
    private int e;
    private int f;
    private final Lazy g;
    private BaseQuickAdapter h;
    private String i;
    private String j;
    private Subject k;
    private String l;
    private Integer m;
    private boolean n;
    private boolean o;
    private boolean p;
    private boolean q;

    static {
        ForYouFragment$a forYouFragment$a;
        r = forYouFragment$a = new ForYouFragment$a(null);
        s = "sa_detail_for_you_insert_posts";
    }

    public ForYouFragment() {
        int n8;
        HashSet hashSet;
        this.d = hashSet = new HashSet();
        this.e = n8 = 1;
        this.f = 30;
        Object object = Reflection.b(MovieDetailViewModel.class);
        ForYouFragment$special$$inlined$activityViewModels$default$1 forYouFragment$special$$inlined$activityViewModels$default$1 = new ForYouFragment$special$$inlined$activityViewModels$default$1(this);
        ForYouFragment$special$$inlined$activityViewModels$default$2 forYouFragment$special$$inlined$activityViewModels$default$2 = new ForYouFragment$special$$inlined$activityViewModels$default$2(this);
        this.g = object = FragmentViewModelLazyKt.a(this, (KClass)object, forYouFragment$special$$inlined$activityViewModels$default$1, forYouFragment$special$$inlined$activityViewModels$default$2);
        this.q = n8;
    }

    private final void B0(Subject object) {
        int n8;
        Object object2 = ((Subject)object).getSubjectType();
        Object object3 = SubjectType.SHORT_TV;
        int n9 = object3.getValue();
        if (object2 != null && (n8 = ((Integer)object2).intValue()) == n9) {
            object3 = DownloadManagerApi.j.a();
            object2 = this.getContext();
            Intrinsics.f(object2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            Object object4 = object2;
            object4 = (FragmentActivity)object2;
            String string2 = ((Subject)object).getOps();
            DownloadManagerApi.e0((DownloadManagerApi)object3, (FragmentActivity)object4, "subjectdetail", "", string2, "download_subject", false, (Subject)object, null, null, 384, null);
            return;
        }
        n8 = ((Subject)object).isJumpBrowser() ? 1 : 0;
        if (n8 != 0) {
            if ((object = ((Subject)object).getPlayUrl()) != null && (object = ((PlayUrl)object).getPlayUrl()) != null) {
                ak.k.i((String)object);
            }
        } else {
            n8 = ((Subject)object).isJumpWebview() ? 1 : 0;
            n9 = 0;
            object3 = null;
            if (n8 != 0) {
                if ((object = ((Subject)object).getPlayUrl()) != null && (object = ((PlayUrl)object).getPlayUrl()) != null) {
                    n8 = 1;
                    ak.k.h((String)object, null, n8, null);
                }
            } else {
                int n10;
                object2 = TheRouter.c("/movie/detail");
                Object object5 = ((Subject)object).getSubjectType();
                if (object5 != null) {
                    n10 = (Integer)object5;
                } else {
                    object5 = SubjectType.MOVIE;
                    n10 = ((SubjectType)((Object)object5)).getValue();
                }
                object2 = ((Navigator)object2).F("subject_type", n10);
                String string3 = ((Subject)object).getOps();
                object2 = ((Navigator)object2).K("ops", string3);
                object5 = "id";
                object = ((Subject)object).getSubjectId();
                object = ((Navigator)object2).K((String)object5, (String)object);
                object2 = this.requireContext();
                n10 = 2;
                Navigator.x((Navigator)object, (Context)object2, null, n10, null);
            }
        }
    }

    private final void C0() {
        int n8;
        Integer n9 = this.m;
        SubjectType subjectType = SubjectType.EDUCATION;
        int n10 = subjectType.getValue();
        if (n9 != null && (n8 = n9.intValue()) == n10) {
            LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
            n8 = 0;
            n9 = null;
            ForYouFragment$initData$1 forYouFragment$initData$1 = new ForYouFragment$initData$1(this, null);
            int n11 = 3;
            kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, forYouFragment$initData$1, n11, null);
        }
    }

    private static final void D0(ForYouFragment forYouFragment) {
        forYouFragment.I0();
    }

    private static final void E0(ForYouFragment forYouFragment, BaseQuickAdapter object, View object2, int n8) {
        String string2 = "<unused var>";
        Intrinsics.h(object, string2);
        Intrinsics.h(object2, string2);
        object = forYouFragment.h;
        if (object != null && (object = (Subject)((BaseQuickAdapter)object).getItem(n8)) != null) {
            int n9;
            int n10;
            object2 = ((Subject)object).getSubjectType();
            if (object2 == null || (n10 = ((Integer)object2).intValue()) != (n9 = -9901)) {
                forYouFragment.B0((Subject)object);
            }
            forYouFragment.L0(n8, (Subject)object);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static final Unit F0(ForYouFragment forYouFragment, int n8, long l8) {
        try {
            forYouFragment.K0(n8, l8);
            return Unit.a;
        }
        catch (Exception exception) {
            return Unit.a;
        }
    }

    private static final Unit G0(RoomEntranceResponse roomEntranceResponse) {
        return Unit.a;
    }

    private static final Unit H0(ForYouFragment forYouFragment, List list2) {
        forYouFragment.M0(list2);
        return Unit.a;
    }

    private final void I0() {
        int n8 = this.n;
        int n9 = 0;
        int n10 = 1;
        if (n8 != 0) {
            int n11;
            MovieDetailViewModel movieDetailViewModel = this.w0();
            boolean bl = this.o;
            String string2 = this.l;
            Integer n12 = this.m;
            n8 = this.e;
            this.e = n11 = n8 + 1;
            Context context = this.getContext();
            int n13 = context != null && (n8 = (int)(com.transsion.baseui.util.b.a(context) ? 1 : 0)) == n10 ? n10 : 0;
            movieDetailViewModel.s(bl, string2, n12, n11, n13 != 0);
        } else {
            int n14;
            int n15;
            MovieDetailViewModel movieDetailViewModel = this.w0();
            String string3 = this.l;
            Integer n16 = this.m;
            this.e = n15 = this.e + n10;
            Context context = this.getContext();
            if (context != null && (n14 = com.transsion.baseui.util.b.a(context)) == n10) {
                n9 = n10;
            }
            movieDetailViewModel.t(string3, n16, n15, n9 != 0);
        }
    }

    private final List J0(List list2, int n8) {
        List list3 = list2;
        MovieDetailViewModel movieDetailViewModel = this.w0();
        int n9 = movieDetailViewModel.B();
        if (n9 == 0) {
            return list2;
        }
        n9 = this.z0();
        int n10 = n8;
        if (n8 <= n9 && (n10 = list2.size()) > n9) {
            Object object = lg.a.a;
            int n11 = 4;
            String string2 = "MovieDetailViewModel";
            String string3 = "ForYouFragment \u63d2\u5165\u63a8\u8350\u5e16\u5b50";
            a$a.f((a$a)object, string2, string3, false, n11, null);
            int n12 = -1 >>> 5;
            long l8 = 0L;
            long l9 = 0L;
            int n13 = -1;
            Subject subject = new Subject(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, false, null, null, 0, false, false, l8, null, null, l9, null, 0, false, null, 0, null, null, null, null, null, 0, null, null, null, null, null, null, n13, n12, null);
            int n14 = -9901;
            object = n14;
            subject.setSubjectType((Integer)object);
            list2.add(n9, subject);
        }
        return list3;
    }

    private final void K0(int n8, long l8) {
        Object object = lg.a.a;
        Serializable serializable = new Serializable();
        ((StringBuilder)serializable).append("reportBrowseEvent position:");
        ((StringBuilder)serializable).append(n8);
        ((StringBuilder)serializable).append(", duration:");
        ((StringBuilder)serializable).append(l8);
        ((StringBuilder)serializable).append(" ");
        String string2 = ((StringBuilder)serializable).toString();
        int n9 = 4;
        serializable = "Foryou";
        String string3 = null;
        a$a.f((a$a)object, (String)((Object)serializable), string2, false, n9, null);
        object = this.h;
        if (object != null && (object = (Subject)((BaseQuickAdapter)object).getItem(n8)) != null) {
            boolean bl;
            int n10;
            int n11;
            serializable = ((Subject)object).getSubjectType();
            if (serializable != null && (n11 = ((Integer)serializable).intValue()) == (n10 = -9901)) {
                return;
            }
            serializable = this.d;
            string2 = ((Subject)object).getSubjectId();
            n11 = ((HashSet)serializable).add(string2) ? 1 : 0;
            if (n11 == 0) {
                return;
            }
            serializable = new Serializable();
            serializable.put("item_type", "subject");
            string3 = "";
            serializable.put("opt_type", string3);
            string2 = ((Subject)object).getSubjectId();
            if (string2 == null) {
                string2 = string3;
            }
            String string4 = "subject_id";
            serializable.put(string4, string2);
            serializable.put("group_id", string3);
            string2 = ((Subject)object).getOps();
            if (string2 == null) {
                string2 = string3;
            }
            string4 = "ops";
            serializable.put(string4, string2);
            object = ((Subject)object).getHasResource();
            if (object != null) {
                bl = (Boolean)object;
            } else {
                bl = false;
                object = null;
            }
            object = String.valueOf(bl);
            string2 = "has_resource";
            serializable.put(string2, (String)object);
            serializable.put("deeplink", string3);
            object = "position";
            Object object2 = String.valueOf(n8);
            serializable.put((String)object, (String)object2);
            serializable.put("cover", string3);
            String string5 = String.valueOf(l8);
            serializable.put("browse_duration", string5);
            serializable.put("builtin", "0");
            serializable.put("tab_name", "for_you");
            object2 = com.transsion.baselib.helper.a.a;
            string5 = "subjectdetail";
            ((a)object2).e(string5, (Map)((Object)serializable));
        }
    }

    private final void L0(int n8, Subject object) {
        boolean bl;
        LinkedHashMap<String, Object> linkedHashMap = new LinkedHashMap<String, Object>();
        String string2 = "subject";
        linkedHashMap.put("module_name", string2);
        linkedHashMap.put("item_type", string2);
        string2 = "";
        linkedHashMap.put("opt_type", string2);
        String string3 = ((Subject)object).getSubjectId();
        if (string3 == null) {
            string3 = string2;
        }
        String string4 = "subject_id";
        linkedHashMap.put(string4, string3);
        string3 = ((Subject)object).getOps();
        if (string3 != null) {
            string2 = string3;
        }
        string3 = "ops";
        linkedHashMap.put(string3, string2);
        object = ((Subject)object).getHasResource();
        if (object != null) {
            bl = (Boolean)object;
        } else {
            bl = false;
            object = null;
        }
        object = String.valueOf(bl);
        linkedHashMap.put("has_resource", object);
        String string5 = String.valueOf(n8);
        linkedHashMap.put("position", string5);
        linkedHashMap.put("builtin", "0");
        linkedHashMap.put("tab_name", "for_you");
        com.transsion.baselib.helper.a.a.f("subjectdetail", linkedHashMap);
    }

    private final void M0(List object) {
        int n8;
        String string2;
        Object object2 = this.getLogViewConfig();
        boolean bl = true;
        if (object2 != null) {
            ((hj.b)object2).k(bl);
        }
        if ((object2 = this.getLogViewConfig()) != null) {
            string2 = this.j;
            ((hj.b)object2).n(string2);
        }
        object2 = object;
        object2 = (Collection)object;
        string2 = null;
        if (object2 != null && (n8 = object2.isEmpty()) == 0) {
            int n9;
            CharSequence charSequence;
            Object object3;
            object2 = this.h;
            if (object2 == null || (object2 = ((BaseQuickAdapter)object2).getData()) == null) {
                object2 = CollectionsKt.l();
            }
            object2 = (Iterable)object2;
            int n10 = CollectionsKt.v((Iterable)object2, 10);
            Object object4 = new ArrayList(n10);
            object2 = object2.iterator();
            while ((n10 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                object3 = ((Subject)object2.next()).getSubjectId();
                object4.add(object3);
            }
            object2 = CollectionsKt.W0(object4);
            object = (Iterable)object;
            object4 = new ArrayList();
            object = object.iterator();
            while ((n10 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                object3 = object.next();
                charSequence = object3;
                charSequence = ((Subject)object3).getSubjectId();
                boolean bl2 = object2.contains(charSequence);
                if (bl2) continue;
                object4.add(object3);
            }
            object = this.h;
            if (object != null) {
                n9 = ((BaseQuickAdapter)object).getItemCount();
            } else {
                n9 = 0;
                object = null;
            }
            n8 = object4.isEmpty();
            if (n8 == 0 && n9 < (n8 = this.f)) {
                object3 = lg.a.a;
                n8 = object4.size() + n9;
                charSequence = new StringBuilder();
                ((StringBuilder)charSequence).append("ForYouFragment count: ");
                ((StringBuilder)charSequence).append(n8);
                String string3 = ((StringBuilder)charSequence).toString();
                int n11 = 4;
                charSequence = "MovieDetailViewModel";
                a$a.f((a$a)object3, (String)charSequence, string3, false, n11, null);
                object2 = CollectionsKt.U0((Collection)object4);
                object = this.J0((List)object2, n9);
                object2 = this.h;
                if (object2 != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null) {
                    ((r6.f)object2).s();
                }
                if ((object2 = this.h) != null) {
                    object4 = object;
                    object4 = (Collection)object;
                    ((BaseQuickAdapter)object2).q((Collection)object4);
                }
                if ((object2 = this.c) != null) {
                    ((ForYouFragment$b)object2).e((List)object);
                }
            } else {
                object3 = lg.a.a;
                object2 = new StringBuilder();
                object4 = "ForYouFragment \u5168\u90e8\u53bb\u91cd\u6216\u8d85\u51fa\u6700\u5927\u4e0a\u9650\uff0c\u52a0\u8f7d\u66f4\u591a\u7ed3\u675f totalCount:";
                ((StringBuilder)object2).append((String)object4);
                ((StringBuilder)object2).append(n9);
                String string4 = ((StringBuilder)object2).toString();
                int n12 = 4;
                charSequence = "MovieDetailViewModel";
                a$a.f((a$a)object3, (String)charSequence, string4, false, n12, null);
                object = this.h;
                if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                    ((r6.f)object).t(false);
                }
            }
        } else {
            boolean bl3;
            a$a a$a = lg.a.a;
            int n13 = 4;
            String string5 = "MovieDetailViewModel";
            String string6 = "ForYouFragment \u6ca1\u6709\u66f4\u591a\u6570\u636e\u4e86\uff0c\u52a0\u8f7d\u66f4\u591a\u7ed3\u675f";
            a$a.f(a$a, string5, string6, false, n13, null);
            object = this.h;
            if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                ((r6.f)object).t(false);
            }
            if ((object = this.h) != null && (object = ((BaseQuickAdapter)object).getData()) != null && (bl3 = object.isEmpty()) == bl && (object = this.h) != null) {
                object2 = this.getEmptyView(false);
                ((BaseQuickAdapter)object).Y0((View)object2);
            }
        }
        this.s0();
        this.p = false;
    }

    private final void initExposureHelper() {
        sj.b b9;
        ForYouFragment$c forYouFragment$c = new ForYouFragment$c(this);
        int n8 = 4;
        float f9 = 0.6f;
        Object object = b9;
        b9 = new sj.b(f9, forYouFragment$c, false, n8, null);
        int n9 = 2;
        b9.n(n9);
        object = (cn.f)this.getMViewBinding();
        if (object != null && (object = ((cn.f)object).b) != null) {
            ((RecyclerView)object).addOnScrollListener(b9);
        }
        this.a = b9;
    }

    public static /* synthetic */ void j0(ForYouFragment forYouFragment, View view) {
        ForYouFragment.t0(forYouFragment, view);
    }

    public static /* synthetic */ Unit k0(RoomEntranceResponse roomEntranceResponse) {
        return ForYouFragment.G0(roomEntranceResponse);
    }

    public static /* synthetic */ void l0(ForYouFragment forYouFragment, View view) {
        ForYouFragment.v0(forYouFragment, view);
    }

    private final void lazyLoadData() {
        block6: {
            int n8;
            int n9;
            Integer n10;
            String string2;
            Object object;
            Object object2;
            block9: {
                int n11;
                int n12;
                boolean bl;
                boolean bl2;
                boolean bl3;
                int n13;
                Object object3;
                block7: {
                    int n14;
                    block8: {
                        object2 = this.getParentFragment();
                        if (object2 == null) break block6;
                        object2 = this.w0().A();
                        object3 = new b(this);
                        object = new ForYouFragment$e((Function1)object3);
                        ((LiveData)object2).j(this, (c0)object);
                        boolean n122 = this.n;
                        n13 = 0;
                        object3 = null;
                        if (!n122) break block7;
                        object2 = nh.m.a;
                        boolean bl4 = ((m)object2).e();
                        if (bl4) break block8;
                        object2 = this.h;
                        if (object2 != null) {
                            object3 = this.getLocalNoNetworkView(false);
                            ((BaseQuickAdapter)object2).Y0((View)object3);
                        }
                        break block6;
                    }
                    object = this.w0();
                    boolean bl5 = this.o;
                    string2 = this.l;
                    n10 = this.m;
                    object2 = this.getContext();
                    n8 = object2 != null && (n14 = com.transsion.baseui.util.b.a((Context)object2)) == (n9 = 1) ? n9 : 0;
                    n9 = 0;
                    ((MovieDetailViewModel)object).s(bl5, string2, n10, 0, n8 != 0);
                }
                object2 = sm.f.c.a();
                object = s;
                int n15 = 2;
                string2 = null;
                if ((object2 = sm.f.d((sm.f)object2, (String)object, false, n15, null)) != null && (object2 = ((ConfigBean)object2).getValue()) != null) {
                    n13 = Boolean.parseBoolean((String)object2);
                }
                if (n13 == 0 || !(bl3 = ((aq.h)(object2 = aq.h.a)).b()) || (bl2 = this.n) || (bl = this.o)) break block6;
                object2 = this.m;
                object3 = SubjectType.TV;
                n13 = ((SubjectType)((Object)object3)).getValue();
                if (object2 != null && (n12 = ((Integer)object2).intValue()) == n13) break block9;
                object2 = this.m;
                object3 = SubjectType.MOVIE;
                n13 = ((SubjectType)((Object)object3)).getValue();
                if (object2 == null || (n11 = ((Integer)object2).intValue()) != n13) break block6;
            }
            object = lg.a.a;
            n9 = 4;
            n8 = 0;
            String string3 = "MovieDetailViewModel";
            string2 = "ForYouFragment \u8bf7\u6c42\u63a8\u8350\u5e16\u5b50------";
            n10 = null;
            a$a.f((a$a)object, string3, string2, false, n9, null);
            object2 = this.w0();
            ((MovieDetailViewModel)object2).J();
        }
    }

    private final void localLogPause() {
        sj.b b9 = this.a;
        if (b9 != null) {
            b9.f();
        }
    }

    public static /* synthetic */ Unit m0(ForYouFragment forYouFragment, int n8, long l8) {
        return ForYouFragment.F0(forYouFragment, n8, l8);
    }

    public static /* synthetic */ void n0(ForYouFragment forYouFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        ForYouFragment.E0(forYouFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void o0(ForYouFragment forYouFragment) {
        ForYouFragment.D0(forYouFragment);
    }

    public static /* synthetic */ Unit p0(ForYouFragment forYouFragment, List list2) {
        return ForYouFragment.H0(forYouFragment, list2);
    }

    private final String pageName() {
        String string2 = this.i;
        if (string2 == null) {
            string2 = "";
        }
        return string2;
    }

    public static final /* synthetic */ BaseQuickAdapter q0(ForYouFragment forYouFragment) {
        return forYouFragment.h;
    }

    public static final /* synthetic */ void r0(ForYouFragment forYouFragment, int n8, long l8) {
        forYouFragment.K0(n8, l8);
    }

    private final void s0() {
        Object object = this.b;
        if (object != null && (object = ((View)object).animate()) != null) {
            ((ViewPropertyAnimator)object).cancel();
        }
    }

    private static final void t0(ForYouFragment forYouFragment, View view) {
        forYouFragment.retryLoadData();
    }

    private final BaseQuickAdapter u0() {
        int n8;
        Object object = this.m;
        Object object2 = SubjectType.EDUCATION;
        int n9 = object2.getValue();
        if (object != null && (n8 = ((Integer)object).intValue()) == n9) {
            object2 = new ArrayList();
            object = new ForYouEduAdapter((List)object2);
        } else {
            object2 = this.i;
            if (object2 == null) {
                object2 = "subjectdetail";
            }
            int n10 = this.z0();
            MovieDetailViewModel movieDetailViewModel = this.w0();
            Subject subject = this.k;
            object = new com.transsion.moviedetail.adapter.c(this, (String)object2, n10, movieDetailViewModel, subject);
        }
        return object;
    }

    private static final void v0(ForYouFragment forYouFragment, View view) {
        forYouFragment.retryLoadData();
    }

    private final MovieDetailViewModel w0() {
        return (MovieDetailViewModel)this.g.getValue();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final int x0() {
        int n8;
        Integer n9 = this.m;
        SubjectType subjectType = SubjectType.MUSIC;
        int n10 = subjectType.getValue();
        if (n9 != null) {
            n8 = n9;
            if (n8 == n10) return 4;
        }
        n9 = this.m;
        subjectType = SubjectType.EDUCATION;
        n10 = subjectType.getValue();
        if (n9 == null) {
            return 6;
        }
        n8 = n9;
        if (n8 != n10) return 6;
        return 4;
    }

    private final int y0() {
        Object object = sm.f.c.a();
        String string2 = "sa_for_you_request_count";
        int n8 = 1;
        object = (object = ((sm.f)object).c(string2, n8 != 0)) != null ? ((ConfigBean)object).getValue() : null;
        int n9 = 30;
        if (object != null && (n8 = object.length()) != 0 && (object = StringsKt.v((String)object)) != null) {
            n9 = (Integer)object;
        }
        return n9;
    }

    private final int z0() {
        int n8;
        Serializable serializable = this.k;
        int n9 = 3;
        if (serializable == null) {
            return n9;
        }
        serializable = this.m;
        SubjectType subjectType = SubjectType.MUSIC;
        int n10 = subjectType.getValue();
        if (serializable == null || (n8 = ((Integer)serializable).intValue()) != n10) {
            serializable = this.m;
            subjectType = SubjectType.EDUCATION;
            n10 = subjectType.getValue();
            if (serializable == null || (n8 = ((Integer)serializable).intValue()) != n10) {
                serializable = this.k;
                Intrinsics.e(serializable);
                serializable = ((Subject)serializable).getStyle();
                if (serializable != null) {
                    n9 = ((LayoutStyle)serializable).getColNum();
                }
                return n9;
            }
        }
        return 2;
    }

    public cn.f A0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = cn.f.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public View getEmptyView(boolean bl) {
        Object object = LayoutInflater.from(this.getContext());
        int n8 = R$layout.layout_state_view;
        object = ((LayoutInflater)object).inflate(n8, null);
        Object object2 = y.a((View)object);
        Intrinsics.g(object2, "bind(...)");
        Object object3 = ((y)object2).b;
        int n9 = R$mipmap.ic_no_content;
        ((AppCompatImageView)object3).setImageResource(n9);
        object3 = ((y)object2).c;
        Object object4 = ((View)object).getResources();
        int n10 = R$string.no_content;
        object4 = ((Resources)object4).getString(n10);
        ((TextView)object3).setText((CharSequence)object4);
        object2 = ((y)object2).d;
        object3 = new c(this);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
        Intrinsics.g(object, "apply(...)");
        return object;
    }

    public View getLocalNoNetworkView(boolean bl) {
        Object object = LayoutInflater.from(this.getContext());
        int n8 = R$layout.layout_state_view;
        object = ((LayoutInflater)object).inflate(n8, null);
        Object object2 = y.a((View)object);
        Intrinsics.g(object2, "bind(...)");
        object2 = ((y)object2).d;
        h h9 = new h(this);
        ((View)object2).setOnClickListener(h9);
        Intrinsics.g(object, "apply(...)");
        return object;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        this.initExposureHelper();
    }

    /*
     * WARNING - void declaration
     */
    public void initViewData() {
        int n8;
        boolean bl;
        void var5_11;
        Object object;
        Object object2;
        Object object3 = this.getArguments();
        int n9 = 0;
        Object object4 = null;
        if (object3 != null) {
            object2 = "subject";
            object3 = ((Bundle)object3).getSerializable((String)object2);
        } else {
            boolean n82 = false;
            object3 = null;
        }
        boolean bl2 = object3 instanceof Subject;
        if (bl2) {
            object3 = (Subject)object3;
        } else {
            boolean bl3 = false;
            object3 = null;
        }
        this.k = object3;
        object3 = this.getArguments();
        if (object3 != null) {
            object2 = "page_name";
            object3 = ((BaseBundle)object3).getString((String)object2);
        } else {
            boolean bl4 = false;
            object3 = null;
        }
        this.i = (String)object3;
        object3 = this.getArguments();
        if (object3 != null) {
            object2 = "ops";
            object3 = ((BaseBundle)object3).getString((String)object2);
        } else {
            boolean bl5 = false;
            object3 = null;
        }
        this.j = (String)object3;
        object3 = this.getArguments();
        boolean bl6 = false;
        object2 = null;
        if (object3 != null) {
            object = "isLocalVideo";
            boolean bl7 = ((BaseBundle)object3).getBoolean((String)object);
        } else {
            boolean bl8 = false;
            object3 = null;
        }
        this.n = var5_11;
        object3 = this.getArguments();
        if (object3 != null) {
            object2 = "isOutsideVideo";
            bl = ((BaseBundle)object3).getBoolean((String)object2);
        }
        this.o = bl;
        this.f = n8 = this.y0();
        object3 = this.k;
        if (object3 != null) {
            object3 = ((Subject)object3).getSubjectId();
        } else {
            boolean bl9 = false;
            object3 = null;
        }
        this.l = (String)object3;
        object3 = this.k;
        if (object3 != null) {
            object4 = ((Subject)object3).getSubjectType();
        }
        this.m = object4;
        object3 = this.l;
        if (object3 != null && (object4 = this.getLogViewConfig()) != null && (object4 = ((hj.b)object4).g()) != null) {
            object2 = "subject_id";
            object3 = (String)((HashMap)object4).put(object2, object3);
        }
        object3 = this.u0();
        object4 = ((BaseQuickAdapter)object3).h0();
        object2 = new ForYouLoadMoreView();
        ((r6.f)object4).C((q6.a)object2);
        int n10 = 1;
        ((r6.f)object4).z(n10 != 0);
        ((r6.f)object4).y(n10 != 0);
        int n11 = this.x0();
        ((r6.f)object4).E(n11);
        object = new e(this);
        ((r6.f)object4).D((p6.f)object);
        object4 = new f(this);
        ((BaseQuickAdapter)object3).w1((p6.d)object4);
        this.h = object3;
        object3 = (cn.f)this.getMViewBinding();
        if (object3 != null && (object3 = ((cn.f)object3).b) != null) {
            object4 = new ForYouFragment$d();
            ((RecyclerView)object3).addItemDecoration((RecyclerView$l)object4);
            n9 = this.z0();
            object = new StaggeredGridLayoutManager(n9, n10);
            n9 = 2;
            ((StaggeredGridLayoutManager)object).f0(n9);
            ((RecyclerView)object3).setLayoutManager((RecyclerView$m)object);
            object4 = this.h;
            ((RecyclerView)object3).setAdapter((RecyclerView$Adapter)object4);
        }
        if ((object3 = (cn.f)this.getMViewBinding()) != null && (object3 = ((cn.f)object3).b) != null) {
            object2 = new g(this);
            this.c = object4 = new ForYouFragment$b((RecyclerView)object3, (Function2)object2);
        }
        this.C0();
        object3 = this.getLogViewConfig();
        if (object3 != null && (object3 = ((hj.b)object3).g()) != null) {
            object4 = "subpage_name";
            object2 = "for_you";
            object3 = (String)((HashMap)object3).put(object4, object2);
        }
    }

    public void initViewModel() {
        b0 b02 = this.w0().I();
        d d9 = new d();
        ForYouFragment$e forYouFragment$e = new ForYouFragment$e(d9);
        b02.j(this, forYouFragment$e);
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public hj.b newLogViewConfig() {
        String string2 = this.pageName();
        hj.b b9 = new hj.b(string2, false, 2, null);
        return b9;
    }

    public void onDestroy() {
        super.onDestroy();
        this.s0();
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        boolean bl2 = this.isResumed();
        if (bl2) {
            if (bl) {
                this.logPause();
                this.localLogPause();
            } else {
                this.logResume();
            }
        }
        com.transsion.baseui.activity.k.h(null, this, bl, null, 9, null);
    }

    public void onPause() {
        super.onPause();
        this.localLogPause();
        ForYouFragment$b forYouFragment$b = this.c;
        if (forYouFragment$b != null) {
            forYouFragment$b.a();
        }
    }

    public void onResume() {
        boolean bl;
        super.onResume();
        ForYouFragment$b forYouFragment$b = this.c;
        if (forYouFragment$b != null) {
            forYouFragment$b.c();
        }
        if (bl = this.q) {
            bl = false;
            forYouFragment$b = null;
            this.q = false;
            this.lazyLoadData();
        }
    }

    public void onScreenChange(boolean bl) {
        boolean bl2 = this.isAdded();
        if (!bl2) {
            return;
        }
        bl2 = this.isHidden();
        if (!bl2 && (bl2 = this.isResumed())) {
            if (bl) {
                this.logPause();
                this.localLogPause();
            } else {
                this.logResume();
            }
        }
    }

    public void retryLoadData() {
        this.lazyLoadData();
    }
}

