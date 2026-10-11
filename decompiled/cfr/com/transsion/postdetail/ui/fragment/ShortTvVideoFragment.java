/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.app.Activity;
import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$b0;
import androidx.recyclerview.widget.RecyclerView$m;
import bo.d;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.tn.lib.view.DefaultView;
import com.tn.lib.view.DefaultView$DefaultViewStyle;
import com.tn.lib.view.DefaultView$ModelStyle;
import com.tn.lib.view.r;
import com.tn.lib.widget.R$mipmap;
import com.transsion.ad.bidding.nativead.BiddingListManager;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baseui.activity.k;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.memberapi.IMemberApi;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.ShortTVItem;
import com.transsion.moviedetailapi.bean.ShortTVRespData;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.Video;
import com.transsion.player.config.RenderType;
import com.transsion.player.orplayer.g;
import com.transsion.player.orplayer.g$a;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.control.SubjectVideoPagerChangeControl;
import com.transsion.postdetail.control.a;
import com.transsion.postdetail.helper.ShortTvImmVideoHelper;
import com.transsion.postdetail.ui.adapter.l;
import com.transsion.postdetail.ui.fragment.ShortTvVideoFragment$a;
import com.transsion.postdetail.ui.fragment.ShortTvVideoFragment$b;
import com.transsion.postdetail.ui.fragment.ShortTvVideoFragment$c;
import com.transsion.postdetail.ui.fragment.ShortTvVideoFragment$d;
import com.transsion.postdetail.ui.fragment.ShortTvVideoFragment$special$$inlined$viewModels$default$1;
import com.transsion.postdetail.ui.fragment.ShortTvVideoFragment$special$$inlined$viewModels$default$2;
import com.transsion.postdetail.ui.fragment.ShortTvVideoFragment$special$$inlined$viewModels$default$3;
import com.transsion.postdetail.ui.fragment.h5;
import com.transsion.postdetail.ui.fragment.i5;
import com.transsion.postdetail.ui.fragment.j5;
import com.transsion.postdetail.ui.fragment.k5;
import com.transsion.postdetail.ui.fragment.l5;
import com.transsion.postdetail.ui.fragment.m5;
import com.transsion.postdetail.ui.fragment.n5;
import com.transsion.postdetail.ui.fragment.o5;
import com.transsion.postdetail.ui.fragment.p5;
import com.transsion.postdetail.ui.fragment.q5;
import com.transsion.postdetail.ui.fragment.r5;
import com.transsion.postdetail.ui.fragment.s5;
import com.transsion.postdetail.ui.fragment.t5;
import com.transsion.postdetail.ui.fragment.u5;
import com.transsion.postdetail.ui.view.ImmVideoLoadMoreView;
import com.transsion.postdetail.ui.view.ImmVideoNoNetworkView;
import com.transsion.postdetail.viewmodel.x;
import com.transsion.shorttv.base.pager.PagerLayoutManager;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import jg.c;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.n0;
import lg.a$a;
import nh.m;
import nh.n;
import r6.f;
import so.u;
import ty.b;
import uh.b$a;
import zm.e;

