/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.BaseBundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.pager.PagerLayoutManager;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.player.config.RenderType;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f$a;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.ugcvideodetail.api.bean.UGCImmVideo;
import com.transsion.ugcvideodetail.api.bean.UGCImmVideoContent;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoDetailFragment$a;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoDetailFragment$b;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoDetailFragment$c;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoDetailFragment$insertCollectionList$$inlined$sortedBy$1;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoDetailFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoDetailFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.ugcvideodetail.fragment.a;
import com.transsion.ugcvideodetail.fragment.b;
import com.transsion.ugcvideodetail.fragment.c;
import com.transsion.ugcvideodetail.fragment.d;
import com.transsion.ugcvideodetail.fragment.e;
import com.transsion.ugcvideodetail.fragment.f;
import com.transsion.ugcvideodetail.fragment.g;
import com.transsion.ugcvideodetail.fragment.h;
import com.transsion.ugcvideodetail.fragment.i;
import com.transsion.ugcvideodetail.fragment.j;
import com.transsion.ugcvideodetail.fragment.k;
import com.transsion.ugcvideodetail.fragment.l;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel;
import com.transsion.ugcvideodetail.widget.UGCImmVideoItemView;
import com.transsion.ugcvideodetail.widget.UGCImmVideoLoadMoreView;
import com.transsion.videofloat.manager.a0;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.manager.p$a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import lg.a$a;
import lj.m0;
import ox.b$b;
import qv.m;

