/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.fragment;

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
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tencent.mmkv.MMKV;
import com.transsion.ad.bidding.nativead.BiddingListManager;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.player.config.RenderType;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.f$a;
import com.transsion.player.orplayer.g;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.shorttv.R$mipmap;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv.base.dialog.BaseDialog;
import com.transsion.shorttv.base.fragment.PageStatusFragment;
import com.transsion.shorttv.base.pager.PagerLayoutManager;
import com.transsion.shorttv.base.util.DeviceKeyMonitor;
import com.transsion.shorttv.base.util.DeviceKeyMonitor$b;
import com.transsion.shorttv.base.widget.DefaultView;
import com.transsion.shorttv.base.widget.DefaultView$DefaultViewStyle;
import com.transsion.shorttv.base.widget.DefaultView$ModelStyle;
import com.transsion.shorttv.base.widget.NoNetworkBigView;
import com.transsion.shorttv.bean.DubsInfo;
import com.transsion.shorttv.bean.DubsInfoData;
import com.transsion.shorttv.bean.Media;
import com.transsion.shorttv.bean.ShortTVItem;
import com.transsion.shorttv.bean.ShortTvInfoEpisodeList;
import com.transsion.shorttv.bean.ShortTvInnerPlayBean;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.bean.Trailer;
import com.transsion.shorttv.ui.activity.ShortTvListActivity;
import com.transsion.shorttv.ui.dialog.ShortTvEpisodeListDialog;
import com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment$a;
import com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment$b;
import com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment$c;
import com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment$d;
import com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment$downloadListener$1;
import com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.shorttv.ui.fragment.a0;
import com.transsion.shorttv.ui.fragment.b0;
import com.transsion.shorttv.ui.fragment.c0;
import com.transsion.shorttv.ui.fragment.d0;
import com.transsion.shorttv.ui.fragment.e0;
import com.transsion.shorttv.ui.fragment.f0;
import com.transsion.shorttv.ui.fragment.g0;
import com.transsion.shorttv.ui.fragment.h0;
import com.transsion.shorttv.ui.fragment.i0;
import com.transsion.shorttv.ui.fragment.j0;
import com.transsion.shorttv.ui.fragment.k0;
import com.transsion.shorttv.ui.fragment.l0;
import com.transsion.shorttv.ui.fragment.m0;
import com.transsion.shorttv.ui.fragment.n0;
import com.transsion.shorttv.ui.fragment.o0;
import com.transsion.shorttv.ui.fragment.y;
import com.transsion.shorttv.ui.fragment.z;
import com.transsion.shorttv.ui.widget.ShortTvLoadMoreView;
import com.transsion.shorttv.ui.widget.ShortTvPagerChangeControl;
import com.transsion.shorttv.ui.widget.ShortTvVideoItemView;
import com.transsion.shorttv.utils.h;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import f.j;
import fs.b$a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import js.e;
import js.k;
import js.l;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KClass;
import lg.a$a;
import lr.b;
import mo.c;
import mo.d;
import nh.m;
import q6.a;
import qs.i;