public final class ShortTvVideoFragment
extends BaseFragment
implements e {
    public static final ShortTvVideoFragment$a u;
    private String a;
    private String b;
    private int c;
    private boolean d;
    private String e;
    private String f;
    private int g;
    private boolean h;
    private final Lazy i;
    private PagerLayoutManager j;
    private SubjectVideoPagerChangeControl k;
    private l l;
    private g m;
    private ORPlayerView n;
    private boolean o;
    private boolean p;
    private boolean q;
    private int r;
    private long s;
    private BiddingListManager t;

    static {
        ShortTvVideoFragment$a shortTvVideoFragment$a;
        u = shortTvVideoFragment$a = new ShortTvVideoFragment$a(null);
    }

    public ShortTvVideoFragment() {
        Object object = "";
        this.a = object;
        this.b = object;
        this.f = "1";
        this.g = 5;
        object = new ShortTvVideoFragment$special$$inlined$viewModels$default$1(this);
        KClass kClass = Reflection.b(x.class);
        ShortTvVideoFragment$special$$inlined$viewModels$default$2 shortTvVideoFragment$special$$inlined$viewModels$default$2 = new ShortTvVideoFragment$special$$inlined$viewModels$default$2((Function0)object);
        ShortTvVideoFragment$special$$inlined$viewModels$default$3 shortTvVideoFragment$special$$inlined$viewModels$default$3 = new ShortTvVideoFragment$special$$inlined$viewModels$default$3((Function0)object, this);
        this.i = object = FragmentViewModelLazyKt.a(this, kClass, shortTvVideoFragment$special$$inlined$viewModels$default$2, shortTvVideoFragment$special$$inlined$viewModels$default$3);
        this.p = true;
        this.r = -1;
    }

    private static final void A0(ShortTvVideoFragment shortTvVideoFragment) {
        shortTvVideoFragment.loadMore();
    }

    private static final void B0(ShortTvVideoFragment object) {
        ((ShortTvVideoFragment)object).o = false;
        object = ((ShortTvVideoFragment)object).l;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((f)object).v();
        }
    }

    private static final void C0(ShortTvVideoFragment shortTvVideoFragment, View view) {
        shortTvVideoFragment.requireActivity().finish();
    }

    private static final Unit D0(ShortTvVideoFragment object, ShortTVRespData object2) {
        int n8 = 0;
        ((ShortTvVideoFragment)object).o = false;
        if (object2 == null) {
            int n9;
            object2 = ((ShortTvVideoFragment)object).l;
            if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null && (n9 = object2.size()) == 0) {
                object2 = nh.m.a;
                n9 = ((m)object2).e() ? 1 : 0;
                if (n9 != 0) {
                    ((ShortTvVideoFragment)object).showEmpty();
                } else {
                    ((ShortTvVideoFragment)object).showNotNetError();
                }
            } else {
                object2 = ((ShortTvVideoFragment)object).l;
                if (object2 != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null && (n9 = (int)(((f)object2).r() ? 1 : 0)) == (n8 = 1) && (object = ((ShortTvVideoFragment)object).l) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                    ((f)object).v();
                }
            }
        } else {
            ((ShortTvVideoFragment)object).K0((ShortTVRespData)object2);
        }
        return Unit.a;
    }

    private static final Unit E0(ShortTvVideoFragment object, String object2) {
        String string2 = "0";
        boolean bl = TextUtils.equals(string2, (CharSequence)object2);
        if (bl) {
            object2 = ty.b.a.a();
            string2 = ((ShortTvVideoFragment)object).a;
            ((b)object2).e(string2);
            object = ((Fragment)object).getActivity();
            if (object != null) {
                ((Activity)object).finish();
            }
        } else {
            object2 = uh.b.a;
            if ((object = ((Fragment)object).getActivity()) != null) {
                int n8 = R$string.delete_post_failed;
                object = ((Context)object).getString(n8);
            } else {
                object = null;
            }
            ((b$a)object2).e((CharSequence)object);
        }
        return Unit.a;
    }

    private static final Unit F0(ShortTvVideoFragment shortTvVideoFragment, List collection) {
        boolean bl;
        if ((collection = (Collection)collection) != null && !(bl = collection.isEmpty())) {
            collection = CollectionsKt.U0(collection);
            ShortTVRespData shortTVRespData = new ShortTVRespData((List)collection, null, false);
            shortTvVideoFragment.K0(shortTVRespData);
        } else {
            shortTvVideoFragment.showProgress();
            shortTvVideoFragment.loadData();
        }
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final Unit G0(ShortTvVideoFragment shortTvVideoFragment, Integer n8) {
        try {
            int n9 = n8;
            if (n9 < 0) return Unit.a;
            Object object = shortTvVideoFragment.k;
            if (object != null) {
                ((SubjectVideoPagerChangeControl)object).r();
            }
            if ((object = shortTvVideoFragment.l) != null) {
                Intrinsics.e(n8);
                int n10 = n8;
                ((BaseQuickAdapter)object).G0(n10);
            }
            object = shortTvVideoFragment.getMViewBinding();
            if ((object = (u)object) == null) return Unit.a;
            object = ((u)object).d;
            if (object == null) return Unit.a;
            l5 l52 = new l5(shortTvVideoFragment, n8);
            ((View)object).post(l52);
            return Unit.a;
        }
        catch (Throwable throwable) {
            return Unit.a;
        }
    }

    private static final void H0(ShortTvVideoFragment object, Integer n8) {
        boolean bl;
        Object object2 = (u)((BaseFragment)object).getMViewBinding();
        View view = null;
        if (object2 != null && (object2 = ((u)object2).d) != null) {
            int n9;
            Object object3 = ((ShortTvVideoFragment)object).l;
            if (object3 != null) {
                n9 = ((BaseQuickAdapter)object3).a0();
                Intrinsics.e(n8);
                int n10 = n8;
                object3 = n9 += n10;
            } else {
                object3 = n8;
            }
            Intrinsics.e(object3);
            n9 = ((Number)object3).intValue();
            object2 = ((RecyclerView)object2).findViewHolderForAdapterPosition(n9);
        } else {
            bl = false;
            object2 = null;
        }
        object = ((ShortTvVideoFragment)object).k;
        if (object != null) {
            Intrinsics.e(n8);
            int n11 = n8;
            if (object2 != null) {
                view = ((RecyclerView$b0)object2).itemView;
            }
            bl = true;
            ((SubjectVideoPagerChangeControl)object).f(n11, bl, view);
        }
    }

    private final void I0(Context context) {
        ShortTvImmVideoHelper.k.a().v(context);
    }

    private static final void J0(ShortTvVideoFragment object, int n8) {
        Object object2 = ((ShortTvVideoFragment)object).j;
        if (object2 != null) {
            Object object3 = ((PagerLayoutManager)object2).T();
            boolean bl = true;
            if (object3 == null) {
                int n9 = ((RecyclerView$m)object2).getChildCount();
                Object var7_7 = null;
                for (int i8 = 0; i8 < n9; ++i8) {
                    int n10;
                    View view = ((RecyclerView$m)object2).getChildAt(i8);
                    if (view == null || (n10 = ((RecyclerView$m)object2).getPosition(view)) != n8) continue;
                    a$a a$a = lg.a.a;
                    object2 = new StringBuilder();
                    object3 = "initView\uff0c scrollToPosition \uff1a";
                    ((StringBuilder)object2).append((String)object3);
                    ((StringBuilder)object2).append(n8);
                    object2 = ((StringBuilder)object2).toString();
                    String[] stringArray = new String[]{object2};
                    int n11 = 4;
                    String string2 = "ShortTvImmVideoPlayer";
                    a$a.r(a$a, string2, stringArray, false, n11, null);
                    object = ((ShortTvVideoFragment)object).k;
                    if (object != null) {
                        ((SubjectVideoPagerChangeControl)object).f(n8, bl, view);
                    }
                    return;
                }
            } else {
                a$a a$a = lg.a.a;
                object2 = new StringBuilder();
                String string3 = "initView2\uff0c scrollToPosition \uff1a";
                ((StringBuilder)object2).append(string3);
                ((StringBuilder)object2).append(n8);
                object2 = ((StringBuilder)object2).toString();
                String[] stringArray = new String[]{object2};
                int n12 = 4;
                String string4 = "ShortTvImmVideoPlayer";
                Object var13_17 = null;
                a$a.r(a$a, string4, stringArray, false, n12, null);
                object = ((ShortTvVideoFragment)object).k;
                if (object != null) {
                    ((SubjectVideoPagerChangeControl)object).f(n8, bl, (View)object3);
                }
            }
        }
    }

    private final void K0(ShortTVRespData object) {
        int n8;
        int n9;
        Object object2;
        this.hideProgress();
        Object object3 = ((ShortTVRespData)object).getPager();
        if (object3 == null || (object3 = ((Pager)object3).getNextPage()) == null) {
            object3 = "1";
        }
        this.f = object3;
        object3 = ((ShortTVRespData)object).getItems();
        int n10 = 1;
        if (object3 != null) {
            int n11;
            Object object4;
            int n12;
            object2 = object3.iterator();
            while ((n12 = object2.hasNext()) != 0) {
                object4 = (Subject)object2.next();
                Serializable serializable = ((Subject)object4).getShortTVFirstEp();
                serializable = serializable != null && (serializable = ((ShortTVItem)serializable).getVideo()) != null ? ((Media)serializable).getVideoAddress() : null;
                if (serializable != null) {
                    if ((object4 = ((Subject)object4).getShortTVFirstEp()) != null) {
                        object4 = ((ShortTVItem)object4).getVideo();
                    } else {
                        n12 = 0;
                        object4 = null;
                    }
                    Intrinsics.e(object4);
                    if ((object4 = ((Media)object4).getVideoAddress()) == null || (object4 = ((Video)object4).getUrl()) == null || (n12 = object4.length()) != 0) continue;
                }
                object2.remove();
            }
            object2 = this.l;
            if (object2 != null) {
                object2 = ((BaseQuickAdapter)object2).getData();
            } else {
                n11 = 0;
                object2 = null;
            }
            object4 = new ArrayList();
            if (object2 != null && (n11 = (object2 = (Collection)object2).isEmpty() ^ n10) == n10) {
                object3 = object3.iterator();
                while (n11 = object3.hasNext()) {
                    object2 = (Subject)object3.next();
                    object4.add(object2);
                }
            } else {
                object3 = (Collection)object3;
                object4.addAll(object3);
            }
            if ((object3 = this.k) != null) {
                ((SubjectVideoPagerChangeControl)object3).g((List)object4);
            }
            if ((object3 = this.k) != null) {
                ((SubjectVideoPagerChangeControl)object3).o();
            }
            if (n9 = this.q) {
                object3 = ShortTvImmVideoHelper.k.a();
                object2 = this.l;
                if (object2 != null) {
                    object2 = ((BaseQuickAdapter)object2).getData();
                } else {
                    n11 = 0;
                    object2 = null;
                }
                ((ShortTvImmVideoHelper)object3).z((List)object2);
            }
        }
        if ((object3 = this.l) != null && (object3 = ((BaseQuickAdapter)object3).h0()) != null && (n9 = ((f)object3).r()) == n10 && (object3 = this.l) != null && (object3 = ((BaseQuickAdapter)object3).h0()) != null) {
            ((f)object3).s();
        }
        object = ((ShortTVRespData)object).getPager();
        n9 = 0;
        object3 = null;
        if (object != null) {
            object = ((Pager)object).getHasMore();
            object2 = Boolean.FALSE;
            n8 = Intrinsics.c(object, object2);
        } else {
            n8 = 0;
            object = null;
        }
        if (n8 != 0 && (object = this.l) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            r6.f.u((f)object, false, n10, null);
        }
        if ((n8 = this.r) >= 0) {
            this.scrollToPosition(n8);
            this.r = n8 = -1;
        }
    }

    public static /* synthetic */ Unit a0(ShortTvVideoFragment shortTvVideoFragment, List list2) {
        return ShortTvVideoFragment.F0(shortTvVideoFragment, list2);
    }

    public static /* synthetic */ Unit b0(ShortTvVideoFragment shortTvVideoFragment, ShortTVRespData shortTVRespData) {
        return ShortTvVideoFragment.D0(shortTvVideoFragment, shortTVRespData);
    }

    public static /* synthetic */ Unit c0(ShortTvVideoFragment shortTvVideoFragment, Integer n8) {
        return ShortTvVideoFragment.G0(shortTvVideoFragment, n8);
    }

    public static /* synthetic */ void d0(ShortTvVideoFragment shortTvVideoFragment, Integer n8) {
        ShortTvVideoFragment.H0(shortTvVideoFragment, n8);
    }

    private final void doLoadData() {
        boolean bl = this.o;
        if (bl) {
            return;
        }
        this.o = true;
        x x8 = this.u0();
        String string2 = this.a;
        int n8 = this.c;
        String string3 = this.f;
        int n9 = this.g;
        x8.k(string2, n8, string3, n9, 1);
    }

    public static /* synthetic */ Unit e0(ImmVideoNoNetworkView immVideoNoNetworkView, ShortTvVideoFragment shortTvVideoFragment) {
        return ShortTvVideoFragment.v0(immVideoNoNetworkView, shortTvVideoFragment);
    }

    public static /* synthetic */ Unit f0(ShortTvVideoFragment shortTvVideoFragment, String string2) {
        return ShortTvVideoFragment.E0(shortTvVideoFragment, string2);
    }

    public static /* synthetic */ void g0(ShortTvVideoFragment shortTvVideoFragment) {
        ShortTvVideoFragment.z0(shortTvVideoFragment);
    }

    private final View getEmptyView(Context object) {
        Object object2 = DefaultView$ModelStyle.MODEL_STYLE_NIGHT;
        DefaultView defaultView = new DefaultView((Context)object, (DefaultView$ModelStyle)((Object)object2));
        int n8 = -1;
        object2 = new ViewGroup.LayoutParams(n8, n8);
        defaultView.setLayoutParams((ViewGroup.LayoutParams)object2);
        defaultView.setGravity(17);
        defaultView.setDefaultImageViewVisibility(0);
        n8 = R$mipmap.ic_no_content;
        defaultView.setDefaultImage(n8);
        n8 = com.tn.lib.widget.R$string.no_content;
        Object object3 = ((Context)object).getString(n8);
        String string2 = "getString(...)";
        Intrinsics.g(object3, string2);
        defaultView.setDescText((CharSequence)object3);
        object3 = DefaultView$DefaultViewStyle.STYLE_IMAGE_DESC_BTN;
        defaultView.setStyle((DefaultView$DefaultViewStyle)((Object)object3));
        defaultView.setBtnVisibility(0);
        n8 = com.transsion.baseui.R$string.retry_text;
        object = ((Context)object).getString(n8);
        Intrinsics.g(object, string2);
        defaultView.setBtnText((CharSequence)object);
        object = new r5(this, defaultView);
        defaultView.setBtnClickListener((View.OnClickListener)object);
        defaultView.setVisibility(0);
        return defaultView;
    }

    private final View getNotNetErrorView(Context object) {
        ImmVideoNoNetworkView immVideoNoNetworkView = new ImmVideoNoNetworkView((Context)object);
        jg.c.e(immVideoNoNetworkView);
        object = new o5(immVideoNoNetworkView, this);
        immVideoNoNetworkView.retry((Function0)object);
        object = new p5();
        immVideoNoNetworkView.goToSetting((Function0)object);
        com.tn.lib.view.r.a("shorttv_detail_video");
        return immVideoNoNetworkView;
    }

    public static /* synthetic */ void h0(ShortTvVideoFragment shortTvVideoFragment) {
        ShortTvVideoFragment.A0(shortTvVideoFragment);
    }

    private final void hideProgress() {
    }

    public static /* synthetic */ void i0(ShortTvVideoFragment shortTvVideoFragment, View view) {
        ShortTvVideoFragment.C0(shortTvVideoFragment, view);
    }

    private final void initAd() {
        BiddingListManager biddingListManager;
        this.t = biddingListManager = new BiddingListManager();
        Object object = (u)this.getMViewBinding();
        object = object != null ? ((u)object).d : null;
        biddingListManager.F((RecyclerView)object);
        biddingListManager = this.t;
        if (biddingListManager != null) {
            object = v.a(this);
            biddingListManager.A((n0)object);
        }
        if ((biddingListManager = this.t) != null) {
            object = "VideoForYouListScene";
            biddingListManager.G((String)object);
        }
        if ((biddingListManager = this.t) != null) {
            object = new s5(this);
            biddingListManager.z((Function2)object);
        }
    }

    private final void initAdapter() {
        l l8;
        Object object = new ArrayList();
        String string2 = this.a;
        String string3 = this.b;
        boolean bl = this.q;
        Object object2 = l8;
        l8 = new l((List)object, this, string2, string3, bl);
        object2 = l8.h0();
        int n8 = this.h;
        ((f)object2).z(n8 != 0);
        boolean bl2 = this.h;
        if (bl2) {
            object2 = l8.h0();
            object = new ImmVideoLoadMoreView();
            ((f)object2).C((q6.a)object);
            object2 = l8.h0();
            n8 = 1;
            ((f)object2).z(n8 != 0);
            l8.h0().y(n8 != 0);
            object2 = l8.h0();
            n8 = 2;
            ((f)object2).E(n8);
            object2 = l8.h0();
            object = new u5(this);
            ((f)object2).D((p6.f)object);
        }
        this.l = l8;
    }

    private final void initBack() {
        int n8;
        int n9;
        Object object = (u)this.getMViewBinding();
        if (object != null && (object = ((u)object).e) != null) {
            object = ((View)object).getLayoutParams();
        } else {
            n9 = 0;
            object = null;
        }
        Object object2 = "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams";
        Intrinsics.f(object, (String)object2);
        object = (FrameLayout.LayoutParams)object;
        ((FrameLayout.LayoutParams)object).topMargin = n8 = com.blankj.utilcode.util.d.c();
        object = this.a;
        n9 = object.length();
        if (n9 == 0) {
            object = (u)this.getMViewBinding();
            if (object != null && (object = ((u)object).b) != null) {
                jg.c.g((View)object);
            }
        } else {
            object = (u)this.getMViewBinding();
            if (object != null && (object = ((u)object).f) != null) {
                jg.c.g((View)object);
            }
            if ((object = (u)this.getMViewBinding()) != null && (object = ((u)object).b) != null) {
                object2 = new t5(this);
                ((View)object).setOnClickListener((View.OnClickListener)object2);
            }
            object = new ShortTvVideoFragment$b(this);
            object2 = this.requireActivity().getOnBackPressedDispatcher();
            ((OnBackPressedDispatcher)object2).i(this, (androidx.activity.u)object);
        }
    }

    private final void initNonAd() {
    }

    private final void initPlayer() {
        Object object;
        Object object2;
        ShortTvVideoFragment shortTvVideoFragment = this;
        Object object3 = ap.b.a;
        boolean bl = ((ap.b)object3).b();
        boolean bl2 = true;
        if (bl) {
            object2 = null;
            object = new lo.e(null, bl2 ? 1 : 0, null);
            ((lo.e)object).setLooping(bl2);
            ((lo.e)object).prepare();
            ((lo.e)object).play();
        } else {
            object2 = this.requireContext();
            String string2 = "requireContext(...)";
            Intrinsics.g(object2, string2);
            object = new g$a((Context)object2);
            int n8 = 126975;
            long l8 = 0L;
            boolean bl3 = true;
            object2 = new d(null, false, 0, 0, 0, 0, 0, 0, l8, 0, 0, false, bl3, false, false, false, null, n8, null);
            object = ((g$a)object).b((d)object2).a();
        }
        shortTvVideoFragment.m = object;
        boolean bl4 = ((ap.b)object3).b();
        object = "requireActivity(...)";
        if (bl4) {
            object2 = this.requireActivity();
            Intrinsics.g(object2, (String)object);
            object = RenderType.SURFACE_VIEW;
            shortTvVideoFragment.n = object3 = new ORPlayerView((Context)object2, (RenderType)((Object)object));
            object = shortTvVideoFragment.m;
            if (object != null) {
                object3 = ((ORPlayerView)object3).getSurface();
                object.setSurfaceView((SurfaceView)object3);
            }
        } else {
            object2 = this.requireActivity();
            Intrinsics.g(object2, (String)object);
            object = RenderType.TEXTURE_VIEW;
            shortTvVideoFragment.n = object3 = new ORPlayerView((Context)object2, (RenderType)((Object)object));
            object = shortTvVideoFragment.m;
            if (object != null) {
                object3 = ((ORPlayerView)object3).getTextureView();
                object.setTextureView((TextureView)object3);
            }
        }
        if ((object3 = shortTvVideoFragment.m) != null) {
            object3.setLooping(bl2);
        }
    }

    private final void initViewModel() {
        LiveData liveData = this.u0().l();
        Function1 function1 = new h5(this);
        ShortTvVideoFragment$d shortTvVideoFragment$d = new ShortTvVideoFragment$d(function1);
        liveData.j(this, shortTvVideoFragment$d);
        liveData = this.u0().j();
        function1 = new m5(this);
        shortTvVideoFragment$d = new ShortTvVideoFragment$d(function1);
        liveData.j(this, shortTvVideoFragment$d);
        boolean bl = this.q;
        if (bl) {
            liveData = ShortTvImmVideoHelper.k.a().n();
            function1 = new n5(this);
            shortTvVideoFragment$d = new ShortTvVideoFragment$d(function1);
            liveData.j(this, shortTvVideoFragment$d);
        }
    }

    public static /* synthetic */ void j0(ShortTvVideoFragment shortTvVideoFragment) {
        ShortTvVideoFragment.B0(shortTvVideoFragment);
    }

    public static /* synthetic */ Unit k0(ShortTvVideoFragment shortTvVideoFragment, int n8, BiddingNativeManager biddingNativeManager) {
        return ShortTvVideoFragment.y0(shortTvVideoFragment, n8, biddingNativeManager);
    }

    public static /* synthetic */ void l0(ShortTvVideoFragment shortTvVideoFragment, int n8) {
        ShortTvVideoFragment.J0(shortTvVideoFragment, n8);
    }

    private final void loadData() {
        this.doLoadData();
    }

    private final void loadMore() {
        this.loadData();
    }

    public static /* synthetic */ Unit m0() {
        return ShortTvVideoFragment.w0();
    }

    public static /* synthetic */ void n0(ShortTvVideoFragment shortTvVideoFragment, DefaultView defaultView, View view) {
        ShortTvVideoFragment.t0(shortTvVideoFragment, defaultView, view);
    }

    public static final /* synthetic */ l o0(ShortTvVideoFragment shortTvVideoFragment) {
        return shortTvVideoFragment.l;
    }

    private final void observeRemoveVideo() {
        b0 b02 = this.u0().o();
        q5 q52 = new q5(this);
        ShortTvVideoFragment$d shortTvVideoFragment$d = new ShortTvVideoFragment$d(q52);
        b02.j(this, shortTvVideoFragment$d);
    }

    public static final /* synthetic */ x p0(ShortTvVideoFragment shortTvVideoFragment) {
        return shortTvVideoFragment.u0();
    }

    public static final /* synthetic */ void q0(ShortTvVideoFragment shortTvVideoFragment) {
        shortTvVideoFragment.loadData();
    }

    public static final /* synthetic */ void r0(ShortTvVideoFragment shortTvVideoFragment) {
        shortTvVideoFragment.loadMore();
    }

    public static final /* synthetic */ void s0(ShortTvVideoFragment shortTvVideoFragment, Context context) {
        shortTvVideoFragment.I0(context);
    }

    private final void scrollToPosition(int n8) {
        int n9;
        Object object = this.l;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            n9 = object.size();
        } else {
            n9 = 0;
            object = null;
        }
        if (n9 <= n8) {
            return;
        }
        object = (u)this.getMViewBinding();
        if (object != null && (object = ((u)object).d) != null) {
            ((RecyclerView)object).scrollToPosition(n8);
        }
        if ((object = (u)this.getMViewBinding()) != null && (object = ((u)object).d) != null) {
            i5 i52 = new i5(this, n8);
            ((View)object).post(i52);
        }
    }

    private final void showEmpty() {
        this.hideProgress();
        Object object = this.l;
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
        if (object != null && (object2 = this.l) != null) {
            ((BaseQuickAdapter)object2).Y0((View)object);
        }
    }

    private final void showNotNetError() {
        this.hideProgress();
        Object object = this.l;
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
        object = this.getNotNetErrorView((Context)object);
        if (object != null && (object2 = this.l) != null) {
            ((BaseQuickAdapter)object2).Y0((View)object);
        }
    }

    private final void showProgress() {
    }

    private static final void t0(ShortTvVideoFragment shortTvVideoFragment, DefaultView defaultView, View view) {
        shortTvVideoFragment.loadData();
        defaultView.setVisibility(8);
    }

    private final x u0() {
        return (x)this.i.getValue();
    }

    private static final Unit v0(ImmVideoNoNetworkView immVideoNoNetworkView, ShortTvVideoFragment shortTvVideoFragment) {
        jg.c.g(immVideoNoNetworkView);
        shortTvVideoFragment.showProgress();
        shortTvVideoFragment.loadData();
        com.tn.lib.view.r.b("shorttv_detail_video");
        return Unit.a;
    }

    private static final Unit w0() {
        com.tn.lib.view.r.c("shorttv_detail_video");
        return Unit.a;
    }

    private static final Unit y0(ShortTvVideoFragment shortTvVideoFragment, int n8, BiddingNativeManager biddingNativeManager) {
        Object object = shortTvVideoFragment;
        int n9 = n8;
        Object object2 = biddingNativeManager;
        Object object3 = "current";
        Intrinsics.h(biddingNativeManager, (String)object3);
        if (biddingNativeManager != null) {
            int n10;
            int n11 = -1 >>> 5;
            long l8 = 0L;
            long l9 = 0L;
            int n12 = -1;
            object3 = new Subject(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, false, null, null, 0, false, false, l8, null, null, l9, null, 0, false, null, 0, null, null, null, null, null, 0, null, null, null, null, null, null, n12, n11, null);
            ((Subject)object3).setNonAdDelegate(biddingNativeManager);
            object2 = shortTvVideoFragment.l;
            if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                n10 = object2.size();
            } else {
                n10 = 0;
                object2 = null;
            }
            if (n9 <= n10) {
                object = ((ShortTvVideoFragment)object).l;
                if (object != null) {
                    ((BaseQuickAdapter)object).n(n9, object3);
                }
            } else {
                object = ((ShortTvVideoFragment)object).l;
                if (object != null) {
                    ((BaseQuickAdapter)object).n(n10, object3);
                }
            }
        }
        return Unit.a;
    }

    private static final void z0(ShortTvVideoFragment shortTvVideoFragment) {
        Object object = nh.m.a;
        boolean bl = ((m)object).e();
        long l8 = 500L;
        if (bl) {
            bl = shortTvVideoFragment.p;
            if (bl) {
                bl = false;
                object = null;
                shortTvVideoFragment.p = false;
                shortTvVideoFragment.loadMore();
            } else {
                object = (u)shortTvVideoFragment.getMViewBinding();
                if (object != null && (object = ((u)object).d) != null) {
                    j5 j52 = new j5(shortTvVideoFragment);
                    ((View)object).postDelayed(j52, l8);
                }
            }
        } else {
            object = (u)shortTvVideoFragment.getMViewBinding();
            if (object != null && (object = ((u)object).d) != null) {
                k5 k52 = new k5(shortTvVideoFragment);
                ((View)object).postDelayed(k52, l8);
            }
        }
    }

    public void initData(View object, Bundle object2) {
        boolean bl;
        block10: {
            block9: {
                object2 = "view";
                Intrinsics.h(object, (String)object2);
                object = new ShortTvVideoFragment$c(this);
                this.setNetListener((n)object);
                this.initViewModel();
                object = this.u0().n();
                if (object == null) break block9;
                object2 = ((ShortTVRespData)object).getPager();
                if (object2 == null || (object2 = ((Pager)object2).getNextPage()) == null) {
                    object2 = "1";
                }
                this.f = object2;
                if ((object = ((ShortTVRespData)object).getItems()) != null) break block10;
            }
            object = ShortTvImmVideoHelper.k.a().k();
        }
        if (bl = object.isEmpty()) {
            boolean bl2 = this.q;
            if (bl2) {
                object = ShortTvImmVideoHelper.k.a();
                ((ShortTvImmVideoHelper)object).t();
            } else {
                this.showProgress();
                this.loadData();
            }
        } else {
            object2 = this.k;
            if (object2 != null) {
                ((SubjectVideoPagerChangeControl)object2).g((List)object);
            }
        }
    }

    public void initView(View object, Bundle object2) {
        int n8;
        Object object3 = "view";
        Intrinsics.h(object, (String)object3);
        if (object2 != null) {
            object = "CURRENT_INDEX";
            n8 = ((BaseBundle)object2).getInt((String)object);
        } else {
            n8 = -1;
        }
        this.r = n8;
        object3 = lg.a.a;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("initView\uff0c savedCurrentIndex \uff1a");
        ((StringBuilder)object2).append(n8);
        object = ((StringBuilder)object2).toString();
        Object object4 = new String[]{object};
        int n9 = 4;
        ORPlayerView oRPlayerView = null;
        Object object5 = "ShortTvImmVideoPlayer";
        l l8 = null;
        a$a.r((a$a)object3, (String)object5, object4, false, n9, null);
        this.initAd();
        this.initNonAd();
        this.initAdapter();
        this.initPlayer();
        this.initBack();
        this.observeRemoveVideo();
        object2 = this.requireActivity();
        object3 = "requireActivity(...)";
        Intrinsics.g(object2, (String)object3);
        this.j = object = new PagerLayoutManager((Context)object2);
        object = ap.b.a;
        n8 = ((ap.b)object).b() ? 1 : 0;
        if (n8 != 0) {
            l8 = this.l;
            g g9 = this.m;
            oRPlayerView = this.n;
            PagerLayoutManager pagerLayoutManager = this.j;
            object5 = object;
            object4 = this;
            object = new a(this, l8, g9, oRPlayerView, pagerLayoutManager);
        } else {
            l l9 = this.l;
            g g10 = this.m;
            ORPlayerView oRPlayerView2 = this.n;
            PagerLayoutManager pagerLayoutManager = this.j;
            object = new SubjectVideoPagerChangeControl(this, l9, g10, oRPlayerView2, pagerLayoutManager);
        }
        this.k = object;
        object2 = this.j;
        if (object2 != null) {
            ((PagerLayoutManager)object2).X((cs.a)object);
        }
        if ((object = (u)this.getMViewBinding()) != null && (object = ((u)object).d) != null) {
            object2 = this.j;
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
            object2 = this.l;
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
            boolean bl = true;
            ((RecyclerView)object).setHasFixedSize(bl);
        }
        object = ShortTvImmVideoHelper.k.a();
        object2 = this.requireActivity();
        Intrinsics.g(object2, (String)object3);
        ((ShortTvImmVideoHelper)object).p((FragmentActivity)object2);
    }

    public void lazyLoadData() {
    }

    public void logPause() {
        super.logPause();
        long l8 = this.s;
        long l9 = 0L;
        long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        if (l10 != false) {
            l8 = SystemClock.elapsedRealtime();
            l9 = this.s;
            com.transsion.baselib.report.e e9 = com.transsion.baselib.report.e.a;
            Long l11 = l8 -= l9;
            Context context = this.getContext();
            String string2 = "shorttv_detail_video";
            e9.n(string2, l11, context);
        }
    }

    public void logResume() {
        long l8;
        super.logResume();
        this.s = l8 = SystemClock.elapsedRealtime();
    }

    public hj.b newLogViewConfig() {
        hj.b b9 = new hj.b("shorttv_detail_video", false, 2, null);
        return b9;
    }

    public void onCreate(Bundle object) {
        String string2;
        boolean bl;
        Object object2;
        int n8;
        Object object3;
        super.onCreate((Bundle)object);
        object = this.getArguments();
        Object[] objectArray = "";
        if (object == null || (object = ((BaseBundle)object).getString((String)(object3 = "id"))) == null) {
            object = objectArray;
        }
        this.a = object;
        object = this.getArguments();
        if (object != null && (object = ((BaseBundle)object).getString((String)(object3 = "item_type"))) != null) {
            objectArray = object;
        }
        this.b = objectArray;
        object = this.getArguments();
        objectArray = null;
        if (object != null) {
            object3 = "tab_id";
            n8 = ((BaseBundle)object).getInt((String)object3);
        } else {
            n8 = 0;
            object = null;
        }
        this.c = n8;
        object = this.getArguments();
        boolean n9 = true;
        if (object != null) {
            object2 = "video_load_more";
            bl = ((BaseBundle)object).getBoolean((String)object2, n9);
        }
        this.h = bl;
        object = this.getArguments();
        if (object != null) {
            object3 = "from_comment";
            n8 = ((BaseBundle)object).getBoolean((String)object3) ? 1 : 0;
        } else {
            n8 = 0;
            object = null;
        }
        this.d = n8;
        object = this.getArguments();
        boolean bl2 = false;
        object3 = null;
        if (object != null) {
            object2 = "rec_ops";
            object = ((BaseBundle)object).getString((String)object2);
        } else {
            n8 = 0;
            object = null;
        }
        this.e = object;
        object = this.getArguments();
        object2 = "attach_to_main";
        if (object != null) {
            n8 = ((BaseBundle)object).getBoolean((String)object2) ? 1 : 0;
        } else {
            n8 = 0;
            object = null;
        }
        this.q = n8;
        object = this.getLogViewConfig();
        if (object != null && (object = ((hj.b)object).g()) != null) {
            string2 = "base_post_id";
            String string3 = this.a;
            object = ((HashMap)object).put(string2, string3);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            boolean bl3 = this.q;
            string2 = bl3 ? "0" : "1";
            object = ((HashMap)object).put(object2, string2);
        }
        if ((object = this.u0()) != null) {
            object2 = this.getArguments();
            if (object2 != null) {
                int n10 = ((BaseBundle)object2).getInt("yy_preload_id");
                object3 = n10;
            }
            ((x)object).q((Integer)object3);
        }
        if ((object = (IMemberApi)TheRouter.d(IMemberApi.class, objectArray = new Object[0])) != null) {
            object.E(this);
        }
    }

    public void onDestroy() {
        super.onDestroy();
        Object object = this.m;
        Class<IMemberApi> clazz = null;
        this.m = null;
        if (object != null) {
            object.release();
        }
        ShortTvImmVideoHelper.k.a().j();
        object = this.t;
        if (object != null) {
            ((BiddingListManager)object).o();
        }
        object = new Object[]{};
        clazz = IMemberApi.class;
        if ((object = (IMemberApi)TheRouter.d(clazz, (Object[])object)) != null) {
            object.t(this);
        }
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        boolean bl2 = this.isResumed();
        if (bl2) {
            Object object;
            if (bl) {
                object = this.m;
                if (object != null) {
                    object.pause();
                }
                this.logPause();
            } else {
                object = this.m;
                if (object != null) {
                    object.play();
                }
                this.logResume();
            }
            object = this.k;
            if (object != null) {
                ((SubjectVideoPagerChangeControl)object).p(bl);
            }
        }
        com.transsion.baseui.activity.k.h(null, this, bl, null, 9, null);
    }

    public void onMemberStateChange() {
        Object object = lg.a.a;
        int n8 = 4;
        String string2 = "co_mem";
        String string3 = "VideoFragment --> onMemberStateChange() --> refresh list";
        a$a.f((a$a)object, string2, string3, false, n8, null);
        object = this.l;
        if (object != null) {
            string2 = null;
            ((BaseQuickAdapter)object).n1(null);
        }
        this.loadData();
    }

    public void onPause() {
        super.onPause();
        com.transsion.baseui.activity.k.l(null, this, null, 5, null);
    }

    public void onResume() {
        super.onResume();
        boolean bl = this.isVisible();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("visible=");
        stringBuilder.append(bl);
        String string2 = stringBuilder.toString();
        com.transsion.baseui.activity.k.p(null, this, string2, 1, null);
    }

    public void onSaveInstanceState(Bundle bundle) {
        int n8;
        Intrinsics.h(bundle, "outState");
        super.onSaveInstanceState(bundle);
        SubjectVideoPagerChangeControl subjectVideoPagerChangeControl = this.k;
        if (subjectVideoPagerChangeControl != null) {
            n8 = subjectVideoPagerChangeControl.i();
        } else {
            n8 = 0;
            subjectVideoPagerChangeControl = null;
        }
        bundle.putInt("CURRENT_INDEX", n8);
    }

    public u x0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = so.u.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }
}

