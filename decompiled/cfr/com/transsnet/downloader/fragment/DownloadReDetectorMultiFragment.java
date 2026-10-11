/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayout$OnTabSelectedListener;
import com.google.android.material.tabs.TabLayout$Tab;
import com.google.android.material.tabs.TabLayoutMediator;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.report.e;
import com.transsion.baselib.report.launch.b;
import com.transsion.commercializationapi.ITaskCenterApi;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.MemberSceneType;
import com.transsion.moviedetailapi.bean.ResourcesSeason;
import com.transsion.moviedetailapi.bean.ResourcesSeasonList;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.adapter.l;
import com.transsnet.downloader.bean.DownloadListBean;
import com.transsnet.downloader.fragment.DownloadMultiListFragment;
import com.transsnet.downloader.fragment.DownloadReDetectorBaseFragment;
import com.transsnet.downloader.fragment.DownloadReDetectorMultiFragment$a;
import com.transsnet.downloader.fragment.DownloadReDetectorMultiFragment$b;
import com.transsnet.downloader.fragment.DownloadReDetectorMultiFragment$c;
import com.transsnet.downloader.fragment.DownloadReDetectorMultiFragment$d;
import com.transsnet.downloader.fragment.DownloadReDetectorMultiFragment$e;
import com.transsnet.downloader.fragment.DownloadReDetectorMultiFragment$onDownload$2;
import com.transsnet.downloader.fragment.e3;
import com.transsnet.downloader.fragment.f3;
import com.transsnet.downloader.fragment.g3;
import com.transsnet.downloader.fragment.h3;
import com.transsnet.downloader.fragment.i3;
import com.transsnet.downloader.fragment.j3;
import com.transsnet.downloader.fragment.k3;
import com.transsnet.downloader.fragment.l3;
import com.transsnet.downloader.fragment.m3;
import com.transsnet.downloader.manager.StartDownloadHelper;
import com.transsnet.downloader.viewmodel.DownloadListManager;
import com.transsnet.downloader.viewmodel.DownloadListManager$a;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel;
import dk.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import nh.m;
import py.b0;
import uh.b$a;