public final class ShortTvDetailListFragment
extends PageStatusFragment
implements f {
    public static final ShortTvDetailListFragment$a M;
    private boolean A;
    private boolean B;
    private final String C;
    private String D;
    private boolean E;
    private boolean F;
    private DeviceKeyMonitor G;
    private final ShortTvDetailListFragment$b H;
    private long I;
    private PlayError J;
    private final qs.m K;
    private BiddingListManager L;
    private ShortTvEpisodeListDialog i;
    private boolean j = true;
    private Function0 k;
    private final androidx.activity.result.b l;
    private long m;
    private String n;
    private String o;
    private Subject p;
    private String q;
    private boolean r;
    private final Lazy s;
    private PagerLayoutManager t;
    private ShortTvPagerChangeControl u;
    private com.transsion.shorttv.ui.adapter.g v;
    private lo.f w;
    private ORPlayerView x;
    private int y;
    private long z;

    static {
        ShortTvDetailListFragment$a shortTvDetailListFragment$a;
        M = shortTvDetailListFragment$a = new ShortTvDetailListFragment$a(null);
    }

    public ShortTvDetailListFragment() {
        Object object = new j();
        Object object2 = new g0(this);
        object = this.registerForActivityResult((f.a)object, (androidx.activity.result.a)object2);
        Intrinsics.g(object, "registerForActivityResult(...)");
        this.l = object;
        this.n = object = "";
        this.q = object;
        object2 = Reflection.b(ShortTvViewModel.class);
        ShortTvDetailListFragment$special$$inlined$activityViewModels$default$1 shortTvDetailListFragment$special$$inlined$activityViewModels$default$1 = new ShortTvDetailListFragment$special$$inlined$activityViewModels$default$1(this);
        ShortTvDetailListFragment$special$$inlined$activityViewModels$default$2 shortTvDetailListFragment$special$$inlined$activityViewModels$default$2 = new ShortTvDetailListFragment$special$$inlined$activityViewModels$default$2(this);
        this.s = object2 = FragmentViewModelLazyKt.a(this, (KClass)object2, shortTvDetailListFragment$special$$inlined$activityViewModels$default$1, shortTvDetailListFragment$special$$inlined$activityViewModels$default$2);
        this.y = -1;
        this.C = "ShortTvListFragment";
        this.D = object;
        object = Looper.myLooper();
        Intrinsics.e(object);
        this.H = object2 = new ShortTvDetailListFragment$b(this, (Looper)object);
        this.K = object = new ShortTvDetailListFragment$downloadListener$1(this);
    }

    public static final /* synthetic */ void A0(ShortTvDetailListFragment shortTvDetailListFragment) {
        shortTvDetailListFragment.o1();
    }

    private final void B0() {
        Object object = this.v;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            int n8;
            Object object2;
            int n9;
            int n10;
            Object object3 = (Integer)this.K0().j0().f();
            String string2 = "  nextEp:";
            if (object3 != null) {
                n10 = ((Number)object3).intValue();
                n9 = n10 + 1;
                object2 = this.v;
                if (object2 != null) {
                    boolean bl = this.B;
                    object2 = ((com.transsion.shorttv.ui.adapter.g)object2).Q1(n9, bl);
                } else {
                    n8 = 0;
                    object2 = null;
                }
                if (object2 != null) {
                    this.K0().d1(n9);
                    object2 = lg.a.a;
                    String string3 = this.C;
                    object = new StringBuilder();
                    ((StringBuilder)object).append("autoPlayNext  currentEp:");
                    ((StringBuilder)object).append(n10);
                    ((StringBuilder)object).append(string2);
                    ((StringBuilder)object).append(n9);
                    String string4 = ((StringBuilder)object).toString();
                    a$a.f((a$a)object2, string3, string4, false, 4, null);
                    return;
                }
            }
            if ((object3 = this.u) != null) {
                n10 = ((ShortTvPagerChangeControl)object3).k();
            } else {
                n10 = 0;
                object3 = null;
            }
            n9 = object.size();
            for (n8 = n10 + 1; n8 < n9; ++n8) {
                Object object4 = (k)CollectionsKt.l0((List)object, n8);
                boolean bl = object4 instanceof e;
                if (!bl) continue;
                int n11 = ((e)object4).c();
                this.K0().d1(n11);
                object2 = lg.a.a;
                object4 = this.C;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("autoPlayNext  currentPosition:");
                stringBuilder.append(n10);
                stringBuilder.append(string2);
                stringBuilder.append(n11);
                String string5 = stringBuilder.toString();
                int n12 = 4;
                a$a.f((a$a)object2, (String)object4, string5, false, n12, null);
                break;
            }
        }
    }

    private final void C0() {
        boolean bl = this.A;
        if (bl) {
            bl = false;
            this.A = false;
        }
    }

    private final boolean D0() {
        Integer n8 = (Integer)this.K0().j0().f();
        boolean bl = false;
        if (n8 != null) {
            boolean bl2;
            boolean bl3;
            int n9 = n8;
            Object object = this.v;
            ShortTVItem shortTVItem = null;
            if (object != null) {
                bl3 = this.B;
                object = ((com.transsion.shorttv.ui.adapter.g)object).Q1(n9, bl3);
            } else {
                bl2 = false;
                object = null;
            }
            bl3 = js.l.b((e)object);
            if (bl3) {
                zr.b b9 = zr.b.a;
                Subject subject = (Subject)this.K0().H0().f();
                if (object != null) {
                    shortTVItem = ((e)object).d();
                }
                if (!(bl2 = b9.c(subject, shortTVItem))) {
                    this.startLoading();
                }
                this.F0(n9);
            } else {
                bl = true;
            }
        }
        return bl;
    }

    private final void E0() {
        int n8;
        boolean bl = this.isAdded();
        if (!bl) {
            return;
        }
        FragmentManager fragmentManager = this.getChildFragmentManager();
        Intrinsics.g(fragmentManager, "getChildFragmentManager(...)");
        Object object = "ShortTvLanguageSelectDialog";
        String[] stringArray = new String[]{object, "ShortTvLanguageSelectDialog_Audio", "ShortTvLanguageSelectDialog_Subtitle"};
        for (int i8 = 0; i8 < (n8 = 3); ++i8) {
            object = stringArray[i8];
            boolean bl2 = (object = fragmentManager.k0((String)object)) instanceof DialogFragment;
            if (bl2) {
                object = (DialogFragment)object;
            } else {
                n8 = 0;
                object = null;
            }
            if (object == null) continue;
            ((DialogFragment)object).dismissAllowingStateLoss();
        }
    }

    private final void F0(int n8) {
        Object object = this.K0().F0().f();
        if (object != null) {
            object = this.K0();
            String string2 = this.n;
            ((ShortTvViewModel)object).w0(string2, n8);
        }
    }

    /*
     * WARNING - void declaration
     */
    private final int G0(List object) {
        int n8;
        Object object2 = (ShortTvInnerPlayBean)this.K0().f0().f();
        Object object3 = (Integer)this.K0().j0().f();
        int n9 = object3 != null ? (Integer)object3 : -1;
        Object object4 = lr.c.a.b();
        boolean n10 = ((b)object4).b();
        Object object5 = lg.a.a;
        String string2 = this.C;
        int n11 = object.size();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("lastEp: ");
        stringBuilder.append(n9);
        stringBuilder.append(", historyItem: ");
        stringBuilder.append(object2);
        String string3 = ", size: ";
        stringBuilder.append(string3);
        stringBuilder.append(n11);
        String string4 = stringBuilder.toString();
        int n12 = 4;
        stringBuilder = null;
        a$a.f((a$a)object5, string2, string4, false, n12, null);
        if (n9 >= 0 && n9 < (n8 = object.size())) {
            if (n9 == 0 && !n10) {
                n9 = 1;
            }
        } else {
            int n13;
            int n14;
            n9 = 0;
            object3 = null;
            if (object2 != null && ((n14 = ((ShortTvInnerPlayBean)object2).getEp()) != 0 || n10)) {
                object2 = n14;
            } else {
                n14 = 0;
                object2 = null;
            }
            if (object2 != null) {
                int n15 = (Integer)object2;
            } else {
                int n16 = this.H0();
            }
            n8 = this.y;
            if (n8 > 0 && ((n13 = this.E) == 0 || object2 == null || (n14 = ((Integer)object2).intValue()) == n8)) {
                boolean bl;
                n14 = this.y;
                object = ((Iterable)object).iterator();
                while (bl = object.hasNext()) {
                    object5 = object4 = object.next();
                    object5 = (k)object4;
                    n13 = object5 instanceof e;
                    if (n13 == 0 || (n8 = ((e)(object5 = (e)object5)).c()) != (n13 = this.y)) continue;
                    object3 = object4;
                    break;
                }
                object3 = (e)object3;
                object = this.p;
                if (object3 != null && object != null) {
                    object4 = this.K0();
                    long l8 = this.z;
                    ((ShortTvViewModel)object4).s1((Subject)object, (e)object3, l8);
                } else {
                    object = this.K0();
                    ((ShortTvViewModel)object).O();
                }
                n9 = n14;
            } else {
                void var6_9;
                n9 = var6_9;
            }
        }
        return n9;
    }

    private final int H0() {
        b b9;
        int n8 = this.B ? 1 : 0;
        if (n8 != 0 && (n8 = (int)((b9 = lr.c.a.b()).b() ? 1 : 0)) != 0) {
            n8 = 0;
            b9 = null;
        } else {
            n8 = 1;
        }
        return n8;
    }

    private static final void I0(ShortTvDetailListFragment shortTvDetailListFragment, DefaultView defaultView, View view) {
        shortTvDetailListFragment.loadData();
        defaultView.setVisibility(8);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final js.j J0() {
        int n8;
        Object object;
        Object object2;
        boolean bl;
        Integer n9 = (Integer)this.K0().j0().f();
        String string2 = null;
        if (n9 == null) return null;
        int n10 = n9;
        Object object3 = (List)this.K0().F0().f();
        if (object3 == null) {
            return null;
        }
        Object object4 = this.w;
        if (object4 == null) return null;
        object4 = this.x;
        if (object4 == null) {
            return null;
        }
        ArrayList<k> arrayList = new ArrayList<k>();
        object3 = ((Iterable)object3).iterator();
        object4 = null;
        while (bl = object3.hasNext()) {
            object2 = (k)object3.next();
            int n11 = object2 instanceof e;
            if (n11 != 0) {
                object = object2;
                object = (e)object2;
                n11 = ((e)object).c();
                if (n11 == n10) {
                    object4 = object2;
                }
            }
            arrayList.add((k)object2);
        }
        object = this.x;
        Intrinsics.e(object);
        lo.f f9 = this.w;
        Intrinsics.e(f9);
        object4 = (e)object4;
        if (object4 == null || (object3 = ((e)object4).e()) == null) {
            object3 = "";
        }
        Object object5 = object3;
        if (object4 != null && (object3 = ((e)object4).d()) != null) {
            n8 = ((ShortTVItem)object3).getSe();
        } else {
            n8 = 0;
            object3 = null;
        }
        int n12 = n8;
        n8 = object4 != null ? ((e)object4).c() : 1;
        int n13 = n8;
        String string3 = this.getPageName();
        object3 = this.p;
        if (object3 != null) {
            string2 = ((Subject)object3).getOps();
        }
        String string4 = this.D;
        object2 = n9;
        return new js.j((ORPlayerView)object, f9, (String)object5, n12, n13, string3, string2, string4, arrayList);
    }

    private final ShortTvViewModel K0() {
        return (ShortTvViewModel)this.s.getValue();
    }

    private static final Unit L0(Context object, NoNetworkBigView noNetworkBigView, ShortTvDetailListFragment shortTvDetailListFragment) {
        m m8 = nh.m.a;
        boolean bl = m8.j((Context)object);
        if (bl) {
            yr.b.b(noNetworkBigView);
            shortTvDetailListFragment.hideLoading();
            shortTvDetailListFragment.loadData();
        } else {
            object = fs.b.a;
            int n8 = R$string.short_tv_no_network_toast;
            ((b$a)object).d(n8);
        }
        com.transsion.shorttv.base.widget.k.b(shortTvDetailListFragment.getPageName());
        return Unit.a;
    }

    private static final Unit M0(ShortTvDetailListFragment shortTvDetailListFragment) {
        com.transsion.shorttv.base.widget.k.c(shortTvDetailListFragment.getPageName());
        return Unit.a;
    }

    private final int N0(int n8) {
        boolean bl = this.B;
        if (!bl && n8 != 0) {
            n8 += -1;
        }
        return n8;
    }

    private final int O0() {
        boolean bl = this.B;
        int n8 = 0;
        if (bl) {
            Subject subject = this.p;
            if (subject != null) {
                n8 = subject.getTotalEpisode();
            }
            ++n8;
        } else {
            Subject subject = this.p;
            if (subject != null) {
                n8 = subject.getTotalEpisode();
            }
        }
        return n8;
    }

    private static final Unit Q0(ShortTvDetailListFragment object, int n8, BiddingNativeManager object2) {
        Object object3 = "current";
        Intrinsics.h(object2, (String)object3);
        if (object2 != null) {
            int n9;
            object3 = new js.c((BiddingNativeManager)object2);
            object2 = ((ShortTvDetailListFragment)object).v;
            if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                n9 = object2.size();
            } else {
                n9 = 0;
                object2 = null;
            }
            if (n8 <= n9) {
                object = ((ShortTvDetailListFragment)object).v;
                if (object != null) {
                    ((BaseQuickAdapter)object).n(n8, object3);
                }
            } else {
                object = ((ShortTvDetailListFragment)object).v;
                if (object != null) {
                    ((BaseQuickAdapter)object).p(object3);
                }
            }
        }
        return Unit.a;
    }

    private static final void R0(ShortTvDetailListFragment shortTvDetailListFragment) {
        shortTvDetailListFragment.loadData();
    }

    private final void S0() {
        Object object = (ms.c0)this.getMViewBinding();
        if (object != null && (object = ((ms.c0)object).b()) != null) {
            h0 h02 = new h0(this);
            ((View)object).post(h02);
        }
    }

    private static final void T0(ShortTvDetailListFragment shortTvDetailListFragment) {
        qs.g g9;
        FragmentActivity fragmentActivity = shortTvDetailListFragment.getActivity();
        if (fragmentActivity != null && (g9 = shortTvDetailListFragment.K0().z0()) != null) {
            String string2 = shortTvDetailListFragment.n;
            String string3 = shortTvDetailListFragment.getPageName();
            Object object = shortTvDetailListFragment.p;
            if (object == null || (object = ((Subject)object).getOps()) == null) {
                object = shortTvDetailListFragment.o;
            }
            g9.b(fragmentActivity, string2, string3, (String)object);
        }
    }

    private final void U0() {
        Object object;
        int n8;
        int n9;
        Object object2 = this.requireActivity();
        Intrinsics.g(object2, "requireActivity(...)");
        Object object3 = RenderType.SURFACE_VIEW;
        Object object4 = new ORPlayerView((Context)object2, (RenderType)((Object)object3));
        this.x = object4;
        object4 = this.K0().z0();
        object2 = null;
        if (object4 != null) {
            object3 = this.p;
            if (object3 == null || (object3 = ((Subject)object3).getSubjectId()) == null) {
                object3 = this.n;
            }
            object4 = object4.d((String)object3);
        } else {
            n9 = 0;
            object4 = null;
        }
        int n10 = 1;
        if (object4 == null) {
            n8 = n10;
        } else {
            n8 = 0;
            object = null;
        }
        this.j = n8;
        a$a a$a = lg.a.a;
        String string2 = this.C;
        Object object5 = this.p;
        if (object5 == null || (object5 = ((Subject)object5).getSubjectId()) == null) {
            object5 = this.n;
        }
        CharSequence charSequence = new StringBuilder();
        charSequence.append("initOrPlayer isNewPlayer:");
        charSequence.append(n8 != 0);
        object = ", mSubjectId:";
        charSequence.append((String)object);
        charSequence.append((String)object5);
        charSequence = charSequence.toString();
        int n11 = 4;
        object5 = a$a;
        a$a.f(a$a, string2, (String)charSequence, false, n11, null);
        if (object4 != null) {
            n8 = object4 instanceof lo.e;
            if (n8 != 0) {
                object4 = (lo.e)object4;
            } else {
                n9 = 0;
                object4 = null;
            }
            if (object4 != null) {
                object = this.x;
                if (object != null) {
                    object = ((ORPlayerView)object).getSurface();
                } else {
                    n8 = 0;
                    object = null;
                }
                ((lo.e)object4).setSurfaceView((SurfaceView)object);
            } else {
                n9 = 0;
                object4 = null;
            }
        } else {
            object4 = new lo.e(null, n10, null);
            object = this.x;
            if (object != null) {
                object = ((ORPlayerView)object).getSurface();
            } else {
                n8 = 0;
                object = null;
            }
            ((lo.e)object4).setSurfaceView((SurfaceView)object);
        }
        this.w = object4;
        object4 = this.K0().z0();
        if (object4 != null) {
            object4.c();
        }
        if ((object4 = this.w) != null) {
            object4.addPlayerListener(this);
        }
        if ((object4 = this.p) != null && (object4 = ((Subject)object4).getShortTVFirstEp()) != null && (object4 = ((ShortTVItem)object4).toMediaSource()) != null && (n8 = (int)(this.j ? 1 : 0)) != 0) {
            object = this.w;
            if (object != null) {
                object.addDataSource((ao.e)object4);
            }
            if ((object4 = this.w) != null) {
                object4.prepare();
            }
            if ((n8 = (object4 = this.getActivity()) instanceof ShortTvListActivity) != 0) {
                object2 = object4;
                object2 = (ShortTvListActivity)object4;
            }
            if (object2 != null && (n9 = ((ShortTvListActivity)object2).b0()) == n10) {
                string2 = this.C;
                n11 = 4;
                charSequence = "initOrPlayer prepare, but isActivityPaused is true, pause";
                object5 = a$a;
                a$a.f(a$a, string2, (String)charSequence, false, n11, null);
                object4 = this.w;
                if (object4 != null) {
                    object4.pause();
                }
            }
        }
    }

    private static final Unit V0(ShortTvDetailListFragment object, List object2) {
        boolean bl;
        Object object3 = super.K0();
        boolean n8 = ((ShortTvViewModel)object3).O0();
        if (n8) {
            boolean bl2;
            boolean bl3;
            object3 = object2;
            object3 = (Collection)object2;
            if ((object3 == null || (bl3 = object3.isEmpty())) && ((object3 = ((ShortTvDetailListFragment)object).v) == null || (object3 = ((BaseQuickAdapter)object3).getData()) == null || (bl2 = object3.isEmpty()))) {
                return Unit.a;
            }
        }
        object3 = object2;
        object3 = (Collection)object2;
        if (object3 != null && !(bl = object3.isEmpty())) {
            boolean bl4;
            object3 = nh.m.a;
            boolean bl5 = ((m)object3).e();
            if (!bl5) {
                ((ShortTvDetailListFragment)object).p1();
            }
            if ((object3 = (ShortTvInfoEpisodeList)super.K0().t0().f()) != null) {
                object3 = ((ShortTvInfoEpisodeList)object3).getItems();
            } else {
                boolean bl6 = false;
                object3 = null;
            }
            Object object4 = object3;
            object4 = (Collection)object3;
            if (object4 != null && !(bl4 = object4.isEmpty()) && object3 != null) {
                object3 = ((Iterable)object3).iterator();
                while (bl4 = object3.hasNext()) {
                    Object object5;
                    block15: {
                        boolean bl7;
                        object4 = (ShortTVItem)object3.next();
                        Iterator iterator = object2;
                        iterator = ((Iterable)object2).iterator();
                        while (bl7 = iterator.hasNext()) {
                            int n9;
                            Object object6 = object5 = iterator.next();
                            object6 = (k)object5;
                            int n10 = object6 instanceof e;
                            if (n10 == 0 || (n9 = ((e)(object6 = (e)object6)).c()) != (n10 = ((ShortTVItem)object4).getEp())) continue;
                            break block15;
                        }
                        bl7 = false;
                        object5 = null;
                    }
                    if ((object5 = (e)object5) == null) continue;
                    ((e)object5).h((ShortTVItem)object4);
                }
            }
            super.q1((List)object2);
            super.D0();
        } else {
            int n11;
            ((ShortTvDetailListFragment)object).hideLoading();
            object2 = ((ShortTvDetailListFragment)object).v;
            if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null && (n11 = object2.size()) == 0) {
                object2 = nh.m.a;
                n11 = ((m)object2).e() ? 1 : 0;
                if (n11 != 0) {
                    super.showEmpty();
                } else {
                    super.showNotNetError();
                }
            } else {
                int n12;
                object2 = ((ShortTvDetailListFragment)object).v;
                if (object2 != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null && (n11 = (int)(((r6.f)object2).r() ? 1 : 0)) == (n12 = 1) && (object = ((ShortTvDetailListFragment)object).v) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                    ((r6.f)object).v();
                }
            }
        }
        return Unit.a;
    }

    private static final Unit W0(ShortTvDetailListFragment shortTvDetailListFragment, ShortTvInfoEpisodeList shortTvInfoEpisodeList) {
        shortTvDetailListFragment.hideLoading();
        shortTvDetailListFragment.s1(shortTvInfoEpisodeList);
        return Unit.a;
    }

    private static final Unit X0(ShortTvDetailListFragment object, Subject subject) {
        int n8;
        ((ShortTvDetailListFragment)object).hideLoading();
        Object object2 = ((ShortTvDetailListFragment)object).p;
        if (object2 == null && subject == null && (n8 = ((m)(object2 = nh.m.a)).e()) == 0) {
            a$a a$a = lg.a.a;
            int n9 = 4;
            String string2 = "zxb_fragment";
            String string3 = "\u65e0subject\uff0c\u663e\u793a\u65e0\u7f51\u9875\u9762----";
            a$a.f(a$a, string2, string3, false, n9, null);
            super.showNotNetError();
        } else {
            boolean bl;
            ((ShortTvDetailListFragment)object).p = subject;
            if (subject != null && (object2 = subject.getSubjectId()) != null) {
                ((ShortTvDetailListFragment)object).n = object2;
            }
            if ((object2 = ((ShortTvDetailListFragment)object).o) != null && (n8 = object2.length()) != 0 && (object2 = ((ShortTvDetailListFragment)object).p) != null) {
                String string4 = ((ShortTvDetailListFragment)object).o;
                ((Subject)object2).setOps(string4);
            }
            if (subject != null && !(bl = subject.getNeedPaid()) && (object = ((ShortTvDetailListFragment)object).L) != null) {
                bl = true;
                ((BiddingListManager)object).C(bl);
            }
        }
        return Unit.a;
    }

    private static final Unit Y0(ShortTvDetailListFragment object, Integer object2) {
        com.transsion.shorttv.ui.adapter.g g9;
        int n8;
        boolean bl;
        int n9;
        Intrinsics.e(object2);
        int n10 = (Integer)object2;
        ((ShortTvDetailListFragment)object).k1(n10);
        Object object3 = ((ShortTvDetailListFragment)object).v;
        ShortTVItem shortTVItem = null;
        if (object3 != null) {
            n9 = (Integer)object2;
            bl = ((ShortTvDetailListFragment)object).B;
            object3 = ((com.transsion.shorttv.ui.adapter.g)object3).Q1(n9, bl);
        } else {
            n10 = 0;
            object3 = null;
        }
        Object object4 = nh.m.a;
        n9 = ((m)object4).e() ? 1 : 0;
        bl = js.l.b((e)object3);
        if (bl) {
            if (n9 != 0) {
                ((ShortTvDetailListFragment)object).D0();
            } else {
                ((ShortTvDetailListFragment)object).hideLoading();
                ((ShortTvDetailListFragment)object).p1();
            }
        } else {
            n8 = (Integer)object2;
            n8 = ((ShortTvDetailListFragment)object).N0(n8);
            g9 = ((ShortTvDetailListFragment)object).v;
            if (g9 != null) {
                object2 = (k)g9.f0(n8 += 5);
            } else {
                n8 = 0;
                object2 = null;
            }
            bl = object2 instanceof e;
            if (bl && (bl = js.l.b((e)(object2 = (e)object2)))) {
                n8 = ((e)object2).c();
                ((ShortTvDetailListFragment)object).F0(n8);
            }
        }
        object2 = (Integer)((ShortTvDetailListFragment)object).K0().g0().f();
        if (object2 != null) {
            n8 = ((Number)object2).intValue();
            g9 = ((ShortTvDetailListFragment)object).v;
            if (g9 != null) {
                boolean bl2 = ((ShortTvDetailListFragment)object).B;
                object2 = g9.Q1(n8, bl2);
            } else {
                n8 = 0;
                object2 = null;
            }
            if (object2 != null) {
                if (n9 != 0) {
                    int n11;
                    object4 = zr.b.a;
                    object = (Subject)((ShortTvDetailListFragment)object).K0().H0().f();
                    if (object3 != null) {
                        shortTVItem = ((e)object3).d();
                    }
                    if ((n11 = ((zr.b)object4).c((Subject)object, shortTVItem)) == 0 && (n11 = ((e)object2).b()) != 0 && object3 != null && (n11 = ((e)object3).b()) == 0) {
                        object = com.transsion.shorttv.base.widget.toast.core.h.a;
                        n8 = R$string.short_tv_watching_online;
                        ((com.transsion.shorttv.base.widget.toast.core.h)object).h(n8);
                    }
                }
                return Unit.a;
            }
        }
        return Unit.a;
    }

    private static final Unit Z0(ShortTvDetailListFragment shortTvDetailListFragment, Boolean bl) {
        boolean bl2;
        Intrinsics.e(bl);
        shortTvDetailListFragment.B = bl2 = bl.booleanValue();
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final Unit a1(ShortTvDetailListFragment shortTvDetailListFragment, ShortTVItem object) {
        Object object2 = shortTvDetailListFragment.K0();
        boolean bl = true;
        ((ShortTvViewModel)object2).e1(bl);
        object2 = shortTvDetailListFragment.u;
        if (object2 != null) {
            ((ShortTvPagerChangeControl)object2).m();
        }
        if ((object2 = ((ShortTVItem)object).toMediaSource()) != null) {
            Object object3;
            Object object4 = shortTvDetailListFragment.w;
            if (object4 != null && (object4 = object4.a()) != null) {
                object3 = ((ao.e)object2).e();
                bl = object4.containsKey(object3);
            } else {
                bl = false;
                object4 = null;
            }
            a$a a$a = lg.a.a;
            String string2 = shortTvDetailListFragment.C;
            int n8 = ((ShortTVItem)object).getEp();
            String[] stringArray = new StringBuilder();
            stringArray.append("----------addDataSource----updateShortTvInfoList  ep:");
            stringArray.append(n8);
            stringArray.append(",inPlayerList:");
            stringArray.append(bl);
            object3 = stringArray.toString();
            stringArray = new String[]{object3};
            int n9 = 4;
            object3 = a$a;
            a$a.r(a$a, string2, stringArray, false, n9, null);
            object3 = shortTvDetailListFragment.w;
            long l8 = object3 != null ? object3.getCurrentPosition() : 0L;
            long l9 = l8;
            if (!bl) {
                string2 = shortTvDetailListFragment.C;
                int n10 = ((ShortTVItem)object).getEp();
                object4 = new StringBuilder();
                ((StringBuilder)object4).append("-------AudioTrack change----play  ep:");
                ((StringBuilder)object4).append(n10);
                object = ((StringBuilder)object4).toString();
                stringArray = new String[]{object};
                n9 = 4;
                object3 = a$a;
                a$a.r(a$a, string2, stringArray, false, n9, null);
                object = shortTvDetailListFragment.w;
                if (object != null) {
                    object.addDataSource((ao.e)object2);
                }
                if ((object = shortTvDetailListFragment.w) != null) {
                    object.prepare();
                }
            }
            if ((object = shortTvDetailListFragment.w) != null) {
                object2 = ((ao.e)object2).e();
                Intrinsics.e(object2);
                object.seekTo((String)object2, l9);
            }
        }
        if ((object = shortTvDetailListFragment.getView()) != null) {
            object2 = new d0(shortTvDetailListFragment);
            ((View)object).post((Runnable)object2);
        }
        return Unit.a;
    }

    private static final void b1(ShortTvDetailListFragment shortTvDetailListFragment) {
        shortTvDetailListFragment.K0().e1(false);
    }

    private static final Unit c1(ShortTvDetailListFragment object, DubsInfoData object2) {
        boolean bl;
        Object object3 = ((ShortTvDetailListFragment)object).u;
        if (object3 != null) {
            ((ShortTvPagerChangeControl)object3).n();
        }
        if (object2 != null && (object3 = (Collection)((DubsInfoData)object2).getDubs()) != null && !(bl = object3.isEmpty()) && (object3 = ((ShortTvDetailListFragment)object).K0().Y()) == null) {
            int n8;
            object3 = com.transsion.shorttv.utils.h.a.d();
            Object object4 = ((ShortTvDetailListFragment)object).n;
            StringBuilder stringBuilder = new StringBuilder();
            Object object5 = "k_audio_subject_";
            stringBuilder.append((String)object5);
            stringBuilder.append((String)object4);
            object4 = stringBuilder.toString();
            stringBuilder = null;
            object3 = ((MMKV)object3).getString((String)object4, null);
            if (object3 != null && (n8 = Intrinsics.c(object3, object4 = ((ShortTvDetailListFragment)object).n)) == 0) {
                int n9;
                if ((object2 = ((DubsInfoData)object2).getDubs()) != null) {
                    block8: {
                        object2 = ((Iterable)object2).iterator();
                        while ((n8 = object2.hasNext()) != 0) {
                            object5 = object4 = object2.next();
                            object5 = ((DubsInfo)object4).getSubjectId();
                            n9 = Intrinsics.c(object5, object3);
                            if (n9 == 0) continue;
                            break block8;
                        }
                        n8 = 0;
                        object4 = null;
                    }
                    object4 = (DubsInfo)object4;
                } else {
                    n8 = 0;
                    object4 = null;
                }
                if (object4 != null) {
                    object5 = lg.a.a;
                    String string2 = ((ShortTvDetailListFragment)object).C;
                    object2 = ((DubsInfo)object4).getLanName();
                    object4 = new StringBuilder();
                    ((StringBuilder)object4).append("restoring saved audio: ");
                    ((StringBuilder)object4).append((String)object2);
                    ((StringBuilder)object4).append(", subjectId=");
                    ((StringBuilder)object4).append((String)object3);
                    String string3 = ((StringBuilder)object4).toString();
                    int n10 = 4;
                    a$a.f((a$a)object5, string2, string3, false, n10, null);
                    ((ShortTvDetailListFragment)object).K0().f1((String)object3);
                    object2 = ((ShortTvDetailListFragment)object).K0().X();
                    object4 = Boolean.TRUE;
                    ((androidx.lifecycle.b0)object2).q(object4);
                    object2 = ((ShortTvDetailListFragment)object).K0();
                    object4 = (Integer)((ShortTvDetailListFragment)object).K0().j0().f();
                    n9 = 1;
                    n8 = object4 != null ? (Integer)object4 : n9;
                    string2 = null;
                    ((ShortTvViewModel)object2).v0((String)object3, null, n8, false);
                    object2 = ((ShortTvDetailListFragment)object).K0();
                    object = (Integer)((ShortTvDetailListFragment)object).K0().j0().f();
                    if (object != null) {
                        n9 = (Integer)object;
                    }
                    ((ShortTvViewModel)object2).w0((String)object3, n9);
                }
            }
        }
        return Unit.a;
    }

    private static final Unit d1(ShortTvDetailListFragment object, Unit object2) {
        object2 = ((ShortTvDetailListFragment)object).u;
        if (object2 != null && (object2 = ((ShortTvPagerChangeControl)object2).j()) != null) {
            int n8 = object2 instanceof ShortTvVideoItemView;
            if (n8 != 0) {
                ShortTvPagerChangeControl shortTvPagerChangeControl = ((ShortTvDetailListFragment)object).u;
                if (shortTvPagerChangeControl != null) {
                    n8 = shortTvPagerChangeControl.k();
                    Object object3 = ((ShortTvDetailListFragment)object).v;
                    Object object4 = null;
                    boolean bl = (object3 = object3 != null ? (k)((BaseQuickAdapter)object3).f0(n8) : null) instanceof e;
                    if (bl) {
                        object4 = object3;
                        object4 = (e)object3;
                    }
                    if (object4 == null) {
                        return Unit.a;
                    }
                    object = ((ShortTvDetailListFragment)object).u;
                    if (object != null) {
                        object2 = (ShortTvVideoItemView)object2;
                        ((ShortTvPagerChangeControl)object).t((ShortTvVideoItemView)object2, n8, (e)object4);
                    }
                } else {
                    return Unit.a;
                }
            }
            return Unit.a;
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit f0(ShortTvDetailListFragment shortTvDetailListFragment, ShortTvInfoEpisodeList shortTvInfoEpisodeList) {
        return ShortTvDetailListFragment.W0(shortTvDetailListFragment, shortTvInfoEpisodeList);
    }

    private static final void f1(ShortTvDetailListFragment shortTvDetailListFragment, ActivityResult object) {
        int n8;
        int n9 = ((ActivityResult)object).getResultCode();
        if (n9 == (n8 = -1) && (object = shortTvDetailListFragment.k) != null) {
            object.invoke();
        }
        shortTvDetailListFragment.k = null;
    }

    public static /* synthetic */ Unit g0(ShortTvDetailListFragment shortTvDetailListFragment, Unit unit) {
        return ShortTvDetailListFragment.d1(shortTvDetailListFragment, unit);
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
        object = new e0(this, defaultView);
        defaultView.setBtnClickListener((View.OnClickListener)object);
        defaultView.setVisibility(0);
        return defaultView;
    }

    private final View getNotNetErrorView(Context object) {
        boolean bl = true;
        NoNetworkBigView noNetworkBigView = new NoNetworkBigView((Context)object, bl);
        yr.b.a(noNetworkBigView);
        Object object2 = (Subject)this.K0().H0().f();
        if (object2 == null || (object2 = ((Subject)object2).getTitle()) == null) {
            object2 = "";
        }
        noNetworkBigView.showTitle(bl, (String)object2);
        b0 b02 = new b0((Context)object, noNetworkBigView, this);
        noNetworkBigView.retry(b02);
        object = new c0(this);
        noNetworkBigView.goToSetting((Function0)object);
        com.transsion.shorttv.base.widget.k.a(this.getPageName());
        return noNetworkBigView;
    }

    public static /* synthetic */ Unit h0(ShortTvDetailListFragment shortTvDetailListFragment, List list2) {
        return ShortTvDetailListFragment.V0(shortTvDetailListFragment, list2);
    }

    public static /* synthetic */ void i0(ShortTvDetailListFragment shortTvDetailListFragment) {
        ShortTvDetailListFragment.T0(shortTvDetailListFragment);
    }

    private final void initAd() {
        BiddingListManager biddingListManager = new BiddingListManager();
        Object object = (ms.c0)this.getMViewBinding();
        object = object != null ? ((ms.c0)object).c : null;
        biddingListManager.F((RecyclerView)object);
        object = androidx.lifecycle.v.a(this);
        biddingListManager.A((kotlinx.coroutines.n0)object);
        biddingListManager.G("ShortTvListScene");
        biddingListManager.C(false);
        object = new i0(this);
        biddingListManager.z((Function2)object);
        this.L = biddingListManager;
    }

    private final void initAdapter() {
        com.transsion.shorttv.ui.adapter.g g9;
        Object object = new ArrayList();
        String string2 = this.n;
        String string3 = this.q;
        boolean bl = this.r;
        Object object2 = g9;
        g9 = new com.transsion.shorttv.ui.adapter.g((List)object, this, false, string2, string3, bl);
        object2 = g9.h0();
        object = new ShortTvLoadMoreView();
        ((r6.f)object2).C((a)object);
        g9.h0().z(false);
        g9.h0().y(false);
        object2 = g9.h0();
        object = new y(this);
        ((r6.f)object2).D((p6.f)object);
        this.v = g9;
    }

    private final void initView() {
        this.initAdapter();
        this.U0();
        this.S0();
        Object object = this.requireActivity();
        String string2 = "requireActivity(...)";
        Intrinsics.g(object, string2);
        Object object2 = new PagerLayoutManager((Context)object);
        this.t = object2;
        com.transsion.shorttv.ui.adapter.g g9 = this.v;
        lo.f f9 = this.w;
        ORPlayerView oRPlayerView = this.x;
        PagerLayoutManager pagerLayoutManager = this.t;
        this.u = object2 = new ShortTvPagerChangeControl(this, g9, f9, oRPlayerView, pagerLayoutManager);
        object = this.t;
        if (object != null) {
            ((PagerLayoutManager)object).X((cs.a)object2);
        }
        if ((object2 = (ms.c0)this.getMViewBinding()) != null && (object2 = ((ms.c0)object2).c) != null) {
            object = this.t;
            ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object);
        }
        if ((object2 = (ms.c0)this.getMViewBinding()) != null && (object2 = ((ms.c0)object2).c) != null) {
            object = this.v;
            ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object);
        }
        object2 = com.transsion.shorttv.utils.e.c.a();
        object = this.requireActivity();
        Intrinsics.g(object, string2);
        ((com.transsion.shorttv.utils.e)object2).e((FragmentActivity)object);
    }

    public static /* synthetic */ Unit j0(ShortTvDetailListFragment shortTvDetailListFragment, Integer n8) {
        return ShortTvDetailListFragment.Y0(shortTvDetailListFragment, n8);
    }

    private final void j1() {
        Object object = (Integer)this.K0().j0().f();
        if (object != null) {
            boolean bl;
            int n8 = (Integer)object;
            ShortTvPagerChangeControl shortTvPagerChangeControl = this.u;
            long l8 = shortTvPagerChangeControl != null ? shortTvPagerChangeControl.l() : 0L;
            Object object2 = this.v;
            if (object2 != null && (object = ((com.transsion.shorttv.ui.adapter.g)object2).Q1(n8, bl = this.B)) != null) {
                object2 = this.K0();
                Subject subject = (Subject)this.K0().H0().f();
                object = ((e)object).d();
                ((ShortTvViewModel)object2).b1(subject, (ShortTVItem)object, l8);
            }
        }
    }

    public static /* synthetic */ Unit k0(Context context, NoNetworkBigView noNetworkBigView, ShortTvDetailListFragment shortTvDetailListFragment) {
        return ShortTvDetailListFragment.L0(context, noNetworkBigView, shortTvDetailListFragment);
    }

    public static /* synthetic */ void l0(ShortTvDetailListFragment shortTvDetailListFragment, ActivityResult activityResult) {
        ShortTvDetailListFragment.f1(shortTvDetailListFragment, activityResult);
    }

    private static final void l1(ShortTvDetailListFragment object, int n8) {
        Object object2 = ((ShortTvDetailListFragment)object).t;
        if (object2 != null) {
            View view = ((PagerLayoutManager)object2).T();
            String string2 = ((ShortTvDetailListFragment)object).C;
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
                        ((ShortTvPagerChangeControl)object2).f(n8, bl, (View)object3);
                    }
                    if ((object4 = (ms.c0)((PageStatusFragment)object).getMViewBinding()) != null && (object4 = ((ms.c0)object4).c) != null) {
                        ((RecyclerView)object4).requestLayout();
                    }
                    Log.e(((ShortTvDetailListFragment)object).C, "post   itemView: 11111");
                    return;
                }
            } else {
                object2 = ((ShortTvDetailListFragment)object).C;
                charSequence = "post   itemView: 22222";
                Log.e((String)object2, (String)charSequence);
                object2 = ((ShortTvDetailListFragment)object).u;
                if (object2 != null) {
                    ((ShortTvPagerChangeControl)object2).f(n8, bl, view);
                }
                if ((object = (ms.c0)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((ms.c0)object).c) != null) {
                    ((RecyclerView)object).requestLayout();
                }
            }
        }
    }

    private final void loadData() {
        ShortTvViewModel shortTvViewModel = this.K0();
        String string2 = this.n;
        Subject subject = this.p;
        int n8 = this.y;
        boolean bl = this.E;
        shortTvViewModel.v0(string2, subject, n8, bl);
    }

    public static /* synthetic */ void m0(ShortTvDetailListFragment shortTvDetailListFragment, DefaultView defaultView, View view) {
        ShortTvDetailListFragment.I0(shortTvDetailListFragment, defaultView, view);
    }

    public static /* synthetic */ Unit n0(ShortTvDetailListFragment shortTvDetailListFragment, ShortTVItem shortTVItem) {
        return ShortTvDetailListFragment.a1(shortTvDetailListFragment, shortTVItem);
    }

    public static /* synthetic */ Unit o0(ShortTvDetailListFragment shortTvDetailListFragment, Boolean bl) {
        return ShortTvDetailListFragment.Z0(shortTvDetailListFragment, bl);
    }

    private final void o1() {
        boolean bl;
        FragmentActivity fragmentActivity = this.getActivity();
        if (fragmentActivity != null && !(bl = fragmentActivity.isDestroyed()) && !(bl = fragmentActivity.isFinishing())) {
            qs.g g9;
            bl = this.F;
            if (bl) {
                lg.a.a.c("video_float", "shottv \u89c6\u9891\u6682\u505c\uff0c\u65e0\u9700\u89e6\u53d1\u753b\u4e2d\u753b", true);
                return;
            }
            Object object = this.w;
            if (object != null && (object = this.x) != null && (object = this.J0()) != null && (g9 = this.K0().z0()) != null) {
                g9.g(fragmentActivity, (js.j)object);
            }
        }
    }

    public static /* synthetic */ Unit p0(ShortTvDetailListFragment shortTvDetailListFragment) {
        return ShortTvDetailListFragment.M0(shortTvDetailListFragment);
    }

    public static /* synthetic */ void q0(ShortTvDetailListFragment shortTvDetailListFragment, int n8) {
        ShortTvDetailListFragment.l1(shortTvDetailListFragment, n8);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void q1(List list2) {
        int n8;
        int n9;
        String string2;
        String string3;
        int n10;
        Object object;
        int n11;
        String string4;
        Collection collection;
        int n12;
        int n13;
        Object object2;
        int n14;
        zr.b b9;
        boolean bl;
        Object object3;
        boolean bl2;
        int n15;
        ShortTvDetailListFragment shortTvDetailListFragment = this;
        Object object4 = this.v;
        if (object4 == null) {
            return;
        }
        List list3 = ((BaseQuickAdapter)object4).getData();
        Object object5 = new ArrayList();
        Object object6 = (Subject)this.K0().H0().f();
        Object object7 = (k)CollectionsKt.v0(list3);
        if (object7 != null && (n15 = object7 instanceof e) != 0 && (bl2 = ((zr.b)(object3 = zr.b.a)).c((Subject)object6, (ShortTVItem)(object7 = ((e)object7).d())))) {
            return;
        }
        object7 = list2;
        object7 = ((Iterable)list2).iterator();
        while ((n15 = object7.hasNext()) != 0) {
            object3 = (k)object7.next();
            object5.add(object3);
            bl = object3 instanceof e;
            if (!bl || (n15 = (b9 = zr.b.a).c((Subject)object6, (ShortTVItem)(object3 = ((e)object3).d()))) == 0) continue;
        }
        object6 = ((BaseQuickAdapter)object4).getData();
        int n16 = object6.isEmpty();
        bl2 = false;
        object7 = null;
        n15 = 1;
        bl = false;
        b9 = null;
        if (n16 != 0) {
            ((BaseQuickAdapter)object4).q1((List)object5);
            n14 = shortTvDetailListFragment.G0((List)object5);
            object6 = shortTvDetailListFragment.u;
            if (object6 != null) {
                n16 = ((ShortTvPagerChangeControl)object6).k();
                object6 = n16;
            } else {
                n16 = 0;
                object6 = null;
            }
            object2 = (Integer)this.K0().j0().f();
            if (object2 == null || n14 != (n13 = ((Integer)object2).intValue())) {
                object4 = this.K0();
                ((ShortTvViewModel)object4).d1(n14);
            } else if (n14 >= 0) {
                n13 = shortTvDetailListFragment.B ? 1 : 0;
                n12 = ((com.transsion.shorttv.ui.adapter.g)object4).S1(n14, n13 != 0);
                if (object6 == null || (n14 = ((Integer)object6).intValue()) != n12) {
                    object4 = (Integer)this.K0().j0().f();
                    n12 = object4 != null ? ((Integer)object4).intValue() : this.H0();
                    shortTvDetailListFragment.k1(n12);
                }
            }
            this.C0();
        } else {
            int n17;
            int n18;
            block44: {
                object6 = (Integer)this.K0().j0().f();
                n16 = object6 != null ? ((Integer)object6).intValue() : this.H0();
                object2 = shortTvDetailListFragment.u;
                if (object2 != null) {
                    n13 = ((ShortTvPagerChangeControl)object2).k();
                } else {
                    n13 = 0;
                    object2 = null;
                }
                collection = object5.iterator();
                n18 = 0;
                string4 = null;
                while ((n11 = collection.hasNext()) != 0) {
                    object = (k)collection.next();
                    n10 = object instanceof e;
                    if (n10 == 0 || (n11 = ((e)(object = (e)object)).c()) != n16) {
                        ++n18;
                        continue;
                    }
                    break block44;
                }
                n18 = -1;
            }
            object = lg.a.a;
            string3 = shortTvDetailListFragment.C;
            collection = new Collection();
            ((StringBuilder)((Object)collection)).append("currentPositionInAddList: ");
            ((StringBuilder)((Object)collection)).append(n18);
            ((StringBuilder)((Object)collection)).append(", currentPosition: ");
            ((StringBuilder)((Object)collection)).append(n13);
            ((StringBuilder)((Object)collection)).append(", currentEpisode: ");
            ((StringBuilder)((Object)collection)).append(n16);
            string2 = ((StringBuilder)((Object)collection)).toString();
            int n19 = 4;
            a$a.f((a$a)object, string3, string2, false, n19, null);
            if (n13 >= 0 && n18 >= 0) {
                object6 = object5.get(n18);
                list3.set(n13, object6);
            }
            if (n13 < (n16 = list3.size() - n15)) {
                n16 = n13 + 1;
                n17 = list3.size();
                collection = list3.subList(n16, n17);
                n11 = collection.size();
                collection = collection;
                list3.removeAll(collection);
                ((RecyclerView$Adapter)object4).notifyItemRangeRemoved(n16, n11);
                n16 = n15;
            } else {
                n16 = 0;
                object6 = null;
            }
            if (n18 >= 0 && n18 < (n17 = object5.size() - n15)) {
                n17 = n18 + 1;
                n11 = object5.size();
                collection = object5.subList(n17, n11);
                n11 = collection.size();
                n10 = list3.size();
                n9 = n13 + 1;
                n10 = RangesKt.i(n10, n9);
                list3.addAll(n10, collection);
                ((RecyclerView$Adapter)object4).notifyItemRangeInserted(n9, n11);
                ++n16;
            }
            if (n13 > 0) {
                collection = list3.subList(0, n13);
                list3.removeAll(collection);
                ((RecyclerView$Adapter)object4).notifyItemRangeRemoved(0, n13);
                ++n16;
            }
            if (n18 > 0 && (n17 = (object2 = object5.subList(0, n18)).size()) > 0) {
                collection = object2;
                collection = (Collection)object2;
                list3.addAll(0, collection);
                n14 = object2.size();
                ((RecyclerView$Adapter)object4).notifyItemRangeInserted(0, n14);
                ++n16;
            }
            if (n16 > 0) {
                object4 = shortTvDetailListFragment.u;
                if (object4 != null) {
                    ((ShortTvPagerChangeControl)object4).s(n18);
                }
                if ((object4 = (ms.c0)this.getMViewBinding()) != null && (object4 = ((ms.c0)object4).c) != null) {
                    ((RecyclerView)object4).requestLayout();
                }
            }
        }
        object4 = shortTvDetailListFragment.u;
        if (object4 != null) {
            ((ShortTvPagerChangeControl)object4).o();
        }
        object4 = object5.iterator();
        n14 = 0;
        list3 = null;
        while ((n8 = object4.hasNext()) != 0) {
            object5 = (k)object4.next();
            n16 = object5 instanceof e;
            if (n16 == 0 || (object5 = ((e)object5).d()) == null || (object6 = ((ShortTVItem)object5).toMediaSource()) == null) continue;
            object2 = shortTvDetailListFragment.w;
            if (object2 != null && (object2 = object2.a()) != null) {
                collection = ((ao.e)object6).e();
                n13 = object2.containsKey(collection) ? 1 : 0;
            } else {
                n13 = 0;
                object2 = null;
            }
            collection = lg.a.a;
            string4 = shortTvDetailListFragment.C;
            n8 = ((ShortTVItem)object5).getEp();
            object = new StringBuilder();
            ((StringBuilder)object).append("addDataSource----updateData  ep:");
            ((StringBuilder)object).append(n8);
            object5 = ",inPlayerList:";
            ((StringBuilder)object).append((String)object5);
            ((StringBuilder)object).append(n13 != 0);
            object = ((StringBuilder)object).toString();
            n9 = 4;
            n10 = 0;
            string3 = null;
            a$a.f(collection, string4, (String)object, false, n9, null);
            n8 = shortTvDetailListFragment.j ? 1 : 0;
            if ((n8 != 0 || n13 == 0) && (object5 = shortTvDetailListFragment.w) != null) {
                n8 = object5.addDataSource((ao.e)object6) ? 1 : 0;
            } else {
                n8 = 0;
                object5 = null;
            }
            if (n8 == 0) continue;
            n14 = n15;
        }
        if (n14 != 0) {
            object4 = shortTvDetailListFragment.w;
            if (object4 != null) {
                object4.prepare();
            }
            if ((n14 = (object4 = this.getActivity()) instanceof ShortTvListActivity) != 0) {
                object4 = (ShortTvListActivity)object4;
            } else {
                n12 = 0;
                object4 = null;
            }
            if (object4 != null && (n12 = (int)(((ShortTvListActivity)object4).b0() ? 1 : 0)) == n15) {
                n12 = n15;
            } else {
                n12 = 0;
                object4 = null;
            }
            if (n12 != 0) {
                object2 = lg.a.a;
                collection = shortTvDetailListFragment.C;
                n10 = 4;
                n9 = 0;
                string2 = null;
                string4 = "updateData prepare, but isActivityPaused is true, pause";
                n11 = 0;
                object = null;
                a$a.f((a$a)object2, collection, string4, false, n10, null);
                object4 = shortTvDetailListFragment.w;
                if (object4 != null) {
                    object4.pause();
                }
            }
        }
        if ((n12 = list2.size()) < (n14 = this.O0())) {
            object4 = shortTvDetailListFragment.v;
            if (object4 != null && (object4 = ((BaseQuickAdapter)object4).h0()) != null) {
                ((r6.f)object4).v();
            }
            if ((object4 = shortTvDetailListFragment.v) == null) return;
            if ((object4 = ((BaseQuickAdapter)object4).h0()) == null) return;
            ((r6.f)object4).z(n15 != 0);
            return;
        }
        object4 = shortTvDetailListFragment.v;
        if (object4 != null && (object4 = ((BaseQuickAdapter)object4).h0()) != null) {
            ((r6.f)object4).z(false);
        }
        if ((object4 = shortTvDetailListFragment.v) != null && (object4 = ((BaseQuickAdapter)object4).h0()) != null && (n12 = ((r6.f)object4).r()) == n15) {
            n12 = n15;
        } else {
            n12 = 0;
            object4 = null;
        }
        if (n12 != 0 && (object4 = shortTvDetailListFragment.v) != null && (object4 = ((BaseQuickAdapter)object4).h0()) != null) {
            ((r6.f)object4).s();
        }
        if ((object4 = shortTvDetailListFragment.v) == null) return;
        if ((object4 = ((BaseQuickAdapter)object4).h0()) == null) return;
        r6.f.u((r6.f)object4, false, n15, null);
    }

    public static /* synthetic */ Unit r0(ShortTvDetailListFragment shortTvDetailListFragment, Subject subject) {
        return ShortTvDetailListFragment.X0(shortTvDetailListFragment, subject);
    }

    public static /* synthetic */ void s0(ShortTvDetailListFragment shortTvDetailListFragment) {
        ShortTvDetailListFragment.b1(shortTvDetailListFragment);
    }

    private final void s1(ShortTvInfoEpisodeList object) {
        block39: {
            int n8;
            Object object2;
            int n9;
            Object object3;
            int n10;
            Object object4;
            Object object5;
            int n11;
            int n12;
            int n13;
            boolean bl = false;
            Object object6 = null;
            if (object != null) {
                object = ((ShortTvInfoEpisodeList)object).getItems();
            } else {
                n13 = 0;
                object = null;
            }
            Iterator iterator = object;
            iterator = (Collection)object;
            if (iterator == null || (n12 = iterator.isEmpty()) != 0) break block39;
            iterator = (Integer)this.K0().j0().f();
            boolean bl2 = false;
            ShortTvPagerChangeControl shortTvPagerChangeControl = null;
            if (iterator != null) {
                n12 = (Integer)((Object)iterator);
            } else {
                n12 = 0;
                iterator = null;
            }
            List list2 = (List)this.K0().F0().f();
            if (list2 == null) {
                list2 = CollectionsKt.l();
            }
            object = ((Iterable)object).iterator();
            int n14 = 0;
            while (true) {
                Object object7;
                Serializable serializable;
                int n15;
                int n16;
                Object object8;
                int n17;
                block41: {
                    block38: {
                        block40: {
                            n17 = object.hasNext();
                            n11 = 1;
                            if (n17 == 0) break;
                            object8 = (ShortTVItem)object.next();
                            n16 = ((ShortTVItem)object8).getEp();
                            object5 = (k)CollectionsKt.l0(list2, n16 = this.N0(n16));
                            n15 = object5 instanceof e;
                            if (n15 == 0) break block40;
                            object4 = object5;
                            object4 = (e)object5;
                            n15 = ((e)object4).c();
                            if (n15 == (n10 = ((ShortTVItem)object8).getEp())) break block41;
                        }
                        object5 = list2;
                        object5 = ((Iterable)list2).iterator();
                        while ((n15 = (int)(object5.hasNext() ? 1 : 0)) != 0) {
                            object3 = object4 = object5.next();
                            object3 = (k)object4;
                            n9 = object3 instanceof e;
                            if (n9 == 0 || (n10 = ((e)(object3 = (e)object3)).c()) != (n9 = ((ShortTVItem)object8).getEp())) continue;
                            break block38;
                        }
                        n15 = 0;
                        object4 = null;
                    }
                    object5 = object4;
                    object5 = (k)object4;
                }
                if (object5 != null && (n15 = object5 instanceof e) != 0) {
                    object4 = object5;
                    object4 = (e)object5;
                    object3 = ((e)object4).d();
                    if (object3 == null) {
                        n10 = n11;
                    } else {
                        n10 = 0;
                        object3 = null;
                    }
                    n9 = ((e)object4).c();
                    if (n9 == n12) {
                        serializable = ((e)object4).d();
                        if (serializable != null && (serializable = ((ShortTVItem)serializable).getVideo()) != null) {
                            serializable = ((Media)serializable).getVideoAddress();
                        } else {
                            n9 = 0;
                            serializable = null;
                        }
                        if (serializable == null) {
                            serializable = ((ShortTVItem)object8).getVideo();
                            if (serializable != null) {
                                serializable = ((Media)serializable).getVideoAddress();
                            } else {
                                n9 = 0;
                                serializable = null;
                            }
                            if (serializable != null) {
                                n14 = n11;
                            }
                        }
                    }
                    if ((object7 = ((e)object4).d()) != null) {
                        object7 = ((ShortTVItem)object7).getId();
                    } else {
                        n11 = 0;
                        object7 = null;
                    }
                    if (object7 != null && (n9 = object7.length()) != 0) {
                        ((ShortTVItem)object8).setId((String)object7);
                    }
                    ((e)object4).h((ShortTVItem)object8);
                    object7 = this.v;
                    if (object7 != null) {
                        n11 = ((BaseQuickAdapter)object7).getItemCount();
                    } else {
                        n11 = 0;
                        object7 = null;
                    }
                    if (n16 < n11) {
                        object7 = this.v;
                        if (object7 != null && (object7 = ((BaseQuickAdapter)object7).getData()) != null) {
                            n11 = object7.size();
                        } else {
                            n11 = 0;
                            object7 = null;
                        }
                        if (n16 < n11) {
                            object7 = this.v;
                            if (object7 != null && (object7 = ((BaseQuickAdapter)object7).getData()) != null) {
                                object7 = (k)object7.set(n16, object5);
                            }
                            if (n10 != 0 && (object7 = this.v) != null) {
                                int n18 = ((ShortTVItem)object8).getEp();
                                object5 = n18;
                                ((RecyclerView$Adapter)object7).notifyItemChanged(n16, object5);
                            }
                        }
                    }
                }
                if ((object7 = ((ShortTVItem)object8).toMediaSource()) == null) continue;
                object2 = this.w;
                if (object2 != null && (object2 = object2.a()) != null) {
                    object5 = ((ao.e)object7).e();
                    n16 = object2.containsKey(object5) ? 1 : 0;
                } else {
                    n16 = 0;
                    object2 = null;
                }
                object5 = lg.a.a;
                object4 = this.C;
                n17 = ((ShortTVItem)object8).getEp();
                object3 = new StringBuilder();
                ((StringBuilder)object3).append("addDataSource----updateShortTvInfoList  ep:");
                ((StringBuilder)object3).append(n17);
                object8 = ",inPlayerList:";
                ((StringBuilder)object3).append((String)object8);
                ((StringBuilder)object3).append(n16 != 0);
                object3 = ((StringBuilder)object3).toString();
                n8 = 4;
                n9 = 0;
                serializable = null;
                a$a.f((a$a)object5, (String)object4, (String)object3, false, n8, null);
                n17 = this.j ? 1 : 0;
                if (n17 == 0 && n16 != 0 || (object8 = this.w) == null) continue;
                object8.addDataSource((ao.e)object7);
            }
            object = this.w;
            if (object != null) {
                object.prepare();
            }
            if (bl2 = (object = this.getActivity()) instanceof ShortTvListActivity) {
                object6 = object;
                object6 = (ShortTvListActivity)object;
            }
            if (object6 != null && (n13 = ((ShortTvListActivity)object6).b0()) == n11) {
                object2 = lg.a.a;
                object5 = this.C;
                n9 = 4;
                n8 = 0;
                object4 = "updateShortTvInfoList prepare, but isActivityPaused is true, pause";
                n10 = 0;
                object3 = null;
                a$a.f((a$a)object2, (String)object5, (String)object4, false, n9, null);
                object = this.w;
                if (object != null) {
                    object.pause();
                }
            }
            if (n14 != 0 && (object = this.v) != null && (object = ((com.transsion.shorttv.ui.adapter.g)object).Q1(n12, bl = this.B)) != null) {
                bl = js.l.b((e)object);
                if (bl) {
                    this.D0();
                    return;
                }
                object6 = this.u;
                if (object6 != null && (object6 = ((ShortTvPagerChangeControl)object6).j()) != null && (bl2 = object6 instanceof ShortTvVideoItemView) && (shortTvPagerChangeControl = this.u) != null) {
                    object6 = (ShortTvVideoItemView)object6;
                    n12 = this.N0(n12);
                    shortTvPagerChangeControl.t((ShortTvVideoItemView)object6, n12, (e)object);
                }
            }
        }
    }

    private final void scrollToPosition(int n8) {
        boolean bl;
        this.j = bl = true;
        Object object = (ms.c0)this.getMViewBinding();
        if (object != null && (object = ((ms.c0)object).c) != null) {
            ((RecyclerView)object).scrollToPosition(n8);
        }
        if ((object = (ms.c0)this.getMViewBinding()) != null && (object = ((ms.c0)object).c) != null) {
            f0 f02 = new f0(this, n8);
            ((View)object).post(f02);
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

    private final void showNotNetError() {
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
        object = this.getNotNetErrorView((Context)object);
        if (object != null && (object2 = this.v) != null) {
            ((BaseQuickAdapter)object2).Y0((View)object);
        }
    }

    public static /* synthetic */ void t0(ShortTvDetailListFragment shortTvDetailListFragment) {
        ShortTvDetailListFragment.R0(shortTvDetailListFragment);
    }

    public static /* synthetic */ Unit u0(ShortTvDetailListFragment shortTvDetailListFragment, int n8, BiddingNativeManager biddingNativeManager) {
        return ShortTvDetailListFragment.Q0(shortTvDetailListFragment, n8, biddingNativeManager);
    }

    public static /* synthetic */ Unit v0(ShortTvDetailListFragment shortTvDetailListFragment, DubsInfoData dubsInfoData) {
        return ShortTvDetailListFragment.c1(shortTvDetailListFragment, dubsInfoData);
    }

    public static final /* synthetic */ com.transsion.shorttv.ui.adapter.g w0(ShortTvDetailListFragment shortTvDetailListFragment) {
        return shortTvDetailListFragment.v;
    }

    public static final /* synthetic */ lo.f x0(ShortTvDetailListFragment shortTvDetailListFragment) {
        return shortTvDetailListFragment.w;
    }

    public static final /* synthetic */ ShortTvViewModel y0(ShortTvDetailListFragment shortTvDetailListFragment) {
        return shortTvDetailListFragment.K0();
    }

    public static final /* synthetic */ String z0(ShortTvDetailListFragment shortTvDetailListFragment) {
        return shortTvDetailListFragment.n;
    }

    public ms.c0 P0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = ms.c0.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void canNonSubscriberPlay(boolean bl, int n8, int n9, d d9) {
        f$a.a(this, bl, n8, n9, d9);
    }

    public final void e1(i object, Function0 function0) {
        Intrinsics.h(object, "loginProvider");
        Intrinsics.h(function0, "onSuccess");
        Context context = this.requireContext();
        String string2 = "requireContext(...)";
        Intrinsics.g(context, string2);
        object = object.b(context);
        if (object == null) {
            return;
        }
        this.k = function0;
        this.l.a(object);
    }

    public final void g1() {
        lo.f f9 = this.w;
        if (f9 != null) {
            f9.pause();
        }
    }

    public final String getPageName() {
        return "minitv_play";
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public final void h1() {
        lo.f f9;
        boolean bl = this.F;
        if (!bl && !(bl = this.isHidden()) && (f9 = this.w) != null) {
            f9.play();
        }
    }

    public final void hideLoading() {
        Object object = (ms.c0)this.getMViewBinding();
        if (object != null && (object = ((ms.c0)object).b) != null) {
            yr.b.b((View)object);
        }
        object = this.H;
        int n8 = ((ShortTvDetailListFragment$b)object).b();
        ((Handler)object).removeMessages(n8);
    }

    /*
     * Unable to fully structure code
     */
    public final void i1() {
        var1_1 = this.K0().z0();
        var2_2 = false;
        var3_3 = null;
        if (var1_1 != null) {
            var4_4 = this.w;
            var5_5 = var1_1.f((g)var4_4);
        } else {
            var5_5 = false;
            var1_1 = null;
        }
        if (!var5_5) ** GOTO lbl-1000
        var1_1 = this.K0().z0();
        if (var1_1 != null) {
            var3_3 = this.w;
            var2_2 = var1_1.e((g)var3_3);
        }
        if (var2_2) {
            var1_1 = lg.a.a;
            var3_3 = this.C;
            var4_4 = " \u64ad\u653e\u5668\u5728\u7f13\u5b58\u4e2d\uff0c\u8fd9\u91cc\u4e0d\u80fdrelease";
            var6_6 = true;
            var1_1.c((String)var3_3, (String)var4_4, var6_6);
        } else lbl-1000:
        // 2 sources

        {
            if ((var1_1 = this.w) != null) {
                var1_1.stop();
            }
            if ((var1_1 = this.w) != null) {
                var1_1.release();
            }
        }
        var3_3 = lg.a.a;
        var4_4 = this.C;
        var7_7 = 4;
        var8_8 = "onDestroy  removePlayerListener";
        a$a.f((a$a)var3_3, (String)var4_4, var8_8, false, var7_7, null);
        var1_1 = this.w;
        if (var1_1 != null) {
            var1_1.removePlayerListener(this);
        }
        if ((var1_1 = this.K0().s0()) != null) {
            var1_1.c();
        }
        if ((var1_1 = this.G) != null) {
            var1_1.b();
        }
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
        this.initAd();
    }

    public void initViewModel() {
        Object object = this.K0().F0();
        Object object2 = new j0(this);
        ShortTvDetailListFragment$d shortTvDetailListFragment$d = new ShortTvDetailListFragment$d((Function1)object2);
        ((LiveData)object).j(this, shortTvDetailListFragment$d);
        object = this.K0().t0();
        object2 = new k0(this);
        shortTvDetailListFragment$d = new ShortTvDetailListFragment$d((Function1)object2);
        ((LiveData)object).j(this, shortTvDetailListFragment$d);
        object = this.K0().H0();
        object2 = new l0(this);
        shortTvDetailListFragment$d = new ShortTvDetailListFragment$d((Function1)object2);
        ((LiveData)object).j(this, shortTvDetailListFragment$d);
        object = this.K0().j0();
        object2 = new m0(this);
        shortTvDetailListFragment$d = new ShortTvDetailListFragment$d((Function1)object2);
        ((LiveData)object).j(this, shortTvDetailListFragment$d);
        object = this.K0().J0();
        object2 = new n0(this);
        shortTvDetailListFragment$d = new ShortTvDetailListFragment$d((Function1)object2);
        ((LiveData)object).j(this, shortTvDetailListFragment$d);
        object = this.K0().V();
        object2 = new o0(this);
        shortTvDetailListFragment$d = new ShortTvDetailListFragment$d((Function1)object2);
        ((LiveData)object).j(this, shortTvDetailListFragment$d);
        object = this.K0().Z();
        object2 = new z(this);
        shortTvDetailListFragment$d = new ShortTvDetailListFragment$d((Function1)object2);
        ((LiveData)object).j(this, shortTvDetailListFragment$d);
        object = this.K0().m0();
        object2 = new a0(this);
        shortTvDetailListFragment$d = new ShortTvDetailListFragment$d((Function1)object2);
        ((LiveData)object).j(this, shortTvDetailListFragment$d);
        object = this.K0();
        object2 = this.n;
        ((ShortTvViewModel)object).n0((String)object2);
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public final void k1(int n8) {
        int n9 = 1;
        int n10 = n8 < 0 ? n9 : n8;
        ShortTvPagerChangeControl shortTvPagerChangeControl = this.u;
        if (shortTvPagerChangeControl != null) {
            int n11 = shortTvPagerChangeControl.k();
            Object object = this.v;
            if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
                Object object2;
                a$a a$a;
                int n12;
                int n13 = object.size();
                if (n11 >= n13) {
                    return;
                }
                object = (k)object.get(n11);
                n13 = object instanceof e;
                String string2 = " == ";
                String string3 = "scrollToEpisode current:";
                Integer n14 = null;
                if (n13 != 0 && (n12 = ((e)(object = (e)object)).c()) == n10) {
                    a$a a$a2 = lg.a.a;
                    String string4 = this.C;
                    Object object3 = this.u;
                    if (object3 != null) {
                        n8 = ((ShortTvPagerChangeControl)object3).k();
                        n14 = n8;
                    }
                    object3 = new StringBuilder();
                    ((StringBuilder)object3).append(string3);
                    ((StringBuilder)object3).append(n14);
                    ((StringBuilder)object3).append(string2);
                    ((StringBuilder)object3).append(n10);
                    String string5 = ((StringBuilder)object3).toString();
                    a$a.f(a$a2, string4, string5, false, 4, null);
                    return;
                }
                object = this.v;
                n13 = -1;
                if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
                    int n15;
                    object = object.iterator();
                    int n16 = 0;
                    a$a = null;
                    while ((n15 = object.hasNext()) != 0) {
                        object2 = (k)object.next();
                        boolean bl = object2 instanceof e;
                        if (bl && (n15 = ((e)(object2 = (e)object2)).c()) == n8) {
                            n13 = n16;
                            break;
                        }
                        ++n16;
                    }
                }
                if (n13 < 0) {
                    a$a = lg.a.a;
                    object2 = this.C;
                    Object object4 = this.u;
                    if (object4 != null) {
                        n8 = ((ShortTvPagerChangeControl)object4).k();
                        n14 = n8;
                    }
                    object4 = new StringBuilder();
                    ((StringBuilder)object4).append(string3);
                    ((StringBuilder)object4).append(n14);
                    ((StringBuilder)object4).append(string2);
                    ((StringBuilder)object4).append(n10);
                    ((StringBuilder)object4).append(" indexOfEp:");
                    ((StringBuilder)object4).append(n13);
                    ((StringBuilder)object4).append(" return");
                    String string6 = ((StringBuilder)object4).toString();
                    a$a.f(a$a, (String)object2, string6, false, 4, null);
                    return;
                }
                if (n13 == n11) {
                    return;
                }
                ShortTvPagerChangeControl shortTvPagerChangeControl2 = this.u;
                if (shortTvPagerChangeControl2 != null) {
                    shortTvPagerChangeControl2.r(n9 != 0);
                }
                this.scrollToPosition(n13);
            }
        }
    }

    public void logPause() {
        super.logPause();
        long l8 = this.I;
        long l9 = 0L;
        long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        if (l10 != false) {
            l8 = SystemClock.elapsedRealtime();
            l9 = this.I;
            l8 -= l9;
            qs.f f9 = this.K0().y0();
            if (f9 != null) {
                String string2 = this.getPageName();
                Long l11 = l8;
                Context context = this.getContext();
                f9.a(string2, l11, context);
            }
        }
    }

    public void logResume() {
        long l8;
        super.logResume();
        this.I = l8 = SystemClock.elapsedRealtime();
    }

    public final void m1(boolean bl) {
        this.F = bl;
    }

    public final void n1() {
        ss.b b9;
        Object object;
        Pair[] pairArray;
        Object object2 = this.i;
        if (object2 == null) {
            object2 = new ShortTvEpisodeListDialog();
            pairArray = this.B;
            object = new Pair("hasTrailer", pairArray);
            int n8 = 1;
            pairArray = new Pair[n8];
            b9 = null;
            pairArray[0] = object;
            object = androidx.core.os.d.b(pairArray);
            ((Fragment)object2).setArguments((Bundle)object);
            this.i = object2;
        }
        if ((object2 = this.i) != null) {
            object = this.getChildFragmentManager();
            Intrinsics.g(object, "getChildFragmentManager(...)");
            pairArray = "immComment";
            ((BaseDialog)object2).show((FragmentManager)object, (String)pairArray);
        }
        b9 = ss.b.a;
        object2 = this.p;
        object2 = object2 != null ? ((Subject)object2).getSubjectId() : null;
        String string2 = this.o;
        ss.b.b(b9, (String)object2, string2, "dialog_minitv_ep", null, 8, null);
    }

    public hj.b newLogViewConfig() {
        String string2 = this.getPageName();
        hj.b b9 = new hj.b(string2, false, 2, null);
        return b9;
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(ao.e e9) {
        f$a.c(this, e9);
    }

    public void onBufferedPosition(long l8, ao.e e9) {
        f$a.d(this, l8, e9);
    }

    public void onCompletion(ao.e object) {
        f$a.e(this, (ao.e)object);
        object = (Integer)this.K0().j0().f();
        if (object != null) {
            int n8 = ((Number)object).intValue();
            ShortTvViewModel shortTvViewModel = this.K0();
            shortTvViewModel.Z0(n8);
        }
        this.B0();
    }

    public void onConnected(Network object, NetworkCapabilities object2) {
        Intrinsics.h(object, "network");
        String string2 = "networkCapabilities";
        Intrinsics.h(object2, string2);
        super.onConnected((Network)object, (NetworkCapabilities)object2);
        object = this.C;
        object2 = "onConnected";
        Log.e((String)object, (String)object2);
        this.loadData();
        this.D0();
        object = this.u;
        if (object != null) {
            ((ShortTvPagerChangeControl)object).p();
        }
        if ((object = this.J) != null && (object = this.w) != null) {
            object.prepare();
        }
    }

    public void onCreate(Bundle bundle) {
        int n8;
        String string2;
        Object object;
        long l8;
        int n9;
        int n10;
        String string3;
        ShortTvDetailListFragment shortTvDetailListFragment = this;
        super.onCreate(bundle);
        Object object2 = hj.i.a;
        Object object3 = ((hj.i)object2).i();
        this.D = object3;
        object3 = this.getArguments();
        Object object4 = "";
        if (object3 == null || (object3 = ((BaseBundle)object3).getString(string3 = "id")) == null) {
            object3 = object4;
        }
        shortTvDetailListFragment.n = object3;
        object3 = this.getArguments();
        if (object3 != null) {
            string3 = "ep";
            n10 = shortTvDetailListFragment.y;
            n9 = ((BaseBundle)object3).getInt(string3, n10);
        } else {
            n9 = shortTvDetailListFragment.y;
        }
        shortTvDetailListFragment.y = n9;
        object3 = this.getArguments();
        if (object3 != null) {
            string3 = "ms";
            long l9 = shortTvDetailListFragment.z;
            l8 = ((BaseBundle)object3).getLong(string3, l9);
        } else {
            l8 = shortTvDetailListFragment.z;
        }
        shortTvDetailListFragment.z = l8;
        object3 = this.getArguments();
        string3 = "ops";
        n10 = 0;
        Trailer trailer = null;
        if (object3 != null) {
            object3 = ((BaseBundle)object3).getString(string3);
        } else {
            n9 = 0;
            object3 = null;
        }
        shortTvDetailListFragment.o = object3;
        object3 = this.getArguments();
        if (object3 != null) {
            object = "historyFist";
            boolean bl = shortTvDetailListFragment.E;
            n9 = ((BaseBundle)object3).getBoolean((String)object, bl) ? 1 : 0;
        } else {
            n9 = shortTvDetailListFragment.E ? 1 : 0;
        }
        shortTvDetailListFragment.E = n9;
        object3 = this.getArguments();
        object = null;
        if (object3 != null) {
            string2 = "download";
            n9 = ((BaseBundle)object3).getBoolean(string2) ? 1 : 0;
        } else {
            n9 = 0;
            object3 = null;
        }
        shortTvDetailListFragment.A = n9;
        object2 = ((hj.i)object2).i();
        object3 = "Trending";
        shortTvDetailListFragment.r = n8 = Intrinsics.c(object2, object3);
        object2 = this.getArguments();
        if (object2 != null) {
            object3 = "item_object";
            object2 = ((Bundle)object2).getSerializable((String)object3);
        } else {
            n8 = 0;
            object2 = null;
        }
        shortTvDetailListFragment.p = object2 = (Subject)object2;
        object2 = shortTvDetailListFragment.n;
        n8 = object2.length();
        if (n8 == 0) {
            object2 = shortTvDetailListFragment.p;
            if (object2 != null && (object2 = ((Subject)object2).getSubjectId()) != null) {
                object4 = object2;
            }
            shortTvDetailListFragment.n = object4;
        }
        if ((object2 = shortTvDetailListFragment.p) != null) {
            object2 = ((Subject)object2).getTrailer();
        } else {
            n8 = 0;
            object2 = null;
        }
        if (object2 != null && (n8 = (int)(((b)(object2 = lr.c.a.b())).b() ? 1 : 0)) != 0) {
            n8 = 1;
            shortTvDetailListFragment.B = n8;
            object = lg.a.a;
            string2 = shortTvDetailListFragment.C;
            object2 = shortTvDetailListFragment.p;
            if (object2 != null) {
                trailer = ((Subject)object2).getTrailer();
            }
            object2 = new StringBuilder();
            object3 = "Has trailer ";
            ((StringBuilder)object2).append((String)object3);
            ((StringBuilder)object2).append(trailer);
            String string4 = ((StringBuilder)object2).toString();
            int n11 = 4;
            a$a.f((a$a)object, string2, string4, false, n11, null);
        } else {
            a$a a$a = lg.a.a;
            String string5 = shortTvDetailListFragment.C;
            int n12 = 4;
            String string6 = "No trailer";
            a$a.f(a$a, string5, string6, false, n12, null);
            shortTvDetailListFragment.B = false;
        }
        object2 = this.getLogViewConfig();
        if (object2 != null && (object2 = ((hj.b)object2).g()) != null) {
            object3 = "subject_id";
            object4 = shortTvDetailListFragment.n;
            object2 = (String)((HashMap)object2).put(object3, object4);
        }
        if ((object2 = shortTvDetailListFragment.o) != null && (n8 = object2.length()) != 0 && (object2 = this.getLogViewConfig()) != null && (object2 = ((hj.b)object2).g()) != null) {
            object3 = shortTvDetailListFragment.o;
            object2 = (String)((HashMap)object2).put(string3, object3);
        }
        if ((object2 = this.K0().s0()) != null) {
            object3 = shortTvDetailListFragment.K;
            object2.f((qs.m)object3);
        }
        if ((object2 = this.getContext()) != null) {
            object4 = new ShortTvDetailListFragment$c(shortTvDetailListFragment);
            shortTvDetailListFragment.G = object3 = new DeviceKeyMonitor((Context)object2, (DeviceKeyMonitor$b)object4);
        }
    }

    public void onDestroy() {
        DeviceKeyMonitor deviceKeyMonitor = this.G;
        if (deviceKeyMonitor != null) {
            deviceKeyMonitor.b();
        }
        super.onDestroy();
    }

    public void onDestroyView() {
        super.onDestroyView();
        ORPlayerView oRPlayerView = this.x;
        if (oRPlayerView != null) {
            oRPlayerView.removeAllViews();
        }
        this.x = null;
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
                Object object = this.getActivity();
                bl2 = object instanceof ShortTvListActivity;
                if (bl2) {
                    object = (ShortTvListActivity)object;
                } else {
                    bl = false;
                    object = null;
                }
                if (object != null && (bl = ((ShortTvListActivity)object).b0()) == (bl2 = true)) {
                    a$a a$a = lg.a.a;
                    String string2 = this.C;
                    int n8 = 4;
                    String string3 = "onHiddenChanged play return, isActivityPaused is true";
                    a$a.f(a$a, string2, string3, false, n8, null);
                } else {
                    object = this.w;
                    if (object != null) {
                        object.play();
                    }
                    this.logResume();
                }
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
        boolean bl;
        ShortTvDetailListFragment shortTvDetailListFragment = this;
        this.E0();
        Object object = this.K0();
        boolean n8 = ((ShortTvViewModel)object).N0();
        boolean bl2 = false;
        if (n8) {
            this.K0().e1(false);
            a$a a$a = lg.a.a;
            String string3 = this.C;
            a$a.f(a$a, string3, "onMediaItemTransition skipped: audio track switching", false, 4, null);
            return;
        }
        this.j = bl = true;
        object = (Integer)this.K0().j0().f();
        if (object != null) {
            int n9 = (Integer)object;
            this.K0().Z0(n9);
            Object object2 = this.v;
            if (object2 != null) {
                int n10 = this.B;
                int n11 = ((com.transsion.shorttv.ui.adapter.g)object2).S1(n9, n10 != 0);
                object2 = this.v;
                if (object2 != null && (object2 = (k)((BaseQuickAdapter)object2).f0(n11)) != null) {
                    int n12;
                    n10 = -1;
                    if (n11 == n10) {
                        return;
                    }
                    Object object3 = this.v;
                    if (object3 == null || (object3 = ((BaseQuickAdapter)object3).getData()) == null) {
                        object3 = new ArrayList();
                    }
                    if ((object3 = (k)CollectionsKt.l0(object3, n12 = n11 + 1)) == null) {
                        return;
                    }
                    boolean bl3 = object3 instanceof js.c;
                    if (bl3) {
                        object = shortTvDetailListFragment.w;
                        if (object != null) {
                            object.pause();
                        }
                        shortTvDetailListFragment.scrollToPosition(n12);
                    } else {
                        bl3 = object3 instanceof e;
                        if (bl3) {
                            a$a a$a = lg.a.a;
                            String string4 = shortTvDetailListFragment.C;
                            Object object4 = new StringBuilder();
                            ((StringBuilder)object4).append("onMediaItemTransition uuid:");
                            String string5 = string2;
                            ((StringBuilder)object4).append(string2);
                            string5 = " nextItem:";
                            ((StringBuilder)object4).append(string5);
                            ((StringBuilder)object4).append(object3);
                            String string6 = ((StringBuilder)object4).toString();
                            int n13 = 4;
                            Object object5 = null;
                            Object object6 = a$a;
                            a$a.f(a$a, string4, string6, false, n13, null);
                            Object object7 = object3;
                            object7 = (e)object3;
                            bl3 = js.l.b((e)object7);
                            if (bl3) {
                                object = shortTvDetailListFragment.w;
                                if (object != null) {
                                    object.pause();
                                }
                                this.B0();
                            } else {
                                object4 = shortTvDetailListFragment.v;
                                if (object4 != null) {
                                    ((BaseQuickAdapter)object4).G0(n12);
                                }
                                if ((object4 = shortTvDetailListFragment.v) != null && (object4 = ((BaseQuickAdapter)object4).getData()) != null) {
                                    object3 = (k)object4.set(n11, object3);
                                }
                                if ((object3 = shortTvDetailListFragment.v) != null && (object3 = ((BaseQuickAdapter)object3).getData()) != null) {
                                    object3.add(n11, object2);
                                }
                                if ((object2 = shortTvDetailListFragment.v) != null) {
                                    ((RecyclerView$Adapter)object2).notifyItemInserted(n11);
                                }
                                if ((object = shortTvDetailListFragment.u) != null && (object6 = ((ShortTvPagerChangeControl)object).j()) != null) {
                                    int n14;
                                    boolean bl4 = object6 instanceof com.transsion.shorttv.ui.widget.d;
                                    if (bl4) {
                                        object5 = object6;
                                        object5 = (f)object6;
                                        object = ((e)object7).d();
                                        if (object == null || (object = ((ShortTVItem)object).getId()) == null) {
                                            object = "";
                                        }
                                        object5.onMediaItemTransition((String)object);
                                        object = object6;
                                        object = (com.transsion.shorttv.ui.widget.d)object6;
                                        object4 = n12;
                                        boolean bl5 = shortTvDetailListFragment.r;
                                        string5 = null;
                                        object2 = object7;
                                        object3 = this;
                                        object.setData((e)object7, this, (Integer)object4, false, null, null, false, bl5);
                                        int n15 = ((e)object7).c();
                                        object2 = (Integer)this.K0().j0().f();
                                        if (object2 == null || n15 != (n14 = ((Integer)object2).intValue())) {
                                            object = this.K0().j0();
                                            n14 = ((e)object7).c();
                                            object2 = n14;
                                            ((androidx.lifecycle.b0)object).q(object2);
                                        }
                                        if ((object = shortTvDetailListFragment.u) != null) {
                                            ((ShortTvPagerChangeControl)object).f(n12, false, (View)object6);
                                        }
                                        if ((object = shortTvDetailListFragment.w) != null) {
                                            bl2 = object.isPlaying();
                                        }
                                        string4 = shortTvDetailListFragment.C;
                                        object = new StringBuilder();
                                        ((StringBuilder)object).append("onMediaItemTransition  isPlaying:");
                                        ((StringBuilder)object).append(bl2);
                                        string6 = ((StringBuilder)object).toString();
                                        n13 = 4;
                                        boolean bl6 = false;
                                        object = null;
                                        object6 = a$a;
                                        object2 = object5;
                                        object5 = null;
                                        a$a.f(a$a, string4, string6, false, n13, null);
                                        if (bl2) {
                                            object2.onRenderFirstFrame();
                                        }
                                    }
                                    object = this.K0();
                                    n14 = ((e)object7).c();
                                    ((ShortTvViewModel)object).d1(n14);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public void onPause() {
        super.onPause();
        this.j1();
    }

    public void onPictureInPictureModeChanged(boolean bl) {
        qs.g g9;
        super.onPictureInPictureModeChanged(bl);
        js.j j8 = this.J0();
        if (j8 != null && (g9 = this.K0().z0()) != null) {
            FragmentActivity fragmentActivity = this.getActivity();
            g9.h(bl, fragmentActivity, j8);
        }
    }

    public void onPlayError(PlayError playError, ao.e e9) {
        Intrinsics.h(playError, "errorInfo");
        f$a.q(this, playError, e9);
        this.J = playError;
    }

    public void onPlayerRelease(ao.e e9) {
        f$a.t(this, e9);
    }

    public void onPlayerReset() {
        f$a.v(this);
    }

    public void onPrepare(ao.e e9) {
        f$a.w(this, e9);
        this.J = null;
    }

    public void onProgress(long l8, ao.e e9) {
        f$a.y(this, l8, e9);
    }

    public void onRenderFirstFrame() {
        f$a.A(this);
    }

    public void onResume() {
        boolean bl;
        super.onResume();
        Object object = this.getActivity();
        boolean bl2 = object instanceof ShortTvListActivity;
        if (bl2) {
            object = (ShortTvListActivity)object;
        } else {
            bl = false;
            object = null;
        }
        if (object != null && (bl = ((ShortTvListActivity)object).b0()) == (bl2 = true)) {
            a$a a$a = lg.a.a;
            String string2 = this.C;
            int n8 = 4;
            String string3 = "onResume isActivityPaused is true, pause player";
            a$a.f(a$a, string2, string3, false, n8, null);
            object = this.w;
            if (object != null) {
                object.pause();
            }
        }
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
        this.r1(false);
        this.hideLoading();
    }

    public void onVideoSizeChanged(int n8, int n9) {
        f$a.H(this, n8, n9);
    }

    public void onVideoStart(ao.e e9) {
        f$a.I(this, e9);
        this.r1(true);
    }

    public final void p1() {
        long l8 = System.currentTimeMillis();
        long l9 = this.m;
        long l10 = 3500L;
        long l11 = (l9 = l8 - l9) - l10;
        long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (l12 > 0) {
            this.m = l8;
            com.transsion.shorttv.base.widget.toast.core.h h9 = com.transsion.shorttv.base.widget.toast.core.h.a;
            int n8 = R$string.short_tv_no_network_toast;
            h9.h(n8);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void r1(boolean bl) {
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
                            object3 = this.K0();
                            object3 = ((ShortTvViewModel)object3).z0();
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

    public void retryLoadData() {
    }

    public void setOnSeekCompleteListener() {
        f$a.K(this);
    }

    public final void startLoading() {
        ShortTvDetailListFragment$b shortTvDetailListFragment$b = this.H;
        int n8 = shortTvDetailListFragment$b.b();
        boolean bl = shortTvDetailListFragment$b.hasMessages(n8);
        if (!bl) {
            shortTvDetailListFragment$b = this.H;
            n8 = shortTvDetailListFragment$b.b();
            ShortTvDetailListFragment$b shortTvDetailListFragment$b2 = this.H;
            long l8 = shortTvDetailListFragment$b2.a();
            shortTvDetailListFragment$b.sendEmptyMessageDelayed(n8, l8);
        }
    }
}

