/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.values;

import ak.k;
import ak.t;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.b0;
import androidx.lifecycle.u;
import androidx.lifecycle.v0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.StateView;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.tn.lib.widget.R$string;
import com.transsion.baseui.fragment.LazyFragment;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.baseui.util.c;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search.bean.AccurateSubject;
import com.transsion.search.bean.Count;
import com.transsion.search.bean.Pager;
import com.transsion.search.bean.SearchSubject;
import com.transsion.search.bean.SearchWorkEntity;
import com.transsion.search.bean.VerticalRank;
import com.transsion.search.fragment.values.SearchValuesFragment;
import com.transsion.search.fragment.values.SearchValuesFragment$a;
import com.transsion.search.fragment.values.SearchValuesTypeFragment$a;
import com.transsion.search.fragment.values.SearchValuesTypeFragment$b;
import com.transsion.search.fragment.values.SearchValuesTypeFragment$c;
import com.transsion.search.fragment.values.adapter.a;
import com.transsion.search.viewmodel.SearchViewModel;
import com.transsion.search.widget.AccurateSubjectView;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.DownloadManagerApi$a;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import ig.b;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kh.a$b;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.y0;
import lg.a$a;
import nh.m;
import p6.d;
import r6.f;
import rq.l;
import uh.b$a;
import xq.e;
import xq.g;
import xq.h;
import xq.i;
import xq.j;