public final class UGCImmVideoDetailFragment
extends PageStatusFragment
implements com.transsion.player.orplayer.f {
    public static final UGCImmVideoDetailFragment$a I;
    private final c0 A;
    private final c0 B;
    private final c0 C;
    private final c0 D;
    private PlayError E;
    private final UGCImmVideoDetailFragment$c F;
    private long G;
    private final UGCImmVideoDetailFragment$b H;
    private final Lazy a;
    private final Lazy b;
    private String c;
    private String d;
    private String e;
    private UGCImmVideo f;
    private String g;
    private String h;
    private boolean i;
    private String j;
    private String k;
    private String l;
    private String m;
    private String n;
    private String o;
    private boolean p;
    private lo.f q;
    private ORPlayerView r;
    private com.transsion.ugcvideodetail.adapter.a s;
    private PagerLayoutManager t;
    private com.transsion.ugcvideodetail.hepler.b u;
    private final Handler v;
    private Runnable w;
    private String x;
    private boolean y;
    private long z;

    static {
        UGCImmVideoDetailFragment$a uGCImmVideoDetailFragment$a;
        I = uGCImmVideoDetailFragment$a = new UGCImmVideoDetailFragment$a(null);
    }

    public UGCImmVideoDetailFragment() {
        Object object = Reflection.b(UGCImmVideoDetailViewModel.class);
        Object object2 = new UGCImmVideoDetailFragment$special$$inlined$activityViewModels$default$1(this);
        UGCImmVideoDetailFragment$special$$inlined$activityViewModels$default$2 uGCImmVideoDetailFragment$special$$inlined$activityViewModels$default$2 = new UGCImmVideoDetailFragment$special$$inlined$activityViewModels$default$2(this);
        this.a = object = FragmentViewModelLazyKt.a(this, (KClass)object, (Function0)object2, uGCImmVideoDetailFragment$special$$inlined$activityViewModels$default$2);
        object = new a();
        this.b = object = LazyKt.b((Function0)object);
        object = UUID.randomUUID().toString();
        Intrinsics.g(object, "toString(...)");
        this.l = object;
        this.p = true;
        object2 = Looper.getMainLooper();
        this.v = object = new Handler((Looper)object2);
        this.A = object = new d(this);
        this.B = object = new e(this);
        this.C = object = new f(this);
        this.D = object = new g(this);
        object = Looper.myLooper();
        Intrinsics.e(object);
        this.F = object2 = new UGCImmVideoDetailFragment$c(this, (Looper)object);
        this.H = object = new UGCImmVideoDetailFragment$b(this);
    }

    private static final com.transsnet.downloader.manager.g A0() {
        p$a p$a = com.transsnet.downloader.manager.p.a;
        Application application = Utils.a();
        return p$a.a(application);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void B0() {
        this.startLoading();
        Object object = nh.m.a;
        boolean bl = ((nh.m)object).e();
        boolean bl2 = true;
        boolean bl3 = false;
        Object object2 = null;
        Object object3 = null;
        if (!bl) {
            boolean bl4;
            object = this.e;
            if (object != null) {
                bl4 = StringsKt.q0((CharSequence)object);
                if (bl4) {
                    bl = false;
                    object = null;
                }
                if (object != null) {
                    UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel = this.D0();
                    object2 = this.d;
                    uGCImmVideoDetailViewModel.T0((String)object, (String)object2);
                    return;
                }
            }
            if ((object = this.h) == null) return;
            bl4 = StringsKt.q0((CharSequence)object);
            if (bl4) {
                bl = false;
                object = null;
            }
            if (object == null) return;
            this.hideLoading();
            PageStatusFragment.showErrorView$default(this, false, bl2 ? 1 : 0, null);
            return;
        }
        object = this.d;
        if (object != null && (bl = object.length()) && !(bl = (boolean)this.i)) {
            object = this.e;
            if (object != null) {
                bl3 = StringsKt.q0((CharSequence)object);
                if (bl3) {
                    bl = false;
                    object = null;
                }
                if (object != null) {
                    object2 = this.D0();
                    ((UGCImmVideoDetailViewModel)object2).Z0((String)object, bl2);
                    return;
                }
            }
            if ((object = this.h) == null) return;
            bl2 = StringsKt.q0((CharSequence)object);
            if (!bl2) {
                object3 = object;
            }
            if (object3 == null) return;
            object = this.D0();
            ((UGCImmVideoDetailViewModel)object).K0((String)object3);
            return;
        }
        a$a a$a = lg.a.a;
        bl = this.i;
        Object object4 = new StringBuilder();
        object3 = "firstLoadData---1 withoutHistory:";
        ((StringBuilder)object4).append((String)object3);
        ((StringBuilder)object4).append(bl);
        String string2 = ((StringBuilder)object4).toString();
        int n8 = 4;
        String string3 = "UGCImmVideoDetail";
        a$a.f(a$a, string3, string2, false, n8, null);
        this.T0();
        bl = this.i;
        if (bl) return;
        object = this.e;
        if (object == null) return;
        object4 = this.D0();
        ((UGCImmVideoDetailViewModel)object4).Z0((String)object, false);
    }

    private final UGCImmVideoDetailViewModel D0() {
        return (UGCImmVideoDetailViewModel)this.a.getValue();
    }

    private final com.transsnet.downloader.manager.g E0() {
        return (com.transsnet.downloader.manager.g)this.b.getValue();
    }

    private static final void K0(UGCImmVideoDetailFragment uGCImmVideoDetailFragment, UGCVideoDetailPlayBean object) {
        boolean bl;
        boolean bl2;
        Object object2 = lg.a.a;
        boolean bl3 = uGCImmVideoDetailFragment.i;
        boolean bl4 = uGCImmVideoDetailFragment.D0().U0();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("historyObserver: ");
        stringBuilder.append(object);
        String string2 = ", withoutHistory=";
        stringBuilder.append(string2);
        stringBuilder.append(bl3);
        stringBuilder.append("\uff0c shouldRequestDetail:");
        stringBuilder.append(bl4);
        String string3 = stringBuilder.toString();
        int n8 = 4;
        String string4 = "UGCImmVideoDetail";
        stringBuilder = null;
        a$a.f((a$a)object2, string4, string3, false, n8, null);
        if (object != null && !(bl2 = uGCImmVideoDetailFragment.i)) {
            uGCImmVideoDetailFragment.e = object = ((UGCVideoDetailPlayBean)object).getUgcVideoId();
            object = uGCImmVideoDetailFragment.D0().D();
            object2 = uGCImmVideoDetailFragment.e;
            ((b0)object).q(object2);
        }
        if (bl = ((UGCImmVideoDetailViewModel)(object = uGCImmVideoDetailFragment.D0())).U0()) {
            uGCImmVideoDetailFragment.T0();
        }
    }

    private static final void M0(UGCImmVideoDetailFragment uGCImmVideoDetailFragment) {
        uGCImmVideoDetailFragment.U0();
    }

    private static final void N0(UGCImmVideoDetailFragment uGCImmVideoDetailFragment) {
        nh.m m8 = nh.m.a;
        boolean bl = m8.e();
        if (bl) {
            uGCImmVideoDetailFragment.e1();
        }
    }

    /*
     * WARNING - void declaration
     */
    private final void O0() {
        float f9;
        void var8_10;
        float f10;
        Object object = this.requireActivity();
        Intrinsics.g(object, "requireActivity(...)");
        Object object2 = RenderType.TEXTURE_VIEW;
        Object object3 = new ORPlayerView((Context)object, (RenderType)((Object)object2));
        this.r = object3;
        object3 = a0.a;
        object = this.e;
        object2 = new StringBuilder();
        String string2 = "ImmVideo";
        ((StringBuilder)object2).append(string2);
        ((StringBuilder)object2).append((String)object);
        object = ((StringBuilder)object2).toString();
        object3 = ((a0)object3).b((String)object);
        boolean bl2 = false;
        object = null;
        int bl3 = 1;
        float f11 = Float.MIN_VALUE;
        if (object3 == null) {
            int bl = bl3;
            f10 = f11;
        } else {
            boolean bl = false;
            string2 = null;
            f10 = 0.0f;
        }
        this.p = var8_10;
        a$a a$a = lg.a.a;
        Object object4 = new StringBuilder();
        ((StringBuilder)object4).append("initOrPlayer isNewPlayer:");
        ((StringBuilder)object4).append((boolean)var8_10);
        String string3 = ((StringBuilder)object4).toString();
        int n8 = 4;
        String string4 = "UGCImmVideoDetail";
        object4 = a$a;
        a$a.f(a$a, string4, string3, false, n8, null);
        boolean bl = false;
        f10 = 0.0f;
        string2 = null;
        if (object3 != null) {
            boolean bl4 = object3 instanceof lo.e;
            if (bl4) {
                object3 = (lo.e)object3;
            } else {
                object3 = null;
                f9 = 0.0f;
            }
            if (object3 != null) {
                object4 = this.r;
                if (object4 != null) {
                    object4 = ((ORPlayerView)object4).getTextureView();
                } else {
                    bl4 = false;
                    object4 = null;
                }
                ((lo.e)object3).setTextureView((TextureView)object4);
            } else {
                object3 = null;
                f9 = 0.0f;
            }
        } else {
            object3 = new lo.e(null, bl3, null);
            object4 = this.r;
            if (object4 != null) {
                object4 = ((ORPlayerView)object4).getTextureView();
            } else {
                boolean bl5 = false;
                object4 = null;
            }
            ((lo.e)object3).setTextureView((TextureView)object4);
        }
        this.q = object3;
        b$b.a(ox.b.a.c(), false, bl3, null);
        object3 = com.transsion.baselib.report.launch.b.a;
        object2 = ((com.transsion.baselib.report.launch.b)object3).b();
        string2 = "KEY_UGC_IMM_VIDEO_AUTO_PLAY";
        bl2 = ((MMKV)object2).getBoolean(string2, false);
        object3 = ((com.transsion.baselib.report.launch.b)object3).b();
        int n9 = 1065353216;
        f10 = 1.0f;
        f9 = ((MMKV)object3).getFloat("KEY_UGC_IMM_VIDEO_SPEED", f10);
        object2 = this.q;
        if (object2 != null) {
            object2.addPlayerListener(this);
        }
        if ((object2 = this.q) != null) {
            boolean bl6 = bl2 ^ true;
            object2.setLooping(bl6);
        }
        if ((object2 = this.q) != null) {
            object2.setSpeed(f9);
        }
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("initOrPlayer speed:");
        ((StringBuilder)object2).append(f9);
        ((StringBuilder)object2).append(", autoPlay:");
        ((StringBuilder)object2).append(bl2);
        string3 = ((StringBuilder)object2).toString();
        object4 = a$a;
        a$a.f(a$a, "UGCImmVideoDetail", string3, false, 4, null);
    }

    private static final void P0(UGCImmVideoDetailFragment uGCImmVideoDetailFragment, View object) {
        object = hj.i.a;
        Object object2 = TuplesKt.a("dialog_name", "download_view");
        Pair pair = TuplesKt.a("module_name", "view");
        Pair[] pairArray = new Pair[]{object2, pair};
        object2 = MapsKt.l(pairArray);
        ((hj.i)object).p("/ugc_video/immersive_detail", (Map)object2);
        uGCImmVideoDetailFragment.V0();
    }

    private static final void Q0(UGCImmVideoDetailFragment e9, View view) {
        if ((e9 = ((Fragment)e9).getActivity()) != null) {
            ((Activity)((Object)e9)).finish();
        }
    }

    /*
     * Unable to fully structure code
     */
    private final void R0(List var1_1, boolean var2_2, boolean var3_3) {
        var4_4 = this.s;
        if (var4_4 == null) {
            return;
        }
        var5_5 = var4_4.getData();
        var6_6 = var5_5.isEmpty();
        var7_7 = 1;
        var8_8 = 1.4E-45f;
        var9_9 = null;
        var10_10 = 0;
        if (var6_6 != 0) {
            var5_5 = var1_1;
            var5_5 = CollectionsKt.U0(var1_1);
            var4_4.n1((Collection)var5_5);
            var5_5 = var4_4.h0();
            if (var2_2) {
                var9_9 = var5_5;
            }
            if (var9_9 != null) {
                if (var3_3) {
                    var9_9.s();
                } else {
                    var9_9.t((boolean)var7_7);
                    var9_9.z(false);
                }
            } else {
                var4_4 = var4_4.o0();
                var4_4.e(false);
            }
            return;
        }
        var11_11 = var5_5;
        var11_11 = (Iterable)var5_5;
        var12_12 = new ArrayList();
        var13_13 = var11_11.iterator();
        while ((var14_14 = var13_13.hasNext()) != 0) {
            var15_15 = ((UGCImmVideo)var13_13.next()).getUgcVideo();
            if (var15_15 != null) {
                var14_14 = var15_15.videoUGCPosition();
                var15_15 = Integer.valueOf(var14_14);
            } else {
                var14_14 = 0;
                var15_15 = null;
            }
            if (var15_15 == null) continue;
            var12_12.add(var15_15);
        }
        var12_12 = CollectionsKt.W0(var12_12);
        var13_13 = var1_1;
        var13_13 = var1_1;
        var15_15 = new ArrayList();
        var13_13 = var13_13.iterator();
        while (true) {
            var16_16 = var13_13.hasNext();
            var17_17 = -1;
            if (var16_16 == 0) break;
            var19_19 = var18_18 = var13_13.next();
            var19_19 = (UGCImmVideo)var18_18;
            var20_20 = var19_19.getUgcVideo();
            if (var20_20 != null) {
                var17_17 = var20_20.videoUGCPosition();
            }
            if (var17_17 <= 0) ** GOTO lbl-1000
            var21_21 = var12_12;
            var21_21 = (Iterable)var12_12;
            if ((var19_19 = var19_19.getUgcVideo()) != null) {
                var22_22 = var19_19.videoUGCPosition();
                var19_19 = var22_22;
            } else {
                var22_22 = 0;
                var19_19 = null;
            }
            var17_17 = (int)CollectionsKt.b0((Iterable)var21_21, var19_19);
            if (var17_17 == 0) {
                var17_17 = var7_7;
            } else lbl-1000:
            // 2 sources

            {
                var17_17 = 0;
                var21_21 = null;
            }
            if (var17_17 == 0) continue;
            var15_15.add(var18_18);
        }
        var12_12 = new UGCImmVideoDetailFragment$insertCollectionList$$inlined$sortedBy$1();
        var23_23 = (var12_12 = CollectionsKt.I0((Iterable)var15_15, (Comparator)var12_12)).isEmpty();
        if (var23_23) {
            var5_5 = var4_4.h0();
            if (var2_2) {
                var9_9 = var5_5;
            }
            if (var9_9 != null) {
                if (var3_3) {
                    var9_9.s();
                } else {
                    var9_9.t((boolean)var7_7);
                    var9_9.z(false);
                }
            } else {
                var4_4 = var4_4.o0();
                var4_4.e(false);
            }
            return;
        }
        var13_13 = new ArrayList();
        var11_11 = var11_11.iterator();
        var14_14 = 0;
        var15_15 = null;
        while ((var16_16 = var11_11.hasNext()) != 0) {
            var18_18 = var11_11.next();
            var22_22 = var14_14 + 1;
            if (var14_14 < 0) {
                CollectionsKt.u();
            }
            if ((var18_18 = ((UGCImmVideo)var18_18).getUgcVideo()) == null) ** GOTO lbl-1000
            var16_16 = var18_18.videoUGCPosition();
            var24_24 = (var18_18 = Integer.valueOf(var16_16)).intValue();
            if (var24_24 > 0) {
                var24_24 = var7_7;
            } else {
                var24_24 = 0;
                var20_20 = null;
            }
            if (var24_24 == 0) {
                var16_16 = 0;
                var18_18 = null;
            }
            if (var18_18 != null) {
                var16_16 = var18_18.intValue();
                var18_18 = var16_16;
                var15_15 = Integer.valueOf(var14_14);
                var15_15 = TuplesKt.a(var18_18, var15_15);
            } else lbl-1000:
            // 2 sources

            {
                var14_14 = 0;
                var15_15 = null;
            }
            if (var15_15 != null) {
                var13_13.add((Serializable)var15_15);
            }
            var14_14 = var22_22;
        }
        var11_11 = MapsKt.s(var13_13);
        var13_13 = var12_12;
        var13_13 = (Iterable)var12_12;
        var16_16 = CollectionsKt.v((Iterable)var13_13, 10);
        var15_15 = new ArrayList(var16_16);
        var13_13 = var13_13.iterator();
        while ((var16_16 = (int)var13_13.hasNext()) != 0) {
            block47: {
                var18_18 = (UGCImmVideo)var13_13.next();
                var19_19 = var18_18.getUgcVideo();
                var22_22 = var19_19 != null ? var19_19.videoUGCPosition() : var17_17;
                var20_20 = ((Iterable)var11_11.entrySet()).iterator();
                while (var25_25 = var20_20.hasNext()) {
                    var27_27 = var26_26 = var20_20.next();
                    var27_27 = (Number)((Map.Entry)var26_26).getKey();
                    var28_28 = var27_27.intValue();
                    if (var28_28 >= var22_22) {
                        var28_28 = var7_7;
                    } else {
                        var28_28 = 0;
                        var27_27 = null;
                    }
                    if (var28_28 == 0) continue;
                    break block47;
                }
                var25_25 = false;
                var26_26 = null;
            }
            var26_26 = (Map.Entry)var26_26;
            if (var26_26 != null) {
                var19_19 = (Number)var26_26.getValue();
                var22_22 = var19_19.intValue();
            } else {
                var22_22 = var5_5.size();
            }
            var19_19 = var22_22;
            var18_18 = TuplesKt.a(var18_18, var19_19);
            var15_15.add(var18_18);
        }
        var5_5 = ((Iterable)CollectionsKt.D0((Iterable)var15_15)).iterator();
        while ((var6_6 = var5_5.hasNext()) != 0) {
            var11_11 = (Pair)var5_5.next();
            var13_13 = (UGCImmVideo)var11_11.component1();
            var11_11 = (Number)var11_11.component2();
            var6_6 = var11_11.intValue();
            var4_4.n(var6_6, var13_13);
        }
        var5_5 = var4_4.h0();
        if (!var2_2) {
            var29_29 = 0;
            var5_5 = null;
        }
        if (var5_5 != null) {
            if (var3_3) {
                var5_5.s();
            } else {
                r6.f.u((r6.f)var5_5, false, var7_7, null);
                var5_5.z(false);
            }
        } else {
            var5_5 = var4_4.o0();
            var5_5.e(false);
        }
        var5_5 = (UGCImmVideo)CollectionsKt.k0(var4_4.getData());
        if (var5_5 != null && (var5_5 = var5_5.getUgcVideo()) != null) {
            var29_29 = var5_5.videoUGCPosition();
            var6_6 = (var5_5 = Integer.valueOf(var29_29)).intValue();
            if (var6_6 > var7_7) {
                var10_10 = var7_7;
            }
            if (var10_10 != 0) {
                var9_9 = var5_5;
            }
            if (var9_9 != null) {
                var5_5 = var4_4.o0();
                var5_5.d((boolean)var7_7);
            }
        }
        var19_19 = lg.a.a;
        var29_29 = var12_12.size();
        var11_11 = var4_4.getData();
        var6_6 = var11_11.size();
        if ((var4_4 = (UGCImmVideo)CollectionsKt.k0(var4_4.getData())) != null && (var4_4 = var4_4.getUgcVideo()) != null) {
            var17_17 = var4_4.videoUGCPosition();
        }
        var4_4 = new StringBuilder();
        var4_4.append("insertCollectionList: inserted=");
        var4_4.append(var29_29);
        var4_4.append(", adapterSize=");
        var4_4.append(var6_6);
        var4_4.append(", firstPosition=");
        var4_4.append(var17_17);
        var26_26 = var4_4.toString();
        a$a.f((a$a)var19_19, "UGCImmVideoDetail", (String)var26_26, false, 4, null);
    }

    private static final void S0(UGCImmVideoDetailFragment uGCImmVideoDetailFragment, UGCImmVideoContent uGCImmVideoContent) {
        boolean bl;
        int n8;
        Object object;
        UGCImmVideoDetailFragment uGCImmVideoDetailFragment2 = uGCImmVideoDetailFragment;
        boolean bl2 = false;
        Iterator iterator = null;
        if (uGCImmVideoContent != null) {
            object = uGCImmVideoContent.getList();
        } else {
            n8 = 0;
            object = null;
        }
        a$a a$a = lg.a.a;
        if (object != null) {
            int n9 = object.size();
            iterator = n9;
        }
        Object object2 = new StringBuilder();
        ((StringBuilder)object2).append("listObserver: ");
        ((StringBuilder)object2).append(iterator);
        Object object3 = ((StringBuilder)object2).toString();
        int n10 = 4;
        Object object4 = "UGCImmVideoDetail";
        Object object5 = null;
        object2 = a$a;
        a$a.f(a$a, (String)object4, (String)object3, false, n10, null);
        iterator = object;
        iterator = (Collection)object;
        if (iterator != null && !(bl = iterator.isEmpty())) {
            object2 = uGCImmVideoDetailFragment.D0();
            boolean bl3 = ((UGCImmVideoDetailViewModel)object2).Y0();
            bl = uGCImmVideoContent.isLoadDown();
            object4 = (UGCImmVideo)CollectionsKt.k0((List)object);
            int n11 = -1;
            int n12 = object4 != null && (object4 = ((UGCImmVideo)object4).getUgcVideo()) != null ? ((UGCVideo)object4).videoUGCPosition() : n11;
            object3 = uGCImmVideoDetailFragment2.s;
            int n13 = object3 != null && (object3 = ((BaseQuickAdapter)object3).getData()) != null && (object3 = (UGCImmVideo)CollectionsKt.k0((List)object3)) != null && (object3 = ((UGCImmVideo)object3).getUgcVideo()) != null ? ((UGCVideo)object3).videoUGCPosition() : n11;
            object5 = new StringBuilder();
            ((StringBuilder)object5).append("listObserver, isCollection: ");
            ((StringBuilder)object5).append(bl3);
            String string2 = ", isLoadDown:";
            ((StringBuilder)object5).append(string2);
            ((StringBuilder)object5).append(bl);
            ((StringBuilder)object5).append(", firstPosition:");
            ((StringBuilder)object5).append(n12);
            ((StringBuilder)object5).append(", adapterFirstPosition:");
            ((StringBuilder)object5).append(n13);
            ((StringBuilder)object5).append(" ");
            object3 = ((StringBuilder)object5).toString();
            n10 = 4;
            object4 = "UGCImmVideoDetail";
            object5 = null;
            object2 = a$a;
            a$a.f(a$a, (String)object4, (String)object3, false, n10, null);
            bl = false;
            object2 = null;
            if (bl3) {
                boolean bl4 = uGCImmVideoContent.isLoadDown();
                object4 = uGCImmVideoContent.getPager();
                if (object4 != null) {
                    object4 = ((Pager)object4).getHasMore();
                    object3 = Boolean.TRUE;
                    n12 = Intrinsics.c(object4, object3) ? 1 : 0;
                } else {
                    n12 = 0;
                    object4 = null;
                }
                uGCImmVideoDetailFragment2.R0((List)object, bl4, n12 != 0);
            } else {
                object4 = uGCImmVideoDetailFragment2.s;
                if (object4 != null && (object4 = ((BaseQuickAdapter)object4).h0()) != null) {
                    object3 = uGCImmVideoContent.getPager();
                    if (object3 != null) {
                        object3 = ((Pager)object3).getHasMore();
                        object5 = Boolean.TRUE;
                        n13 = Intrinsics.c(object3, object5);
                    } else {
                        n13 = 0;
                        object3 = null;
                    }
                    if (n13 != 0) {
                        ((r6.f)object4).s();
                    } else {
                        n13 = 1;
                        ((r6.f)object4).t(n13 != 0);
                        ((r6.f)object4).z(false);
                    }
                }
                if ((object4 = uGCImmVideoDetailFragment2.s) != null) {
                    ((BaseQuickAdapter)object4).q((Collection)((Object)iterator));
                }
            }
            object = (Iterable)object;
            iterator = object.iterator();
            while ((n8 = iterator.hasNext()) != 0) {
                object = (UGCImmVideo)iterator.next();
                object4 = ((UGCImmVideo)object).toMediaSource();
                if (object4 == null) continue;
                object3 = uGCImmVideoDetailFragment2.q;
                if (object3 != null && (object3 = object3.a()) != null) {
                    object5 = ((ao.e)object4).e();
                    n13 = object3.containsKey(object5);
                } else {
                    n13 = 0;
                    object3 = null;
                }
                a$a a$a2 = lg.a.a;
                object = ((UGCImmVideo)object).getUgcVideo();
                n8 = object != null ? ((UGCVideo)object).videoUGCPosition() : n11;
                object5 = new StringBuilder();
                ((StringBuilder)object5).append("listAddDataSource----isCollection:");
                ((StringBuilder)object5).append(bl3);
                ((StringBuilder)object5).append(" ,inPlayerList:");
                ((StringBuilder)object5).append(n13 != 0);
                string2 = ", Position:";
                ((StringBuilder)object5).append(string2);
                ((StringBuilder)object5).append(n8);
                String string3 = ((StringBuilder)object5).toString();
                int n14 = 4;
                String string4 = "UGCImmVideoDetail";
                a$a.f(a$a2, string4, string3, false, n14, null);
                n8 = uGCImmVideoDetailFragment2.p ? 1 : 0;
                if (n8 == 0 && n13 != 0 || (object = uGCImmVideoDetailFragment2.q) == null) continue;
                object.addDataSource((ao.e)object4);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void T0() {
        boolean bl;
        Object object = this.e;
        Object object2 = null;
        if (object != null) {
            bl = StringsKt.q0((CharSequence)object);
            if (bl) {
                object = null;
            }
            if (object != null) {
                object2 = this.D0();
                String string2 = this.d;
                ((UGCImmVideoDetailViewModel)object2).J0((String)object, string2);
                return;
            }
        }
        if ((object = this.h) == null) return;
        bl = StringsKt.q0((CharSequence)object);
        if (!bl) {
            object2 = object;
        }
        if (object2 == null) return;
        object = this.D0();
        ((UGCImmVideoDetailViewModel)object).K0((String)object2);
    }

    private final void U0() {
        int n8;
        UGCImmVideoDetailFragment uGCImmVideoDetailFragment = this;
        Object object = this.d;
        int n9 = 0;
        String string2 = null;
        if (object != null && (n8 = object.length()) != 0) {
            object = this.s;
            if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (object = (UGCImmVideo)CollectionsKt.v0((List)object)) != null && (object = ((UGCImmVideo)object).getUgcVideo()) != null) {
                n9 = ((UGCVideo)object).videoUGCPosition();
            }
            int n10 = n9 + 1;
            int n11 = n9 + 9;
            a$a a$a = lg.a.a;
            object = new StringBuilder();
            ((StringBuilder)object).append("loadMoreData, startPosition:");
            ((StringBuilder)object).append(n10);
            string2 = ", endPosition:";
            ((StringBuilder)object).append(string2);
            ((StringBuilder)object).append(n11);
            String string3 = ((StringBuilder)object).toString();
            int n12 = 4;
            Object var11_11 = null;
            a$a.f(a$a, "UGCImmVideoDetail", string3, false, n12, null);
            UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel = this.D0();
            String string4 = uGCImmVideoDetailFragment.d;
            Intrinsics.e(string4);
            int n13 = 16;
            boolean bl = true;
            UGCImmVideoDetailViewModel.Q0(uGCImmVideoDetailViewModel, string4, n10, n11, bl, false, n13, null);
        } else {
            a$a a$a = lg.a.a;
            object = uGCImmVideoDetailFragment.e;
            CharSequence charSequence = new StringBuilder();
            String string5 = "loadMoreData, getImmVideoRecommentList, ugcVideoId:";
            charSequence.append(string5);
            charSequence.append((String)object);
            String string6 = charSequence.toString();
            int n14 = 4;
            String string7 = "UGCImmVideoDetail";
            a$a.f(a$a, string7, string6, false, n14, null);
            object = this.D0();
            charSequence = uGCImmVideoDetailFragment.e;
            ((UGCImmVideoDetailViewModel)object).S0(false, (String)charSequence);
        }
    }

    private final void V0() {
        Navigator navigator = TheRouter.c("/download/ugc_my_downloads").F("main_tab_index", 0);
        Context context = this.requireContext();
        Navigator.x(navigator, context, null, 2, null);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final void W0(UGCImmVideoDetailFragment object, int n8) {
        Throwable throwable2;
        Object object2;
        block9: {
            int n9;
            Object object3;
            block8: {
                Object object4;
                a$a a$a;
                object3 = ((UGCImmVideoDetailFragment)object).s;
                n9 = -1;
                if (object3 != null && (object3 = ((BaseQuickAdapter)object3).getData()) != null) {
                    int n10;
                    object3 = object3.iterator();
                    int n11 = 0;
                    a$a = null;
                    while ((n10 = object3.hasNext()) != 0) {
                        object4 = ((UGCImmVideo)object3.next()).getUgcVideo();
                        if (object4 != null && (n10 = ((UGCVideo)object4).videoUGCPosition()) == n8) {
                            n9 = n11;
                            break;
                        }
                        ++n11;
                    }
                }
                if (n9 < 0) {
                    return;
                }
                a$a = lg.a.a;
                object3 = new StringBuilder();
                ((StringBuilder)object3).append("scrollToPosition:");
                ((StringBuilder)object3).append(n9);
                ((StringBuilder)object3).append(", ep:");
                ((StringBuilder)object3).append(n8);
                object2 = ((StringBuilder)object3).toString();
                String[] stringArray = new String[]{object2};
                int n12 = 4;
                object4 = "UGCImmVideoDetail";
                a$a.r(a$a, (String)object4, stringArray, false, n12, null);
                try {
                    object2 = Result.Companion;
                    object2 = ((PageStatusFragment)object).getMViewBinding();
                    object2 = (qv.f)object2;
                    if (object2 == null || (object2 = ((qv.f)object2).f) == null) break block8;
                    ((RecyclerView)object2).scrollToPosition(n9);
                }
                catch (Throwable throwable2) {
                    break block9;
                }
            }
            object2 = ((PageStatusFragment)object).getMViewBinding();
            if ((object2 = (qv.f)object2) != null && (object2 = ((qv.f)object2).f) != null) {
                object3 = new l((UGCImmVideoDetailFragment)object, n9);
                boolean bl = ((View)object2).post((Runnable)object3);
                object = bl;
            } else {
                boolean bl = false;
                object = null;
            }
            Result.constructor-impl(object);
            return;
        }
        object2 = Result.Companion;
        Object object5 = ResultKt.a(throwable2);
        Result.constructor-impl(object5);
    }

    private static final void X0(UGCImmVideoDetailFragment uGCImmVideoDetailFragment, int n8) {
        Object object = uGCImmVideoDetailFragment;
        int n9 = n8;
        Object object2 = uGCImmVideoDetailFragment.t;
        if (object2 != null) {
            View view = ((PagerLayoutManager)object2).U();
            a$a a$a = lg.a.a;
            Object object3 = new StringBuilder();
            ((StringBuilder)object3).append("post   itemView:");
            ((StringBuilder)object3).append(view);
            object3 = ((StringBuilder)object3).toString();
            String[] stringArray = new String[]{object3};
            int n10 = 4;
            Object object4 = "UGCImmVideoDetail";
            object3 = a$a;
            a$a.r(a$a, (String)object4, stringArray, false, n10, null);
            boolean bl = true;
            if (view == null) {
                int n11 = ((RecyclerView$m)object2).getChildCount();
                object3 = null;
                for (int i8 = 0; i8 < n11; ++i8) {
                    int n12;
                    object4 = ((RecyclerView$m)object2).getChildAt(i8);
                    if (object4 == null || (n12 = ((RecyclerView$m)object2).getPosition((View)object4)) != n9) continue;
                    object = ((UGCImmVideoDetailFragment)object).u;
                    if (object != null) {
                        ((com.transsion.ugcvideodetail.hepler.b)object).d(n9, bl, (View)object4);
                    }
                    a$a a$a2 = lg.a.a;
                    String[] stringArray2 = new String[]{"post   itemView: 11111"};
                    a$a.r(a$a2, "UGCImmVideoDetail", stringArray2, false, 4, null);
                    return;
                }
            } else {
                object2 = "post   itemView: 22222";
                stringArray = new String[]{object2};
                n10 = 4;
                object4 = "UGCImmVideoDetail";
                a$a.r(a$a, (String)object4, stringArray, false, n10, null);
                object = uGCImmVideoDetailFragment.u;
                if (object != null) {
                    ((com.transsion.ugcvideodetail.hepler.b)object).d(n8, bl, view);
                }
            }
        }
    }

    private final void Z0() {
        Handler handler;
        Runnable runnable2 = this.w;
        if (runnable2 != null) {
            handler = this.v;
            handler.removeCallbacks(runnable2);
        }
        this.w = runnable2 = new c(this);
        handler = this.v;
        Intrinsics.e(runnable2);
        handler.postDelayed(runnable2, 3000L);
    }

    private static final void a1(UGCImmVideoDetailFragment object) {
        if ((object = (qv.f)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((qv.f)object).d) != null && (object = ((m)object).b()) != null) {
            jg.c.g((View)object);
        }
    }

    private static final Unit d1(UGCImmVideoDetailFragment uGCImmVideoDetailFragment, DownloadBean downloadBean) {
        uGCImmVideoDetailFragment.f1(downloadBean);
        return Unit.a;
    }

    private final void e1() {
        int n8;
        Object object = this.s;
        int n9 = object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (object = (UGCImmVideo)CollectionsKt.v0((List)object)) != null && (object = ((UGCImmVideo)object).getUgcVideo()) != null ? ((UGCVideo)object).videoUGCPosition() : n8;
        if (n9 <= (n8 = 1)) {
            object = this.s;
            if (object != null && (object = ((BaseQuickAdapter)object).o0()) != null) {
                n8 = 0;
                Object var4_4 = null;
                ((r6.g)object).d(false);
            }
            return;
        }
        Object object2 = this.s;
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).o0()) != null) {
            ((r6.g)object2).e(n8 != 0);
        }
        int n10 = n9 + -1;
        int n11 = Math.max(n9 + -9, n8);
        a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("upFetchData, firstPosition:");
        stringBuilder.append(n9);
        stringBuilder.append(", startPosition:");
        stringBuilder.append(n11);
        String string2 = stringBuilder.toString();
        a$a.f(a$a, "UGCImmVideoDetail", string2, false, 4, null);
        UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel = this.D0();
        String string3 = this.d;
        Intrinsics.e(string3);
        UGCImmVideoDetailViewModel.Q0(uGCImmVideoDetailViewModel, string3, n11, n10, false, false, 16, null);
    }

    private final void f1(DownloadBean object) {
        long l8;
        String string2;
        String string3 = this.x;
        if (string3 == null) {
            return;
        }
        if ((object == null || (string2 = ((DownloadBean)object).getUgcVideoId()) == null) && (string2 = object != null ? ((DownloadBean)object).getResourceId() : null) == null) {
            return;
        }
        boolean bl = Intrinsics.c(string2, string3);
        if (!bl) {
            return;
        }
        if (object != null) {
            long l9 = ((DownloadBean)object).getProgress();
            long l10 = 0L;
            long l11 = 100;
            l8 = RangesKt.n(l9, l10, l11);
        } else {
            l8 = 0L;
        }
        object = (qv.f)this.getMViewBinding();
        if (object != null && (object = ((qv.f)object).d) != null && (object = ((m)object).c) != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(l8);
            stringBuilder.append("%");
            string3 = stringBuilder.toString();
            ((TextView)object).setText(string3);
        }
    }

    private final void g1(UGCVideo object) {
        String string2;
        Object object2;
        Object object3;
        Object object4 = this.getLogViewConfig();
        if (object4 != null) {
            object3 = ((UGCVideo)object).getOps();
            if (object3 == null) {
                object3 = this.c;
            }
            ((hj.b)object4).n((String)object3);
        }
        object4 = this.getLogViewConfig();
        object3 = "";
        if (object4 != null && (object4 = ((hj.b)object4).g()) != null) {
            object2 = ((UGCVideo)object).getUgcVideoId();
            if (object2 == null) {
                object2 = object3;
            }
            string2 = "content_id";
            object4 = (String)((HashMap)object4).put(string2, object2);
        }
        if ((object4 = this.getLogViewConfig()) != null && (object4 = ((hj.b)object4).g()) != null) {
            object2 = ((UGCVideo)object).getBelongToCollection();
            if ((object2 == null || (object2 = ((UGCVideoBelongToCollection)object2).getCollectionId()) == null) && (object2 = this.d) == null) {
                object2 = object3;
            }
            string2 = "belong_to_collection_id";
            object4 = (String)((HashMap)object4).put(string2, object2);
        }
        if ((object4 = this.getLogViewConfig()) != null && (object4 = ((hj.b)object4).g()) != null) {
            if ((object = ((UGCVideo)object).getSubjectId()) != null || (object = this.h) != null) {
                object3 = object;
            }
            object = (String)((HashMap)object4).put("refer_subject_id", object3);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            object4 = "content_type";
            object3 = "ugc_video";
            object = (String)((HashMap)object).put(object4, object3);
        }
        object = this.getLogViewConfig();
        boolean bl = true;
        if (object != null && (object = ((hj.b)object).g()) != null) {
            boolean bl2;
            object3 = this.d;
            if (object3 != null && (bl2 = object3.length())) {
                bl2 = false;
                object3 = null;
            } else {
                bl2 = bl;
            }
            object3 = String.valueOf(bl2 ^= bl);
            object2 = "is_collection";
            object = (String)((HashMap)object).put(object2, object3);
        }
        this.y0();
        object = this.k;
        if (object != null && (object3 = this.getLogViewConfig()) != null && (object3 = ((hj.b)object3).g()) != null) {
            object2 = "from_opt_id";
            object = (String)((HashMap)object3).put(object2, object);
        }
        if ((object = this.n) != null && (object3 = this.getLogViewConfig()) != null && (object3 = ((hj.b)object3).g()) != null) {
            object2 = "parent_content_id";
            object = (String)((HashMap)object3).put(object2, object);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            object3 = "track_id";
            object2 = this.l;
            object = (String)((HashMap)object).put(object3, object2);
        }
        if ((object = this.m) != null && (object3 = this.getLogViewConfig()) != null && (object3 = ((hj.b)object3).g()) != null) {
            object2 = "parent_track_id";
            object = (String)((HashMap)object3).put(object2, object);
        }
        if ((object = this.getLogViewConfig()) != null) {
            ((hj.b)object).k(bl);
        }
    }

    private final void initAdapter() {
        Object object = this.l;
        Object object2 = this.m;
        String string2 = this.n;
        com.transsion.ugcvideodetail.adapter.a a9 = new com.transsion.ugcvideodetail.adapter.a(this, (String)object, (String)object2, string2);
        object = a9.h0();
        object2 = new UGCImmVideoLoadMoreView();
        ((r6.f)object).C((q6.a)object2);
        a9.h0().z(true);
        a9.h0().E(3);
        object = a9.h0();
        object2 = new j(this);
        ((r6.f)object).D((p6.f)object2);
        a9.o0().d(false);
        a9.o0().c(2);
        object = a9.o0();
        object2 = new k(this);
        ((r6.g)object).b((p6.g)object2);
        this.s = a9;
    }

    public static /* synthetic */ com.transsnet.downloader.manager.g j0() {
        return UGCImmVideoDetailFragment.A0();
    }

    public static /* synthetic */ void k0(UGCImmVideoDetailFragment uGCImmVideoDetailFragment) {
        UGCImmVideoDetailFragment.N0(uGCImmVideoDetailFragment);
    }

    public static /* synthetic */ void l0(UGCImmVideoDetailFragment uGCImmVideoDetailFragment, int n8) {
        UGCImmVideoDetailFragment.X0(uGCImmVideoDetailFragment, n8);
    }

    public static /* synthetic */ void m0(UGCImmVideoDetailFragment uGCImmVideoDetailFragment, int n8) {
        UGCImmVideoDetailFragment.W0(uGCImmVideoDetailFragment, n8);
    }

    public static /* synthetic */ void n0(UGCImmVideoDetailFragment uGCImmVideoDetailFragment, UGCImmVideoContent uGCImmVideoContent) {
        UGCImmVideoDetailFragment.S0(uGCImmVideoDetailFragment, uGCImmVideoContent);
    }

    public static /* synthetic */ void o0(UGCImmVideoDetailFragment uGCImmVideoDetailFragment, UGCImmVideo uGCImmVideo) {
        UGCImmVideoDetailFragment.z0(uGCImmVideoDetailFragment, uGCImmVideo);
    }

    public static /* synthetic */ void p0(UGCImmVideoDetailFragment uGCImmVideoDetailFragment) {
        UGCImmVideoDetailFragment.M0(uGCImmVideoDetailFragment);
    }

    public static /* synthetic */ void q0(UGCImmVideoDetailFragment uGCImmVideoDetailFragment, View view) {
        UGCImmVideoDetailFragment.Q0(uGCImmVideoDetailFragment, view);
    }

    public static /* synthetic */ void r0(UGCImmVideoDetailFragment uGCImmVideoDetailFragment) {
        UGCImmVideoDetailFragment.a1(uGCImmVideoDetailFragment);
    }

    public static /* synthetic */ Unit s0(UGCImmVideoDetailFragment uGCImmVideoDetailFragment, DownloadBean downloadBean) {
        return UGCImmVideoDetailFragment.d1(uGCImmVideoDetailFragment, downloadBean);
    }

    public static /* synthetic */ void t0(UGCImmVideoDetailFragment uGCImmVideoDetailFragment, View view) {
        UGCImmVideoDetailFragment.P0(uGCImmVideoDetailFragment, view);
    }

    public static /* synthetic */ void u0(UGCImmVideoDetailFragment uGCImmVideoDetailFragment, UGCVideoDetailPlayBean uGCVideoDetailPlayBean) {
        UGCImmVideoDetailFragment.K0(uGCImmVideoDetailFragment, uGCVideoDetailPlayBean);
    }

    public static final /* synthetic */ com.transsion.ugcvideodetail.adapter.a v0(UGCImmVideoDetailFragment uGCImmVideoDetailFragment) {
        return uGCImmVideoDetailFragment.s;
    }

    public static final /* synthetic */ void w0(UGCImmVideoDetailFragment uGCImmVideoDetailFragment, DownloadBean downloadBean) {
        uGCImmVideoDetailFragment.f1(downloadBean);
    }

    private final void x0() {
        Serializable serializable = (UGCImmVideo)this.D0().L0().f();
        Object object = this.s;
        if (object != null) {
            int n8;
            int n9 = ((BaseQuickAdapter)object).g0(serializable) + 1;
            object = this.s;
            if (object != null) {
                n8 = ((BaseQuickAdapter)object).getItemCount();
            } else {
                n8 = 0;
                object = null;
            }
            if (n9 >= n8) {
                return;
            }
            a$a a$a = lg.a.a;
            int n10 = 4;
            String string2 = "UGCImmVideoDetail";
            String string3 = "autoPlayNext";
            a$a.f(a$a, string2, string3, false, n10, null);
            object = this.s;
            if (object != null) {
                serializable = (UGCImmVideo)((BaseQuickAdapter)object).f0(n9);
            } else {
                n9 = 0;
                serializable = null;
            }
            if (serializable != null && (serializable = ((UGCImmVideo)serializable).getUgcVideo()) != null) {
                n9 = ((UGCVideo)serializable).videoUGCPosition();
                object = this.D0().O0();
                serializable = Integer.valueOf(n9);
                ((b0)object).q(serializable);
            }
        }
    }

    private final void y0() {
        long l8 = this.z;
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 > 0) {
            String string2;
            Object object;
            l8 = System.currentTimeMillis();
            l9 = this.z;
            l8 -= l9;
            Object object2 = this.getLogViewConfig();
            if (object2 != null && (object2 = ((hj.b)object2).g()) != null) {
                object = "load_duration";
                string2 = String.valueOf(l8);
                object2 = ((HashMap)object2).put(object, string2);
            }
            object = lg.a.a;
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("load_duration: ");
            ((StringBuilder)object2).append(l8);
            String string3 = " ms";
            ((StringBuilder)object2).append(string3);
            String string4 = ((StringBuilder)object2).toString();
            int n8 = 4;
            string2 = "UGCImmVideoDetail";
            a$a.f((a$a)object, string2, string4, false, n8, null);
        }
    }

    private static final void z0(UGCImmVideoDetailFragment object, UGCImmVideo object2) {
        a$a a$a = lg.a.a;
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append("detailObserver: ");
        ((StringBuilder)object3).append(object2);
        Object object4 = ((StringBuilder)object3).toString();
        int n8 = 4;
        String string2 = "UGCImmVideoDetail";
        boolean bl = false;
        String string3 = null;
        object3 = a$a;
        a$a.f(a$a, string2, (String)object4, false, n8, null);
        if (object2 != null) {
            int n9;
            int n10;
            object3 = ((UGCImmVideo)object2).getUgcVideo();
            int n11 = 0;
            string2 = null;
            if (object3 != null) {
                object3 = ((UGCVideo)object3).getUgcVideoId();
            } else {
                n10 = 0;
                object3 = null;
            }
            object4 = ((UGCImmVideo)object2).getUgcVideo();
            if (object4 != null) {
                object4 = ((UGCVideo)object4).getOps();
            } else {
                n9 = 0;
                object4 = null;
            }
            if ((object4 == null || (n9 = object4.length()) == 0) && (object4 = ((UGCImmVideo)object2).getUgcVideo()) != null) {
                string3 = ((UGCImmVideoDetailFragment)object).c;
                ((UGCVideo)object4).setOps(string3);
            }
            ((UGCImmVideoDetailFragment)object).f = object2;
            object4 = ((UGCImmVideo)object2).getUgcVideo();
            ((UGCImmVideoDetailFragment)object).e = object3;
            object3 = ((UGCImmVideoDetailFragment)object).D0().D();
            string3 = ((UGCImmVideoDetailFragment)object).e;
            ((b0)object3).q(string3);
            object3 = ((UGCImmVideoDetailFragment)object).d;
            if (object3 == null || (n10 = object3.length()) == 0) {
                object3 = ((UGCImmVideo)object2).getUgcVideo();
                if (object3 != null && (object3 = ((UGCVideo)object3).getBelongToCollection()) != null) {
                    object3 = ((UGCVideoBelongToCollection)object3).getCollectionId();
                } else {
                    n10 = 0;
                    object3 = null;
                }
                ((UGCImmVideoDetailFragment)object).d = object3;
                object3 = ((UGCImmVideoDetailFragment)object).D0().B();
                string3 = ((UGCImmVideoDetailFragment)object).d;
                ((b0)object3).q(string3);
            }
            object3 = ((UGCImmVideo)object2).getUgcVideo();
            bl = false;
            string3 = null;
            if (object3 != null && (object3 = ((UGCVideo)object3).getBelongToCollection()) != null && (object3 = ((UGCVideoBelongToCollection)object3).getVideoNum()) != null) {
                n10 = (Integer)object3;
            } else {
                n10 = 0;
                object3 = null;
            }
            n8 = 1;
            if (n10 <= n8) {
                ((UGCImmVideoDetailFragment)object).d = null;
            }
            if ((object3 = ((UGCImmVideoDetailFragment)object).d) != null && (n10 = object3.length()) != 0) {
                n10 = 0;
                object3 = null;
            } else {
                n10 = n8;
            }
            if (n10 == 0 && (n10 = object4 != null ? ((UGCVideo)object4).videoUGCPosition() : n8) > n8 && (object3 = ((UGCImmVideoDetailFragment)object).s) != null && (object3 = ((BaseQuickAdapter)object3).o0()) != null) {
                ((r6.g)object3).d(n8 != 0);
            }
            object3 = ((UGCImmVideoDetailFragment)object).D0();
            string2 = ((UGCImmVideoDetailFragment)object).d;
            if (string2 != null && (n11 = string2.length()) != 0) {
                n11 = 0;
                string2 = null;
            } else {
                n11 = n8;
            }
            ((UGCImmVideoDetailViewModel)object3).b1((n11 ^= n8) != 0);
            object3 = ((UGCImmVideoDetailFragment)object).s;
            if (object3 != null) {
                ((BaseQuickAdapter)object3).p(object2);
            }
            if ((object3 = ((UGCImmVideo)object2).getUgcVideo()) != null) {
                ((UGCImmVideoDetailFragment)object).g1((UGCVideo)object3);
            }
            if ((object2 = ((UGCImmVideo)object2).toMediaSource()) != null) {
                object3 = ((UGCImmVideoDetailFragment)object).q;
                if (object3 != null && (object3 = object3.a()) != null) {
                    string2 = ((ao.e)object2).e();
                    bl = object3.containsKey(string2);
                }
                boolean bl2 = bl;
                object3 = new StringBuilder();
                ((StringBuilder)object3).append("detailAddDataSource---- ,inPlayerList:");
                ((StringBuilder)object3).append(bl);
                object4 = ((StringBuilder)object3).toString();
                n8 = 4;
                string2 = "UGCImmVideoDetail";
                bl = false;
                string3 = null;
                object3 = a$a;
                a$a.f(a$a, string2, (String)object4, false, n8, null);
                n10 = ((UGCImmVideoDetailFragment)object).p ? 1 : 0;
                if (!(n10 == 0 && bl2 || (object3 = ((UGCImmVideoDetailFragment)object).q) == null)) {
                    object3.addDataSource((ao.e)object2);
                }
                if ((object2 = ((UGCImmVideoDetailFragment)object).q) != null) {
                    object2.prepare();
                }
                if ((object = ((UGCImmVideoDetailFragment)object).q) != null) {
                    object.play();
                }
            }
        }
    }

    public final String C0() {
        return this.d;
    }

    public final String F0() {
        return this.o;
    }

    public final String G0() {
        return this.n;
    }

    public final String H0() {
        return this.m;
    }

    public final String I0() {
        return this.l;
    }

    public qv.f J0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = qv.f.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public final AppCompatImageView L0() {
        Object object = (qv.f)this.getMViewBinding();
        object = object != null ? ((qv.f)object).c : null;
        return object;
    }

    public final void Y0() {
        Object object = this.q;
        if (object != null) {
            object.release();
        }
        if ((object = this.u) != null) {
            ((com.transsion.ugcvideodetail.hepler.b)object).g();
        }
        object = this.E0();
        Object object2 = this.H;
        object.x((m0)object2);
        object = this.w;
        if (object != null) {
            object2 = this.v;
            ((Handler)object2).removeCallbacks((Runnable)object);
        }
    }

    public final void b1(boolean bl) {
        this.y = bl;
    }

    public final void c1(String object) {
        int n8;
        if (object != null && (n8 = object.length()) != 0) {
            this.x = object;
            Object object2 = (qv.f)this.getMViewBinding();
            if (object2 != null && (object2 = ((qv.f)object2).d) != null) {
                Object object3 = ((m)object2).b();
                String string2 = "getRoot(...)";
                Intrinsics.g(object3, string2);
                jg.c.k((View)object3);
                ((m)object2).c.setText("0%");
                object2 = this.E0();
                object3 = new b(this);
                object2.s((String)object, (Function1)object3);
                this.Z0();
                object = hj.i.a;
                object2 = MapsKt.f(TuplesKt.a("dialog_name", "download_view"));
                object3 = "/ugc_video/immersive_detail";
                ((hj.i)object).r((String)object3, (Map)object2);
            }
        }
    }

    public void canNonSubscriberPlay(boolean bl, int n8, int n9, mo.d d9) {
        f$a.a(this, bl, n8, n9, d9);
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public final void hideLoading() {
        Object object = (qv.f)this.getMViewBinding();
        if (object != null && (object = ((qv.f)object).e) != null) {
            jg.c.g((View)object);
        }
        object = this.F;
        int n8 = ((UGCImmVideoDetailFragment$c)object).b();
        ((Handler)object).removeMessages(n8);
    }

    public void initListener() {
        com.transsnet.downloader.manager.g g9 = this.E0();
        UGCImmVideoDetailFragment$b uGCImmVideoDetailFragment$b = this.H;
        g9.e(uGCImmVideoDetailFragment$b);
    }

    public void initPlayer() {
        f$a.b(this);
    }

    public void initViewData() {
        long l8;
        this.z = l8 = System.currentTimeMillis();
        this.initAdapter();
        this.O0();
        Object object = this.requireActivity();
        Intrinsics.g(object, "requireActivity(...)");
        Object object2 = new PagerLayoutManager((Context)object);
        boolean bl = true;
        ((PagerLayoutManager)object2).Y(bl);
        this.t = object2;
        com.transsion.ugcvideodetail.adapter.a a9 = this.s;
        lo.f f9 = this.q;
        ORPlayerView oRPlayerView = this.r;
        PagerLayoutManager pagerLayoutManager = this.t;
        this.u = object2 = new com.transsion.ugcvideodetail.hepler.b(this, a9, f9, oRPlayerView, pagerLayoutManager);
        object = this.t;
        if (object != null) {
            ((PagerLayoutManager)object).Z((ch.a)object2);
        }
        if ((object2 = (qv.f)this.getMViewBinding()) != null && (object2 = ((qv.f)object2).f) != null) {
            object = this.t;
            ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object);
        }
        if ((object2 = (qv.f)this.getMViewBinding()) != null && (object2 = ((qv.f)object2).f) != null) {
            object = this.s;
            ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object);
        }
        if ((object2 = (qv.f)this.getMViewBinding()) != null && (object2 = ((qv.f)object2).d) != null && (object2 = ((m)object2).b()) != null) {
            jg.c.g((View)object2);
        }
        if ((object2 = (qv.f)this.getMViewBinding()) != null && (object2 = ((qv.f)object2).d) != null && (object2 = ((m)object2).b()) != null) {
            jg.c.e((View)object2);
        }
        if ((object2 = (qv.f)this.getMViewBinding()) != null && (object2 = ((qv.f)object2).d) != null && (object2 = ((m)object2).b()) != null) {
            object = new h(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        if ((object2 = (qv.f)this.getMViewBinding()) != null && (object2 = ((qv.f)object2).b) != null) {
            jg.c.e((View)object2);
        }
        if ((object2 = (qv.f)this.getMViewBinding()) != null && (object2 = ((qv.f)object2).c) != null) {
            object = new i(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
    }

    public void initViewModel() {
        Object object = this.D0().D();
        Object object2 = this.e;
        ((b0)object).q(object2);
        object = this.D0().B();
        object2 = this.d;
        ((b0)object).q(object2);
        object = this.D0().J();
        object2 = this.A;
        ((LiveData)object).j(this, (c0)object2);
        object = this.D0().I0();
        object2 = this.B;
        ((LiveData)object).j(this, (c0)object2);
        object = this.D0().R0();
        object2 = this.C;
        ((LiveData)object).j(this, (c0)object2);
        object = this.D0().O0();
        object2 = this.D;
        ((LiveData)object).j(this, (c0)object2);
        object = this.D0();
        object2 = this.c;
        ((UGCImmVideoDetailViewModel)object).d1((String)object2);
        object = this.D0();
        object2 = this.l;
        ((UGCVideoDetailViewModel)object).j0((String)object2);
        object = this.D0();
        object2 = this.m;
        ((UGCVideoDetailViewModel)object).h0((String)object2);
        object = this.D0();
        object2 = this.n;
        ((UGCVideoDetailViewModel)object).g0((String)object2);
        this.B0();
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public void logPause() {
        super.logPause();
        long l8 = this.G;
        long l9 = 0L;
        long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        if (l10 != false) {
            l8 = SystemClock.elapsedRealtime();
            l9 = this.G;
            Object object = lg.a.a;
            CharSequence charSequence = new StringBuilder();
            charSequence.append("UGCImmVideoDetail fb log duration:");
            charSequence.append(l8 -= l9);
            charSequence = charSequence.toString();
            String[] stringArray = new String[]{charSequence};
            int n8 = 4;
            a$a.r((a$a)object, "Report", stringArray, false, n8, null);
            object = com.transsion.baselib.report.e.a;
            Long l11 = l8;
            Context context = this.getContext();
            charSequence = "UGCImmVideoDetailFragment";
            ((com.transsion.baselib.report.e)object).n((String)charSequence, l11, context);
        }
    }

    public void logResume() {
        long l8;
        super.logResume();
        this.G = l8 = SystemClock.elapsedRealtime();
    }

    public hj.b newLogViewConfig() {
        hj.b b9 = new hj.b("/ugc_video/immersive_detail", false, 2, null);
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
        object = com.transsion.baselib.report.launch.b.a.b();
        String string2 = "KEY_UGC_IMM_VIDEO_AUTO_PLAY";
        boolean bl = ((MMKV)object).getBoolean(string2, false);
        if (bl) {
            this.x0();
        }
    }

    public void onConnected(Network object, NetworkCapabilities networkCapabilities) {
        Intrinsics.h(object, "network");
        String string2 = "networkCapabilities";
        Intrinsics.h(networkCapabilities, string2);
        super.onConnected((Network)object, networkCapabilities);
        a$a a$a = lg.a.a;
        int n8 = 4;
        String string3 = "UGCImmVideoDetail";
        String string4 = "onConnected";
        a$a.f(a$a, string3, string4, false, n8, null);
        this.T0();
        object = this.u;
        if (object != null && (object = ((com.transsion.ugcvideodetail.hepler.b)object).f()) != null) {
            ((UGCImmVideoItemView)object).onNetConnect();
        }
        if ((object = this.E) != null && (object = this.q) != null) {
            object.prepare();
        }
    }

    public void onDestroyView() {
        super.onDestroyView();
    }

    public void onFocusChange(boolean bl) {
        f$a.g(this, bl);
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

    public void onMediaItemTransition(String object) {
        boolean bl;
        Object object2 = this.f;
        if (object2 != null && (object2 = ((UGCImmVideo)object2).toMediaSource()) != null) {
            object2 = ((ao.e)object2).e();
        } else {
            bl = false;
            object2 = null;
        }
        bl = Intrinsics.c(object, object2);
        if (bl) {
            a$a a$a = lg.a.a;
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("onMediaItemTransition \uff1a");
            ((StringBuilder)object2).append((String)object);
            ((StringBuilder)object2).append(",\u662f\u5f53\u524d\u89c6\u9891\uff0c\u8df3\u8fc7");
            object = ((StringBuilder)object2).toString();
            String[] stringArray = new String[]{object};
            a$a.r(a$a, "UGCImmVideoDetail", stringArray, false, 4, null);
            return;
        }
        object2 = com.transsion.baselib.report.launch.b.a.b();
        bl = ((MMKV)object2).getBoolean("KEY_UGC_IMM_VIDEO_AUTO_PLAY", false);
        a$a a$a = lg.a.a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("onMediaItemTransition autoPlay:");
        charSequence.append(bl);
        charSequence.append(", uuid\uff1a");
        charSequence.append((String)object);
        String string2 = charSequence.toString();
        int n8 = 4;
        charSequence = "UGCImmVideoDetail";
        a$a.f(a$a, (String)charSequence, string2, false, n8, null);
        if (bl) {
            this.x0();
            object = this.u;
            if (object != null && (object = ((com.transsion.ugcvideodetail.hepler.b)object).f()) != null) {
                ((UGCImmVideoItemView)object).onItemViewMediaItemTransition();
            }
        }
    }

    public void onPause() {
        super.onPause();
        Object object = this.u;
        if (object != null && (object = ((com.transsion.ugcvideodetail.hepler.b)object).f()) != null) {
            ((UGCImmVideoItemView)object).onPagePause();
        }
    }

    public void onPlayError(PlayError playError, ao.e e9) {
        Intrinsics.h(playError, "errorInfo");
        f$a.q(this, playError, e9);
        this.E = playError;
    }

    public void onPlayerRelease(ao.e e9) {
        f$a.t(this, e9);
    }

    public void onPlayerReset() {
        f$a.v(this);
    }

    public void onPrepare(ao.e e9) {
        f$a.w(this, e9);
        this.E = null;
    }

    public void onProgress(long l8, ao.e e9) {
        f$a.y(this, l8, e9);
    }

    public void onRenderFirstFrame() {
        f$a.A(this);
    }

    public void onResume() {
        super.onResume();
        Object object = this.u;
        if (object != null && (object = ((com.transsion.ugcvideodetail.hepler.b)object).f()) != null) {
            ((UGCImmVideoItemView)object).onPageResume();
        }
    }

    public void onSetDataSource() {
        f$a.B(this);
    }

    public void onStop() {
        super.onStop();
        Object object = this.u;
        if (object != null && (object = ((com.transsion.ugcvideodetail.hepler.b)object).f()) != null) {
            ((UGCImmVideoItemView)object).onPageStop();
        }
    }

    public void onTracksAudioBitrateChange(int n8) {
        f$a.C(this, n8);
    }

    public void onTracksChange(mo.c c9) {
        f$a.D(this, c9);
    }

    public void onTracksVideoBitrateChange(int n8) {
        f$a.E(this, n8);
    }

    public void onVideoPause(ao.e e9) {
        f$a.F(this, e9);
    }

    public void onVideoSizeChanged(int n8, int n9) {
        f$a.H(this, n8, n9);
    }

    public void onVideoStart(ao.e e9) {
        f$a.I(this, e9);
    }

    public void receiveArguments() {
        String string2;
        Object object;
        super.receiveArguments();
        Object object2 = hj.i.a.i();
        this.o = object2;
        object2 = this.getArguments();
        String string3 = null;
        if (object2 != null) {
            object = "id";
            object2 = ((BaseBundle)object2).getString((String)object);
        } else {
            object2 = null;
        }
        this.e = object2;
        object2 = this.getArguments();
        if (object2 != null) {
            object = "collection_id";
            object2 = ((BaseBundle)object2).getString((String)object);
        } else {
            object2 = null;
        }
        this.d = object2;
        object2 = this.getArguments();
        if (object2 != null) {
            object = "subject_id";
            object2 = ((BaseBundle)object2).getString((String)object);
        } else {
            object2 = null;
        }
        this.h = object2;
        object2 = this.getArguments();
        if (object2 != null) {
            object = "ugcCategory";
            object2 = ((BaseBundle)object2).getString((String)object);
        } else {
            object2 = null;
        }
        this.g = object2;
        object2 = this.getArguments();
        if (object2 != null) {
            object = "ops";
            object2 = ((BaseBundle)object2).getString((String)object);
        } else {
            object2 = null;
        }
        this.c = object2;
        object2 = this.getArguments();
        if (object2 != null) {
            object = "parent_video_id";
            object2 = ((BaseBundle)object2).getString((String)object);
        } else {
            object2 = null;
        }
        this.n = object2;
        object2 = this.getArguments();
        if (object2 != null) {
            object = "tab_id";
            object2 = ((BaseBundle)object2).getString((String)object);
        } else {
            object2 = null;
        }
        this.j = object2;
        object2 = this.getArguments();
        boolean bl = false;
        object = null;
        if (object2 != null) {
            string2 = "ugc_without_history";
            bl = ((BaseBundle)object2).getBoolean(string2, false);
        }
        this.i = bl;
        object2 = this.getArguments();
        if (object2 != null) {
            string3 = ((BaseBundle)object2).getString("from_opt_id");
        }
        this.k = string3;
        object2 = this.getLogViewConfig();
        if (object2 != null) {
            string3 = this.o;
            ((hj.b)object2).j(string3);
        }
        object = lg.a.a;
        object2 = this.d;
        string3 = this.e;
        string2 = this.n;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("receiveArguments: collectionId:");
        charSequence.append((String)object2);
        charSequence.append(", ugcVideoId=");
        charSequence.append(string3);
        charSequence.append(", previousPageVideoId=");
        charSequence.append(string2);
        charSequence = charSequence.toString();
        a$a.f((a$a)object, "UGCImmVideoDetail", (String)charSequence, false, 4, null);
    }

    public void retryLoadData() {
    }

    public void setOnSeekCompleteListener() {
        f$a.K(this);
    }

    public final void startLoading() {
        UGCImmVideoDetailFragment$c uGCImmVideoDetailFragment$c = this.F;
        int n8 = uGCImmVideoDetailFragment$c.b();
        boolean bl = uGCImmVideoDetailFragment$c.hasMessages(n8);
        if (!bl) {
            uGCImmVideoDetailFragment$c = this.F;
            n8 = uGCImmVideoDetailFragment$c.b();
            UGCImmVideoDetailFragment$c uGCImmVideoDetailFragment$c2 = this.F;
            long l8 = uGCImmVideoDetailFragment$c2.a();
            uGCImmVideoDetailFragment$c.sendEmptyMessageDelayed(n8, l8);
        }
    }
}

