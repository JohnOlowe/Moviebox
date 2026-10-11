/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.fragment.download;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.coordinatorlayout.widget.CoordinatorLayout$c;
import androidx.coordinatorlayout.widget.CoordinatorLayout$f;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import com.blankj.utilcode.util.NetworkUtils;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.c0;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayout$OnTabSelectedListener;
import com.google.android.material.tabs.TabLayout$Tab;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.ad.bidding.video.BiddingVideoManager$Companion;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$drawable;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.R$mipmap;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv.ad.common.STCommonVideoAdHelper;
import com.transsion.shorttv.base.fragment.PageStatusFragment;
import com.transsion.shorttv.base.widget.DefaultView;
import com.transsion.shorttv.base.widget.DefaultView$DefaultViewStyle;
import com.transsion.shorttv.base.widget.DefaultView$ModelStyle;
import com.transsion.shorttv.bean.Cover;
import com.transsion.shorttv.bean.DownloadItem;
import com.transsion.shorttv.bean.DownloadListBean;
import com.transsion.shorttv.bean.ShortTVFavInfo;
import com.transsion.shorttv.bean.ShortTVItem;
import com.transsion.shorttv.bean.SkuInfo;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.order.bean.CreatePaynicornOrderReqBean;
import com.transsion.shorttv.ui.adapter.ShortTvDownloadEpListAdapter;
import com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment$a;
import com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment$a$a;
import com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment$a$a$a;
import com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment$a$a$b;
import com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment$a$a$c;
import com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment$a$a$d;
import com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment$b;
import com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment$c;
import com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment$d;
import com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment$e;
import com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment$f;
import com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment$initHistory$1;
import com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment$initView$behavior$1;
import com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment$onDownload$3;
import com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1;
import com.transsion.shorttv.ui.fragment.download.ShortTvDownloadReBaseFragment;
import com.transsion.shorttv.ui.fragment.download.a;
import com.transsion.shorttv.ui.fragment.download.b;
import com.transsion.shorttv.ui.fragment.download.c;
import com.transsion.shorttv.ui.fragment.download.d;
import com.transsion.shorttv.ui.fragment.download.e;
import com.transsion.shorttv.ui.fragment.download.f;
import com.transsion.shorttv.ui.fragment.download.g;
import com.transsion.shorttv.ui.fragment.download.i;
import com.transsion.shorttv.ui.fragment.download.j;
import com.transsion.shorttv.ui.fragment.download.k;
import com.transsion.shorttv.ui.fragment.download.l;
import com.transsion.shorttv.ui.fragment.download.m;
import com.transsion.shorttv.ui.fragment.download.n;
import com.transsion.shorttv.ui.fragment.download.o;
import com.transsion.shorttv.ui.fragment.download.p;
import com.transsion.shorttv.ui.fragment.download.q;
import com.transsion.shorttv.ui.fragment.download.r;
import com.transsion.shorttv.ui.fragment.download.s;
import com.transsion.shorttv.ui.fragment.download.t;
import com.transsion.shorttv.ui.fragment.download.u;
import com.transsion.shorttv.ui.fragment.download.v;
import com.transsion.shorttv.ui.fragment.download.w;
import com.transsion.shorttv.ui.fragment.download.x;
import com.transsion.shorttv.ui.widget.ShortTvDownloadInfoExtendView;
import com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import fs.b$a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.y0;
import lg.a$a;
import ms.z;