public final class SearchValuesTypeFragment
extends LazyFragment {
    public static final SearchValuesTypeFragment$a n;
    private SearchViewModel a;
    private int b;
    private int c;
    private a d;
    private String e;
    private int f;
    private Count g;
    private SearchWorkEntity h;
    private final List i;
    private AccurateSubject j;
    private View k;
    private boolean l;
    private final kh.a m;

    static {
        SearchValuesTypeFragment$a searchValuesTypeFragment$a;
        n = searchValuesTypeFragment$a = new SearchValuesTypeFragment$a(null);
    }

    public SearchValuesTypeFragment() {
        int n8;
        this.b = n8 = 1;
        this.c = 12;
        this.e = "";
        this.f = n8;
        Object object = new ArrayList();
        this.i = object;
        this.m = object = new kh.a();
    }

    private static final void A0(SearchValuesTypeFragment searchValuesTypeFragment, BaseQuickAdapter object, View view, int n8) {
        Object object2 = "<unused var>";
        Intrinsics.h(object, (String)object2);
        Intrinsics.h(view, (String)object2);
        object = searchValuesTypeFragment.d;
        object = object != null && (object = ((BaseQuickAdapter)object).getData()) != null ? (SearchSubject)object.get(n8) : null;
        object2 = searchValuesTypeFragment;
        SearchValuesTypeFragment.I0(searchValuesTypeFragment, (SearchSubject)object, n8, 0, 4, null);
    }

    private static final void B0(SearchValuesTypeFragment searchValuesTypeFragment, BaseQuickAdapter object, View view, int n8) {
        Intrinsics.h(object, "adapter");
        Object object2 = "view";
        Intrinsics.h(view, (String)object2);
        int n9 = view.getId();
        int n10 = R$id.llDownload;
        if (n9 == n10) {
            object2 = com.transsion.baseui.util.c.a;
            int n11 = view.getId();
            long l8 = 2000L;
            if ((n11 = (int)(((c)object2).a(n11, l8) ? 1 : 0)) != 0) {
                return;
            }
            n11 = (object = ((BaseQuickAdapter)object).getData().get(n8)) instanceof Subject;
            object = n11 != 0 ? (Subject)object : null;
            searchValuesTypeFragment.u0((Subject)object);
        }
    }

    private static final Unit C0(SearchValuesTypeFragment object, SearchWorkEntity searchWorkEntity) {
        boolean bl = false;
        Integer n8 = null;
        ((SearchValuesTypeFragment)object).l = false;
        ((PageStatusFragment)object).showContentView();
        if (searchWorkEntity == null) {
            object = ((SearchValuesTypeFragment)object).d;
            if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                ((f)object).v();
            }
        } else {
            Serializable serializable;
            n8 = searchWorkEntity.getSubjectType();
            bl = Intrinsics.c(n8, serializable = (serializable = ((SearchValuesTypeFragment)object).g) != null ? serializable.getSubjectType() : null);
            if (bl) {
                super.J0(searchWorkEntity);
            }
        }
        return Unit.a;
    }

    private static final void D0(SearchValuesTypeFragment object) {
        object = ((SearchValuesTypeFragment)object).d;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((f)object).v();
        }
    }

    private final boolean E0() {
        boolean bl;
        Object object = nh.m.a;
        boolean bl2 = ((m)object).e();
        if (!bl2 && (object = this.d) != null && (object = ((BaseQuickAdapter)object).getData()) != null && (bl2 = object.isEmpty()) == (bl = true)) {
            PageStatusFragment.showNoNetworkView$default(this, false, bl ? 1 : 0, null);
            return bl;
        }
        return false;
    }

    private final void F0() {
        e e9 = new e(this);
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = AddToDownloadEvent.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, e9);
    }

    private static final Unit G0(SearchValuesTypeFragment object, AddToDownloadEvent addToDownloadEvent) {
        block16: {
            String string2;
            Object object2;
            String string3;
            a$a a$a;
            int n8;
            int n9;
            block17: {
                block15: {
                    Iterator iterator = "value";
                    Intrinsics.h(addToDownloadEvent, (String)((Object)iterator));
                    iterator = ((SearchValuesTypeFragment)object).d;
                    n9 = -1;
                    n8 = 0;
                    a$a = null;
                    if (iterator == null) break block15;
                    iterator = ((BaseQuickAdapter)((Object)iterator)).getData();
                    if (iterator == null) break block15;
                    iterator = iterator.iterator();
                    int n10 = 0;
                    string3 = null;
                    while (true) {
                        boolean bl = iterator.hasNext();
                        if (!bl) break;
                        object2 = iterator.next();
                        object2 = (SearchSubject)object2;
                        object2 = ((Subject)object2).getSubjectId();
                        string2 = addToDownloadEvent.getSubjectId();
                        bl = Intrinsics.c(object2, string2);
                        if (bl) {
                            n9 = n10;
                            break;
                        }
                        ++n10;
                        continue;
                        break;
                    }
                }
                if (n9 < 0) break block16;
                object = ((SearchValuesTypeFragment)object).d;
                if (object == null) break block16;
                if (object == null) break block17;
                n8 = ((BaseQuickAdapter)object).a0();
            }
            n9 += n8;
            try {
                ((RecyclerView$Adapter)object).notifyItemChanged(n9);
            }
            catch (Exception exception) {
                a$a = lg.a.a;
                int n11 = 4;
                string3 = "search";
                object2 = " callback change data fail";
                string2 = null;
                a$a.f(a$a, string3, (String)object2, false, n11, null);
            }
        }
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void H0(SearchSubject searchSubject, int n8, int n9) {
        Object object;
        block8: {
            int n10;
            int n11;
            String string2;
            String string3;
            SearchValuesFragment$a searchValuesFragment$a;
            SearchSubject searchSubject2;
            block9: {
                searchSubject2 = searchSubject;
                if (searchSubject == null) break block8;
                if (n8 >= 0) {
                    searchValuesFragment$a = SearchValuesFragment.j;
                    String string4 = searchSubject.getSubjectId();
                    object = searchSubject.getOps();
                    String string5 = searchValuesFragment$a.a();
                    int n12 = 128;
                    string3 = "";
                    string2 = "";
                    SearchValuesFragment$a.c(searchValuesFragment$a, string3, string4, string2, (String)object, n8, n9, string5, null, n12, null);
                }
                if ((n11 = searchSubject.getViewType()) != (n10 = 1)) break block9;
                Object object2 = searchSubject.getVerticalRank();
                if (object2 != null && (object2 = ((VerticalRank)object2).getDeeplink()) != null) {
                    com.transsion.baselib.helper.b b9 = com.transsion.baselib.helper.b.a;
                    object2 = Uri.parse((String)object2);
                    if ((object2 = b9.g((Uri)object2)) != null) {
                        ak.k.o((Uri)object2);
                    }
                }
                break block8;
            }
            object = this;
            n11 = this.f;
            int n13 = 3;
            if (n11 != n13) {
                Object object3 = new fp.a();
                Object object4 = n13;
                ((fp.a)object3).o((Integer)object4);
                Integer n14 = n10;
                ((fp.a)object3).n(n14);
                ((fp.a)object3).s(searchSubject2);
                FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
                object4 = fp.a.class.getName();
                String string6 = "getName(...)";
                Intrinsics.g(object4, string6);
                long l8 = 0L;
                flowEventBus.postEvent((String)object4, object3, l8);
                object3 = this.getActivity();
                if (object3 == null) return;
                ((Activity)object3).finish();
                return;
            }
            Object object5 = searchSubject.getSubjectType();
            SubjectType subjectType = SubjectType.SHORT_TV;
            n10 = subjectType.getValue();
            n13 = 0;
            String string7 = null;
            if (object5 != null && (n11 = ((Integer)object5).intValue()) == n10) {
                object5 = DownloadManagerApi.j.a();
                Context context = this.getContext();
                Intrinsics.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                FragmentActivity fragmentActivity = (FragmentActivity)context;
                Object object6 = this.getLogViewConfig();
                if (object6 != null) {
                    string7 = ((hj.b)object6).f();
                }
                String string8 = searchSubject.getOps();
                int n15 = 384;
                string2 = null;
                object6 = "";
                String string9 = "download_subject";
                searchValuesFragment$a = null;
                string3 = null;
                searchSubject2 = searchSubject;
                DownloadManagerApi.e0((DownloadManagerApi)object5, fragmentActivity, string7, (String)object6, string8, string9, false, searchSubject, null, null, n15, null);
                return;
            }
            object5 = TheRouter.c("/movie/detail");
            Integer n16 = searchSubject.getSubjectType();
            if (n16 != null) {
                n10 = n16;
            } else {
                SubjectType subjectType2 = SubjectType.MOVIE;
                n10 = subjectType2.getValue();
            }
            object5 = ((Navigator)object5).F("subject_type", n10);
            String string10 = searchSubject.getSubjectId();
            object5 = ((Navigator)object5).K("id", string10);
            string10 = searchSubject.getOps();
            object5 = ((Navigator)object5).K("ops", string10);
            Context context = this.requireContext();
            int n17 = 2;
            Navigator.x((Navigator)object5, context, null, n17, null);
            return;
        }
        object = this;
    }

    static /* synthetic */ void I0(SearchValuesTypeFragment searchValuesTypeFragment, SearchSubject searchSubject, int n8, int n9, int n10, Object object) {
        if ((n10 &= 4) != 0) {
            n9 = 3;
        }
        searchValuesTypeFragment.H0(searchSubject, n8, n9);
    }

    private final void J0(SearchWorkEntity object) {
        Object object2;
        int n8;
        boolean bl;
        Pager pager;
        Pager pager2;
        Object object3 = this.d;
        if (object3 != null && (object3 = ((BaseQuickAdapter)object3).h0()) != null) {
            ((f)object3).s();
        }
        int n9 = 1;
        int n10 = object != null && (pager2 = ((SearchWorkEntity)object).getPager()) != null ? pager2.getNextPage() : n9;
        this.b = n10;
        n10 = object != null && (pager2 = ((SearchWorkEntity)object).getPager()) != null ? pager2.getPerPage() : 10;
        this.c = n10;
        n10 = 0;
        pager2 = null;
        Collection collection = object != null ? ((SearchWorkEntity)object).getItems() : null;
        if (object != null && (pager = ((SearchWorkEntity)object).getPager()) != null) {
            bl = pager.getHasMore();
        } else {
            bl = false;
            pager = null;
        }
        collection = collection;
        if ((collection == null || (n8 = collection.isEmpty()) != 0) && (object2 = this.d) != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null && (n8 = object2.isEmpty()) == n9) {
            PageStatusFragment.showEmptyView$default(this, false, n9, null);
        }
        if (collection != null && (n9 = (int)(collection.isEmpty() ? 1 : 0)) == 0) {
            object3 = this.d;
            if (object3 != null) {
                ((BaseQuickAdapter)object3).q(collection);
            }
        } else {
            object3 = this.d;
            if (object3 != null && (object3 = ((BaseQuickAdapter)object3).h0()) != null) {
                ((f)object3).t(false);
            }
        }
        if (!bl && (object3 = this.d) != null && (object3 = ((BaseQuickAdapter)object3).h0()) != null) {
            ((f)object3).t(false);
        }
        if (object == null && (object = this.d) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((f)object).v();
        }
    }

    public static /* synthetic */ void k0(SearchValuesTypeFragment searchValuesTypeFragment) {
        SearchValuesTypeFragment.z0(searchValuesTypeFragment);
    }

    public static /* synthetic */ void l0(SearchValuesTypeFragment searchValuesTypeFragment) {
        SearchValuesTypeFragment.D0(searchValuesTypeFragment);
    }

    private final void loadMore() {
        Object object = nh.m.a;
        boolean bl = ((m)object).e();
        if (bl) {
            object = this.a;
            if (object != null) {
                int n8;
                int n9 = this.b;
                int n10 = this.c;
                String string2 = this.v0();
                Serializable serializable = this.g;
                if (serializable != null && (serializable = ((Count)serializable).getSubjectType()) != null) {
                    n8 = (Integer)serializable;
                } else {
                    n8 = 0;
                    serializable = null;
                }
                ((SearchViewModel)object).E(n9, n10, string2, n8);
            }
        } else {
            object = uh.b.a;
            int n11 = R$string.no_network_toast;
            ((b$a)object).d(n11);
            object = (l)this.getMViewBinding();
            if (object != null && (object = ((l)object).b) != null) {
                g g9 = new g(this);
                long l8 = 300L;
                ((View)object).postDelayed(g9, l8);
            }
        }
    }

    public static /* synthetic */ void m0(SearchValuesTypeFragment searchValuesTypeFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        SearchValuesTypeFragment.A0(searchValuesTypeFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ Unit n0(SearchValuesTypeFragment searchValuesTypeFragment, SearchWorkEntity searchWorkEntity) {
        return SearchValuesTypeFragment.C0(searchValuesTypeFragment, searchWorkEntity);
    }

    public static /* synthetic */ Unit o0(SearchValuesTypeFragment searchValuesTypeFragment, AddToDownloadEvent addToDownloadEvent) {
        return SearchValuesTypeFragment.G0(searchValuesTypeFragment, addToDownloadEvent);
    }

    public static /* synthetic */ void p0(SearchValuesTypeFragment searchValuesTypeFragment, AccurateSubject accurateSubject, View view) {
        SearchValuesTypeFragment.t0(searchValuesTypeFragment, accurateSubject, view);
    }

    public static /* synthetic */ void q0(SearchValuesTypeFragment searchValuesTypeFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        SearchValuesTypeFragment.B0(searchValuesTypeFragment, baseQuickAdapter, view, n8);
    }

    public static final /* synthetic */ a r0(SearchValuesTypeFragment searchValuesTypeFragment) {
        return searchValuesTypeFragment.d;
    }

    private final void s0() {
        Serializable serializable = this.h;
        AccurateSubjectView accurateSubjectView = null;
        if ((serializable = serializable != null ? serializable.getAccurateSubject() : null) != null) {
            Object object = this.getContext();
            if (object != null) {
                accurateSubjectView = new AccurateSubjectView((Context)object);
            }
            if (accurateSubjectView != null) {
                a a9 = this.d;
                if (a9 != null) {
                    int n8 = 6;
                    BaseQuickAdapter.y(a9, accurateSubjectView, 0, 0, n8, null);
                }
                accurateSubjectView.setData((AccurateSubject)serializable);
                object = new xq.k(this, (AccurateSubject)serializable);
                accurateSubjectView.setOnClickListener((View.OnClickListener)object);
            }
        }
    }

    private static final void t0(SearchValuesTypeFragment searchValuesTypeFragment, AccurateSubject serializable, View view) {
        serializable = serializable.getSubject();
        searchValuesTypeFragment.H0((SearchSubject)serializable, 0, 4);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void u0(Subject subject) {
        Throwable throwable2;
        Object object;
        block11: {
            Object object2;
            Object object3;
            Object object4;
            Object object5;
            Object object6;
            Object object7;
            Object object8;
            Object object9;
            Object object10;
            Object object11;
            block10: {
                int n8;
                int n9;
                boolean bl;
                Object object12;
                block16: {
                    block12: {
                        int n10;
                        block15: {
                            block14: {
                                block13: {
                                    boolean bl2;
                                    int n11;
                                    int n12;
                                    object11 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity";
                                    object = null;
                                    if (subject != null) {
                                        object10 = subject.getSubjectType();
                                        object12 = SubjectType.SHORT_TV;
                                        n12 = ((SubjectType)((Object)object12)).getValue();
                                        if (object10 != null && (n11 = ((Integer)object10).intValue()) == n12) {
                                            object12 = DownloadManagerApi.j.a();
                                            object10 = this.getContext();
                                            Intrinsics.f(object10, (String)object11);
                                            Object object13 = object10;
                                            object13 = (FragmentActivity)object10;
                                            object11 = this.getLogViewConfig();
                                            if (object11 != null) {
                                                object = ((hj.b)object11).f();
                                            }
                                            String string2 = object;
                                            String string3 = subject.getOps();
                                            Subject subject2 = subject;
                                            DownloadManagerApi.e0((DownloadManagerApi)object12, (FragmentActivity)object13, (String)object, "", string3, "download_subject", true, subject, null, null, 384, null);
                                            return;
                                        }
                                    }
                                    if ((n11 = ((t)(object10 = t.a)).b()) != 0) {
                                        this.x0(subject);
                                        return;
                                    }
                                    object10 = "";
                                    n12 = 0;
                                    object12 = null;
                                    if (subject == null || (object9 = subject.getResourceDetectors()) == null) break block12;
                                    object8 = object9;
                                    object8 = (Collection)object9;
                                    bl = object8.isEmpty();
                                    if (bl) break block13;
                                    object8 = ((ResourceDetectors)object9.get(0)).getResourceId();
                                    if (object8 == null) {
                                        object8 = object10;
                                    }
                                    object7 = ((ResourceDetectors)object9.get(0)).getType();
                                    n10 = 1;
                                    if ((object7 == null || (n9 = ((Integer)object7).intValue()) != n10) && !(bl2 = ((ResourceDetectors)(object9 = (ResourceDetectors)object9.get(0))).isMultiResolution())) break block14;
                                    break block15;
                                }
                                object8 = object10;
                            }
                            n10 = 0;
                            object6 = null;
                        }
                        object5 = object8;
                        n8 = n10;
                        break block16;
                    }
                    object5 = object10;
                    n8 = 0;
                    object4 = null;
                }
                object9 = DownloadManagerApi.j;
                object3 = ((DownloadManagerApi$a)object9).a();
                object2 = subject != null ? (object8 = subject.getSubjectId()) : null;
                int n13 = 8;
                bl = DownloadManagerApi.x0((DownloadManagerApi)object3, (String)object2, (String)object5, n8 != 0, false, n13, null);
                if (bl) {
                    if (subject == null) return;
                    object6 = subject.getSubjectId();
                    if (object6 == null) return;
                    object3 = this.getContext();
                    if (object3 == null) return;
                    object7 = ((DownloadManagerApi$a)object9).a();
                    object11 = this.getLogViewConfig();
                    if (object11 != null) {
                        object = ((hj.b)object11).f();
                    }
                    object2 = object;
                    n8 = 8;
                    object5 = null;
                    DownloadManagerApi.z0((DownloadManagerApi)object7, (String)object6, (Context)object3, (String)object, null, n8, null);
                    return;
                }
                try {
                    object8 = Result.Companion;
                    if (subject == null || (object8 = subject.getResourceDetectors()) == null) break block10;
                    object7 = object8;
                    object7 = (Collection)object8;
                    n9 = object7.isEmpty() ? 1 : 0;
                    if (n9 != 0) break block10;
                    object12 = object8.get(0);
                    object12 = (ResourceDetectors)object12;
                    if ((object12 = ((ResourceDetectors)object12).getResourceLink()) == null) break block10;
                    object10 = object12;
                }
                catch (Throwable throwable2) {
                    break block11;
                }
            }
            object4 = object10;
            object8 = ((DownloadManagerApi$a)object9).a();
            object10 = this.getContext();
            Intrinsics.f(object10, (String)object11);
            object7 = object10;
            object7 = (FragmentActivity)object10;
            object11 = this.getLogViewConfig();
            object3 = object11 != null ? (object11 = ((hj.b)object11).f()) : null;
            object2 = "";
            if (subject != null) {
                object = subject.getOps();
            }
            object5 = object;
            String string4 = "download_subject";
            int n14 = 832;
            object6 = subject;
            DownloadManagerApi.M((DownloadManagerApi)object8, (FragmentActivity)object7, subject, (String)object3, (String)object2, (String)object, (String)object4, null, string4, null, false, n14, null);
            object11 = Unit.a;
            Result.constructor-impl(object11);
            return;
        }
        object = Result.Companion;
        Object object14 = ResultKt.a(throwable2);
        Result.constructor-impl(object14);
    }

    private final String v0() {
        Object object = this.getParentFragment();
        boolean bl = object instanceof SearchValuesFragment;
        object = bl ? (SearchValuesFragment)object : null;
        if (object == null || (object = ((SearchValuesFragment)object).o0()) == null) {
            object = "";
        }
        return object;
    }

    private final void x0(Subject object) {
        int n8;
        if (object == null) {
            return;
        }
        Object object2 = TheRouter.c("/playvideo/detail");
        Object object3 = ((Subject)object).getSubjectType();
        if (object3 != null) {
            n8 = (Integer)object3;
        } else {
            object3 = SubjectType.MOVIE;
            n8 = ((SubjectType)((Object)object3)).getValue();
        }
        object2 = ((Navigator)object2).F("subject_type", n8);
        String string2 = ((Subject)object).getSubjectId();
        object2 = ((Navigator)object2).K("id", string2);
        object = ((Subject)object).getOps();
        object = ((Navigator)object2).K("ops", (String)object);
        object2 = this.requireContext();
        Navigator.x((Navigator)object, (Context)object2, null, 2, null);
    }

    private final void y0() {
        Object object = (l)this.getMViewBinding();
        if (object != null && (object = ((l)object).b) != null) {
            ((RecyclerView)object).setItemAnimator(null);
            Object object2 = ((View)object).getContext();
            Object object3 = new NpaGridLayoutManager((Context)object2, 3);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object3);
            object2 = ((View)object).getContext();
            Intrinsics.g(object2, "getContext(...)");
            object3 = new a((Context)object2);
            object2 = ((BaseQuickAdapter)object3).h0();
            h h9 = new h(this);
            ((f)object2).D(h9);
            object2 = new i(this);
            ((BaseQuickAdapter)object3).w1((d)object2);
            int n8 = R$id.llDownload;
            object2 = new int[]{n8};
            ((BaseQuickAdapter)object3).l((int[])object2);
            object2 = new j(this);
            ((BaseQuickAdapter)object3).s1((p6.b)object2);
            this.d = object3;
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object3);
            float f9 = 4.0f;
            int n9 = a0.a(f9);
            n8 = a0.a(f9);
            float f10 = 16.0f;
            int n10 = a0.a(f10);
            int n11 = a0.a(f10);
            object3 = new b(n9, n8, n10, n11);
            ((RecyclerView)object).addItemDecoration((RecyclerView$l)object3);
            object3 = this.m;
            object2 = new SearchValuesTypeFragment$b(this);
            ((kh.a)object3).n((RecyclerView)object, (a$b)object2);
        }
    }

    private static final void z0(SearchValuesTypeFragment searchValuesTypeFragment) {
        searchValuesTypeFragment.loadMore();
    }

    public View getEmptyView(boolean bl) {
        Object object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        StateView stateView = new StateView((Context)object);
        int n8 = this.getScreenType();
        boolean bl2 = this.isShowPageStateLayoutTitle();
        String string2 = this.getPageStateLayoutTitle();
        String string3 = this.getEmptyDescText();
        object = stateView;
        stateView.showData(2, n8, bl2, string2, string3);
        return stateView;
    }

    public View getLoadingView() {
        Object object = this.k;
        if (object == null) {
            object = LayoutInflater.from(this.requireContext());
            int n8 = R$layout.loading_search_values_type_fragment_layout;
            FrameLayout frameLayout = this.getFlStateView();
            this.k = object = ((LayoutInflater)object).inflate(n8, (ViewGroup)frameLayout, false);
        }
        return this.k;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public int getScreenType() {
        return 3;
    }

    public void initListener() {
    }

    public void initViewData() {
        this.y0();
        this.F0();
    }

    public void initViewModel() {
        Object object = new v0(this);
        object = (SearchViewModel)((v0)object).a(SearchViewModel.class);
        b0 b02 = ((SearchViewModel)object).r();
        u u8 = this.getViewLifecycleOwner();
        xq.f f9 = new xq.f(this);
        SearchValuesTypeFragment$c searchValuesTypeFragment$c = new SearchValuesTypeFragment$c(f9);
        b02.j(u8, searchValuesTypeFragment$c);
        this.a = object;
    }

    public boolean isShowPageStateLayoutTitle() {
        return false;
    }

    public void lazyLoadData() {
        int n8;
        Object object = this.g;
        if (object != null && (object = ((Count)object).getSubjectType()) != null && (n8 = ((Integer)object).intValue()) == 0) {
            this.b = n8 = 2;
            object = this.d;
            if (object != null) {
                Collection collection = this.i;
                ((BaseQuickAdapter)object).n1(collection);
            }
            this.s0();
        } else {
            int n9;
            object = lg.a.a;
            int n10 = this.b;
            int n11 = this.c;
            String string2 = this.v0();
            Object object2 = this.g;
            if (object2 != null) {
                object2 = ((Count)object2).getSubjectType();
            } else {
                n9 = 0;
                object2 = null;
            }
            StringBuilder stringBuilder = new StringBuilder();
            String string3 = "SearchValuesTypeFragment --> loadDefaultData() -->  page = ";
            stringBuilder.append(string3);
            stringBuilder.append(n10);
            stringBuilder.append(" -- perPage = ");
            stringBuilder.append(n11);
            stringBuilder.append(" -- mKeyWord = ");
            stringBuilder.append(string2);
            String string4 = " -- mCount?.subjectType = ";
            stringBuilder.append(string4);
            stringBuilder.append(object2);
            object2 = stringBuilder.toString();
            int n12 = 4;
            string2 = "search";
            stringBuilder = null;
            a$a.f((a$a)object, string2, (String)object2, false, n12, null);
            n10 = this.E0() ? 1 : 0;
            if (n10 != 0) {
                return;
            }
            this.showLoadingView();
            n10 = this.l ? 1 : 0;
            if (n10 != 0) {
                a$a.l((a$a)object, "search", "SearchValuesTypeFragment --> loadDefaultData() --> isLoading == true", false, 4, null);
                return;
            }
            n8 = 1;
            this.l = n8;
            object = this.a;
            if (object != null) {
                n10 = this.b;
                n11 = this.c;
                string2 = this.v0();
                object2 = this.g;
                if (object2 != null && (object2 = ((Count)object2).getSubjectType()) != null) {
                    n9 = (Integer)object2;
                } else {
                    n9 = 0;
                    object2 = null;
                }
                ((SearchViewModel)object).E(n10, n11, string2, n9);
            }
        }
    }

    public void onDestroy() {
        super.onDestroy();
        this.m.d();
        a a9 = this.d;
        if (a9 != null) {
            a9.n1(null);
        }
        this.l = false;
        this.b = 1;
    }

    public void onResume() {
        int n8;
        super.onResume();
        int n9 = this.E0();
        if (n9 != 0) {
            return;
        }
        Object object = this.d;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (n9 = object.isEmpty()) == (n8 = 1) && (n9 = this.b) == n8) {
            this.retryLoadData();
        }
    }

    public void receiveArguments() {
        int n8;
        boolean bl;
        Object object;
        super.receiveArguments();
        Object object2 = this.getArguments();
        if (object2 != null) {
            int n9;
            object = ((BaseBundle)object2).getString("extend_value_keyword");
            if (object == null) {
                object = "";
            }
            this.e = object;
            object = ((Bundle)object2).getSerializable("extend_value_count");
            bl = object instanceof Count;
            if (bl) {
                object = (Count)object;
            } else {
                n8 = 0;
                object = null;
            }
            this.g = object;
            object = "extend_value_type";
            this.f = n9 = ((BaseBundle)object2).getInt((String)object);
        }
        if ((object2 = this.h) != null) {
            object = this.g;
            if (object != null && (object = ((Count)object).getSubjectType()) != null && (n8 = ((Integer)object).intValue()) == 0) {
                object = ((SearchWorkEntity)object2).getItems();
                Object object3 = object;
                object3 = (Collection)object;
                bl = object3.isEmpty();
                if (!bl) {
                    object = ((Iterable)object).iterator();
                    while (bl = object.hasNext()) {
                        object3 = (SearchSubject)object.next();
                        List list2 = this.i;
                        list2.add(object3);
                    }
                }
            }
            this.j = object2 = ((SearchWorkEntity)object2).getAccurateSubject();
        }
    }

    public void retryLoadData() {
        boolean bl;
        boolean bl2;
        Object object = this.d;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (bl2 = object.isEmpty()) == (bl = true)) {
            a$a a$a = lg.a.a;
            int n8 = 4;
            String string2 = "search";
            String string3 = "SearchValuesTypeFragment --> retryLoadData() --> \u91cd\u65b0\u8fde\u63a5\u7f51\u7edc\u7684\u65f6\u5019 \u52a0\u8f7d\u6570\u636e";
            a$a.f(a$a, string2, string3, false, n8, null);
            this.lazyLoadData();
        } else {
            this.loadMore();
        }
    }

    public l w0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = rq.l.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }
}

