/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.fragment;

import android.app.Activity;
import android.content.Context;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.DiffUtil$e;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.player.config.RenderType;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.f$a;
import com.transsion.player.orplayer.g;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.shorttv.R$mipmap;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideo;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideoCollection;
import com.transsion.shorttv_pugc.a;
import com.transsion.shorttv_pugc.base.fragment.PageStatusFragment;
import com.transsion.shorttv_pugc.base.pager.PagerLayoutManager;
import com.transsion.shorttv_pugc.base.util.DeviceKeyMonitor;
import com.transsion.shorttv_pugc.base.util.DeviceKeyMonitor$b;
import com.transsion.shorttv_pugc.base.widget.DefaultView;
import com.transsion.shorttv_pugc.base.widget.DefaultView$DefaultViewStyle;
import com.transsion.shorttv_pugc.base.widget.DefaultView$ModelStyle;
import com.transsion.shorttv_pugc.base.widget.toast.core.h;
import com.transsion.shorttv_pugc.bean.ShortTvInnerPlayBean;
import com.transsion.shorttv_pugc.ui.dialog.ShortTvEpisodeListDialog;
import com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment$a;
import com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment$b;
import com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment$c;
import com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment$d;
import com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment$downloadListener$1;
import com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment$e;
import com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment$f;
import com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment$loadData$1;
import com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.shorttv_pugc.ui.fragment.a0;
import com.transsion.shorttv_pugc.ui.fragment.b0;
import com.transsion.shorttv_pugc.ui.fragment.t;
import com.transsion.shorttv_pugc.ui.fragment.u;
import com.transsion.shorttv_pugc.ui.fragment.v;
import com.transsion.shorttv_pugc.ui.fragment.w;
import com.transsion.shorttv_pugc.ui.fragment.x;
import com.transsion.shorttv_pugc.ui.fragment.y;
import com.transsion.shorttv_pugc.ui.fragment.z;
import com.transsion.shorttv_pugc.ui.widget.ShortTvLoadMoreView;
import com.transsion.shorttv_pugc.utils.ShortTvExtKt;
import com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel;
import ct.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import lg.a$a;
import mo.c;
import st.d;
import st.e;
import st.j;