public class ShortTVDownloadReFragment
extends ShortTvDownloadReBaseFragment {
    public static final ShortTVDownloadReFragment$a O;
    private Subject A;
    private String B;
    private String C;
    private String D;
    private boolean E;
    private boolean F;
    private String G;
    private ShortTVDownloadReFragment$a$a H;
    private STCommonVideoAdHelper I;
    private boolean J;
    private Function0 K;
    private DownloadListBean L;
    private int M;
    private final int N;
    private Function0 m;
    private final androidx.activity.result.b n;
    private final int o;
    private final Lazy p;
    private boolean q;
    private ShortTvDownloadEpListAdapter r;
    private int s;
    private final Map t;
    private final Map u;
    private int v;
    private int w;
    private int x;
    private String y;
    private String z;

    static {
        ShortTVDownloadReFragment$a shortTVDownloadReFragment$a;
        O = shortTVDownloadReFragment$a = new ShortTVDownloadReFragment$a(null);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public ShortTVDownloadReFragment() {
        Object object;
        int n8;
        Object object2;
        Object object3;
        block17: {
            Throwable throwable2;
            block16: {
                block15: {
                    block11: {
                        Object object4;
                        block14: {
                            boolean bl;
                            block12: {
                                block13: {
                                    object3 = new f.j();
                                    object2 = new e(this);
                                    object3 = this.registerForActivityResult((f.a)object3, (androidx.activity.result.a)object2);
                                    Intrinsics.g(object3, "registerForActivityResult(...)");
                                    this.n = object3;
                                    this.o = n8 = a0.a(12.0f);
                                    object3 = new f();
                                    this.p = object3 = LazyKt.b((Function0)object3);
                                    object3 = new LinkedHashMap();
                                    this.t = object3;
                                    object3 = new LinkedHashMap();
                                    this.u = object3;
                                    this.v = 1;
                                    this.w = n8 = 20;
                                    this.y = object3 = "";
                                    this.z = object3;
                                    this.G = object3;
                                    this.H = object3 = ShortTVDownloadReFragment$a$a$c.a;
                                    object3 = ur.a.a;
                                    object3 = "adUnlockEpLimitForDownload";
                                    object2 = "ShortTvPlayerUnlockDownloadScene";
                                    object = null;
                                    try {
                                        object4 = Result.Companion;
                                        object4 = com.transsion.ad.scene.d.a;
                                        object2 = ((com.transsion.ad.scene.d)object4).b((String)object2);
                                        if (object2 != null) {
                                            object3 = ((JsonObject)object2).get((String)object3);
                                        } else {
                                            n8 = 0;
                                            object3 = null;
                                        }
                                        object2 = Integer.class;
                                        object2 = Reflection.b(object2);
                                        object4 = String.class;
                                        object4 = Reflection.b(object4);
                                        bl = Intrinsics.c(object2, object4);
                                        if (bl) {
                                            if (object3 != null) {
                                                ((JsonElement)object3).getAsString();
                                            }
                                            break block11;
                                        }
                                        object4 = Integer.TYPE;
                                        bl = Intrinsics.c(object2, object4 = Reflection.b(object4));
                                        if (!bl) break block12;
                                        if (object3 != null) {
                                            n8 = ((JsonElement)object3).getAsInt();
                                            object3 = n8;
                                            break block13;
                                        }
                                        n8 = 0;
                                        object3 = null;
                                    }
                                    catch (Throwable throwable2) {}
                                }
                                boolean bl2 = object3 instanceof Integer;
                                if (bl2) break block15;
                                break block11;
                            }
                            object4 = Long.TYPE;
                            object4 = Reflection.b(object4);
                            bl = Intrinsics.c(object2, object4);
                            if (!bl) break block14;
                            if (object3 != null) {
                                ((JsonElement)object3).getAsLong();
                            }
                            break block11;
                            break block16;
                        }
                        object4 = Boolean.TYPE;
                        boolean bl = Intrinsics.c(object2, object4 = Reflection.b(object4));
                        if (bl && object3 != null) {
                            ((JsonElement)object3).getAsBoolean();
                        }
                    }
                    n8 = 0;
                    object3 = null;
                }
                object3 = Result.constructor-impl(object3);
                break block17;
            }
            object2 = Result.Companion;
            object3 = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object2 = Result.exceptionOrNull-impl(object3);
        if (object2 == null) {
            object = object3;
        }
        n8 = (object = (Integer)object) != null ? (Integer)object : 10;
        this.N = n8;
    }

    public static /* synthetic */ void A0(ShortTVDownloadReFragment shortTVDownloadReFragment, View view) {
        ShortTVDownloadReFragment.j1(shortTVDownloadReFragment, view);
    }

    private final void A1(long l8) {
        ShortTVDownloadReFragment shortTVDownloadReFragment = this;
        Object object = this.H;
        int n8 = object instanceof ShortTVDownloadReFragment$a$a$d;
        int n9 = 0;
        Object object2 = null;
        Iterator iterator = null;
        if (n8 != 0) {
            object = this.h0();
            if (object != null && (object = ((ShortTvDownloadViewModel)object).p()) != null) {
                object = ((LiveData)object).f();
                iterator = object;
                iterator = (Subject)object;
            }
            if ((object = (Integer)this.g0().j0().f()) != null) {
                n9 = (Integer)object;
            }
            ss.b.a.d((Subject)((Object)iterator), n9, "minitv_ad");
            this.X1();
            return;
        }
        n8 = object instanceof ShortTVDownloadReFragment$a$a$a;
        if (n8 != 0) {
            object = this.h0();
            if (object != null && (object = ((ShortTvDownloadViewModel)object).p()) != null) {
                object = ((LiveData)object).f();
                iterator = object;
                iterator = (Subject)object;
            }
            if ((object = (Integer)this.g0().j0().f()) != null) {
                n9 = (Integer)object;
            }
            ss.b.a.d((Subject)((Object)iterator), n9, "minitv_pay");
            this.S0();
            return;
        }
        n8 = object instanceof ShortTVDownloadReFragment$a$a$b;
        if (n8 != 0) {
            object = fs.b.a;
            n8 = R$string.short_tv_no_unlock_method_available;
            String string2 = this.getString(n8);
            ((b$a)object).e(string2);
            return;
        }
        boolean bl = object instanceof ShortTVDownloadReFragment$a$a$c;
        if (bl) {
            DownloadListBean downloadListBean;
            Object object3;
            String[] stringArray;
            int n10;
            Object object4;
            Object object5;
            Object object6;
            long l9;
            object = this.g0().s0();
            boolean bl2 = true;
            if (object != null) {
                l9 = l8;
                boolean bl3 = object.e(l8);
                if (bl3 == bl2) {
                    return;
                }
            }
            Object object7 = new ArrayList();
            object = this.h0();
            if (object != null && (object = ((ShortTvDownloadViewModel)object).q()) != null && (object = (Map)((LiveData)object).f()) != null) {
                object = object.entrySet().iterator();
                while ((n8 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                    object6 = shortTVDownloadReFragment.t;
                    object5 = object.next();
                    object4 = object5.getKey();
                    boolean bl4 = object6.containsKey(object4);
                    if (!bl4) continue;
                    object6 = shortTVDownloadReFragment.t;
                    object5 = object5.getKey();
                    if ((object5 = (DownloadItem)object6.get(object5)) == null) continue;
                    object7.add(object5);
                }
            }
            Object object8 = lg.a.a;
            object = this.getTAG();
            object5 = "<get-TAG>(...)";
            Intrinsics.g(object, (String)object5);
            int n11 = 4;
            String string2 = "onDownload ";
            a$a.f((a$a)object8, object, string2, false, n11, null);
            object = (z)this.getMViewBinding();
            if (object != null && (object = ((z)object).G) != null) {
                yr.b.e((View)object);
            }
            if ((object = (z)this.getMViewBinding()) != null && (object = ((z)object).k) != null) {
                yr.b.b((View)object);
            }
            if ((object = (z)this.getMViewBinding()) != null && (object = ((z)object).w) != null) {
                yr.b.b((View)object);
            }
            if ((object = (z)this.getMViewBinding()) != null && (object = ((z)object).q) != null) {
                yr.b.e((View)object);
            }
            if ((object = (z)this.getMViewBinding()) != null && (object = ((z)object).g) != null) {
                yr.b.e((View)object);
            }
            Object object9 = object7.iterator();
            boolean bl5 = false;
            object = null;
            while ((n8 = (int)(object9.hasNext() ? 1 : 0)) != 0) {
                object5 = object9.next();
                n10 = n9 + 1;
                if (n9 < 0) {
                    CollectionsKt.u();
                }
                stringArray = object5;
                stringArray = (DownloadItem)object5;
                String string3 = UUID.randomUUID().toString();
                object5 = "toString(...)";
                Intrinsics.g(string3, (String)object5);
                stringArray.setTaskId(string3);
                object3 = object != null && (n8 = stringArray.getEp()) >= (n9 = ((DownloadItem)object).getEp()) ? object : stringArray;
                object5 = shortTVDownloadReFragment.y;
                object2 = shortTVDownloadReFragment.z;
                object6 = shortTVDownloadReFragment.B;
                object4 = stringArray.getResourceId();
                String string4 = shortTVDownloadReFragment.C;
                String string5 = stringArray.getResourceId();
                object = this;
                this.Z0((String)object5, (String)object2, (String)object6, (String)object4, string4, string5, string3);
                object = lg.a.a;
                object5 = shortTVDownloadReFragment.B;
                object2 = stringArray.getResourceId();
                object6 = new StringBuilder();
                object4 = "\u5267\u96c6\u591a\u8d44\u6e90\uff0c\u4e0b\u8f7d\u70b9\u51fb\uff0c\u5f00\u59cb\u4e0b\u8f7d: subjectId = ";
                ((StringBuilder)object6).append((String)object4);
                ((StringBuilder)object6).append((String)object5);
                ((StringBuilder)object6).append(",resourceId = ");
                ((StringBuilder)object6).append((String)object2);
                object5 = ((StringBuilder)object6).toString();
                object5 = new String[]{object5};
                object2 = "Download";
                ((a$a)object).p((String)object2, (String[])object5, bl2);
                n9 = n10;
                object = object3;
            }
            object = this.g0();
            object9 = ((ShortTvViewModel)object).s0();
            if (object9 != null) {
                downloadListBean = shortTVDownloadReFragment.L;
                stringArray = shortTVDownloadReFragment.A;
                object3 = shortTVDownloadReFragment.C;
                object = shortTVDownloadReFragment.y;
                object5 = shortTVDownloadReFragment.z;
                object2 = object7;
                object7 = object;
                object8 = object5;
                object9.h(downloadListBean, (Subject)stringArray, (String)object3, (String)object, (String)object5, (List)object2);
            } else {
                object2 = object7;
            }
            object = this.h0();
            if (object != null) {
                object5 = shortTVDownloadReFragment.B;
                ((ShortTvDownloadViewModel)object).w((String)object5, (List)object2);
            }
            LifecycleCoroutineScope lifecycleCoroutineScope = androidx.lifecycle.v.a(this);
            stringArray = new ShortTVDownloadReFragment$onDownload$3(shortTVDownloadReFragment, null);
            int n12 = 3;
            object7 = null;
            object9 = null;
            n10 = 0;
            downloadListBean = null;
            kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, (Function2)stringArray, n12, null);
            int n13 = object2.size() / 20 * 100;
            long l10 = n13;
            l9 = 300L;
            l10 += l9;
            object6 = (z)this.getMViewBinding();
            if (object6 != null && (object6 = ((z)object6).q) != null) {
                object4 = new Object(shortTVDownloadReFragment, (List)object2);
                ((View)object6).postDelayed((Runnable)object4, l10);
            }
            return;
        }
        object = new NoWhenBranchMatchedException();
        throw object;
    }

    public static /* synthetic */ com.transsion.shorttv.utils.b B0() {
        return ShortTVDownloadReFragment.R1();
    }

    private static final void B1(ShortTVDownloadReFragment shortTVDownloadReFragment, List list2) {
        boolean bl;
        FragmentActivity fragmentActivity = shortTVDownloadReFragment.getActivity();
        if (fragmentActivity != null && !(bl = fragmentActivity.isFinishing()) && !(bl = fragmentActivity.isDestroyed())) {
            bl = list2.isEmpty();
            if (bl) {
                return;
            }
            qs.d d9 = shortTVDownloadReFragment.g0().s0();
            if (d9 != null) {
                DownloadItem downloadItem = (DownloadItem)CollectionsKt.i0(list2);
                int n8 = list2.size();
                String string2 = shortTVDownloadReFragment.G;
                d9.i(fragmentActivity, downloadItem, n8, string2);
            }
            shortTVDownloadReFragment.f0();
        }
    }

    public static /* synthetic */ Unit C0(ShortTVDownloadReFragment shortTVDownloadReFragment, Long l8) {
        return ShortTVDownloadReFragment.t1(shortTVDownloadReFragment, l8);
    }

    private final void C1(TabLayout$Tab tabLayout$Tab) {
        int n8;
        int n9;
        if (tabLayout$Tab != null && (n9 = tabLayout$Tab.isSelected()) == (n8 = 1)) {
            this.x = n9 = tabLayout$Tab.getPosition();
            int n10 = tabLayout$Tab.getPosition() * 25;
            Object object = (z)this.getMViewBinding();
            n8 = 0;
            Object object2 = null;
            if (object != null && (object = ((z)object).s) != null) {
                object = ((RecyclerView)object).getLayoutManager();
            } else {
                n9 = 0;
                object = null;
            }
            boolean bl = object instanceof GridLayoutManager;
            if (bl) {
                object2 = object;
                object2 = (GridLayoutManager)object;
            }
            if (object2 != null) {
                n9 = 0;
                object = null;
                ((LinearLayoutManager)object2).scrollToPositionWithOffset(n10, 0);
            }
        }
    }

    public static /* synthetic */ void D0(ShortTVDownloadReFragment shortTVDownloadReFragment, ActivityResult activityResult) {
        ShortTVDownloadReFragment.z1(shortTVDownloadReFragment, activityResult);
    }

    private final void D1(View object) {
        boolean bl;
        Object object2 = ds.d.a;
        int n8 = ((View)object).getId();
        long l8 = 500L;
        if ((n8 = (int)(((ds.d)object2).a(n8, l8) ? 1 : 0)) != 0) {
            return;
        }
        object = nh.m.a;
        n8 = ((nh.m)object).e() ? 1 : 0;
        if (n8 == 0) {
            object = fs.b.a;
            int n9 = R$string.short_tv_no_network_toast;
            ((b$a)object).d(n9);
            return;
        }
        object = this.g1();
        object2 = this.B;
        Serializable serializable = this.A;
        if (serializable != null && (serializable = ((Subject)serializable).getShortTVFavInfo()) != null) {
            bl = ((ShortTVFavInfo)serializable).getHasFavorite();
        } else {
            bl = false;
            serializable = null;
        }
        String string2 = "minitv_download";
        String string3 = "";
        ((com.transsion.shorttv.utils.b)object).c((String)object2, string3, bl, string2);
        object = this.h0();
        if (object != null) {
            object2 = this.A;
            ((ShortTvDownloadViewModel)object).g((Subject)object2);
        }
    }

    public static /* synthetic */ void E0(ShortTVDownloadReFragment shortTVDownloadReFragment, View view) {
        ShortTVDownloadReFragment.n1(shortTVDownloadReFragment, view);
    }

    private final void E1(int n8) {
        Object object = this.r;
        Intrinsics.e(object);
        object = ((ShortTvDownloadEpListAdapter)object).getData();
        int n9 = object.size();
        if (n8 >= n9) {
            return;
        }
        n9 = ((js.d)(object = (js.d)object.get(n8))).c() ? 1 : 0;
        if (n9) {
            return;
        }
        Object object2 = this.h0();
        if (object2 != null) {
            ((ShortTvDownloadViewModel)object2).v((js.d)object);
        }
        object2 = this.t;
        Number number = n8;
        object2 = (DownloadItem)object2.get(number);
        long l8 = 0L;
        long l9 = object2 != null && (object2 = ((DownloadItem)object2).getSize()) != null ? (Long)object2 : l8;
        object2 = this.h0();
        if (object2 != null && (object2 = ((ShortTvDownloadViewModel)object2).r()) != null && (object2 = (Long)((LiveData)object2).f()) != null) {
            l8 = (Long)object2;
        }
        if (n9 = (int)(((js.d)object).d() ? 1 : 0)) {
            n9 = 0;
            ((js.d)object).g(false);
            object2 = this.h0();
            if (object2 != null && (object2 = ((ShortTvDownloadViewModel)object2).r()) != null) {
                number = l8 -= l9;
                ((b0)object2).q(number);
            }
        } else {
            n9 = 1;
            ((js.d)object).g(n9 != 0);
            object2 = this.h0();
            if (object2 != null && (object2 = ((ShortTvDownloadViewModel)object2).r()) != null) {
                number = l8 += l9;
                ((b0)object2).q(number);
            }
        }
        if ((object2 = this.r) != null) {
            ((RecyclerView$Adapter)object2).notifyItemChanged(n8, object);
        }
    }

    public static /* synthetic */ Unit F0(ShortTVDownloadReFragment shortTVDownloadReFragment, DownloadListBean downloadListBean) {
        return ShortTVDownloadReFragment.q1(shortTVDownloadReFragment, downloadListBean);
    }

    private final void F1(View object) {
        Object object2 = ds.d.a;
        int n8 = ((View)object).getId();
        long l8 = 500L;
        if ((n8 = (int)(((ds.d)object2).a(n8, l8) ? 1 : 0)) != 0) {
            return;
        }
        object = TheRouter.c(ls.a.a.b());
        object2 = this.A;
        object2 = object2 != null ? ((Subject)object2).getSubjectId() : null;
        object = ((Navigator)object).K("id", (String)object2);
        object2 = this.getContext();
        Navigator.x((Navigator)object, (Context)object2, null, 2, null);
        this.f0();
    }

    public static final /* synthetic */ void G0(ShortTVDownloadReFragment shortTVDownloadReFragment, String string2, Subject subject, int n8) {
        shortTVDownloadReFragment.U0(string2, subject, n8);
    }

    private final void G1() {
        Object object = ds.d.a;
        int n8 = -912345;
        long l8 = 1000L;
        boolean bl = ((ds.d)object).a(n8, l8);
        if (bl) {
            return;
        }
        bl = this.w1();
        if (!bl) {
            object = fs.b.a;
            n8 = R$string.short_tv_download_no_options_toast;
            ((b$a)object).d(n8);
            return;
        }
        object = (z)this.getMViewBinding();
        if (object != null && (object = ((z)object).l) != null) {
            this.F = bl = ((View)object).isSelected() ^ true;
            this.M1(bl);
        }
    }

    public static final /* synthetic */ int H0(ShortTVDownloadReFragment shortTVDownloadReFragment) {
        return shortTVDownloadReFragment.x;
    }

    private final void H1(long l8) {
        String string2;
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 > 0) {
            a$a a$a = lg.a.a;
            String string3 = this.getTAG();
            Intrinsics.g(string3, "<get-TAG>(...)");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("observe totalSize:");
            stringBuilder.append(l8);
            String string4 = stringBuilder.toString();
            int n8 = 4;
            a$a.v(a$a, string3, string4, false, n8, null);
            l11 = 1;
            string2 = com.blankj.utilcode.util.i.b(l8, (int)l11);
            Intrinsics.e(string2);
        } else {
            string2 = "";
        }
        this.G = string2;
        this.U1();
    }

    public static final /* synthetic */ Map I0(ShortTVDownloadReFragment shortTVDownloadReFragment) {
        return shortTVDownloadReFragment.t;
    }

    private final void I1(View object) {
        Object object2 = ds.d.a;
        int n8 = ((View)object).getId();
        long l8 = 500L;
        if ((n8 = (int)(((ds.d)object2).a(n8, l8) ? 1 : 0)) != 0) {
            return;
        }
        object = this.g1();
        object2 = this.B;
        int n9 = 2;
        String string2 = null;
        com.transsion.shorttv.utils.b.e((com.transsion.shorttv.utils.b)object, (String)object2, null, n9, null);
        object = this.g0().C0();
        if (object != null) {
            object2 = this.B;
            Object object3 = this.A;
            if (object3 != null) {
                string2 = ((Subject)object3).getTitle();
            }
            object3 = this.y;
            object.a(this, (String)object2, string2, (String)object3);
        }
    }

    public static final /* synthetic */ ShortTvDownloadEpListAdapter J0(ShortTVDownloadReFragment shortTVDownloadReFragment) {
        return shortTVDownloadReFragment.r;
    }

    private final void J1() {
        BiddingVideoManager$Companion.b(BiddingVideoManager.w, "ShortTvPlayerUnlockDownloadScene", null, 2, null);
    }

    public static final /* synthetic */ Subject K0(ShortTVDownloadReFragment shortTVDownloadReFragment) {
        return shortTVDownloadReFragment.A;
    }

    private final void K1() {
        Object object = (z)this.getMViewBinding();
        if (object != null && (object = ((z)object).i) != null) {
            ((ViewGroup)object).removeAllViews();
            int n8 = 8;
            ((View)object).setVisibility(n8);
        }
    }

    public static final /* synthetic */ String L0(ShortTVDownloadReFragment shortTVDownloadReFragment) {
        return shortTVDownloadReFragment.B;
    }

    private final ShortTVDownloadReFragment$a$a L1() {
        Integer n8;
        Integer n9;
        boolean bl;
        int n10;
        Object object = this.h0();
        boolean bl2 = false;
        List list2 = null;
        if (object != null && (object = ((ShortTvDownloadViewModel)object).p()) != null) {
            object = (Subject)((LiveData)object).f();
        } else {
            n10 = 0;
            object = null;
        }
        int n11 = this.Y0();
        if (n11 == 0) {
            return ShortTVDownloadReFragment$a$a$c.a;
        }
        if (object != null) {
            list2 = ((Subject)object).getUnlockType();
        }
        boolean bl3 = true;
        if (list2 != null && (bl = list2.contains(n9 = Integer.valueOf(bl3 ? 1 : 0))) == bl3) {
            bl = bl3;
        } else {
            bl = false;
            n9 = null;
        }
        int n12 = 2;
        if (list2 != null && (bl2 = list2.contains(n8 = Integer.valueOf(n12))) == bl3) {
            bl2 = bl3;
        } else {
            bl2 = false;
            list2 = null;
        }
        if (object != null && (n10 = ((Subject)object).getMiniTvType()) == n12) {
            if (!bl && !bl2) {
                return ShortTVDownloadReFragment$a$a$b.a;
            }
            if (bl) {
                return ShortTVDownloadReFragment$a$a$a.a;
            }
            object = new ShortTVDownloadReFragment$a$a$d(bl3);
            return object;
        }
        if (!bl && !bl2) {
            return ShortTVDownloadReFragment$a$a$b.a;
        }
        n10 = this.N;
        object = n11 <= n10 ? (bl2 ? new ShortTVDownloadReFragment$a$a$d(false) : (bl ? ShortTVDownloadReFragment$a$a$a.a : ShortTVDownloadReFragment$a$a$b.a)) : (bl ? ShortTVDownloadReFragment$a$a$a.a : (bl2 ? new ShortTVDownloadReFragment$a$a$d(false) : ShortTVDownloadReFragment$a$a$b.a));
        return object;
    }

    public static final /* synthetic */ void M0(ShortTVDownloadReFragment shortTVDownloadReFragment, long l8) {
        shortTVDownloadReFragment.A1(l8);
    }

    private final void M1(boolean bl) {
        Object object = lg.a.a;
        String string2 = this.getTAG();
        Intrinsics.g(string2, "<get-TAG>(...)");
        CharSequence charSequence = new StringBuilder();
        charSequence.append("selectAll click, selectAll = ");
        charSequence.append(bl);
        charSequence.append(" ");
        charSequence = charSequence.toString();
        int n8 = 4;
        a$a.f((a$a)object, string2, (String)charSequence, false, n8, null);
        this.F = bl;
        boolean bl2 = this.J;
        if (bl2) {
            object = (z)this.getMViewBinding();
            if (object != null && (object = ((z)object).h) != null) {
                yr.b.e((View)object);
            }
            this.K = object = new i(this, bl);
        } else {
            this.O1(bl);
        }
    }

    public static final /* synthetic */ void N0(ShortTVDownloadReFragment shortTVDownloadReFragment, TabLayout$Tab tabLayout$Tab) {
        shortTVDownloadReFragment.C1(tabLayout$Tab);
    }

    private static final Unit N1(ShortTVDownloadReFragment shortTVDownloadReFragment, boolean bl) {
        shortTVDownloadReFragment.O1(bl);
        shortTVDownloadReFragment.K = null;
        return Unit.a;
    }

    public static final /* synthetic */ void O0(ShortTVDownloadReFragment shortTVDownloadReFragment) {
        shortTVDownloadReFragment.K1();
    }

    private final void O1(boolean bl) {
        int n8;
        Object object = this.r;
        if (object != null && (object = ((ShortTvDownloadEpListAdapter)object).getData()) != null) {
            n8 = object.size();
        } else {
            n8 = 0;
            object = null;
        }
        int n9 = 30;
        if (n8 > n9) {
            this.Q1(bl);
        } else {
            this.P1(bl);
        }
    }

    public static final /* synthetic */ void P0(ShortTVDownloadReFragment shortTVDownloadReFragment) {
        shortTVDownloadReFragment.U1();
    }

    private final void P1(boolean bl) {
        int n8;
        Object object = this.h0();
        object = object != null && (object = ((ShortTvDownloadViewModel)object).q()) != null ? (Map)((LiveData)object).f() : null;
        if (object == null) {
            object = new LinkedHashMap();
        }
        object.clear();
        Object object2 = this.r;
        if (object2 != null && (object2 = ((ShortTvDownloadEpListAdapter)object2).getData()) != null) {
            n8 = object2.size();
        } else {
            n8 = 0;
            object2 = null;
        }
        long l8 = 0L;
        long l9 = l8;
        for (int i8 = 0; i8 < n8; ++i8) {
            boolean bl2;
            Object object3 = this.r;
            if (object3 == null || (object3 = ((ShortTvDownloadEpListAdapter)object3).getData()) == null || (object3 = (js.d)CollectionsKt.l0((List)object3, i8)) == null || (bl2 = ((js.d)object3).c())) continue;
            ((js.d)object3).g(bl);
            if (bl) {
                Object object4 = this.t;
                Integer n9 = i8;
                long l10 = (object4 = (DownloadItem)object4.get(n9)) != null && (object4 = ((DownloadItem)object4).getSize()) != null ? (Long)object4 : l8;
                l9 += l10;
                object4 = i8;
                object.put(object4, object3);
                continue;
            }
            object3 = i8;
            object.remove(object3);
        }
        Object object5 = this.h0();
        if (object5 != null && (object5 = ((ShortTvDownloadViewModel)object5).q()) != null) {
            ((b0)object5).q(object);
        }
        if ((object5 = this.h0()) != null && (object5 = ((ShortTvDownloadViewModel)object5).r()) != null) {
            object = l9;
            ((b0)object5).q(object);
        }
        if ((object5 = this.r) != null) {
            ((RecyclerView$Adapter)object5).notifyItemRangeChanged(0, n8);
        }
    }

    private final void Q0(int n8) {
        int n9 = (n8 + 24) / 25;
        int n10 = 1;
        if (n9 <= n10) {
            Object object = (z)this.getMViewBinding();
            if (object != null && (object = ((z)object).u) != null) {
                yr.b.b((View)object);
            }
        } else {
            Object object;
            Object object2 = (z)this.getMViewBinding();
            if (object2 != null && (object2 = ((z)object2).u) != null) {
                ((TabLayout)object2).removeAllTabs();
                object = new ShortTVDownloadReFragment$b(this);
                ((TabLayout)object2).addOnTabSelectedListener((TabLayout$OnTabSelectedListener)object);
            }
            object2 = null;
            for (n10 = 0; n10 < n9; ++n10) {
                int n11 = n10 * 25;
                int n12 = n11 + 1;
                n11 = RangesKt.i(n11 + 25, n8);
                Object object3 = (z)this.getMViewBinding();
                if (object3 == null || (object3 = ((z)object3).u) == null) continue;
                TabLayout$Tab tabLayout$Tab = ((TabLayout)object3).newTab();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(n12);
                String string2 = "-";
                stringBuilder.append(string2);
                stringBuilder.append(n11);
                object = stringBuilder.toString();
                object = tabLayout$Tab.setText((CharSequence)object);
                ((TabLayout)object3).addTab((TabLayout$Tab)object);
            }
        }
    }

    private final void Q1(boolean bl) {
        Object object = (z)this.getMViewBinding();
        if (object != null && (object = ((z)object).h) != null) {
            yr.b.e((View)object);
        }
        object = new Ref$ObjectRef();
        Object object2 = this.h0();
        object2 = object2 != null && (object2 = ((ShortTvDownloadViewModel)object2).q()) != null ? (Map)((LiveData)object2).f() : null;
        ((Ref$ObjectRef)object).element = object2;
        if (object2 == null) {
            ((Ref$ObjectRef)object).element = object2 = new Object();
        }
        ((Map)((Ref$ObjectRef)object).element).clear();
        LifecycleCoroutineScope lifecycleCoroutineScope = androidx.lifecycle.v.a(this);
        ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1 shortTVDownloadReFragment$selectAllWithSizeMoreThan30$1 = new ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1(this, bl, (Ref$ObjectRef)object, null);
        kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, shortTVDownloadReFragment$selectAllWithSizeMoreThan30$1, 3, null);
    }

    private final void R0(DownloadListBean object) {
        boolean bl;
        Object object2 = ((DownloadListBean)object).getTags();
        if (object2 != null && !(bl = object2.isEmpty())) {
            object = ((DownloadListBean)object).getTags();
            Intrinsics.e(object);
            object2 = new com.transsion.shorttv.ui.adapter.s((List)object);
            object = (z)this.getMViewBinding();
            if (object != null && (object = ((z)object).t) != null) {
                Object object3 = ((View)object).getContext();
                Object object4 = new FlexboxLayoutManager((Context)object3);
                ((FlexboxLayoutManager)object4).c0(0);
                ((FlexboxLayoutManager)object4).d0(1);
                ((FlexboxLayoutManager)object4).e0(0);
                ((RecyclerView)object).setLayoutManager((RecyclerView$m)object4);
                object3 = ((View)object).getContext();
                object4 = new com.google.android.flexbox.d((Context)object3);
                int n8 = 3;
                ((com.google.android.flexbox.d)object4).l(n8);
                object3 = Utils.a();
                int n9 = R$drawable.short_tv_space_tag_decoration;
                object3 = androidx.core.content.b.getDrawable((Context)object3, n9);
                ((com.google.android.flexbox.d)object4).i((Drawable)object3);
                ((RecyclerView)object).addItemDecoration((RecyclerView$l)object4);
                ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
            }
            return;
        }
        object = (z)this.getMViewBinding();
        if (object != null && (object = ((z)object).t) != null) {
            yr.b.b((View)object);
        }
    }

    private static final com.transsion.shorttv.utils.b R1() {
        com.transsion.shorttv.utils.b b9 = new com.transsion.shorttv.utils.b();
        return b9;
    }

    private final void S0() {
        int n8;
        Object object = this.g0().B0();
        if (object == null) {
            return;
        }
        Object object2 = this.h0();
        object2 = object2 != null && (object2 = ((ShortTvDownloadViewModel)object2).p()) != null ? (Subject)((LiveData)object2).f() : null;
        Integer n9 = (Integer)this.g0().j0().f();
        if (n9 != null) {
            n8 = n9;
        } else {
            n8 = 0;
            n9 = null;
        }
        boolean bl = object.a();
        if (bl) {
            object = object.getUserId();
            this.U0((String)object, (Subject)object2, n8);
            return;
        }
        m m8 = new m(this, (qs.i)object, (Subject)object2, n8);
        this.x1((qs.i)object, m8);
    }

    private final void S1() {
        Object object = (z)this.getMViewBinding();
        if (object != null && (object = ((z)object).i) != null) {
            ((ViewGroup)object).removeAllViews();
            ((View)object).setVisibility(0);
            View view = this.e1();
            ((ViewGroup)object).addView(view);
        }
    }

    private static final Unit T0(ShortTVDownloadReFragment shortTVDownloadReFragment, qs.i object, Subject object2, int n8) {
        int n9;
        boolean bl = false;
        shortTVDownloadReFragment.q = false;
        ShortTvViewModel shortTvViewModel = shortTVDownloadReFragment.g0();
        Object object3 = shortTVDownloadReFragment.B;
        Object object4 = "";
        if (object3 == null) {
            object3 = object4;
        }
        shortTvViewModel.M((String)object3);
        bl = true;
        shortTVDownloadReFragment.v = bl;
        shortTVDownloadReFragment.w = n9 = 20;
        object3 = new ShortTVDownloadReFragment$c(shortTVDownloadReFragment, (qs.i)object, (Subject)object2, n8);
        object = shortTVDownloadReFragment.h0();
        if (object != null && (object = ((ShortTvDownloadViewModel)object).j()) != null) {
            object2 = shortTVDownloadReFragment.getViewLifecycleOwner();
            ((LiveData)object).j((androidx.lifecycle.u)object2, (androidx.lifecycle.c0)object3);
        }
        shortTVDownloadReFragment.showLoading();
        object = shortTVDownloadReFragment.h0();
        if (object != null) {
            object2 = shortTVDownloadReFragment.B;
            if (object2 == null) {
                object2 = object4;
            }
            ((ShortTvDownloadViewModel)object).n((String)object2, bl);
        }
        if ((object = shortTVDownloadReFragment.h0()) != null) {
            object2 = shortTVDownloadReFragment.B;
            if (object2 != null) {
                object4 = object2;
            }
            int n10 = shortTVDownloadReFragment.v;
            int n11 = shortTVDownloadReFragment.w;
            ((ShortTvDownloadViewModel)object).i((String)object4, n10, n11);
        }
        return Unit.a;
    }

    private final void T1(DownloadListBean downloadListBean) {
        Object object;
        ShortTVDownloadReFragment shortTVDownloadReFragment = this;
        Object object2 = downloadListBean;
        this.L = downloadListBean;
        int n8 = this.q;
        if (n8 == 0 && ((object = downloadListBean.getTotalEpisode()) == null || (n8 = ((Integer)object).intValue()) != 0)) {
            int n9;
            boolean bl;
            int n10;
            List list2;
            Object object3;
            int n11;
            int n12;
            Object object4;
            Object object5;
            Object object6;
            Object object7;
            String string2;
            n8 = 1;
            shortTVDownloadReFragment.q = n8;
            Object object8 = (z)this.getMViewBinding();
            if (object8 != null && (object8 = ((z)object8).E) != null) {
                string2 = downloadListBean.getSubjectTitle();
                ((TextView)object8).setText(string2);
            }
            if ((object8 = (z)this.getMViewBinding()) != null && (object8 = ((z)object8).D) != null) {
                string2 = downloadListBean.getSubjectTitle();
                ((TextView)object8).setText(string2);
            }
            object8 = (z)this.getMViewBinding();
            string2 = "";
            if (object8 != null && (object7 = ((z)object8).n) != null) {
                object6 = as.b.a;
                object5 = this.requireContext();
                Intrinsics.g(object5, "requireContext(...)");
                object8 = downloadListBean.getCover();
                object4 = object8 != null && (object8 = ((Cover)object8).getUrl()) != null ? object8 : string2;
                int bl2 = R$color.short_tv_module_04;
                n12 = ((View)object7).getWidth();
                n11 = ((View)object7).getHeight();
                object8 = downloadListBean.getCover();
                object3 = object8 != null && (object8 = ((Cover)object8).getThumbnail()) != null ? object8 : string2;
                int n13 = 32448;
                list2 = null;
                as.b$a.l((as.b$a)object6, (Context)object5, (ImageView)object7, (String)object4, bl2, n12, n11, 0, false, (String)object3, false, false, false, false, false, 0, n13, null);
            }
            this.R0(downloadListBean);
            object8 = downloadListBean.getGenre();
            if (object8 != null && (n10 = object8.length()) != 0) {
                object8 = new StringBuffer();
                object6 = downloadListBean.getReleaseDate();
                if (object6 != null && (bl = object6.length()) > false) {
                    object6 = c0.l(downloadListBean.getReleaseDate(), "yyyy-MM-dd");
                    object5 = Calendar.getInstance();
                    ((Calendar)object5).setTime((Date)object6);
                    n8 = ((Calendar)object5).get(n8);
                    object = String.valueOf(n8);
                    ((StringBuffer)object8).append((String)object);
                }
                object = downloadListBean.getGenre();
                object6 = " \u2022 ";
                if (object != null && (n8 = object.length()) > 0) {
                    n8 = object8.length();
                    if (n8 > 0) {
                        ((StringBuffer)object8).append((String)object6);
                    }
                    if ((object5 = downloadListBean.getGenre()) != null) {
                        n12 = 4;
                        n11 = 0;
                        object7 = "\uff0c";
                        object4 = " \u2022 ";
                        boolean bl2 = false;
                        object = StringsKt.Q((String)object5, (String)object7, (String)object4, false, n12, null);
                    } else {
                        n8 = 0;
                        object = null;
                    }
                    ((StringBuffer)object8).append((String)object);
                }
                if ((object = downloadListBean.getCountryName()) != null && (n8 = object.length()) > 0) {
                    n8 = object8.length();
                    if (n8 > 0) {
                        ((StringBuffer)object8).append((String)object6);
                    }
                    object = downloadListBean.getCountryName();
                    ((StringBuffer)object8).append((String)object);
                }
                if ((object = (z)this.getMViewBinding()) != null && (object = ((z)object).z) != null) {
                    ((TextView)object).setText((CharSequence)object8);
                }
            }
            object = (z)this.getMViewBinding();
            n10 = 0;
            object8 = null;
            if (object != null && (object = ((z)object).o) != null) {
                object6 = downloadListBean.getShortTVFavInfo();
                if (object6 != null) {
                    bl = ((ShortTVFavInfo)object6).getHasFavorite();
                } else {
                    bl = false;
                    object6 = null;
                }
                ((View)object).setSelected(bl);
            }
            if ((object = (z)this.getMViewBinding()) != null && (object = ((z)object).j) != null) {
                object6 = downloadListBean.getDescription();
                if (object6 == null) {
                    object6 = string2;
                }
                ((ShortTvDownloadInfoExtendView)object).showData((String)object6);
            }
            if ((object = shortTVDownloadReFragment.A) != null) {
                n8 = ((Subject)object).getTotalEpisode();
            } else {
                n8 = 0;
                object = null;
            }
            object2 = downloadListBean.getTotalEpisode();
            if (object2 != null) {
                n9 = (Integer)object2;
            } else {
                n9 = 0;
                object2 = null;
            }
            shortTVDownloadReFragment.s = n9 = Math.max(n8, n9);
            if (n9 > 0) {
                shortTVDownloadReFragment.Q0(n9);
                n9 = shortTVDownloadReFragment.s;
                object = null;
                for (n8 = 0; n8 < n9; ++n8) {
                    object6 = shortTVDownloadReFragment.r;
                    if (object6 == null || (list2 = ((ShortTvDownloadEpListAdapter)object6).getData()) == null) continue;
                    object6 = shortTVDownloadReFragment.A;
                    object5 = object6 != null && (object6 = ((Subject)object6).getSubjectId()) != null ? object6 : string2;
                    object6 = shortTVDownloadReFragment.u;
                    object7 = n8;
                    boolean bl3 = object6.containsKey(object7);
                    n11 = 20;
                    object4 = null;
                    n12 = 0;
                    object6 = object3;
                    object3 = new js.d((String)object5, n8, false, bl3, null, n11, null);
                    list2.add(object3);
                }
                object2 = shortTVDownloadReFragment.r;
                if (object2 != null) {
                    n8 = shortTVDownloadReFragment.s;
                    ((RecyclerView$Adapter)object2).notifyItemRangeChanged(0, n8);
                }
            }
        }
    }

    private final void U0(String string2, Subject subject, int n8) {
        Object object = nh.m.a;
        boolean bl = ((nh.m)object).e();
        if (!bl) {
            object = fs.b.a;
            Object object2 = Utils.a();
            int n9 = R$string.short_tv_no_network_toast;
            object2 = ((Context)object2).getString(n9);
            ((b$a)object).e((CharSequence)object2);
            return;
        }
        object = "<get-TAG>(...)";
        if (string2 != null) {
            String string3;
            int n10 = string2.length();
            boolean bl2 = false;
            Object object3 = null;
            if (n10 > 0) {
                string3 = string2;
            } else {
                n10 = 0;
                string3 = null;
            }
            if (string3 != null) {
                Object object4 = this.h0();
                if (object4 != null && (object4 = ((ShortTvDownloadViewModel)object4).p()) != null && (object4 = (Subject)((LiveData)object4).f()) != null) {
                    Object object5;
                    Object object6 = ((Subject)object4).getSkuInfo();
                    if (object6 == null) {
                        a$a a$a = lg.a.a;
                        String string4 = this.getTAG();
                        Intrinsics.g(string4, (String)object);
                        a$a.l(a$a, string4, "callPayMethod failed, no sku info.", false, 4, null);
                        return;
                    }
                    if ((object6 = ((SkuInfo)object6).getSkuId()) != null) {
                        int n11 = object6.length();
                        if (n11 > 0) {
                            object5 = object6;
                        } else {
                            n11 = 0;
                            object5 = null;
                        }
                        if (object5 != null) {
                            object = ((Subject)object4).getSubjectId();
                            if (object != null) {
                                int n12 = object.length();
                                if (n12 > 0) {
                                    object3 = object;
                                }
                                if (object3 != null) {
                                    ShortTVDownloadReFragment$d shortTVDownloadReFragment$d;
                                    object = this.getContext();
                                    if (object == null) {
                                        return;
                                    }
                                    com.transsion.shorttv.order.d d9 = com.transsion.shorttv.order.d.a;
                                    Map map2 = MapsKt.f(TuplesKt.a("subject_id", object3));
                                    int n13 = 312;
                                    boolean bl3 = false;
                                    object4 = object3;
                                    String string5 = string3;
                                    object3 = new CreatePaynicornOrderReqBean("MovieBox", (String)object5, string3, null, null, null, map2, false, null, n13, null);
                                    object4 = shortTVDownloadReFragment$d;
                                    object6 = this;
                                    object5 = subject;
                                    shortTVDownloadReFragment$d = new ShortTVDownloadReFragment$d(this, subject, n8, (Context)object, string3);
                                    d9.d((Context)object, (CreatePaynicornOrderReqBean)object3, shortTVDownloadReFragment$d);
                                }
                            }
                            return;
                        }
                    }
                    object4 = lg.a.a;
                    object6 = this.getTAG();
                    Intrinsics.g(object6, (String)object);
                    int n14 = 4;
                    object5 = "callPayMethod failed, skuId is empty.";
                    Object var13_18 = null;
                    a$a.l((a$a)object4, (String)object6, (String)object5, false, n14, null);
                }
                return;
            }
        }
        a$a a$a = lg.a.a;
        String string6 = this.getTAG();
        Intrinsics.g(string6, (String)object);
        a$a.l(a$a, string6, "callPayMethod failed, userId is empty.", false, 4, null);
    }

    private final void U1() {
        ShortTVDownloadReFragment$a$a shortTVDownloadReFragment$a$a;
        this.H = shortTVDownloadReFragment$a$a = this.L1();
        this.V1(shortTVDownloadReFragment$a$a);
    }

    private final void V0() {
        Object object = this.h0();
        if (object != null && (object = ((ShortTvDownloadViewModel)object).p()) != null && (object = (Subject)((LiveData)object).f()) != null) {
            int n8;
            Object object2;
            int n9 = (object = ((Subject)object).getUnlockType()).contains(object2 = Integer.valueOf(n8 = 1));
            if (n9 == 0) {
                this.M = n9 = this.Y0();
                return;
            }
            n9 = this.Y0();
            if (n9 > (n8 = this.N) && n9 > (n8 = this.M)) {
                object2 = fs.b.a;
                int n10 = R$string.short_tv_download_ad_unlock_limit_reached;
                String string2 = this.getString(n10);
                ((b$a)object2).e(string2);
            }
            this.M = n9;
        }
    }

    private final void V1(ShortTVDownloadReFragment$a$a object) {
        block14: {
            block19: {
                block16: {
                    int n8;
                    Object object2;
                    block18: {
                        int n9;
                        boolean bl;
                        block17: {
                            block15: {
                                object2 = (z)this.getMViewBinding();
                                if (object2 == null || (object2 = ((z)object2).d) == null) break block14;
                                bl = object instanceof ShortTVDownloadReFragment$a$a$c;
                                n8 = 8;
                                if (!bl) break block15;
                                int n10 = R$drawable.short_tv_btn_normal;
                                ((View)object2).setBackgroundResource(n10);
                                object = (z)this.getMViewBinding();
                                if (object != null && (object = ((z)object).k) != null) {
                                    ((View)object).setVisibility(n8);
                                }
                                if ((n10 = (object = this.G).length()) > 0) {
                                    n10 = R$string.short_tv_download;
                                    object = this.getString(n10);
                                    object2 = this.G;
                                    StringBuilder stringBuilder = new StringBuilder();
                                    stringBuilder.append((String)object);
                                    stringBuilder.append(" \u00b7 ");
                                    stringBuilder.append((String)object2);
                                    object = stringBuilder.toString();
                                } else {
                                    n10 = R$string.short_tv_download;
                                    object = this.getString(n10);
                                    Intrinsics.e(object);
                                }
                                object2 = (z)this.getMViewBinding();
                                if (object2 != null && (object2 = ((z)object2).w) != null) {
                                    ((TextView)object2).setText((CharSequence)object);
                                }
                                break block16;
                            }
                            bl = object instanceof ShortTVDownloadReFragment$a$a$b;
                            if (!bl) break block17;
                            int n11 = R$drawable.short_tv_locked_btn_buy_bg;
                            ((View)object2).setBackgroundResource(n11);
                            object = (z)this.getMViewBinding();
                            if (object != null && (object = ((z)object).k) != null) {
                                ((View)object).setVisibility(n8);
                            }
                            if ((object = (z)this.getMViewBinding()) != null && (object = ((z)object).w) != null) {
                                int n12 = R$string.short_tv_download;
                                object2 = this.getString(n12);
                                ((TextView)object).setText((CharSequence)object2);
                            }
                            break block16;
                        }
                        bl = object instanceof ShortTVDownloadReFragment$a$a$d;
                        if (!bl) break block18;
                        int n13 = R$drawable.short_tv_locked_btn_buy_bg;
                        ((View)object2).setBackgroundResource(n13);
                        object = (z)this.getMViewBinding();
                        if (object != null && (object = ((z)object).k) != null) {
                            n9 = R$mipmap.short_tv_ic_lock_watch_ad;
                            ((AppCompatImageView)object).setImageResource(n9);
                            n9 = 0;
                            object2 = null;
                            ((View)object).setVisibility(0);
                        }
                        if ((object = (z)this.getMViewBinding()) != null && (object = ((z)object).w) != null) {
                            n9 = R$string.short_tv_download_watch_ad_to_download;
                            object2 = this.getString(n9);
                            ((TextView)object).setText((CharSequence)object2);
                        }
                        break block16;
                    }
                    int n14 = object instanceof ShortTVDownloadReFragment$a$a$a;
                    if (n14 == 0) break block19;
                    n14 = R$drawable.short_tv_locked_btn_buy_bg;
                    ((View)object2).setBackgroundResource(n14);
                    object = (z)this.getMViewBinding();
                    if (object != null && (object = ((z)object).k) != null) {
                        ((View)object).setVisibility(n8);
                    }
                    if ((object = (z)this.getMViewBinding()) != null && (object = ((z)object).w) != null) {
                        int n15 = R$string.short_tv_download_buy_full_series_to_download;
                        object2 = this.getString(n15);
                        ((TextView)object).setText((CharSequence)object2);
                    }
                }
                return;
            }
            object = new NoWhenBranchMatchedException();
            throw object;
        }
    }

    private final void W0(int n8) {
        int n9 = this.s;
        if (n8 >= n9) {
            n8 = 0;
            this.J = false;
            Function0 function0 = this.K;
            if (function0 != null) {
                function0.invoke();
            }
            return;
        }
        int n10 = 20;
        int n11 = 1;
        if ((n9 -= n8) > n10) {
            this.v = n9 = n8 + 1;
            this.w = n8 += n10;
        } else {
            this.v = n8 += n11;
            this.w = n8 = n8 + n9 - n11;
        }
        this.y1(n11 != 0);
    }

    private final void W1(List list2, int n8, int n9) {
        Object object;
        int n10;
        ShortTVDownloadReFragment shortTVDownloadReFragment = this;
        Object object2 = list2;
        a$a a$a = lg.a.a;
        String string2 = this.getTAG();
        String string3 = "<get-TAG>(...)";
        Intrinsics.g(string2, string3);
        if (list2 != null) {
            n10 = list2.size();
            object = n10;
        } else {
            n10 = 0;
            object = null;
        }
        CharSequence charSequence = new StringBuilder();
        charSequence.append("updateList ,  size = ");
        charSequence.append(object);
        charSequence = charSequence.toString();
        int n11 = 4;
        boolean bl = false;
        Object object3 = null;
        object = a$a;
        a$a.f(a$a, string2, (String)charSequence, false, n11, null);
        Object object4 = object2;
        object4 = (Collection)object2;
        if (object4 != null && (n10 = (int)(object4.isEmpty() ? 1 : 0)) == 0) {
            int n12;
            Object object5;
            int n13;
            String string4;
            Object object6;
            Object object7;
            long l8;
            object = this.h0();
            long l9 = object != null && (object = ((ShortTvDownloadViewModel)object).r()) != null && (object = (Long)((LiveData)object).f()) != null ? (l8 = ((Long)object).longValue()) : 0L;
            string2 = this.getTAG();
            Intrinsics.g(string2, string3);
            object = new StringBuilder();
            ((StringBuilder)object).append("before curTotalSize:");
            ((StringBuilder)object).append(l9);
            charSequence = ((StringBuilder)object).toString();
            int n14 = 4;
            String string5 = null;
            boolean bl2 = false;
            object3 = null;
            object = a$a;
            n11 = n14;
            a$a.f(a$a, string2, (String)charSequence, false, n14, null);
            n10 = object4.size();
            int n15 = 0;
            string2 = null;
            int n16 = 0;
            charSequence = null;
            while (true) {
                boolean bl3;
                int n17;
                String string6;
                a$a a$a2;
                boolean bl4 = true;
                if (n15 >= n10) break;
                boolean bl5 = n8 + n15 - bl4;
                object4 = (DownloadItem)object2.get(n15);
                object7 = this.g0().s0();
                if (object7 != null) {
                    string5 = ((DownloadItem)object4).getResourceId();
                    if (string5 == null) {
                        string5 = ((DownloadItem)object4).getUrl();
                    }
                    object6 = string5;
                    object6 = object7.g(string5);
                } else {
                    object6 = null;
                }
                n14 = shortTVDownloadReFragment.F ? 1 : 0;
                if (n14 != 0) {
                    if (object6 != null) {
                        ((DownloadItem)object6).setCheck(bl4);
                    }
                    ((DownloadItem)object4).setCheck(bl4);
                    object7 = ((DownloadItem)object4).getSize();
                    long l10 = object7 != null ? (Long)object7 : 0L;
                    l9 += l10;
                }
                if (object6 != null) {
                    object7 = ((DownloadItem)object4).getUploadBy();
                    ((DownloadItem)object6).setUploadBy((String)object7);
                    ++n16;
                    ((DownloadItem)object6).setPosition(bl5 ? 1 : 0);
                    object7 = bl5 ? 1 : 0;
                    shortTVDownloadReFragment.t.put(object7, object6);
                    a$a2 = lg.a.a;
                    string4 = this.getTAG();
                    Intrinsics.g(string4, string3);
                    n13 = ((DownloadItem)object6).getEp();
                    n14 = ((DownloadItem)object6).getStatus();
                    object5 = new StringBuilder();
                    ((StringBuilder)object5).append("in download ep:");
                    ((StringBuilder)object5).append(n13);
                    object3 = ", status:";
                    ((StringBuilder)object5).append((String)object3);
                    ((StringBuilder)object5).append(n14);
                    string6 = ((StringBuilder)object5).toString();
                    n17 = 4;
                    a$a.f(a$a2, string4, string6, false, n17, null);
                } else {
                    ((DownloadItem)object4).setPosition(bl5 ? 1 : 0);
                    ++n16;
                    object3 = bl5 ? 1 : 0;
                    object5 = shortTVDownloadReFragment.t;
                    object5.put(object3, object4);
                }
                object3 = shortTVDownloadReFragment.r;
                if (object3 != null && (object3 = ((ShortTvDownloadEpListAdapter)object3).getData()) != null && (object3 = (js.d)CollectionsKt.l0((List)object3, bl5 ? 1 : 0)) != null) {
                    object4 = ((DownloadItem)object4).getEpisodeItem();
                    ((js.d)object3).f((ShortTVItem)object4);
                }
                if (object6 != null && (bl4 = ((DownloadItem)object6).isAvailable()) == (bl3 = true)) {
                    object3 = bl5 ? 1 : 0;
                    shortTVDownloadReFragment.u.put(object3, object6);
                    a$a2 = lg.a.a;
                    object3 = this.getTAG();
                    Intrinsics.g(object3, string3);
                    object6 = new StringBuilder();
                    object4 = "unable index:";
                    ((StringBuilder)object6).append((String)object4);
                    ((StringBuilder)object6).append(bl5 ? 1 : 0);
                    string6 = ((StringBuilder)object6).toString();
                    n17 = 4;
                    a$a.v(a$a2, (String)object3, string6, false, n17, null);
                    object3 = shortTVDownloadReFragment.r;
                    if (object3 != null && (object3 = ((ShortTvDownloadEpListAdapter)object3).getData()) != null) {
                        bl4 = object3.size();
                    } else {
                        bl4 = false;
                        object3 = null;
                    }
                    if (bl5 < bl4) {
                        object3 = shortTVDownloadReFragment.r;
                        if (object3 != null && (object3 = ((ShortTvDownloadEpListAdapter)object3).getData()) != null) {
                            object3 = (js.d)CollectionsKt.l0((List)object3, bl5 ? 1 : 0);
                        } else {
                            bl4 = false;
                            object3 = null;
                        }
                        if (object3 != null) {
                            bl5 = true;
                            ((js.d)object3).e(bl5);
                        }
                    }
                }
                ++n15;
            }
            object = shortTVDownloadReFragment.r;
            if (object != null) {
                n15 = 1;
                int n18 = n8 + -1;
                n12 = list2.size();
                ((RecyclerView$Adapter)object).notifyItemRangeChanged(n18, n12);
            }
            object6 = lg.a.a;
            object4 = this.getTAG();
            Intrinsics.g(object4, string3);
            object2 = new StringBuilder();
            object = "update data curTotalSize:";
            ((StringBuilder)object2).append((String)object);
            ((StringBuilder)object2).append(l9);
            object5 = ((StringBuilder)object2).toString();
            n13 = 4;
            n14 = 0;
            object7 = null;
            string4 = null;
            a$a.v((a$a)object6, (String)object4, (String)object5, false, n13, null);
            object2 = this.h0();
            if (object2 != null && (object2 = ((ShortTvDownloadViewModel)object2).r()) != null) {
                object = l9;
                ((b0)object2).q(object);
            }
            if ((object2 = this.getLogViewConfig()) != null) {
                n10 = 1;
                ((hj.b)object2).k(n10 != 0);
            }
            if ((object2 = this.getLogViewConfig()) != null && (object2 = ((hj.b)object2).g()) != null) {
                object = "size";
                string2 = String.valueOf(n16);
                object2.put(object, string2);
            }
            n12 = n9;
            shortTVDownloadReFragment.W0(n9);
            return;
        }
        boolean bl6 = false;
        object2 = null;
        shortTVDownloadReFragment.J = false;
        object2 = shortTVDownloadReFragment.K;
        if (object2 != null) {
            object2.invoke();
        }
    }

    private final void X0() {
        int n8;
        int n9;
        int n10 = 1;
        Object object = this.h0();
        if (object != null && (object = ((ShortTvDownloadViewModel)object).q()) != null && (object = (Map)((LiveData)object).f()) != null) {
            n9 = object.size();
        } else {
            n9 = 0;
            object = null;
        }
        Object object2 = this.r;
        if (object2 != null && (object2 = ((ShortTvDownloadEpListAdapter)object2).getData()) != null) {
            n8 = object2.size();
        } else {
            n8 = 0;
            object2 = null;
        }
        int n11 = this.u.size();
        n8 -= n11;
        Object object3 = lg.a.a;
        String string2 = this.getTAG();
        Intrinsics.g(string2, "<get-TAG>(...)");
        CharSequence charSequence = new StringBuilder();
        charSequence.append("checkSelectAll, selectedCount: ");
        charSequence.append(n9);
        charSequence.append(", totalSelectable:");
        charSequence.append(n8);
        charSequence = charSequence.toString();
        int n12 = 4;
        a$a.f((a$a)object3, string2, (String)charSequence, false, n12, null);
        if (n9 == n8) {
            n8 = n10;
        } else {
            n8 = 0;
            object2 = null;
        }
        this.F = n8;
        object2 = (z)this.getMViewBinding();
        if (object2 != null && (object2 = ((z)object2).l) != null) {
            n11 = this.F ? 1 : 0;
            ((View)object2).setSelected(n11 != 0);
        }
        if ((object2 = (z)this.getMViewBinding()) != null && (object2 = ((z)object2).x) != null) {
            if (n9 > 0) {
                n11 = n10;
            } else {
                n11 = 0;
                object3 = null;
            }
            if (n11 != 0) {
                n11 = 0;
                object3 = null;
            } else {
                n11 = 8;
            }
            ((View)object2).setVisibility(n11);
            object3 = Utils.a();
            int n13 = R$string.short_tv_download_ep_selected_count;
            object = String.valueOf(n9);
            Object object4 = new Object[n10];
            object4[0] = object;
            object4 = ((Context)object3).getString(n13, object4);
            ((TextView)object2).setText((CharSequence)object4);
        }
    }

    private final void X1() {
        int n8;
        Object object;
        Object object2 = nh.m.a;
        boolean n82 = ((nh.m)object2).e();
        if (!n82) {
            object2 = fs.b.a;
            Object object3 = Utils.a();
            int n9 = R$string.short_tv_no_network_toast;
            object3 = ((Context)object3).getString(n9);
            ((b$a)object2).e((CharSequence)object3);
            return;
        }
        FragmentActivity fragmentActivity = this.getActivity();
        if (fragmentActivity == null) {
            return;
        }
        object2 = (z)this.getMViewBinding();
        Object object4 = null;
        Object object5 = object2 != null ? (object2 = ((z)object2).d) : null;
        boolean bl = false;
        object2 = null;
        if (object5 != null) {
            ((View)object5).setEnabled(false);
        }
        if ((object = this.I) != null) {
            int n10 = 1;
            STCommonVideoAdHelper.q((STCommonVideoAdHelper)object, 0, n10, null);
        }
        Object object6 = "ShortTvPlayerUnlockDownloadScene";
        LifecycleCoroutineScope lifecycleCoroutineScope = androidx.lifecycle.v.a(this);
        object = new STCommonVideoAdHelper((String)object6, lifecycleCoroutineScope);
        this.I = object;
        object = this.h0();
        if (object != null && (object = ((ShortTvDownloadViewModel)object).p()) != null) {
            object4 = (Subject)((LiveData)object).f();
        }
        lifecycleCoroutineScope = object4;
        object4 = (Integer)this.g0().j0().f();
        if (object4 != null) {
            n8 = (Integer)object4;
        }
        if ((object2 = this.I) != null) {
            object = object4;
            object6 = this;
            object4 = new n(this, fragmentActivity, (Subject)((Object)lifecycleCoroutineScope), n8, (LinearLayoutCompat)object5);
            ((STCommonVideoAdHelper)object2).t((Function3)object4);
        }
    }

    private final int Y0() {
        Object object = this.h0();
        object = object != null && (object = ((ShortTvDownloadViewModel)object).p()) != null ? (Subject)((LiveData)object).f() : null;
        Iterator iterator = this.h0();
        int n8 = 0;
        if (iterator != null && (iterator = ((ShortTvDownloadViewModel)((Object)iterator)).q()) != null && (iterator = (Map)((LiveData)((Object)iterator)).f()) != null) {
            boolean bl;
            iterator = iterator.entrySet().iterator();
            while (bl = iterator.hasNext()) {
                Object object2 = (js.d)iterator.next().getValue();
                zr.b b9 = zr.b.a;
                bl = b9.c((Subject)object, (ShortTVItem)(object2 = ((js.d)object2).a()));
                if (!bl) continue;
                ++n8;
            }
        }
        return n8;
    }

    private static final Unit Y1(ShortTVDownloadReFragment shortTVDownloadReFragment, FragmentActivity object, Subject subject, int n8, LinearLayoutCompat linearLayoutCompat, boolean bl, String object2, String object3) {
        Intrinsics.h(object2, "errorCode");
        Object object4 = "errorMessage";
        Intrinsics.h(object3, (String)object4);
        if (bl) {
            STCommonVideoAdHelper sTCommonVideoAdHelper = shortTVDownloadReFragment.I;
            if (sTCommonVideoAdHelper != null) {
                object2 = new o(shortTVDownloadReFragment);
                object3 = new p(shortTVDownloadReFragment, linearLayoutCompat, subject, n8);
                sTCommonVideoAdHelper.u((Activity)object, (Function0)object2, (Function1)object3);
            }
        } else {
            object4 = ss.b.a;
            String string2 = "fail";
            String string3 = "download";
            ((ss.b)object4).l(subject, n8, string2, (String)object3, (String)object2, string3);
            object = fs.b.a;
            int n9 = R$string.short_tv_ad_unlocked_get_ad_failed;
            ((b$a)object).d(n9);
            object = null;
            shortTVDownloadReFragment.I = null;
            if (linearLayoutCompat != null) {
                boolean bl2 = true;
                linearLayoutCompat.setEnabled(bl2);
            }
        }
        return Unit.a;
    }

    private final void Z0(String object, String object2, String object3, String string2, String object4, String string3, String string4) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("page_from", (String)object2);
        object2 = "subject_id";
        hashMap.put((String)object2, (String)object3);
        String string5 = "mini_id";
        hashMap.put(string5, string2);
        hashMap.put("ops", (String)object4);
        string2 = "resource_id";
        hashMap.put(string2, string3);
        hashMap.put("task_id", string4);
        object4 = "module_name";
        string4 = this.D;
        hashMap.put((String)object4, string4);
        boolean bl = this.F;
        object4 = bl ? "1" : "0";
        hashMap.put("is_select_all", (String)object4);
        object4 = hj.i.a;
        string4 = "download_click";
        if (object == null) {
            object = string4;
        }
        ((hj.i)object4).s((String)object, string4, hashMap);
        object = new Bundle();
        ((BaseBundle)object).putString(string2, string3);
        ((BaseBundle)object).putString((String)object2, (String)object3);
        object2 = this.g0().y0();
        if (object2 != null) {
            object3 = this.getContext();
            object2.b(string4, (Bundle)object, (Context)object3);
        }
    }

    private static final Unit Z1(ShortTVDownloadReFragment object) {
        Object object2 = ((ShortTvDownloadReBaseFragment)object).h0();
        if (object2 != null && (object2 = ((ShortTvDownloadViewModel)object2).p()) != null && (object2 = (Subject)((LiveData)object2).f()) != null) {
            Object object3;
            boolean bl;
            Object object4 = ((ShortTVDownloadReFragment)object).H;
            boolean bl2 = object4 instanceof ShortTVDownloadReFragment$a$a$d;
            if (bl2) {
                object4 = (ShortTVDownloadReFragment$a$a$d)object4;
            } else {
                bl = false;
                object4 = null;
            }
            if (object4 != null) {
                bl = ((ShortTVDownloadReFragment$a$a$d)object4).a();
            } else {
                bl = false;
                object4 = null;
            }
            if (bl) {
                object4 = zr.b.a;
                ((zr.b)object4).f((Subject)object2);
            } else {
                object4 = ((ShortTvDownloadReBaseFragment)object).h0();
                if (object4 != null && (object4 = ((ShortTvDownloadViewModel)object4).q()) != null && (object4 = (Map)((LiveData)object4).f()) != null && (object4 = object4.values()) != null) {
                    int n8;
                    Object object5;
                    boolean bl3;
                    object4 = (Iterable)object4;
                    object3 = new ArrayList();
                    object4 = object4.iterator();
                    while (bl3 = object4.hasNext()) {
                        Object object6 = object5 = object4.next();
                        object6 = (js.d)object5;
                        zr.b b9 = zr.b.a;
                        n8 = b9.c((Subject)object2, (ShortTVItem)(object6 = ((js.d)object6).a())) ? 1 : 0;
                        if (n8 == 0) continue;
                        object3.add(object5);
                    }
                    object4 = new ArrayList();
                    object3 = object3.iterator();
                    while (bl3 = object3.hasNext()) {
                        object5 = ((js.d)object3.next()).a();
                        if (object5 == null) continue;
                        object4.add(object5);
                    }
                    object4 = object4.iterator();
                    while (bl2 = object4.hasNext()) {
                        object3 = (ShortTVItem)object4.next();
                        object5 = zr.b.a;
                        n8 = 1;
                        ((zr.b)object5).g((Subject)object2, (ShortTVItem)object3, n8);
                    }
                }
            }
            object4 = ((ShortTvDownloadReBaseFragment)object).g0();
            object3 = ((Subject)object2).getAdUnlockedEps();
            ((ShortTvViewModel)object4).Q0((Set)object3);
            object2 = ((Subject)object2).getSubjectId();
            if (object2 != null && (object = ((ShortTvDownloadReBaseFragment)object).h0()) != null) {
                ((ShortTvDownloadViewModel)object).t((String)object2);
            }
            return Unit.a;
        }
        return Unit.a;
    }

    private final View a1() {
        LayoutInflater layoutInflater = LayoutInflater.from(this.requireContext());
        int n8 = R$layout.short_tv_layout_download_loading;
        Object object = (z)this.getMViewBinding();
        object = object != null ? ((z)object).i : null;
        return layoutInflater.inflate(n8, (ViewGroup)object, false);
    }

    private static final Unit a2(ShortTVDownloadReFragment object, LinearLayoutCompat object2, Subject subject, int n8, boolean bl) {
        boolean bl2 = false;
        ss.b b9 = null;
        ((ShortTVDownloadReFragment)object).I = null;
        if (object2 != null) {
            bl2 = true;
            ((View)object2).setEnabled(bl2);
        }
        if (bl) {
            ss.b b10 = ss.b.a;
            String string2 = "0";
            String string3 = "download";
            String string4 = "success";
            String string5 = "";
            b10.l(subject, n8, string4, string5, string2, string3);
            ((ShortTvDownloadReBaseFragment)object).g0().S0();
            ((ShortTVDownloadReFragment)object).U1();
            object2 = ((ShortTvDownloadReBaseFragment)object).h0();
            long l8 = object2 != null && (object2 = ((ShortTvDownloadViewModel)object2).r()) != null && (object2 = (Long)((LiveData)object2).f()) != null ? (Long)object2 : 0L;
            ((ShortTVDownloadReFragment)object).A1(l8);
            object = fs.b.a;
            int n9 = R$string.short_tv_locked_episode_unlocked;
            ((b$a)object).d(n9);
        } else {
            b9 = ss.b.a;
            String string6 = "0";
            String string7 = "download";
            String string8 = "cancel";
            String string9 = "";
            Subject subject2 = subject;
            b9.l(subject, n8, string8, string9, string6, string7);
        }
        return Unit.a;
    }

    /*
     * WARNING - void declaration
     */
    private final View b1(Context object, String string2, boolean bl) {
        void var3_6;
        Object object2;
        Enum enum_ = DefaultView$ModelStyle.MODEL_STYLE_NIGHT;
        DefaultView defaultView = new DefaultView((Context)object, (DefaultView$ModelStyle)enum_);
        enum_ = DefaultView$DefaultViewStyle.STYLE_DES_BTN;
        defaultView.setStyle((DefaultView$DefaultViewStyle)enum_);
        defaultView.setDescText(string2);
        int n8 = -1;
        defaultView.setDescTextColor(n8);
        enum_ = DefaultView$DefaultViewStyle.STYLE_NO_IMAGE;
        defaultView.setStyle((DefaultView$DefaultViewStyle)enum_);
        int n9 = 8;
        if (bl) {
            boolean bl2 = false;
            object2 = null;
        } else {
            int n10 = n9;
        }
        defaultView.setBtnVisibility((int)var3_6);
        int n11 = R$string.short_tv_go_to_setting;
        object2 = ((Context)object).getString(n11);
        String string3 = "getString(...)";
        Intrinsics.g(object2, string3);
        defaultView.setBtnText((CharSequence)object2);
        defaultView.setTipOperationVisibility(n9);
        object2 = Utils.a();
        int n12 = R$drawable.short_tv_download_empty_btn_bg;
        object2 = androidx.core.content.b.getDrawable((Context)object2, n12);
        defaultView.setBtnBg((Drawable)object2);
        defaultView.setBtnTextColor(n8);
        defaultView.setBackgroundColor(0);
        object2 = new j();
        defaultView.setBtnClickListener((View.OnClickListener)object2);
        defaultView.setLeftBtnVisibility(0);
        int n13 = R$string.short_tv_Retry;
        object = ((Context)object).getString(n13);
        Intrinsics.g(object, string3);
        defaultView.setLeftBtnText((CharSequence)object);
        object = Utils.a();
        int n14 = R$drawable.short_tv_download_empty_btn_bg;
        object = androidx.core.content.b.getDrawable((Context)object, n14);
        defaultView.setLeftBtnBg((Drawable)object);
        defaultView.setLeftBtnTextColor(n8);
        object = new k(this, defaultView);
        defaultView.setLeftBtnClickListener((View.OnClickListener)object);
        defaultView.setTitleViewVisibility(n9);
        int n15 = a0.a(16.0f);
        n8 = a0.a(110.0f);
        defaultView.setPadding(n15, n8, n15, 0);
        defaultView.setVisibility(0);
        return defaultView;
    }

    private static final void c1(View view) {
        NetworkUtils.v();
    }

    private static final void d1(ShortTVDownloadReFragment shortTVDownloadReFragment, DefaultView defaultView, View view) {
        shortTVDownloadReFragment.showLoading();
        boolean bl = shortTVDownloadReFragment.v;
        boolean bl2 = true;
        if (bl == bl2) {
            boolean bl3 = false;
            shortTVDownloadReFragment.y1(false);
        } else {
            shortTVDownloadReFragment.y1(bl2);
        }
        defaultView.setVisibility(8);
    }

    private final View e1() {
        Context context = this.requireContext();
        Intrinsics.g(context, "requireContext(...)");
        Object object = Utils.a();
        int n8 = R$string.short_tv_error_load_failed;
        object = ((Context)object).getString(n8);
        Intrinsics.g(object, "getString(...)");
        return this.b1(context, (String)object, false);
    }

    private final View f1() {
        Context context = this.requireContext();
        Intrinsics.g(context, "requireContext(...)");
        Object object = Utils.a();
        int n8 = R$string.short_tv_no_network_title;
        object = ((Context)object).getString(n8);
        Intrinsics.g(object, "getString(...)");
        return this.b1(context, (String)object, true);
    }

    private final com.transsion.shorttv.utils.b g1() {
        return (com.transsion.shorttv.utils.b)this.p.getValue();
    }

    public static /* synthetic */ Unit i0(ShortTVDownloadReFragment shortTVDownloadReFragment, LinearLayoutCompat linearLayoutCompat, Subject subject, int n8, boolean bl) {
        return ShortTVDownloadReFragment.a2(shortTVDownloadReFragment, linearLayoutCompat, subject, n8, bl);
    }

    private static final void i1(ShortTVDownloadReFragment shortTVDownloadReFragment, View view) {
        shortTVDownloadReFragment.f0();
    }

    private final void initHistory() {
        LifecycleCoroutineScope lifecycleCoroutineScope = androidx.lifecycle.v.a(this);
        ShortTVDownloadReFragment$initHistory$1 shortTVDownloadReFragment$initHistory$1 = new ShortTVDownloadReFragment$initHistory$1(this, null);
        kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, shortTVDownloadReFragment$initHistory$1, 3, null);
    }

    private final void initView() {
        boolean bl;
        boolean bl2;
        int n8;
        Object object = (z)this.getMViewBinding();
        int n9 = 0;
        Object object2 = null;
        if (object != null && (object = ((z)object).D) != null) {
            Object object3 = this.A;
            if (object3 != null) {
                object3 = ((Subject)object3).getTitle();
            } else {
                n8 = 0;
                object3 = null;
            }
            ((TextView)object).setText((CharSequence)object3);
        }
        object = (z)this.getMViewBinding();
        n8 = 1;
        if (object != null && (object = ((z)object).b) != null) {
            bl2 = this.E ^ n8;
            ((AppBarLayout)object).setExpanded(bl2);
        }
        if ((object = (z)this.getMViewBinding()) != null && (object = ((z)object).b) != null) {
            object = ((View)object).getLayoutParams();
        } else {
            bl = false;
            object = null;
        }
        bl2 = object instanceof CoordinatorLayout$f;
        if (bl2) {
            object2 = object;
            object2 = (CoordinatorLayout$f)object;
        }
        object = new ShortTVDownloadReFragment$initView$behavior$1();
        if (object2 != null) {
            ((CoordinatorLayout$f)object2).o((CoordinatorLayout$c)object);
        }
        if ((object = (z)this.getMViewBinding()) != null && (object = ((z)object).s) != null) {
            n9 = this.o;
            bl2 = false;
            ((View)object).setPadding(n9, 0, n9, 0);
            Context context = ((View)object).getContext();
            int n10 = 5;
            object2 = new GridLayoutManager(context, n10, n8, false);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
            object2 = new ShortTVDownloadReFragment$e(this);
            ((RecyclerView)object).addOnScrollListener((RecyclerView$r)object2);
        }
        object = new ShortTvDownloadEpListAdapter();
        object2 = new g(this);
        ((ShortTvDownloadEpListAdapter)object).l((Function1)object2);
        this.r = object;
        object = (z)this.getMViewBinding();
        if (object != null && (object = ((z)object).s) != null) {
            object2 = this.r;
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
        }
        if ((bl = (object = lr.c.a.b().d()).b()) && (object = (z)this.getMViewBinding()) != null && (object = ((z)object).e) != null) {
            yr.b.b((View)object);
        }
    }

    public static /* synthetic */ Unit j0(ShortTVDownloadReFragment shortTVDownloadReFragment, Subject subject) {
        return ShortTVDownloadReFragment.r1(shortTVDownloadReFragment, subject);
    }

    private static final void j1(ShortTVDownloadReFragment shortTVDownloadReFragment, View view) {
        Intrinsics.e(view);
        shortTVDownloadReFragment.F1(view);
    }

    public static /* synthetic */ void k0(ShortTVDownloadReFragment shortTVDownloadReFragment, View view) {
        ShortTVDownloadReFragment.o1(shortTVDownloadReFragment, view);
    }

    private static final void k1(ShortTVDownloadReFragment shortTVDownloadReFragment, View view) {
        Intrinsics.e(view);
        shortTVDownloadReFragment.D1(view);
    }

    public static /* synthetic */ Unit l0(ShortTVDownloadReFragment shortTVDownloadReFragment, Map map2) {
        return ShortTVDownloadReFragment.s1(shortTVDownloadReFragment, map2);
    }

    private static final void l1(ShortTVDownloadReFragment shortTVDownloadReFragment, View view) {
        Intrinsics.e(view);
        shortTVDownloadReFragment.I1(view);
    }

    public static /* synthetic */ void m0(ShortTVDownloadReFragment shortTVDownloadReFragment, DefaultView defaultView, View view) {
        ShortTVDownloadReFragment.d1(shortTVDownloadReFragment, defaultView, view);
    }

    private static final void m1(ShortTVDownloadReFragment shortTVDownloadReFragment, View view) {
        shortTVDownloadReFragment.G1();
    }

    public static /* synthetic */ void n0(View view) {
        ShortTVDownloadReFragment.c1(view);
    }

    private static final void n1(ShortTVDownloadReFragment shortTVDownloadReFragment, View view) {
        shortTVDownloadReFragment.G1();
    }

    public static /* synthetic */ void o0(ShortTVDownloadReFragment shortTVDownloadReFragment, View view) {
        ShortTVDownloadReFragment.i1(shortTVDownloadReFragment, view);
    }

    private static final void o1(ShortTVDownloadReFragment object, View object2) {
        ds.d d9 = ds.d.a;
        int n8 = ((View)object2).getId();
        long l8 = 500L;
        if ((n8 = (int)(d9.a(n8, l8) ? 1 : 0)) != 0) {
            return;
        }
        object2 = nh.m.a;
        n8 = ((nh.m)object2).e() ? 1 : 0;
        if (n8 == 0) {
            object = fs.b.a;
            n8 = R$string.short_tv_no_network_toast;
            ((b$a)object).d(n8);
            return;
        }
        object2 = (z)((PageStatusFragment)object).getMViewBinding();
        if (object2 != null && (object2 = ((z)object2).h) != null && (n8 = ((View)object2).getVisibility()) == 0) {
            object = lg.a.a;
            object2 = new String[]{"DownloadReDetectorGroupMainFragment --> onDownload() --> \u5f53\u524d\u6b63\u5728\u5168\u9009\u4e2d"};
            ((a$a)object).p("Download", (String[])object2, true);
            return;
        }
        object2 = ((ShortTvDownloadReBaseFragment)object).h0();
        if (object2 != null && (object2 = ((ShortTvDownloadViewModel)object2).q()) != null) {
            object2 = (Map)((LiveData)object2).f();
        } else {
            n8 = 0;
            object2 = null;
        }
        if (object2 != null && (n8 = (int)(object2.isEmpty() ? 1 : 0)) == 0) {
            object2 = ((ShortTvDownloadReBaseFragment)object).h0();
            long l9 = object2 != null && (object2 = ((ShortTvDownloadViewModel)object2).r()) != null && (object2 = (Long)((LiveData)object2).f()) != null ? (Long)object2 : 0L;
            super.A1(l9);
            return;
        }
        object = fs.b.a;
        object2 = Utils.a();
        int n9 = R$string.download_short_tv_unselected_toast;
        object2 = ((Context)object2).getString(n9);
        ((b$a)object).e((CharSequence)object2);
    }

    public static /* synthetic */ Unit p0(Integer n8) {
        return ShortTVDownloadReFragment.u1(n8);
    }

    private static final Unit p1(ShortTVDownloadReFragment shortTVDownloadReFragment, int n8) {
        shortTVDownloadReFragment.E1(n8);
        return Unit.a;
    }

    public static /* synthetic */ Unit q0(ShortTVDownloadReFragment shortTVDownloadReFragment, FragmentActivity fragmentActivity, Subject subject, int n8, LinearLayoutCompat linearLayoutCompat, boolean bl, String string2, String string3) {
        return ShortTVDownloadReFragment.Y1(shortTVDownloadReFragment, fragmentActivity, subject, n8, linearLayoutCompat, bl, string2, string3);
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final Unit q1(ShortTVDownloadReFragment shortTVDownloadReFragment, DownloadListBean object) {
        int n8;
        shortTVDownloadReFragment.K1();
        if (object == null) {
            int n9;
            object = shortTVDownloadReFragment.r;
            if (object != null && (object = ((ShortTvDownloadEpListAdapter)object).getData()) != null && (n9 = object.size()) == 0) {
                shortTVDownloadReFragment.S1();
            }
            return Unit.a;
        }
        Object object2 = lg.a.a;
        String string2 = shortTVDownloadReFragment.getTAG();
        Intrinsics.g(string2, "<get-TAG>(...)");
        Object object3 = ((DownloadListBean)object).getItems();
        if (object3 != null) {
            int n10 = object3.size();
            object3 = n10;
        } else {
            boolean bl = false;
            object3 = null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "get data from  net, size = ";
        stringBuilder.append(string3);
        stringBuilder.append(object3);
        object3 = stringBuilder.toString();
        int n11 = 4;
        stringBuilder = null;
        a$a.f((a$a)object2, string2, (String)object3, false, n11, null);
        object2 = ((DownloadListBean)object).getTotalEpisode();
        if (object2 != null && (n8 = ((Integer)object2).intValue()) == 0) {
            object2 = shortTVDownloadReFragment.A;
            if (object2 != null) {
                n8 = ((Subject)object2).getTotalEpisode();
            } else {
                n8 = 0;
                object2 = null;
            }
            object2 = n8;
            ((DownloadListBean)object).setTotalEpisode((Integer)object2);
        }
        shortTVDownloadReFragment.T1((DownloadListBean)object);
        object2 = ((DownloadListBean)object).getItems();
        int n12 = ((DownloadListBean)object).getStartPosition();
        int n13 = ((DownloadListBean)object).getEndPosition();
        shortTVDownloadReFragment.W1((List)object2, n12, n13);
        return Unit.a;
    }

    public static /* synthetic */ void r0(ShortTVDownloadReFragment shortTVDownloadReFragment, View view) {
        ShortTVDownloadReFragment.l1(shortTVDownloadReFragment, view);
    }

    private static final Unit r1(ShortTVDownloadReFragment shortTVDownloadReFragment, Subject subject) {
        if (subject != null) {
            shortTVDownloadReFragment.A = subject;
            ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter = shortTVDownloadReFragment.r;
            if (shortTvDownloadEpListAdapter != null) {
                shortTvDownloadEpListAdapter.m(subject);
            }
            shortTVDownloadReFragment.U1();
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit s0(ShortTVDownloadReFragment shortTVDownloadReFragment, qs.i i8, Subject subject, int n8) {
        return ShortTVDownloadReFragment.T0(shortTVDownloadReFragment, i8, subject, n8);
    }

    private static final Unit s1(ShortTVDownloadReFragment shortTVDownloadReFragment, Map map2) {
        shortTVDownloadReFragment.X0();
        shortTVDownloadReFragment.V0();
        return Unit.a;
    }

    private final void showLoading() {
        Object object = (z)this.getMViewBinding();
        if (object != null && (object = ((z)object).i) != null) {
            ((ViewGroup)object).removeAllViews();
            ((View)object).setVisibility(0);
            View view = this.a1();
            ((ViewGroup)object).addView(view);
        }
    }

    private final void showNotNetError() {
        Object object = (z)this.getMViewBinding();
        if (object != null && (object = ((z)object).i) != null) {
            ((ViewGroup)object).removeAllViews();
            ((View)object).setVisibility(0);
            View view = this.f1();
            ((ViewGroup)object).addView(view);
        }
    }

    public static /* synthetic */ Unit t0(ShortTVDownloadReFragment shortTVDownloadReFragment, boolean bl) {
        return ShortTVDownloadReFragment.N1(shortTVDownloadReFragment, bl);
    }

    private static final Unit t1(ShortTVDownloadReFragment shortTVDownloadReFragment, Long l8) {
        Intrinsics.e(l8);
        long l9 = l8;
        shortTVDownloadReFragment.H1(l9);
        return Unit.a;
    }

    public static /* synthetic */ void u0(ShortTVDownloadReFragment shortTVDownloadReFragment, List list2) {
        ShortTVDownloadReFragment.B1(shortTVDownloadReFragment, list2);
    }

    private static final Unit u1(Integer n8) {
        int n9;
        int n10;
        n9 = n8 != null && (n10 = n8.intValue()) == 0 ? R$string.short_tv_error_load_failed : (n8 != null && (n9 = n8.intValue()) == (n10 = 2) ? R$string.short_tv_favorite_remove_toast : R$string.short_tv_favorite_toast);
        fs.b.a.d(n9);
        return Unit.a;
    }

    public static /* synthetic */ void v0(ShortTVDownloadReFragment shortTVDownloadReFragment, View view) {
        ShortTVDownloadReFragment.m1(shortTVDownloadReFragment, view);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final Unit v1(ShortTVDownloadReFragment object, uy.c c9) {
        Object object2 = "value";
        Intrinsics.h(c9, (String)object2);
        try {
            object2 = c9.c();
            String string2 = ((ShortTVDownloadReFragment)object).B;
            boolean bl = TextUtils.equals((CharSequence)object2, string2);
            if (!bl) {
                return Unit.a;
            }
            object2 = ((ShortTVDownloadReFragment)object).A;
            if (object2 != null && (object2 = ((Subject)object2).getShortTVFavInfo()) != null) {
                string2 = c9.b();
                ((ShortTVFavInfo)object2).setFavoriteNum(string2);
                boolean bl2 = c9.a();
                ((ShortTVFavInfo)object2).setHasFavorite(bl2);
            }
            object = ((PageStatusFragment)object).getMViewBinding();
            if ((object = (z)object) == null) return Unit.a;
            object = ((z)object).o;
            if (object == null) return Unit.a;
            boolean bl3 = c9.a();
            ((View)object).setSelected(bl3);
            return Unit.a;
        }
        catch (Exception exception) {
            object = lg.a.a;
            int n8 = 2;
            boolean bl = false;
            object2 = null;
            String string3 = " callback change data fail";
            a$a.g((a$a)object, string3, false, n8, null);
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit w0(ShortTVDownloadReFragment shortTVDownloadReFragment, int n8) {
        return ShortTVDownloadReFragment.p1(shortTVDownloadReFragment, n8);
    }

    private final boolean w1() {
        int n8;
        Map map2 = this.u;
        int n9 = map2.size();
        Object object = this.r;
        boolean bl = false;
        if (object != null && (object = ((ShortTvDownloadEpListAdapter)object).getData()) != null) {
            n8 = object.size();
        } else {
            n8 = 0;
            object = null;
        }
        if (n9 < n8) {
            bl = true;
        }
        return bl;
    }

    public static /* synthetic */ Unit x0(ShortTVDownloadReFragment shortTVDownloadReFragment, uy.c c9) {
        return ShortTVDownloadReFragment.v1(shortTVDownloadReFragment, c9);
    }

    private final void x1(qs.i object, Function0 function0) {
        Context context = this.requireContext();
        String string2 = "requireContext(...)";
        Intrinsics.g(context, string2);
        object = object.b(context);
        if (object == null) {
            return;
        }
        this.m = function0;
        this.n.a(object);
    }

    public static /* synthetic */ void y0(ShortTVDownloadReFragment shortTVDownloadReFragment, View view) {
        ShortTVDownloadReFragment.k1(shortTVDownloadReFragment, view);
    }

    private final void y1(boolean bl) {
        Object object = nh.m.a;
        boolean n8 = ((nh.m)object).e();
        if (n8) {
            boolean bl2;
            Object object2 = lg.a.a;
            String string2 = this.getTAG();
            Intrinsics.g(string2, "<get-TAG>(...)");
            int n9 = this.v;
            int n10 = this.w;
            StringBuilder stringBuilder = new StringBuilder();
            String string3 = "loadData ,  startPosition:";
            stringBuilder.append(string3);
            stringBuilder.append(n9);
            stringBuilder.append(", endPosition:");
            stringBuilder.append(n10);
            String string4 = stringBuilder.toString();
            int n11 = 4;
            stringBuilder = null;
            a$a.f((a$a)object2, string2, string4, false, n11, null);
            this.J = bl2 = true;
            object = "";
            if (bl) {
                ShortTvDownloadViewModel shortTvDownloadViewModel = this.h0();
                if (shortTvDownloadViewModel != null) {
                    object2 = this.B;
                    if (object2 != null) {
                        object = object2;
                    }
                    int n12 = this.v;
                    int n13 = this.w;
                    shortTvDownloadViewModel.i((String)object, n12, n13);
                }
            } else {
                int n14;
                ShortTvDownloadViewModel shortTvDownloadViewModel = this.h0();
                if (shortTvDownloadViewModel != null) {
                    object2 = this.B;
                    if (object2 == null) {
                        object2 = object;
                    }
                    n14 = 2;
                    n10 = 0;
                    string4 = null;
                    stringBuilder = null;
                    ShortTvDownloadViewModel.o(shortTvDownloadViewModel, (String)object2, false, n14, null);
                }
                if ((shortTvDownloadViewModel = this.h0()) != null) {
                    object2 = this.B;
                    if (object2 != null) {
                        object = object2;
                    }
                    int n15 = this.v;
                    n14 = this.w;
                    shortTvDownloadViewModel.i((String)object, n15, n14);
                }
            }
        } else {
            this.showNotNetError();
        }
    }

    public static /* synthetic */ Unit z0(ShortTVDownloadReFragment shortTVDownloadReFragment) {
        return ShortTVDownloadReFragment.Z1(shortTVDownloadReFragment);
    }

    private static final void z1(ShortTVDownloadReFragment shortTVDownloadReFragment, ActivityResult object) {
        int n8;
        int n9 = ((ActivityResult)object).getResultCode();
        if (n9 == (n8 = -1) && (object = shortTVDownloadReFragment.m) != null) {
            object.invoke();
        }
        shortTVDownloadReFragment.m = null;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public z h1(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = ms.z.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void initListener() {
        View.OnClickListener onClickListener;
        Object object = (z)this.getMViewBinding();
        if (object != null && (object = ((z)object).m) != null) {
            onClickListener = new a(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (z)this.getMViewBinding()) != null && (object = ((z)object).H) != null) {
            onClickListener = new l(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (z)this.getMViewBinding()) != null && (object = ((z)object).o) != null) {
            onClickListener = new q(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (z)this.getMViewBinding()) != null && (object = ((z)object).p) != null) {
            onClickListener = new r(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (z)this.getMViewBinding()) != null && (object = ((z)object).B) != null) {
            onClickListener = new s(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (z)this.getMViewBinding()) != null && (object = ((z)object).l) != null) {
            onClickListener = new t(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (z)this.getMViewBinding()) != null && (object = ((z)object).d) != null) {
            onClickListener = new u(this);
            ((View)object).setOnClickListener(onClickListener);
        }
    }

    public void initViewData() {
        this.initView();
        this.J1();
    }

    public void initViewModel() {
        int n8;
        Object object = this.B;
        Object object2 = "<get-TAG>(...)";
        if (object != null && (n8 = object.length()) != 0) {
            ShortTVDownloadReFragment$f shortTVDownloadReFragment$f;
            Function1 function1;
            Object object3;
            object = this.getParentFragment();
            if (object != null) {
                object3 = this.h0();
                if (object3 != null && (object3 = ((ShortTvDownloadViewModel)object3).q()) != null) {
                    function1 = new v(this);
                    shortTVDownloadReFragment$f = new ShortTVDownloadReFragment$f(function1);
                    ((LiveData)object3).j((androidx.lifecycle.u)object, shortTVDownloadReFragment$f);
                }
                if ((object3 = this.h0()) != null && (object3 = ((ShortTvDownloadViewModel)object3).r()) != null) {
                    function1 = new w(this);
                    shortTVDownloadReFragment$f = new ShortTVDownloadReFragment$f(function1);
                    ((LiveData)object3).j((androidx.lifecycle.u)object, shortTVDownloadReFragment$f);
                }
                if ((object3 = this.h0()) != null && (object3 = ((ShortTvDownloadViewModel)object3).m()) != null) {
                    function1 = new x();
                    shortTVDownloadReFragment$f = new ShortTVDownloadReFragment$f(function1);
                    ((LiveData)object3).j((androidx.lifecycle.u)object, shortTVDownloadReFragment$f);
                }
            }
            Object object4 = this.getViewLifecycleOwner();
            Intrinsics.g(object4, "getViewLifecycleOwner(...)");
            b b9 = new b(this);
            object = AppScopeVMlProvider.INSTANCE;
            object3 = FlowEventBus.class;
            Object object5 = object = ((AppScopeVMlProvider)object).getApplicationScopeViewModel((Class)object3);
            object5 = (FlowEventBus)object;
            String string2 = uy.c.class.getName();
            Intrinsics.g(string2, "getName(...)");
            Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
            a2 a22 = y0.c().d();
            ((FlowEventBus)object5).observeEvent((androidx.lifecycle.u)object4, string2, lifecycle$State, a22, false, b9);
            object = this.getParentFragment();
            if (object != null && (object3 = this.h0()) != null) {
                object3 = this.h0();
                if (object3 != null && (object3 = ((ShortTvDownloadViewModel)object3).l()) != null) {
                    function1 = new c(this);
                    shortTVDownloadReFragment$f = new ShortTVDownloadReFragment$f(function1);
                    ((LiveData)object3).j((androidx.lifecycle.u)object, shortTVDownloadReFragment$f);
                }
                if ((object3 = this.h0()) != null && (object3 = ((ShortTvDownloadViewModel)object3).p()) != null) {
                    function1 = new d(this);
                    shortTVDownloadReFragment$f = new ShortTVDownloadReFragment$f(function1);
                    ((LiveData)object3).j((androidx.lifecycle.u)object, shortTVDownloadReFragment$f);
                }
            }
            object5 = lg.a.a;
            object4 = this.getTAG();
            Intrinsics.g(object4, (String)object2);
            a$a.f((a$a)object5, (String)object4, "initViewModel ,loadData", false, 4, null);
            this.showLoading();
            this.y1(false);
            return;
        }
        object = lg.a.a;
        String string3 = this.getTAG();
        Intrinsics.g(string3, (String)object2);
        object2 = object;
        a$a.l((a$a)object, string3, "subjectId is null", false, 4, null);
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isMonitorNetworkState() {
        return true;
    }

    public void onCreate(Bundle object) {
        Object object2;
        boolean bl;
        String string2;
        super.onCreate((Bundle)object);
        object = this.getArguments();
        Object object3 = "page_from";
        Object object4 = "";
        if (object == null || (object = ((BaseBundle)object).getString((String)object3)) == null) {
            object = object4;
        }
        this.y = object;
        object = this.getArguments();
        Object object5 = "last_page_from";
        if (object == null || (object = ((BaseBundle)object).getString((String)object5)) == null) {
            object = object4;
        }
        this.z = object;
        object = this.getArguments();
        String string3 = null;
        if (object != null) {
            string2 = "subject";
            object = ((Bundle)object).getSerializable(string2);
        } else {
            bl = false;
            object = null;
        }
        this.A = object = (Subject)object;
        object = this.getArguments();
        string2 = "ops";
        if (object == null || (object = ((BaseBundle)object).getString(string2)) == null) {
            object = object4;
        }
        this.C = object;
        object = this.getArguments();
        if (object != null && (object = ((BaseBundle)object).getString((String)(object2 = "module_name"))) != null) {
            object4 = object;
        }
        this.D = object4;
        object = this.getArguments();
        if (object != null) {
            object4 = "download_scroll_to_download";
            bl = ((BaseBundle)object).getBoolean((String)object4);
        } else {
            bl = false;
            object = null;
        }
        this.E = bl;
        object = this.A;
        if (object != null) {
            object = ((Subject)object).getSubjectId();
        } else {
            bl = false;
            object = null;
        }
        this.B = object;
        object2 = lg.a.a;
        String string4 = this.getTAG();
        Intrinsics.g(string4, "<get-TAG>(...)");
        object = this.B;
        object4 = new StringBuilder();
        ((StringBuilder)object4).append("ShortTv download init subjectId:");
        ((StringBuilder)object4).append((String)object);
        String string5 = ((StringBuilder)object4).toString();
        int n8 = 4;
        a$a.f((a$a)object2, string4, string5, false, n8, null);
        object = this.getLogViewConfig();
        if (object != null && (object = ((hj.b)object).g()) != null) {
            object4 = this.y;
            object.put(object3, object4);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            object3 = this.z;
            object.put(object5, object3);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            object3 = this.A;
            if (object3 != null) {
                string3 = ((Subject)object3).getSubjectId();
            }
            object3 = "subject_id";
            object.put(object3, string3);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            object3 = this.C;
            object.put(string2, object3);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            object3 = "type";
            object4 = "2";
            object.put(object3, object4);
        }
        object5 = this.g1();
        string3 = this.B;
        com.transsion.shorttv.utils.b.b((com.transsion.shorttv.utils.b)object5, string3, "dialog_minitv_download", null, 4, null);
    }

    public void onDestroy() {
        super.onDestroy();
        STCommonVideoAdHelper sTCommonVideoAdHelper = this.I;
        if (sTCommonVideoAdHelper != null) {
            int n8 = 1;
            STCommonVideoAdHelper.q(sTCommonVideoAdHelper, 0, n8, null);
        }
        this.I = null;
    }

    public void onStart() {
        super.onStart();
        this.initHistory();
    }

    public void retryLoadData() {
        int n8;
        Object object = this.r;
        if (object != null && (object = ((ShortTvDownloadEpListAdapter)object).getData()) != null && (n8 = object.size()) == 0) {
            this.showLoading();
            n8 = 0;
            object = null;
            this.y1(false);
        }
    }
}