public final class DownloadReDetectorMultiFragment
extends DownloadReDetectorBaseFragment
implements ny.c {
    public static final DownloadReDetectorMultiFragment$a H;
    private Map A;
    private Map B;
    private Map C;
    private Integer D;
    private int E;
    private boolean F;
    private final Lazy G;
    private l l;
    private String m;
    private String n;
    private Subject o;
    private String p;
    private String q;
    private String r;
    private String s;
    private boolean t;
    private long u;
    private String v;
    private final n0 w;
    private int x;
    private int y;
    private DownloadResourcesDetectorViewModel z;

    static {
        DownloadReDetectorMultiFragment$a downloadReDetectorMultiFragment$a;
        H = downloadReDetectorMultiFragment$a = new DownloadReDetectorMultiFragment$a(null);
    }

    public DownloadReDetectorMultiFragment() {
        Object object = "";
        this.m = object;
        this.n = object;
        this.v = object;
        this.w = object = o0.a(y0.b());
        this.y = 1;
        object = new LinkedHashMap();
        this.A = object;
        object = new LinkedHashMap();
        this.B = object;
        object = new LinkedHashMap();
        this.C = object;
        object = new e3();
        this.G = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ StartDownloadHelper H0() {
        return DownloadReDetectorMultiFragment.r1();
    }

    public static /* synthetic */ Unit I0(DownloadReDetectorMultiFragment downloadReDetectorMultiFragment, int n8, ResourcesSeasonList resourcesSeasonList) {
        return DownloadReDetectorMultiFragment.h1(downloadReDetectorMultiFragment, n8, resourcesSeasonList);
    }

    public static /* synthetic */ Unit J0(DownloadReDetectorMultiFragment downloadReDetectorMultiFragment, DownloadListBean downloadListBean) {
        return DownloadReDetectorMultiFragment.i1(downloadReDetectorMultiFragment, downloadListBean);
    }

    public static /* synthetic */ void K0(DownloadReDetectorMultiFragment downloadReDetectorMultiFragment, View view) {
        DownloadReDetectorMultiFragment.d1(downloadReDetectorMultiFragment, view);
    }

    public static /* synthetic */ void L0(DownloadReDetectorMultiFragment downloadReDetectorMultiFragment, View view) {
        DownloadReDetectorMultiFragment.e1(downloadReDetectorMultiFragment, view);
    }

    public static /* synthetic */ void M0(DownloadReDetectorMultiFragment downloadReDetectorMultiFragment, View view) {
        DownloadReDetectorMultiFragment.g1(downloadReDetectorMultiFragment, view);
    }

    public static /* synthetic */ void N0(DownloadReDetectorMultiFragment downloadReDetectorMultiFragment) {
        DownloadReDetectorMultiFragment.l1(downloadReDetectorMultiFragment);
    }

    public static /* synthetic */ void O0(DownloadReDetectorMultiFragment downloadReDetectorMultiFragment, View view) {
        DownloadReDetectorMultiFragment.f1(downloadReDetectorMultiFragment, view);
    }

    public static /* synthetic */ void P0(DownloadReDetectorMultiFragment downloadReDetectorMultiFragment, TabLayout$Tab tabLayout$Tab, int n8) {
        DownloadReDetectorMultiFragment.q1(downloadReDetectorMultiFragment, tabLayout$Tab, n8);
    }

    public static final /* synthetic */ void Q0(DownloadReDetectorMultiFragment downloadReDetectorMultiFragment) {
        downloadReDetectorMultiFragment.W0();
    }

    public static final /* synthetic */ String R0(DownloadReDetectorMultiFragment downloadReDetectorMultiFragment) {
        return downloadReDetectorMultiFragment.m;
    }

    public static final /* synthetic */ Subject S0(DownloadReDetectorMultiFragment downloadReDetectorMultiFragment) {
        return downloadReDetectorMultiFragment.o;
    }

    public static final /* synthetic */ void T0(DownloadReDetectorMultiFragment downloadReDetectorMultiFragment) {
        downloadReDetectorMultiFragment.k1();
    }

    public static final /* synthetic */ void U0(DownloadReDetectorMultiFragment downloadReDetectorMultiFragment) {
        downloadReDetectorMultiFragment.n1();
    }

    private final void V0(List object) {
        b0 b02 = (b0)this.getMViewBinding();
        if (b02 != null) {
            ResourcesSeason resourcesSeason;
            TabLayout tabLayout = b02.m;
            String string2 = "subjectTab";
            Intrinsics.g(tabLayout, string2);
            int n8 = object.size();
            int n9 = 1;
            if (n8 <= n9) {
                n9 = 0;
                resourcesSeason = null;
            }
            n8 = n9 != 0 ? 0 : 8;
            tabLayout.setVisibility(n8);
            this.p1((List)object);
            object = ((Iterable)object).iterator();
            int n10 = 0;
            tabLayout = null;
            n8 = 0;
            while ((n9 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                int n11;
                resourcesSeason = (ResourcesSeason)object.next();
                int n12 = n10 + 1;
                if (n10 < 0) {
                    CollectionsKt.u();
                }
                if ((n9 = (resourcesSeason = (ResourcesSeason)resourcesSeason).getSe()) == (n11 = this.x)) {
                    n8 = n10;
                }
                n10 = n12;
            }
            object = b02.m;
            Intrinsics.g(object, string2);
            n10 = a.b(12);
            this.s1((TabLayout)object, n10);
            object = b02.w;
            boolean bl = ((ViewPager2)object).isFakeDragging();
            if (!bl) {
                object = b02.w;
                ((ViewPager2)object).setCurrentItem(n8, false);
            }
        }
    }

    private final void W0() {
        Object object = (b0)this.getMViewBinding();
        if (object != null && (object = ((b0)object).g) != null) {
            boolean bl;
            Object object2 = this.B;
            int n8 = this.a1();
            Integer n9 = n8;
            if ((object2 = (Boolean)object2.get(n9)) != null) {
                bl = (Boolean)object2;
            } else {
                bl = false;
                object2 = null;
            }
            ((View)object).setSelected(bl);
        }
    }

    private final List X0() {
        boolean bl;
        ArrayList arrayList = new ArrayList();
        Iterator iterator = this.A.entrySet().iterator();
        while (bl = iterator.hasNext()) {
            Collection collection = (Collection)iterator.next().getValue();
            arrayList.addAll(collection);
        }
        return arrayList;
    }

    private final void Y0(String object, String object2, String object3, String string2, String object4, String string3, String string4) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("page_from", (String)object2);
        object2 = "subject_id";
        hashMap.put((String)object2, (String)object3);
        String string5 = "post_id";
        hashMap.put(string5, string2);
        hashMap.put("ops", (String)object4);
        string2 = "resource_id";
        hashMap.put(string2, string3);
        hashMap.put("task_id", string4);
        string4 = this.s;
        hashMap.put("module_name", string4);
        object4 = hj.i.a;
        string4 = "download_click";
        if (object == null) {
            object = string4;
        }
        ((hj.i)object4).s((String)object, string4, hashMap);
        object = new Bundle();
        ((BaseBundle)object).putString(string2, string3);
        ((BaseBundle)object).putString((String)object2, (String)object3);
        object2 = e.a;
        object3 = this.getContext();
        ((e)object2).l(string4, (Bundle)object, (Context)object3);
    }

    private final DownloadMultiListFragment Z0() {
        int n8;
        Object object = (b0)this.getMViewBinding();
        l l8 = null;
        if (object != null && (object = ((b0)object).w) != null) {
            n8 = ((ViewPager2)object).getCurrentItem();
        } else {
            n8 = 0;
            object = null;
        }
        n8 = RangesKt.f(n8, 0);
        l8 = this.l;
        if (l8 != null) {
            object = l8.g(n8);
        } else {
            n8 = 0;
            object = null;
        }
        return object;
    }

    private final int a1() {
        int n8;
        Object object = (b0)this.getMViewBinding();
        if (object != null && (object = ((b0)object).m) != null) {
            n8 = ((TabLayout)object).getSelectedTabPosition();
        } else {
            n8 = 0;
            object = null;
        }
        return n8;
    }

    private final StartDownloadHelper b1() {
        return (StartDownloadHelper)this.G.getValue();
    }

    private static final void d1(DownloadReDetectorMultiFragment object, View object2) {
        Object object3;
        Class<ITaskCenterApi> clazz;
        object2 = nh.m.a;
        boolean n8 = ((m)object2).e();
        if (!n8) {
            object = uh.b.a;
            int n9 = com.tn.lib.widget.R$string.no_network_toast;
            ((b$a)object).d(n9);
            return;
        }
        object2 = super.X0();
        int n10 = object2.isEmpty();
        if (n10 != 0) {
            object = uh.b.a;
            int n11 = R$string.download_unselected_tips;
            ((b$a)object).d(n11);
            return;
        }
        Object object4 = (Object[])CollectionsKt.k0((List)object2);
        if (object4 != null) {
            clazz = b.a.b();
            object3 = "download_last_resolution";
            n10 = ((DownloadBean)object4).getResolution();
            ((MMKV)((Object)clazz)).putInt((String)object3, n10);
        }
        n10 = 0;
        object4 = new Object[]{};
        clazz = ITaskCenterApi.class;
        if ((object4 = (ITaskCenterApi)TheRouter.d(clazz, (Object[])object4)) != null) {
            clazz = ((DownloadReDetectorMultiFragment)object).D;
            if ((object2 = (DownloadBean)CollectionsKt.k0((List)object2)) != null) {
                object2 = ((DownloadBean)object2).getGenre();
            } else {
                boolean bl = false;
                object2 = null;
            }
            object3 = new DownloadReDetectorMultiFragment$b((DownloadReDetectorMultiFragment)object);
            object = MemberSceneType.SCENE_HDDL;
            object4.f((Integer)((Object)clazz), (String)object2, (ok.b)object3, (MemberSceneType)((Object)object));
        }
    }

    private static final void e1(DownloadReDetectorMultiFragment downloadReDetectorMultiFragment, View view) {
        downloadReDetectorMultiFragment.m0();
    }

    private static final void f1(DownloadReDetectorMultiFragment downloadReDetectorMultiFragment, View view) {
        downloadReDetectorMultiFragment.o1();
    }

    private static final void g1(DownloadReDetectorMultiFragment downloadReDetectorMultiFragment, View view) {
        downloadReDetectorMultiFragment.o1();
    }

    private static final Unit h1(DownloadReDetectorMultiFragment downloadReDetectorMultiFragment, int n8, ResourcesSeasonList resourcesSeasonList) {
        Object object = lg.a.a;
        String string2 = downloadReDetectorMultiFragment.getTAG();
        Intrinsics.g(string2, "<get-TAG>(...)");
        int n9 = downloadReDetectorMultiFragment.y;
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "\u83b7\u53d6\u5f53\u524d\u5b63\u8ddf\u5206\u8fa8\u7387\u7684\u4fe1\u606f,resolution:";
        stringBuilder.append(string3);
        stringBuilder.append(n8);
        stringBuilder.append(", curSeason:");
        stringBuilder.append(n9);
        String string4 = stringBuilder.toString();
        int n10 = 4;
        stringBuilder = null;
        a$a.f((a$a)object, string2, string4, false, n10, null);
        Object object2 = downloadReDetectorMultiFragment.o;
        if (object2 != null) {
            object = resourcesSeasonList != null ? resourcesSeasonList.getSubjectType() : null;
            ((Subject)object2).setSubjectType((Integer)object);
        }
        if (resourcesSeasonList != null && (object2 = resourcesSeasonList.getSeasons()) != null) {
            downloadReDetectorMultiFragment.V0((List)object2);
        }
        return Unit.a;
    }

    private static final Unit i1(DownloadReDetectorMultiFragment downloadReDetectorMultiFragment, DownloadListBean downloadListBean) {
        downloadReDetectorMultiFragment.m1(downloadListBean);
        return Unit.a;
    }

    private final void initView() {
        View.OnClickListener onClickListener;
        Object object = (b0)this.getMViewBinding();
        if (object != null && (object = ((b0)object).c) != null && (object = ((View)object).getLayoutParams()) != null) {
            int n8;
            ((ViewGroup.LayoutParams)object).height = n8 = this.q0();
        }
        if ((object = (b0)this.getMViewBinding()) != null && (object = ((b0)object).h) != null) {
            onClickListener = new h3(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (b0)this.getMViewBinding()) != null && (object = ((b0)object).q) != null) {
            onClickListener = new i3(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (b0)this.getMViewBinding()) != null && (object = ((b0)object).g) != null) {
            onClickListener = new j3(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (b0)this.getMViewBinding()) != null && (object = ((b0)object).b) != null) {
            onClickListener = new k3(this);
            ((View)object).setOnClickListener(onClickListener);
        }
    }

    private final void j1() {
        Object object = this.X0();
        int n8 = object.isEmpty();
        if (n8 != 0) {
            return;
        }
        Object object2 = this.s0();
        if (object2 != null && (object2 = ((DownloadResourcesDetectorViewModel)object2).i()) != null) {
            int n9 = object.size();
            String string2 = this.v;
            object = (DownloadBean)object.get(0);
            com.transsnet.downloader.viewmodel.b b9 = new com.transsnet.downloader.viewmodel.b(n9, string2, (DownloadBean)object, false);
            ((androidx.lifecycle.b0)object2).q(b9);
        }
        if ((object = this.s0()) != null && (object = ((DownloadResourcesDetectorViewModel)object).p()) != null) {
            n8 = 3;
            object2 = n8;
            ((androidx.lifecycle.b0)object).q(object2);
        }
    }

    private final void k1() {
        int n8;
        boolean bl;
        long l8 = this.u;
        int n9 = this.u0(l8);
        if (n9 != 0) {
            return;
        }
        Iterator iterator = (b0)this.getMViewBinding();
        String string2 = "download";
        boolean bl2 = true;
        if (iterator != null && (iterator = ((b0)((Object)iterator)).e) != null && (n9 = ((View)((Object)iterator)).getVisibility()) == 0) {
            iterator = lg.a.a;
            String[] stringArray = new String[]{"DownloadReDetectorGroupMainFragment --> onDownload() --> \u5f53\u524d\u6b63\u5728\u5168\u9009\u4e2d"};
            ((a$a)((Object)iterator)).p(string2, stringArray, bl2);
            return;
        }
        a$a a$a = lg.a.a;
        String[] stringArray = this.getTAG();
        Intrinsics.g(stringArray, "<get-TAG>(...)");
        int n10 = 4;
        CharSequence charSequence = null;
        String string3 = "onDownload ";
        Object object = null;
        a$a.f(a$a, (String)stringArray, string3, false, n10, null);
        iterator = (b0)this.getMViewBinding();
        if (iterator != null && (iterator = ((b0)((Object)iterator)).u) != null) {
            c.k((View)((Object)iterator));
        }
        if ((iterator = (b0)this.getMViewBinding()) != null && (iterator = ((b0)((Object)iterator)).f) != null) {
            c.g((View)((Object)iterator));
        }
        if ((iterator = (b0)this.getMViewBinding()) != null && (iterator = ((b0)((Object)iterator)).n) != null) {
            c.g((View)((Object)iterator));
        }
        if ((iterator = (b0)this.getMViewBinding()) != null && (iterator = ((b0)((Object)iterator)).k) != null) {
            c.k((View)((Object)iterator));
        }
        iterator = this.X0();
        Object object2 = iterator;
        object2 = ((Iterable)((Object)iterator)).iterator();
        int n11 = 0;
        a$a = null;
        while (bl = object2.hasNext()) {
            stringArray = object2.next();
            n8 = n11 + 1;
            if (n11 < 0) {
                CollectionsKt.u();
            }
            stringArray = (DownloadBean)stringArray;
            String string4 = UUID.randomUUID().toString();
            Intrinsics.g(string4, "toString(...)");
            stringArray.setTaskId(string4);
            String string5 = this.m;
            charSequence = this.n;
            String string6 = stringArray.getSubjectId();
            String string7 = stringArray.getPostId();
            String string8 = this.q;
            String string9 = stringArray.getResourceId();
            object = this;
            this.Y0(string5, (String)charSequence, string6, string7, string8, string9, string4);
            a$a = lg.a.a;
            object = stringArray.getSubjectId();
            string5 = stringArray.getResourceId();
            stringArray = stringArray.getTotalTitleName();
            charSequence = new StringBuilder();
            string6 = "\u5267\u96c6\u591a\u8d44\u6e90\uff0c\u4e0b\u8f7d\u70b9\u51fb\uff0c\u5f00\u59cb\u4e0b\u8f7d: subjectId = ";
            ((StringBuilder)charSequence).append(string6);
            ((StringBuilder)charSequence).append((String)object);
            ((StringBuilder)charSequence).append(",resourceId = ");
            ((StringBuilder)charSequence).append(string5);
            object = ", name = ";
            ((StringBuilder)charSequence).append((String)object);
            ((StringBuilder)charSequence).append((String)stringArray);
            stringArray = ((StringBuilder)charSequence).toString();
            stringArray = new String[]{stringArray};
            a$a.p(string2, stringArray, bl2);
            n11 = n8;
        }
        this.p0().D((List)((Object)iterator));
        this.b1().f((List)((Object)iterator));
        Object object3 = this.w;
        string2 = null;
        stringArray = new DownloadReDetectorMultiFragment$onDownload$2((List)((Object)iterator), this, null);
        n8 = 3;
        object = null;
        object2 = null;
        n11 = 0;
        a$a = null;
        i.d((n0)object3, null, null, (Function2)stringArray, n8, null);
        n9 = iterator.size() / 20 * 100;
        l8 = n9;
        long l9 = 300L;
        l8 += l9;
        object3 = (b0)this.getMViewBinding();
        if (object3 != null && (object3 = ((b0)object3).k) != null) {
            object2 = new l3(this);
            ((View)object3).postDelayed((Runnable)object2, l8);
        }
    }

    private static final void l1(DownloadReDetectorMultiFragment downloadReDetectorMultiFragment) {
        downloadReDetectorMultiFragment.j1();
    }

    private final void m1(DownloadListBean serializable) {
        Object object;
        if (serializable != null && (object = ((DownloadListBean)serializable).getResolutionList()) != null) {
            int n8;
            boolean bl;
            this.F = bl = true;
            if ((serializable = ((DownloadListBean)serializable).getResolution()) != null) {
                n8 = (Integer)serializable;
            } else {
                n8 = 0;
                serializable = null;
            }
            this.E = n8;
            object = this.l;
            if (object != null) {
                serializable = Integer.valueOf(n8);
                ((l)object).m((Integer)serializable);
            }
        }
    }

    private final void n1() {
        boolean bl;
        Object object = this.Z0();
        if (object != null && !(bl = ((DownloadMultiListFragment)object).j1())) {
            return;
        }
        object = (b0)this.getMViewBinding();
        if (object != null && (object = ((b0)object).g) != null) {
            boolean bl2 = ((View)object).isSelected() ^ true;
            ((View)object).setSelected(bl2);
            this.t = bl = ((View)object).isSelected();
            object = this.Z0();
            if (object != null) {
                bl2 = this.t;
                ((DownloadMultiListFragment)object).l1(bl2);
            }
        }
    }

    private final void o1() {
        boolean bl;
        Object object;
        boolean bl2 = this.t;
        if (!bl2 && (object = this.Z0()) != null && (bl2 = ((DownloadMultiListFragment)object).b1()) == (bl = true)) {
            bl2 = false;
            object = new Object[]{};
            Object object2 = IMemberApi.class;
            if ((object = (IMemberApi)TheRouter.d(object2, (Object[])object)) != null) {
                object2 = this.Z0();
                if (object2 != null) {
                    object2 = ((DownloadMultiListFragment)object2).Y0();
                } else {
                    bl = false;
                    object2 = null;
                }
                DownloadReDetectorMultiFragment$c downloadReDetectorMultiFragment$c = new DownloadReDetectorMultiFragment$c(this);
                object.o((Integer)object2, downloadReDetectorMultiFragment$c);
            }
        } else {
            this.n1();
        }
    }

    private final void p1(List object) {
        Object object2 = (b0)this.getMViewBinding();
        if (object2 != null) {
            Object object3 = this.requireActivity();
            Intrinsics.g(object3, "requireActivity(...)");
            Object object4 = new l((FragmentActivity)object3, this);
            object3 = this.q;
            ((l)object4).k((String)object3);
            object3 = this.o;
            ((l)object4).o((Subject)object3);
            object3 = this.p;
            ((l)object4).i((String)object3);
            object3 = this.m;
            ((l)object4).l((String)object3);
            object3 = this.n;
            ((l)object4).j((String)object3);
            int n8 = this.F;
            ((l)object4).n(n8 != 0);
            object3 = this.r;
            ((l)object4).p((String)object3);
            n8 = this.x;
            ((l)object4).q(n8);
            ((l)object4).setData((List)object);
            this.l = object4;
            ((b0)object2).w.setAdapter((RecyclerView$Adapter)object4);
            object4 = ((b0)object2).m;
            object3 = ((b0)object2).w;
            m3 m32 = new m3(this);
            object = new TabLayoutMediator((TabLayout)object4, (ViewPager2)object3, m32);
            ((TabLayoutMediator)object).attach();
            object = ((b0)object2).m;
            object2 = new DownloadReDetectorMultiFragment$e(this);
            ((TabLayout)object).addOnTabSelectedListener((TabLayout$OnTabSelectedListener)object2);
        }
    }

    private static final void q1(DownloadReDetectorMultiFragment object, TabLayout$Tab tabLayout$Tab, int n8) {
        String string2 = "tab";
        Intrinsics.h(tabLayout$Tab, string2);
        object = ((DownloadReDetectorMultiFragment)object).l;
        if (object != null && (object = ((l)object).h(n8)) != null) {
            int n9 = ((ResourcesSeason)object).getSe();
            object = n9;
        } else {
            boolean bl = false;
            object = null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unit ");
        stringBuilder.append(object);
        object = stringBuilder.toString();
        tabLayout$Tab.setText((CharSequence)object);
    }

    private static final StartDownloadHelper r1() {
        StartDownloadHelper startDownloadHelper = new StartDownloadHelper();
        return startDownloadHelper;
    }

    private final void s1(TabLayout tabLayout, int n8) {
        int n9 = a.b(28);
        int n10 = tabLayout.getTabCount();
        for (int i8 = 0; i8 < n10; ++i8) {
            Object object = tabLayout.getTabAt(i8);
            if (object == null) {
                return;
            }
            object = tabLayout.getChildAt(0);
            Intrinsics.f(object, "null cannot be cast to non-null type android.view.ViewGroup");
            object = ((ViewGroup)object).getChildAt(i8);
            Intrinsics.g(object, "getChildAt(...)");
            object = ((View)object).getLayoutParams();
            String string2 = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams";
            Intrinsics.f(object, string2);
            object = (ViewGroup.MarginLayoutParams)object;
            ((ViewGroup.MarginLayoutParams)object).setMargins(0, 0, n8, 0);
            ((ViewGroup.MarginLayoutParams)object).height = n9;
        }
        ((View)tabLayout).requestLayout();
    }

    public void U(boolean n8) {
        Object object = (b0)this.getMViewBinding();
        if (object != null && (object = ((b0)object).e) != null) {
            n8 = n8 != 0 ? 0 : 8;
            ((View)object).setVisibility(n8);
        }
    }

    public b0 c1(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = b0.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
    }

    public void initViewData() {
        a$a.f(lg.a.a, "premium_d", "DownloadReDetectorMultiFragment --> initViewData()", false, 4, null);
        this.initView();
    }

    public void initViewModel() {
        Object object = b.a.b();
        Function1 function1 = null;
        int n8 = ((MMKV)object).getInt("download_last_resolution", 0);
        Object object2 = this.s0();
        if (object2 != null && (object2 = ((DownloadResourcesDetectorViewModel)object2).y()) != null) {
            function1 = new f3(this, n8);
            object = new DownloadReDetectorMultiFragment$d(function1);
            ((LiveData)object2).j(this, (c0)object);
        }
        object = new v0(this);
        object = (DownloadResourcesDetectorViewModel)((v0)object).a(DownloadResourcesDetectorViewModel.class);
        object2 = ((DownloadResourcesDetectorViewModel)object).s();
        function1 = new g3(this);
        DownloadReDetectorMultiFragment$d downloadReDetectorMultiFragment$d = new DownloadReDetectorMultiFragment$d(function1);
        ((LiveData)object2).j(this, downloadReDetectorMultiFragment$d);
        this.z = object;
        object = this.o;
        if (object != null && (object = ((Subject)object).getSubjectId()) != null && (object2 = this.s0()) != null) {
            ((DownloadResourcesDetectorViewModel)object2).u((String)object);
        }
        if ((object = this.s0()) != null) {
            ((DownloadResourcesDetectorViewModel)object).v();
        }
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isMonitorNetworkState() {
        return false;
    }

    public void k(int n8, List object, boolean bl) {
        Object object2 = "selectedList";
        Intrinsics.h(object, (String)object2);
        boolean bl2 = this.isAdded();
        if (bl2 && !(bl2 = this.isDetached()) && !(bl2 = this.isRemoving())) {
            boolean bl3;
            long l8;
            object2 = n8;
            this.A.put(object2, object);
            object2 = n8;
            Object object3 = bl;
            this.B.put(object2, object3);
            a$a a$a = lg.a.a;
            object3 = this.A;
            int n9 = object3.size();
            object2 = new StringBuilder();
            String string2 = "DownloadReDetectorGroupMainFragment --> onSelectData() --> selectedList.size = ";
            ((StringBuilder)object2).append(string2);
            ((StringBuilder)object2).append(n9);
            String string3 = ((StringBuilder)object2).toString();
            int n10 = 4;
            String string4 = "zxb_log";
            a$a.f(a$a, string4, string3, false, n10, null);
            object = ((Iterable)object).iterator();
            long l9 = l8 = 0L;
            while (bl3 = object.hasNext()) {
                object3 = (DownloadBean)object.next();
                boolean bl4 = ((DownloadBean)object3).isUnable();
                if (bl4) continue;
                long l10 = (object3 = ((DownloadBean)object3).getSize()) != null ? (Long)object3 : l8;
                l9 += l10;
            }
            object = l9;
            this.x(n8, (Long)object);
            this.W0();
        }
    }

    public void onCreate(Bundle object) {
        int n8;
        String string2;
        String string3;
        super.onCreate((Bundle)object);
        object = this.getArguments();
        Object object2 = "";
        if (object == null || (object = ((BaseBundle)object).getString(string3 = "extra_page_from")) == null) {
            object = object2;
        }
        this.m = object;
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString(string3 = "extra_last_page_from")) == null) {
            object = object2;
        }
        this.n = object;
        object = this.getArguments();
        string3 = null;
        if (object != null) {
            string2 = "extra_subject";
            object = ((Bundle)object).getSerializable(string2);
        } else {
            n8 = 0;
            object = null;
        }
        this.o = object = (Subject)object;
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString(string2 = "extra_ops")) == null) {
            object = object2;
        }
        this.q = object;
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString(string2 = "extra_target_resource_id")) == null) {
            object = object2;
        }
        this.r = object;
        object = this.getArguments();
        if (object != null && (object = ((BaseBundle)object).getString(string2 = "extra_module_name")) != null) {
            object2 = object;
        }
        this.s = object2;
        object = this.getArguments();
        if (object != null) {
            object2 = "extra_season";
            n8 = ((BaseBundle)object).getInt((String)object2);
        } else {
            n8 = 0;
            object = null;
        }
        this.x = n8;
        object = this.getLogViewConfig();
        if (object != null && (object = ((hj.b)object).g()) != null) {
            object2 = "page_from";
            string2 = this.m;
            object.put(object2, string2);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            object2 = "last_page_from";
            string2 = this.n;
            object.put(object2, string2);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            object2 = this.o;
            if (object2 != null) {
                string3 = ((Subject)object2).getSubjectId();
            }
            object2 = "subject_id";
            object.put(object2, string3);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            object2 = "ops";
            string3 = this.q;
            object.put(object2, string3);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            object2 = "type";
            string3 = "2";
            object.put(object2, string3);
        }
    }

    public void onDestroy() {
        Object object = DownloadListManager.m;
        DownloadListManager downloadListManager = ((DownloadListManager$a)object).a();
        downloadListManager.Y(null);
        object = ((DownloadListManager$a)object).a();
        object = ((DownloadListManager)object).A();
        try {
            ((ConcurrentHashMap)object).clear();
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        super.onDestroy();
    }

    public void retryLoadData() {
        this.loadDefaultData();
    }

    public void w(boolean n8) {
        Object object = (b0)this.getMViewBinding();
        if (object != null && (object = ((b0)object).d) != null) {
            n8 = n8 != 0 ? 0 : 8;
            ((View)object).setVisibility(n8);
        }
    }

    public void x(int n8, Long object) {
        int n9 = this.isAdded();
        if (n9 != 0 && (n9 = this.isDetached()) == 0 && (n9 = this.isRemoving()) == 0) {
            int n10;
            long l8;
            Object object2 = n8;
            Object object3 = this.C;
            object3.put(object2, object);
            object2 = this.C.entrySet().iterator();
            long l9 = l8 = 0L;
            while ((n10 = object2.hasNext()) != 0) {
                object = (Long)((Map.Entry)object2.next()).getValue();
                long l10 = object != null ? (Long)object : l8;
                l9 += l10;
            }
            n8 = l9 == l8 ? 0 : (l9 < l8 ? -1 : 1);
            if (n8 <= 0) {
                object2 = (b0)this.getMViewBinding();
                if (object2 != null && (object2 = ((b0)object2).n) != null) {
                    n10 = R$string.str_download;
                    object = this.getString(n10);
                    ((TextView)object2).setText((CharSequence)object);
                }
            } else {
                object2 = (b0)this.getMViewBinding();
                if (object2 != null && (object2 = ((b0)object2).n) != null) {
                    object = new StringBuilder();
                    n9 = R$string.str_download;
                    object3 = this.getString(n9);
                    ((StringBuilder)object).append((String)object3);
                    ((StringBuilder)object).append(" \u00b7 ");
                    n9 = 1;
                    object3 = oh.b.a(l9, n9);
                    ((StringBuilder)object).append((String)object3);
                    object = ((StringBuilder)object).toString();
                    ((TextView)object2).setText((CharSequence)object);
                }
            }
        }
    }

    public void x0() {
        super.x0();
        boolean bl = this.G0();
        if (bl) {
            this.F0();
        }
    }
}