public final class ShortTvDetailListFragment
extends PageStatusFragment
implements f {
    public static final ShortTvDetailListFragment$a J;
    private int A;
    private boolean B;
    private DeviceKeyMonitor C;
    private long D;
    private final ShortTvDetailListFragment$d E;
    private long F;
    private PlayError G;
    private final j H;
    private final bt.b I;
    private ShortTvEpisodeListDialog i;
    private boolean j = true;
    private long k;
    private String l;
    private String m;
    private String n;
    private String o;
    private String p;
    private String q;
    private boolean r;
    private final Lazy s;
    private PagerLayoutManager t;
    private com.transsion.shorttv_pugc.ui.widget.u u;
    private com.transsion.shorttv_pugc.ui.adapter.e v;
    private lo.f w;
    private ORPlayerView x;
    private final String y;
    private String z;

    static {
        ShortTvDetailListFragment$a shortTvDetailListFragment$a;
        J = shortTvDetailListFragment$a = new ShortTvDetailListFragment$a(null);
    }

    public ShortTvDetailListFragment() {
        long l8;
        Object object = "";
        this.q = object;
        Object object2 = Reflection.b(ShortTvViewModel.class);
        ShortTvDetailListFragment$special$$inlined$activityViewModels$default$1 shortTvDetailListFragment$special$$inlined$activityViewModels$default$1 = new ShortTvDetailListFragment$special$$inlined$activityViewModels$default$1(this);
        Object object3 = new ShortTvDetailListFragment$special$$inlined$activityViewModels$default$2(this);
        this.s = object2 = FragmentViewModelLazyKt.a(this, (KClass)object2, shortTvDetailListFragment$special$$inlined$activityViewModels$default$1, (Function0)object3);
        this.y = "ShortTvListFragment";
        this.z = object;
        this.D = l8 = System.currentTimeMillis();
        object = Looper.myLooper();
        Intrinsics.e(object);
        this.E = object2 = new ShortTvDetailListFragment$d(this, (Looper)object);
        this.H = object = new ShortTvDetailListFragment$downloadListener$1(this);
        object3 = new ShortTvDetailListFragment$b(this);
        object2 = object;
        this.I = object = new bt.b(0.6f, (bt.a)object3, false, 4, null);
    }

    private static final void A0(ShortTvDetailListFragment shortTvDetailListFragment) {
        shortTvDetailListFragment.loadData();
    }

    private static final void B0(ShortTvDetailListFragment shortTvDetailListFragment) {
        shortTvDetailListFragment.J0();
    }

    private final void C0() {
        Object object = (ms.c0)this.getMViewBinding();
        if (object != null && (object = ((ms.c0)object).b()) != null) {
            a0 a02 = new a0(this);
            ((View)object).post(a02);
        }
    }

    private static final void D0(ShortTvDetailListFragment object) {
        e e9;
        FragmentActivity fragmentActivity = ((Fragment)object).getActivity();
        if (fragmentActivity != null && (e9 = ((ShortTvDetailListFragment)object).z0().N()) != null) {
            String string2 = ((ShortTvDetailListFragment)object).l;
            if (string2 == null) {
                string2 = "";
            }
            String string3 = ((ShortTvDetailListFragment)object).getPageName();
            object = ((ShortTvDetailListFragment)object).p;
            e9.b(fragmentActivity, string2, string3, (String)object);
        }
    }

    private final void E0() {
        Object object;
        Object object2;
        block9: {
            block10: {
                int n8;
                Object object3;
                block8: {
                    String string2;
                    int n9;
                    object2 = this.requireActivity();
                    Intrinsics.g(object2, "requireActivity(...)");
                    object3 = RenderType.SURFACE_VIEW;
                    object = new ORPlayerView((Context)object2, (RenderType)((Object)object3));
                    this.x = object;
                    object = this.z0().N();
                    object2 = null;
                    if (object != null) {
                        object3 = this.l;
                        object = object.d((String)object3);
                    } else {
                        object = null;
                    }
                    n8 = 1;
                    if (object == null) {
                        n9 = n8;
                    } else {
                        n9 = 0;
                        string2 = null;
                    }
                    this.j = n9;
                    a$a a$a = lg.a.a;
                    String string3 = this.y;
                    String string4 = this.l;
                    StringBuilder stringBuilder = new StringBuilder();
                    String string5 = "initOrPlayer isNewPlayer:";
                    stringBuilder.append(string5);
                    stringBuilder.append(n9 != 0);
                    stringBuilder.append(", mSubjectId:");
                    stringBuilder.append(string4);
                    string2 = "}";
                    stringBuilder.append(string2);
                    string4 = stringBuilder.toString();
                    int n10 = 4;
                    stringBuilder = null;
                    a$a.f(a$a, string3, string4, false, n10, null);
                    if (object == null) break block8;
                    n8 = object instanceof lo.e;
                    if ((object = n8 != 0 ? (lo.e)object : null) == null) break block9;
                    object3 = this.x;
                    if (object3 != null) {
                        object2 = ((ORPlayerView)object3).getSurface();
                    }
                    ((lo.e)object).setSurfaceView((SurfaceView)object2);
                    break block10;
                }
                object = new lo.e(null, n8, null);
                object3 = this.x;
                if (object3 != null) {
                    object2 = ((ORPlayerView)object3).getSurface();
                }
                ((lo.e)object).setSurfaceView((SurfaceView)object2);
            }
            object2 = object;
        }
        this.w = object2;
        object = this.z0().N();
        if (object != null) {
            object.c();
        }
        if ((object = this.w) != null) {
            object.addPlayerListener(this);
        }
    }

    private static final void F0(ShortTvDetailListFragment shortTvDetailListFragment) {
        shortTvDetailListFragment.K0();
    }

    private static final Unit G0(ShortTvDetailListFragment shortTvDetailListFragment, ShorttvModel$UGCVideo object) {
        block22: {
            int n8;
            Object object2;
            block21: {
                Object object3;
                Object object4;
                Object object5;
                long l8;
                object2 = shortTvDetailListFragment.getLogViewConfig();
                if (object2 != null) {
                    object2 = ((hj.b)object2).g();
                    l8 = System.currentTimeMillis();
                    long l9 = shortTvDetailListFragment.D;
                    object5 = String.valueOf(l8 -= l9);
                    object4 = "load_duration";
                    object2.put(object4, object5);
                }
                if (object == null) break block21;
                object2 = shortTvDetailListFragment.getLogViewConfig();
                int n9 = 1;
                if (object2 != null) {
                    ((hj.b)object2).k(n9 != 0);
                }
                object2 = shortTvDetailListFragment.n;
                object4 = null;
                if (object2 != null && (n8 = object2.length()) != 0) {
                    n8 = ((ShorttvModel$UGCVideo)object).getEp() + -2;
                    int n10 = Math.max(n9, n8);
                    int n11 = n10 + 10;
                    object2 = shortTvDetailListFragment.z0();
                    object5 = ((ShorttvModel$UGCVideo)object).getBelongToCollection();
                    if (object5 != null) {
                        object5 = ((ShorttvModel$UGCVideoCollection)object5).getCollectionId();
                    } else {
                        n9 = 0;
                        object5 = null;
                    }
                    ((ShortTvViewModel)object2).e0((String)object5);
                    object3 = shortTvDetailListFragment.z0();
                    int n12 = 1;
                    ShortTvViewModel.a0((ShortTvViewModel)object3, null, n10, n11, n12, null);
                }
                if ((object2 = shortTvDetailListFragment.getLogViewConfig()) != null) {
                    object2 = ((hj.b)object2).g();
                    object5 = shortTvDetailListFragment.n;
                    if (object5 == null) {
                        object5 = ((ShorttvModel$UGCVideo)object).getBelongToCollection();
                        if (object5 != null) {
                            object5 = ((ShorttvModel$UGCVideoCollection)object5).getCollectionId();
                        } else {
                            n9 = 0;
                            object5 = null;
                        }
                    }
                    object3 = "belong_to_collection_id";
                    object2.put(object3, object5);
                }
                if ((object2 = shortTvDetailListFragment.getLogViewConfig()) != null) {
                    object2 = ((hj.b)object2).g();
                    object5 = "refer_subject_id";
                    object3 = ((ShorttvModel$UGCVideo)object).getSubjectId();
                    object2.put(object5, object3);
                }
                if ((n8 = (int)((object2 = shortTvDetailListFragment.z0().p()).isEmpty() ? 1 : 0)) != 0) {
                    shortTvDetailListFragment.showEmpty();
                    return Unit.a;
                }
                object2 = shortTvDetailListFragment.v;
                if (object2 != null) {
                    object5 = shortTvDetailListFragment.z0().p();
                    ((BaseQuickAdapter)object2).n1((Collection)object5);
                }
                if ((object2 = shortTvDetailListFragment.v) != null) {
                    ((RecyclerView$Adapter)object2).notifyDataSetChanged();
                }
                shortTvDetailListFragment.hideLoading();
                object = a.a((ShorttvModel$UGCVideo)object);
                if (object != null && (object2 = ((ao.e)object).e()) != null) {
                    object5 = shortTvDetailListFragment.w;
                    if (object5 != null) {
                        object5.addDataSource((ao.e)object);
                    }
                    if ((object = shortTvDetailListFragment.w) != null) {
                        object.prepare();
                    }
                    if ((object = shortTvDetailListFragment.w) != null) {
                        object5 = (ShortTvInnerPlayBean)shortTvDetailListFragment.z0().D().f();
                        l8 = object5 != null ? ((ShortTvInnerPlayBean)object5).getProgress() : 0L;
                        object.seekTo((String)object2, l8);
                        object4 = Unit.a;
                    }
                }
                if (object4 != null) break block22;
            }
            if ((object = shortTvDetailListFragment.getLogViewConfig()) != null) {
                n8 = 0;
                object2 = null;
                ((hj.b)object).k(false);
            }
            shortTvDetailListFragment.showEmpty();
        }
        return Unit.a;
    }

    private static final Unit H0(ShortTvDetailListFragment shortTvDetailListFragment, Pair iterator) {
        int n8;
        Object object;
        shortTvDetailListFragment.hideLoading();
        Object object2 = (List)((Pair)((Object)iterator)).getSecond();
        if (object2 != null) {
            boolean bl;
            object2 = ((Iterable)object2).iterator();
            while (bl = object2.hasNext()) {
                Object object3;
                object = a.a((ShorttvModel$UGCVideo)object2.next());
                if (object == null || (object3 = ((ao.e)object).e()) == null || (object3 = shortTvDetailListFragment.w) == null) continue;
                object3.addDataSource((ao.e)object);
            }
        }
        if ((iterator = (List)((Pair)((Object)iterator)).getSecond()) != null && (n8 = iterator.isEmpty()) == 0 && (object2 = shortTvDetailListFragment.v) != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null && (iterator = ShortTvExtKt.e((List)object2, (List)((Object)iterator))) != null) {
            iterator = ((Iterable)((Object)iterator)).iterator();
            while ((n8 = iterator.hasNext()) != 0) {
                object2 = (ShorttvModel$UGCVideo)iterator.next();
                object = shortTvDetailListFragment.v;
                if (object == null) continue;
                n8 = ShortTvExtKt.d(((ShorttvModel$UGCVideo)object2).getEp());
                ((RecyclerView$Adapter)object).notifyItemChanged(n8);
            }
        }
        return Unit.a;
    }

    private static final Unit I0(ShortTvDetailListFragment shortTvDetailListFragment, Integer n8) {
        int n9;
        Intrinsics.e(n8);
        int n10 = n8;
        shortTvDetailListFragment.N0(n10);
        n10 = shortTvDetailListFragment.A;
        if (n10 != 0) {
            int n11;
            n10 = n8;
            if (n10 >= (n11 = shortTvDetailListFragment.A)) {
                ShortTvViewModel shortTvViewModel = shortTvDetailListFragment.z0();
                int n12 = shortTvViewModel.G();
                n10 = n8 + 3;
                if (n10 >= n12) {
                    ShortTvViewModel shortTvViewModel2 = shortTvDetailListFragment.z0();
                    int n13 = n12 + 5;
                    int n14 = 1;
                    boolean bl = false;
                    Object var10_15 = null;
                    ShortTvViewModel.a0(shortTvViewModel2, null, n12, n13, n14, null);
                }
            } else {
                ShortTvViewModel shortTvViewModel = shortTvDetailListFragment.z0();
                n10 = shortTvViewModel.F();
                if (n10 > (n11 = 1)) {
                    ShortTvViewModel shortTvViewModel3 = shortTvDetailListFragment.z0();
                    int n15 = n10 + -6;
                    int n16 = n10 + -1;
                    int n17 = 1;
                    boolean bl = false;
                    ShortTvViewModel.a0(shortTvViewModel3, null, n15, n16, n17, null);
                }
            }
        }
        shortTvDetailListFragment.A = n9 = n8.intValue();
        return Unit.a;
    }

    private final void J0() {
        String string2 = this.z0().r();
        if (string2 != null) {
            Object object = (ShorttvModel$UGCVideo)CollectionsKt.k0(this.z0().z());
            int n8 = 1;
            int n9 = object != null ? ((ShorttvModel$UGCVideo)object).getEp() : ((object = (Integer)this.z0().s().f()) != null ? (Integer)object : n8);
            int n10 = n9 + -10;
            n8 = Math.max(n10, n8);
            ShortTvViewModel shortTvViewModel = this.z0();
            shortTvViewModel.Z(string2, n8, n9);
        }
    }

    private final void M0() {
        Object object = this.u;
        long l8 = 0L;
        long l9 = object != null ? ((com.transsion.shorttv_pugc.ui.widget.u)object).h() : l8;
        object = this.z0().t();
        if (object == null) {
            return;
        }
        lo.f f9 = this.w;
        if (f9 != null) {
            l8 = f9.getDuration();
        }
        ((ShorttvModel$UGCVideo)object).setDurationMillis(l8);
        this.z0().b0((ShorttvModel$UGCVideo)object, l9);
    }

    private static final void O0(ShortTvDetailListFragment object, int n8) {
        Object object2 = ((ShortTvDetailListFragment)object).t;
        if (object2 != null) {
            View view = ((PagerLayoutManager)object2).T();
            String string2 = ((ShortTvDetailListFragment)object).y;
            CharSequence charSequence = new StringBuilder();
            Object object3 = "post   itemView:";
            charSequence.append((String)object3);
            charSequence.append(view);
            charSequence = charSequence.toString();
            Log.e(string2, (String)charSequence);
            boolean bl = true;
            if (view == null) {
                int n9 = ((RecyclerView$m)object2).getChildCount();
                charSequence = null;
                for (int i8 = 0; i8 < n9; ++i8) {
                    Object object4;
                    int n10;
                    object3 = ((RecyclerView$m)object2).getChildAt(i8);
                    if (object3 == null || (n10 = ((RecyclerView$m)object2).getPosition((View)object3)) != n8) continue;
                    object2 = ((ShortTvDetailListFragment)object).u;
                    if (object2 != null) {
                        ((com.transsion.shorttv_pugc.ui.widget.u)object2).d(n8, bl, (View)object3);
                    }
                    if ((object4 = (ms.c0)((PageStatusFragment)object).getMViewBinding()) != null && (object4 = ((ms.c0)object4).c) != null) {
                        ((RecyclerView)object4).requestLayout();
                    }
                    Log.e(((ShortTvDetailListFragment)object).y, "post   itemView: 11111");
                    return;
                }
            } else {
                object2 = ((ShortTvDetailListFragment)object).y;
                charSequence = "post   itemView: 22222";
                Log.e((String)object2, (String)charSequence);
                object2 = ((ShortTvDetailListFragment)object).u;
                if (object2 != null) {
                    ((com.transsion.shorttv_pugc.ui.widget.u)object2).d(n8, bl, view);
                }
                if ((object = (ms.c0)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((ms.c0)object).c) != null) {
                    ((RecyclerView)object).requestLayout();
                }
            }
        }
    }

    private final void R0() {
        boolean bl;
        FragmentActivity fragmentActivity = this.getActivity();
        if (fragmentActivity != null && !(bl = fragmentActivity.isDestroyed()) && !(bl = fragmentActivity.isFinishing())) {
            e e9;
            bl = this.B;
            if (bl) {
                lg.a.a.c("video_float", "shottv \u89c6\u9891\u6682\u505c\uff0c\u65e0\u9700\u89e6\u53d1\u753b\u4e2d\u753b", true);
                return;
            }
            Object object = this.w;
            if (object != null && (object = this.x) != null && (object = this.x0()) != null && (e9 = this.z0().N()) != null) {
                e9.h(fragmentActivity, (ot.d)object);
            }
        }
    }

    public static /* synthetic */ void f0(ShortTvDetailListFragment shortTvDetailListFragment) {
        ShortTvDetailListFragment.F0(shortTvDetailListFragment);
    }

    public static /* synthetic */ void g0(ShortTvDetailListFragment shortTvDetailListFragment) {
        ShortTvDetailListFragment.D0(shortTvDetailListFragment);
    }

    private final View getEmptyView(Context object) {
        Object object2 = DefaultView$ModelStyle.MODEL_STYLE_NIGHT;
        DefaultView defaultView = new DefaultView((Context)object, (DefaultView$ModelStyle)((Object)object2));
        int n8 = -1;
        object2 = new ViewGroup.LayoutParams(n8, n8);
        defaultView.setLayoutParams((ViewGroup.LayoutParams)object2);
        defaultView.setGravity(17);
        defaultView.setDefaultImageViewVisibility(0);
        n8 = R$mipmap.short_tv_ic_no_content;
        defaultView.setDefaultImage(n8);
        n8 = R$string.short_tv_no_content;
        Object object3 = ((Context)object).getString(n8);
        String string2 = "getString(...)";
        Intrinsics.g(object3, string2);
        defaultView.setDescText((CharSequence)object3);
        object3 = DefaultView$DefaultViewStyle.STYLE_IMAGE_DESC_BTN;
        defaultView.setStyle((DefaultView$DefaultViewStyle)((Object)object3));
        defaultView.setBtnVisibility(0);
        n8 = R$string.short_tv_Retry;
        object = ((Context)object).getString(n8);
        Intrinsics.g(object, string2);
        defaultView.setBtnText((CharSequence)object);
        object = new x(this, defaultView);
        defaultView.setBtnClickListener((View.OnClickListener)object);
        defaultView.setVisibility(0);
        return defaultView;
    }

    public static /* synthetic */ void h0(ShortTvDetailListFragment shortTvDetailListFragment) {
        ShortTvDetailListFragment.A0(shortTvDetailListFragment);
    }

    public static /* synthetic */ Unit i0(ShortTvDetailListFragment shortTvDetailListFragment, Integer n8) {
        return ShortTvDetailListFragment.I0(shortTvDetailListFragment, n8);
    }

    private final void initAdapter() {
        com.transsion.shorttv_pugc.ui.adapter.e e9;
        Object object = new ArrayList();
        String string2 = this.l;
        String string3 = this.q;
        Object object2 = e9;
        e9 = new com.transsion.shorttv_pugc.ui.adapter.e((List)object, this, false, string2, string3, false, 32, null);
        object2 = e9.h0();
        object = new ShortTvLoadMoreView();
        ((r6.f)object2).C((q6.a)object);
        e9.h0().z(false);
        e9.h0().y(false);
        object2 = e9.h0();
        object = new y(this);
        ((r6.f)object2).D((p6.f)object);
        e9.o0().d(true);
        e9.o0().c(2);
        object2 = e9.o0();
        object = new z(this);
        ((r6.g)object2).b((p6.g)object);
        object2 = new ShortTvDetailListFragment$c();
        e9.R0((DiffUtil$e)object2);
        this.v = e9;
    }

    private final void initView() {
        this.initAdapter();
        this.E0();
        this.C0();
        Object object = this.requireActivity();
        String string2 = "requireActivity(...)";
        Intrinsics.g(object, string2);
        Object object2 = new PagerLayoutManager((Context)object);
        this.t = object2;
        com.transsion.shorttv_pugc.ui.adapter.e e9 = this.v;
        lo.f f9 = this.w;
        ORPlayerView oRPlayerView = this.x;
        PagerLayoutManager pagerLayoutManager = this.t;
        this.u = object2 = new com.transsion.shorttv_pugc.ui.widget.u(this, e9, f9, oRPlayerView, pagerLayoutManager);
        object = this.t;
        if (object != null) {
            ((PagerLayoutManager)object).X((gt.a)object2);
        }
        if ((object2 = (ms.c0)this.getMViewBinding()) != null && (object2 = ((ms.c0)object2).c) != null) {
            object = this.t;
            ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object);
        }
        if ((object2 = (ms.c0)this.getMViewBinding()) != null && (object2 = ((ms.c0)object2).c) != null) {
            object = this.v;
            ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object);
        }
        if ((object2 = (ms.c0)this.getMViewBinding()) != null && (object2 = ((ms.c0)object2).c) != null) {
            object = this.I;
            ((RecyclerView)object2).addOnScrollListener((RecyclerView$r)object);
        }
        if ((object2 = (ms.c0)this.getMViewBinding()) != null && (object2 = ((ms.c0)object2).c) != null) {
            object = new t(this);
            ((View)object2).post((Runnable)object);
        }
        object2 = com.transsion.shorttv_pugc.utils.e.c.a();
        object = this.requireActivity();
        Intrinsics.g(object, string2);
        ((com.transsion.shorttv_pugc.utils.e)object2).e((FragmentActivity)object);
    }

    public static /* synthetic */ Unit j0(ShortTvDetailListFragment shortTvDetailListFragment, Pair pair) {
        return ShortTvDetailListFragment.H0(shortTvDetailListFragment, pair);
    }

    public static /* synthetic */ void k0(ShortTvDetailListFragment shortTvDetailListFragment) {
        ShortTvDetailListFragment.B0(shortTvDetailListFragment);
    }

    public static /* synthetic */ Unit l0(ShortTvDetailListFragment shortTvDetailListFragment, ShorttvModel$UGCVideo shorttvModel$UGCVideo) {
        return ShortTvDetailListFragment.G0(shortTvDetailListFragment, shorttvModel$UGCVideo);
    }

    private final void loadData() {
        Object object = this.z0().A().f();
        if (object == null) {
            int n8;
            object = this.z0();
            Object object2 = this.l;
            String string2 = this.m;
            String string3 = this.n;
            ((ShortTvViewModel)object).Y((String)object2, string2, string3);
            object = this.n;
            if (object != null && (n8 = object.length()) != 0) {
                object2 = androidx.lifecycle.v.a(this);
                n8 = 0;
                object = null;
                ShortTvDetailListFragment$loadData$1 shortTvDetailListFragment$loadData$1 = new ShortTvDetailListFragment$loadData$1(this, null);
                int n9 = 3;
                boolean bl = false;
                string2 = null;
                string3 = null;
                kotlinx.coroutines.i.d((n0)object2, null, null, shortTvDetailListFragment$loadData$1, n9, null);
            }
        } else {
            object = this.z0().r();
            if (object != null) {
                Integer n10 = (Integer)this.z0().s().f();
                int n11 = 1;
                int n12 = n10 != null ? n10 : n11;
                n12 = Math.max(n11, n12);
                n11 = n12 + 10;
                ShortTvViewModel shortTvViewModel = this.z0();
                shortTvViewModel.Z((String)object, n12, n11);
            }
        }
    }

    public static /* synthetic */ void m0(ShortTvDetailListFragment shortTvDetailListFragment, DefaultView defaultView, View view) {
        ShortTvDetailListFragment.w0(shortTvDetailListFragment, defaultView, view);
    }

    public static /* synthetic */ void n0(ShortTvDetailListFragment shortTvDetailListFragment, int n8) {
        ShortTvDetailListFragment.O0(shortTvDetailListFragment, n8);
    }

    public static final /* synthetic */ String o0(ShortTvDetailListFragment shortTvDetailListFragment) {
        return shortTvDetailListFragment.n;
    }

    public static final /* synthetic */ com.transsion.shorttv_pugc.ui.adapter.e p0(ShortTvDetailListFragment shortTvDetailListFragment) {
        return shortTvDetailListFragment.v;
    }

    public static final /* synthetic */ lo.f q0(ShortTvDetailListFragment shortTvDetailListFragment) {
        return shortTvDetailListFragment.w;
    }

    public static final /* synthetic */ String r0(ShortTvDetailListFragment shortTvDetailListFragment) {
        return shortTvDetailListFragment.p;
    }

    public static final /* synthetic */ String s0(ShortTvDetailListFragment shortTvDetailListFragment) {
        return shortTvDetailListFragment.l;
    }

    private final void scrollToPosition(int n8) {
        boolean bl;
        this.j = bl = true;
        Object object = (ms.c0)this.getMViewBinding();
        if (object != null && (object = ((ms.c0)object).c) != null) {
            ((RecyclerView)object).scrollToPosition(n8);
        }
        if ((object = (ms.c0)this.getMViewBinding()) != null && (object = ((ms.c0)object).c) != null) {
            b0 b02 = new b0(this, n8);
            ((View)object).post(b02);
        }
    }

    private final void showEmpty() {
        this.hideLoading();
        Object object = this.v;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            object = (Collection)object;
            boolean bl = object.isEmpty();
            boolean bl2 = true;
            if ((bl ^= bl2) == bl2) {
                return;
            }
        }
        object = this.requireContext();
        Object object2 = "requireContext(...)";
        Intrinsics.g(object, (String)object2);
        object = this.getEmptyView((Context)object);
        if (object != null && (object2 = this.v) != null) {
            ((BaseQuickAdapter)object2).Y0((View)object);
        }
    }

    public static final /* synthetic */ ShortTvViewModel t0(ShortTvDetailListFragment shortTvDetailListFragment) {
        return shortTvDetailListFragment.z0();
    }

    public static final /* synthetic */ void u0(ShortTvDetailListFragment shortTvDetailListFragment) {
        shortTvDetailListFragment.R0();
    }

    private final void v0() {
        Object object = (Integer)this.z0().s().f();
        if (object != null) {
            String string2;
            int n8 = ((Number)object).intValue();
            int n9 = n8 + 1;
            Object object2 = this.v;
            Object object3 = null;
            if (object2 != null) {
                string2 = null;
                int n10 = 2;
                object3 = com.transsion.shorttv_pugc.ui.adapter.e.R1((com.transsion.shorttv_pugc.ui.adapter.e)object2, n9, false, n10, null);
            }
            if (object3 != null) {
                this.z0().c0(n9);
                object3 = lg.a.a;
                string2 = this.y;
                object2 = new StringBuilder();
                ((StringBuilder)object2).append("autoPlayNext  currentEp:");
                ((StringBuilder)object2).append(n8);
                object = "  nextEp:";
                ((StringBuilder)object2).append((String)object);
                ((StringBuilder)object2).append(n9);
                String string3 = ((StringBuilder)object2).toString();
                int n11 = 4;
                a$a.f((a$a)object3, string2, string3, false, n11, null);
            }
        }
    }

    private static final void w0(ShortTvDetailListFragment shortTvDetailListFragment, DefaultView defaultView, View view) {
        shortTvDetailListFragment.loadData();
        defaultView.setVisibility(8);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final ot.d x0() {
        boolean bl;
        Integer n8 = (Integer)this.z0().s().f();
        String string2 = null;
        if (n8 == null) return null;
        int n9 = n8;
        Object object = this.z0().p();
        Object object2 = this.w;
        if (object2 == null) return null;
        object2 = this.x;
        if (object2 == null) {
            return null;
        }
        ArrayList<Object> arrayList = new ArrayList<Object>();
        object = ((Iterable)object).iterator();
        Object object3 = null;
        while (bl = object.hasNext()) {
            object2 = (ShorttvModel$UGCVideo)object.next();
            int n10 = ((ShorttvModel$UGCVideo)object2).getEp();
            if (n10 == n9) {
                object3 = object2;
            }
            arrayList.add(object2);
        }
        ORPlayerView oRPlayerView = this.x;
        Intrinsics.e(oRPlayerView);
        lo.f f9 = this.w;
        Intrinsics.e(f9);
        if (object3 == null || (object = ((ShorttvModel$UGCVideo)object3).getUgcVideoId()) == null) {
            object = "";
        }
        Object object4 = object;
        int n11 = object3 != null ? ((ShorttvModel$UGCVideo)object3).getEp() : 1;
        int n12 = n11;
        String string3 = this.getPageName();
        if (object3 != null) {
            string2 = ((ShorttvModel$UGCVideo)object3).getOps();
        }
        String string4 = this.z;
        return new ot.d(oRPlayerView, f9, (String)object4, n12, string3, string2, string4, arrayList, (ShorttvModel$UGCVideo)object3);
    }

    private final ShortTvViewModel z0() {
        return (ShortTvViewModel)this.s.getValue();
    }

    public final void K0() {
        ShortTvEpisodeListDialog shortTvEpisodeListDialog = this.i;
        if (shortTvEpisodeListDialog == null) {
            Object object = this.p;
            this.i = shortTvEpisodeListDialog = new ShortTvEpisodeListDialog((String)object);
            object = this.getChildFragmentManager();
            Intrinsics.g(object, "getChildFragmentManager(...)");
            String string2 = "preload";
            shortTvEpisodeListDialog.show((FragmentManager)object, string2);
            shortTvEpisodeListDialog = this.i;
            if (shortTvEpisodeListDialog != null) {
                shortTvEpisodeListDialog.dismissAllowingStateLoss();
            }
        }
    }

    public final void L0() {
        Object object;
        boolean bl;
        Object object2;
        boolean bl2;
        Object object3 = this.z0().N();
        if (object3 != null && (bl2 = object3.f((g)(object2 = this.w))) == (bl = true)) {
            object3 = this.z0().N();
            if (object3 != null && (bl2 = object3.e((g)(object = this.w))) == bl) {
                object3 = lg.a.a;
                object = this.y;
                ((a$a)object3).c((String)object, " \u64ad\u653e\u5668\u5728\u7f13\u5b58\u4e2d\uff0c\u8fd9\u91cc\u4e0d\u80fdrelease", bl);
                return;
            }
            object3 = this.w;
            if (object3 != null) {
                object3.stop();
            }
            if ((object3 = this.w) != null) {
                object3.release();
            }
        }
        object2 = lg.a.a;
        object = this.y;
        int n8 = 4;
        String string2 = "onDestroy  removePlayerListener";
        a$a.f((a$a)object2, (String)object, string2, false, n8, null);
        object3 = this.w;
        if (object3 != null) {
            object3.removePlayerListener(this);
        }
        if ((object3 = this.z0().L()) != null) {
            object3.c();
        }
        if ((object3 = this.C) != null) {
            ((DeviceKeyMonitor)object3).b();
        }
    }

    public final void N0(int n8) {
        Object object = this.u;
        if (object != null) {
            Object object2;
            int n9 = ((com.transsion.shorttv_pugc.ui.widget.u)object).g();
            int n10 = ShortTvExtKt.d(n8);
            String string2 = "scrollToEpisode current:";
            Integer n11 = null;
            if (n9 == n10) {
                a$a a$a = lg.a.a;
                String string3 = this.y;
                object = this.u;
                if (object != null) {
                    n9 = ((com.transsion.shorttv_pugc.ui.widget.u)object).g();
                    n11 = n9;
                }
                object = new StringBuilder();
                ((StringBuilder)object).append(string2);
                ((StringBuilder)object).append(n11);
                ((StringBuilder)object).append(" == ");
                ((StringBuilder)object).append(n8);
                String string4 = ((StringBuilder)object).toString();
                a$a.f(a$a, string3, string4, false, 4, null);
                return;
            }
            if (n8 >= 0 && n8 <= (n10 = (object2 = this.z0().p()).size())) {
                object2 = this.z0().p();
                n10 = object2.size();
                if (n9 >= n10) {
                    return;
                }
                object = this.u;
                if (object != null) {
                    n10 = 1;
                    ((com.transsion.shorttv_pugc.ui.widget.u)object).k(n10 != 0);
                }
                n8 = ShortTvExtKt.d(n8);
                this.scrollToPosition(n8);
                return;
            }
            object = lg.a.a;
            object2 = this.y;
            Object object3 = this.u;
            if (object3 != null) {
                n8 = ((com.transsion.shorttv_pugc.ui.widget.u)object3).g();
                n11 = n8;
            }
            object3 = new StringBuilder();
            ((StringBuilder)object3).append(string2);
            ((StringBuilder)object3).append(n11);
            ((StringBuilder)object3).append(" over bounds");
            string2 = ((StringBuilder)object3).toString();
            int n12 = 4;
            Object var8_9 = null;
            n11 = null;
            a$a.f((a$a)object, (String)object2, string2, false, n12, null);
        }
    }

    public final void P0(boolean bl) {
        this.B = bl;
    }

    public final void Q0() {
        Object object;
        ShortTvEpisodeListDialog shortTvEpisodeListDialog = this.i;
        if (shortTvEpisodeListDialog == null) {
            object = this.p;
            this.i = shortTvEpisodeListDialog = new ShortTvEpisodeListDialog((String)object);
        }
        if ((shortTvEpisodeListDialog = this.i) != null) {
            object = this.getChildFragmentManager();
            Intrinsics.g(object, "getChildFragmentManager(...)");
            String string2 = "immComment";
            shortTvEpisodeListDialog.show((FragmentManager)object, string2);
        }
    }

    public final void S0() {
        long l8 = System.currentTimeMillis();
        long l9 = this.k;
        long l10 = 3500L;
        long l11 = (l9 = l8 - l9) - l10;
        long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (l12 > 0) {
            this.k = l8;
            h h9 = com.transsion.shorttv_pugc.base.widget.toast.core.h.a;
            int n8 = R$string.short_tv_no_network_toast;
            h9.h(n8);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void T0(boolean bl) {
        Throwable throwable2;
        Object object;
        block8: {
            Object object2;
            block5: {
                boolean bl2;
                Object object3;
                block7: {
                    ViewParent viewParent;
                    block6: {
                        try {
                            object = Result.Companion;
                            object = this.getActivity();
                            if (object == null) return;
                            boolean bl3 = ((Activity)object).isDestroyed();
                            if (bl3) return;
                            bl3 = ((Activity)object).isFinishing();
                            if (bl3) {
                                return;
                            }
                            object3 = this.z0();
                            object3 = ((ShortTvViewModel)object3).N();
                            object2 = null;
                            if (object3 == null) break block5;
                            viewParent = this.x;
                            if (viewParent != null) {
                                viewParent = viewParent.getParent();
                                break block6;
                            }
                            bl2 = false;
                            viewParent = null;
                        }
                        catch (Throwable throwable2) {}
                    }
                    boolean bl4 = viewParent instanceof ViewGroup;
                    if (!bl4) break block7;
                    object2 = viewParent;
                    object2 = viewParent;
                    break block8;
                }
                bl2 = true;
                object3.a((FragmentActivity)object, bl2, bl, (ViewGroup)object2);
                object2 = Unit.a;
            }
            Result.constructor-impl(object2);
            return;
        }
        object = Result.Companion;
        Object object4 = ResultKt.a(throwable2);
        Result.constructor-impl(object4);
    }

    public void canNonSubscriberPlay(boolean bl, int n8, int n9, mo.d d9) {
        f$a.a(this, bl, n8, n9, d9);
    }

    public final String getPageName() {
        return "/ugc_shorts/detail";
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public final void hideLoading() {
        Object object = (ms.c0)this.getMViewBinding();
        if (object != null && (object = ((ms.c0)object).b) != null) {
            b.b((View)object);
        }
        object = this.E;
        int n8 = ((ShortTvDetailListFragment$d)object).b();
        ((Handler)object).removeMessages(n8);
    }

    public void initListener() {
    }

    public void initPlayer() {
        f$a.b(this);
    }

    public void initViewData() {
        this.initView();
        this.startLoading();
        this.loadData();
    }

    public void initViewModel() {
        LiveData liveData = this.z0().A();
        Object object = this.getViewLifecycleOwner();
        Object object2 = new u(this);
        ShortTvDetailListFragment$f shortTvDetailListFragment$f = new ShortTvDetailListFragment$f((Function1)object2);
        liveData.j((androidx.lifecycle.u)object, shortTvDetailListFragment$f);
        liveData = this.z0().u();
        object = this.getViewLifecycleOwner();
        object2 = new v(this);
        shortTvDetailListFragment$f = new ShortTvDetailListFragment$f((Function1)object2);
        liveData.j((androidx.lifecycle.u)object, shortTvDetailListFragment$f);
        liveData = this.z0().s();
        object = new w(this);
        object2 = new ShortTvDetailListFragment$f((Function1)object);
        liveData.j(this, (c0)object2);
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public void logPause() {
        super.logPause();
        long l8 = this.F;
        long l9 = 0L;
        long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        if (l10 != false) {
            l8 = SystemClock.elapsedRealtime();
            l9 = this.F;
            l8 -= l9;
            d d9 = this.z0().M();
            if (d9 != null) {
                String string2 = this.getPageName();
                Long l11 = l8;
                Context context = this.getContext();
                d9.a(string2, l11, context);
            }
        }
    }

    public void logResume() {
        long l8;
        super.logResume();
        this.F = l8 = SystemClock.elapsedRealtime();
    }

    public hj.b newLogViewConfig() {
        hj.b b9 = new hj.b("/ugc_shorts/detail", false, 2, null);
        return b9;
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(ao.e e9) {
        f$a.c(this, e9);
    }

    public void onBufferedPosition(long l8, ao.e e9) {
        f$a.d(this, l8, e9);
    }

    public void onCompletion(ao.e e9) {
        f$a.e(this, e9);
        this.v0();
    }

    public void onConnected(Network object, NetworkCapabilities object2) {
        int n8;
        Intrinsics.h(object, "network");
        String string2 = "networkCapabilities";
        Intrinsics.h(object2, string2);
        super.onConnected((Network)object, (NetworkCapabilities)object2);
        object = this.y;
        object2 = "onConnected";
        Log.e((String)object, (String)object2);
        object = this.z0().r();
        if (object == null || (n8 = object.length()) == 0) {
            this.loadData();
        }
        if ((object = this.u) != null) {
            ((com.transsion.shorttv_pugc.ui.widget.u)object).i();
        }
        if ((object = this.G) != null && (object = this.w) != null) {
            object.prepare();
        }
    }

    /*
     * WARNING - void declaration
     */
    public void onCreate(Bundle object) {
        Object object2;
        int n8;
        void var5_11;
        String string2;
        super.onCreate((Bundle)object);
        this.z = object = hj.i.a.i();
        object = this.getArguments();
        boolean bl = false;
        Object object3 = null;
        if (object != null) {
            string2 = "id";
            object = ((BaseBundle)object).getString(string2);
        } else {
            boolean n82 = false;
            object = null;
        }
        this.l = object;
        object = this.getArguments();
        if (object != null) {
            string2 = "subjectId";
            object = ((BaseBundle)object).getString(string2);
        } else {
            boolean bl2 = false;
            object = null;
        }
        this.m = object;
        object = this.getArguments();
        if (object != null) {
            string2 = "collectionId";
            object = ((BaseBundle)object).getString(string2);
        } else {
            boolean bl3 = false;
            object = null;
        }
        this.n = object;
        object = this.getArguments();
        if (object != null) {
            string2 = "fromOptId";
            object = ((BaseBundle)object).getString(string2);
        } else {
            boolean bl4 = false;
            object = null;
        }
        this.o = object;
        object = this.getArguments();
        string2 = "ops";
        if (object != null) {
            object3 = ((BaseBundle)object).getString(string2);
        }
        this.p = object3;
        object = this.getArguments();
        if (object != null) {
            object3 = "ugc_without_history";
            boolean bl5 = ((BaseBundle)object).getBoolean((String)object3);
        } else {
            boolean bl6 = false;
            object = null;
        }
        this.r = var5_11;
        object = this.z0();
        object3 = this.p;
        ((ShortTvViewModel)object).g0((String)object3);
        object = this.z0();
        bl = this.r;
        ((ShortTvViewModel)object).h0(bl);
        object = this.l;
        if (object == null || (n8 = object.length()) == 0) {
            object = this.requireActivity();
            ((Activity)object).finish();
        }
        if ((object = this.z0().L()) != null) {
            object3 = this.H;
            object.d((j)object3);
        }
        if ((object = this.getContext()) != null) {
            object2 = new ShortTvDetailListFragment$e(this);
            this.C = object3 = new DeviceKeyMonitor((Context)object, (DeviceKeyMonitor$b)object2);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            object2 = this.n;
            ((HashMap)object).put("belong_to_collection_id", object2);
            object2 = this.l;
            ((HashMap)object).put("content_id", object2);
            object3 = this.p;
            ((HashMap)object).put(string2, object3);
            object3 = "content_type";
            string2 = "ugc_video";
            ((HashMap)object).put(object3, string2);
        }
        if ((object = this.getLogViewConfig()) != null) {
            object3 = this.p;
            ((hj.b)object).n((String)object3);
        }
    }

    public void onDestroy() {
        DeviceKeyMonitor deviceKeyMonitor = this.C;
        if (deviceKeyMonitor != null) {
            deviceKeyMonitor.b();
        }
        super.onDestroy();
    }

    public void onDestroyView() {
        super.onDestroyView();
    }

    public void onFocusChange(boolean bl) {
        f$a.g(this, bl);
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        boolean bl2 = this.isResumed();
        if (bl2) {
            if (bl) {
                lo.f f9 = this.w;
                if (f9 != null) {
                    f9.pause();
                }
                this.logPause();
            } else {
                lo.f f10 = this.w;
                if (f10 != null) {
                    f10.play();
                }
                this.logResume();
            }
        }
    }

    public void onIsPlayingChanged(boolean bl) {
        f$a.h(this, bl);
    }

    public void onLoadingBegin(ao.e e9) {
        f$a.i(this, e9);
    }

    public void onLoadingEnd(ao.e e9) {
        f$a.k(this, e9);
    }

    public void onLoadingProgress(int n8, float f9, ao.e e9) {
        f$a.m(this, n8, f9, e9);
    }

    public void onLoopingStart() {
        f$a.o(this);
    }

    public void onMediaItemTransition(String string2) {
        int n8;
        ShortTvDetailListFragment shortTvDetailListFragment = this;
        this.j = n8 = 1;
        Object object = (Integer)this.z0().s().f();
        if (object != null) {
            n8 = (Integer)object;
            Object object2 = this.v;
            if (object2 != null) {
                int n9 = 2;
                Object object3 = null;
                boolean bl = false;
                n8 = com.transsion.shorttv_pugc.ui.adapter.e.T1((com.transsion.shorttv_pugc.ui.adapter.e)object2, n8, false, n9, null);
                object2 = this.v;
                if (object2 != null && (object2 = (ShorttvModel$UGCVideo)((BaseQuickAdapter)object2).f0(n8)) != null) {
                    int n10 = -1;
                    if (n8 == n10) {
                        return;
                    }
                    object2 = this.v;
                    if (object2 == null || (object2 = ((BaseQuickAdapter)object2).getData()) == null) {
                        object2 = new ArrayList();
                    }
                    int n11 = n8 + 1;
                    Object object4 = object2 = CollectionsKt.l0(object2, n11);
                    object4 = (ShorttvModel$UGCVideo)object2;
                    if (object4 == null) {
                        return;
                    }
                    a$a a$a = lg.a.a;
                    Object object5 = shortTvDetailListFragment.y;
                    object2 = new StringBuilder();
                    ((StringBuilder)object2).append("onMediaItemTransition uuid:");
                    object3 = string2;
                    ((StringBuilder)object2).append(string2);
                    ((StringBuilder)object2).append(" nextItem:");
                    ((StringBuilder)object2).append(object4);
                    object3 = ((StringBuilder)object2).toString();
                    int n12 = 4;
                    object2 = a$a;
                    a$a.f(a$a, (String)object5, (String)object3, false, n12, null);
                    n10 = ((ShorttvModel$UGCVideo)object4).isDataNotComplete() ? 1 : 0;
                    if (n10 != 0) {
                        object = shortTvDetailListFragment.w;
                        if (object != null) {
                            object.pause();
                        }
                    } else {
                        View view;
                        object2 = shortTvDetailListFragment.v;
                        if (object2 != null) {
                            ((RecyclerView$Adapter)object2).notifyItemInserted(n8);
                        }
                        if ((object = shortTvDetailListFragment.u) != null && (view = ((com.transsion.shorttv_pugc.ui.widget.u)object).f()) != null) {
                            Object object6;
                            n8 = view instanceof com.transsion.shorttv_pugc.ui.widget.a;
                            if (n8 != 0) {
                                Object object7 = view;
                                object7 = (f)((Object)view);
                                object = ((ShorttvModel$UGCVideo)object4).getUgcVideoId();
                                if (object == null) {
                                    object = "";
                                }
                                object7.onMediaItemTransition((String)object);
                                object = view;
                                object = (com.transsion.shorttv_pugc.ui.widget.a)((Object)view);
                                object3 = n11;
                                int n13 = 128;
                                n12 = 0;
                                object2 = object4;
                                object5 = this;
                                Object object8 = object7;
                                object6 = object4;
                                object4 = view;
                                view = null;
                                com.transsion.shorttv_pugc.ui.widget.a$a.a((com.transsion.shorttv_pugc.ui.widget.a)object, (ShorttvModel$UGCVideo)object2, this, (Integer)object3, false, null, null, false, false, n13, null);
                                object = shortTvDetailListFragment.u;
                                if (object != null) {
                                    ((com.transsion.shorttv_pugc.ui.widget.u)object).d(n11, false, (View)object4);
                                }
                                if ((object = shortTvDetailListFragment.w) != null) {
                                    bl = object.isPlaying();
                                }
                                object5 = shortTvDetailListFragment.y;
                                object = new StringBuilder();
                                ((StringBuilder)object).append("onMediaItemTransition  isPlaying:");
                                ((StringBuilder)object).append(bl);
                                object3 = ((StringBuilder)object).toString();
                                n12 = 4;
                                object2 = a$a;
                                a$a.f(a$a, (String)object5, (String)object3, false, n12, null);
                                if (bl) {
                                    object8.onRenderFirstFrame();
                                }
                            } else {
                                object6 = object4;
                            }
                            object = this.z0();
                            n10 = ((ShorttvModel$UGCVideo)object6).getEp();
                            ((ShortTvViewModel)object).c0(n10);
                        }
                    }
                }
            }
        }
    }

    public void onPause() {
        super.onPause();
        this.M0();
    }

    public void onPictureInPictureModeChanged(boolean bl) {
        e e9;
        super.onPictureInPictureModeChanged(bl);
        ot.d d9 = this.x0();
        if (d9 != null && (e9 = this.z0().N()) != null) {
            FragmentActivity fragmentActivity = this.getActivity();
            e9.g(bl, fragmentActivity, d9);
        }
    }

    public void onPlayError(PlayError playError, ao.e e9) {
        Intrinsics.h(playError, "errorInfo");
        f$a.q(this, playError, e9);
        this.G = playError;
    }

    public void onPlayerRelease(ao.e e9) {
        f$a.t(this, e9);
    }

    public void onPlayerReset() {
        f$a.v(this);
    }

    public void onPrepare(ao.e e9) {
        f$a.w(this, e9);
        this.G = null;
    }

    public void onProgress(long l8, ao.e e9) {
        f$a.y(this, l8, e9);
    }

    public void onRenderFirstFrame() {
        f$a.A(this);
    }

    public void onResume() {
        super.onResume();
    }

    public void onSetDataSource() {
        f$a.B(this);
    }

    public void onStop() {
        super.onStop();
    }

    public void onTracksAudioBitrateChange(int n8) {
        f$a.C(this, n8);
    }

    public void onTracksChange(c c9) {
        f$a.D(this, c9);
    }

    public void onTracksVideoBitrateChange(int n8) {
        f$a.E(this, n8);
    }

    public void onVideoPause(ao.e e9) {
        f$a.F(this, e9);
        this.T0(false);
        this.hideLoading();
    }

    public void onVideoSizeChanged(int n8, int n9) {
        f$a.H(this, n8, n9);
    }

    public void onVideoStart(ao.e e9) {
        f$a.I(this, e9);
        this.T0(true);
    }

    public void retryLoadData() {
    }

    public void setOnSeekCompleteListener() {
        f$a.K(this);
    }

    public final void startLoading() {
        ShortTvDetailListFragment$d shortTvDetailListFragment$d = this.E;
        int n8 = shortTvDetailListFragment$d.b();
        boolean bl = shortTvDetailListFragment$d.hasMessages(n8);
        if (!bl) {
            shortTvDetailListFragment$d = this.E;
            n8 = shortTvDetailListFragment$d.b();
            ShortTvDetailListFragment$d shortTvDetailListFragment$d2 = this.E;
            long l8 = shortTvDetailListFragment$d2.a();
            shortTvDetailListFragment$d.sendEmptyMessageDelayed(n8, l8);
        }
    }

    public ms.c0 y0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = ms.c0.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }
}

