package com.transsion.home.viewmodel;

import android.app.Application;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.Utils;
import com.cloud.config.utils.XLogUtil;
import com.cloud.tmc.kernel.framework.FrameworkConstants;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.home.bean.HomePreferencesConfig;
import com.transsion.home.bean.HomePreferencesShowStyle;
import com.transsion.home.bean.HomePreferencesState;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.repository.HomePreferencesRepository;
import com.transsion.moviedetailapi.bean.PostItemType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import ol.b;
import zg.c;

/* compiled from: source */
public final class HomePreferencesViewModel extends t0 {

    /* renamed from: q  reason: collision with root package name */
    public static final a f54874q = new a((DefaultConstructorMarker) null);

    /* renamed from: r  reason: collision with root package name */
    public static final int f54875r = 8;

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f54876a = LazyKt.b(new c());

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f54877b = LazyKt.b(new d(this));

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f54878c = LazyKt.b(new e());

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f54879d = LazyKt.b(new f());

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f54880e = LazyKt.b(new g());

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f54881f = LazyKt.b(new h());

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f54882g = LazyKt.b(new i());
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public HomePreferencesState f54883h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public final Map f54884i = new LinkedHashMap();

    /* renamed from: j  reason: collision with root package name */
    private final Set f54885j = new LinkedHashSet();

    /* renamed from: k  reason: collision with root package name */
    private final Set f54886k = new LinkedHashSet();

    /* renamed from: l  reason: collision with root package name */
    private final Set f54887l = new LinkedHashSet();

    /* renamed from: m  reason: collision with root package name */
    private final Set f54888m = new LinkedHashSet();

    /* renamed from: n  reason: collision with root package name */
    private final Map f54889n = new LinkedHashMap();

    /* renamed from: o  reason: collision with root package name */
    private final Map f54890o = new LinkedHashMap();

    /* renamed from: p  reason: collision with root package name */
    private boolean f54891p;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public static final b0 F() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final b0 G() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final b0 H() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final HomePreferencesRepository I(HomePreferencesViewModel homePreferencesViewModel) {
        Application a11 = Utils.a();
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Intrinsics.e(a11);
        return new HomePreferencesRepository(homePreferencesViewModel.r(), g1Var.b(a11));
    }

    private final void K(HomePreferencesConfig homePreferencesConfig, List list, String str, boolean z10) {
        long j11;
        String str2 = str;
        String labelId = homePreferencesConfig.getLabelId();
        ArrayList arrayList = new ArrayList();
        for (Object next : list) {
            if (!StringsKt.q0((String) next)) {
                arrayList.add(next);
            }
        }
        List H0 = CollectionsKt.H0(CollectionsKt.c0(arrayList));
        if (H0.isEmpty()) {
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, "HomePreferencesViewModel", "submitPreferences skip: empty selection, labelId=" + labelId + ", scene=" + str2, false, 4, (Object) null);
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        List list2 = (List) this.f54889n.get(labelId);
        Long l11 = (Long) this.f54890o.get(labelId);
        if (l11 != null) {
            j11 = l11.longValue();
        } else {
            j11 = 0;
        }
        if (!z10) {
            if (list2 != null && list2.size() == H0.size() && Intrinsics.c(CollectionsKt.W0(list2), CollectionsKt.W0(H0))) {
                a.C0299a aVar2 = lg.a.f27369a;
                a.C0299a.f(aVar2, "HomePreferencesViewModel", "submitPreferences skip: same as last, labelId=" + labelId + ", scene=" + str2, false, 4, (Object) null);
                return;
            } else if (currentTimeMillis - j11 < 5000) {
                a.C0299a aVar3 = lg.a.f27369a;
                a.C0299a.f(aVar3, "HomePreferencesViewModel", "submitPreferences skip: interval < " + 5000 + "ms, labelId=" + labelId + ", scene=" + str2, false, 4, (Object) null);
                return;
            }
        }
        this.f54889n.put(labelId, H0);
        this.f54890o.put(labelId, Long.valueOf(currentTimeMillis));
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new HomePreferencesViewModel$submitPreferencesInternal$1(this, labelId, H0, z10, homePreferencesConfig, str, (Continuation<? super HomePreferencesViewModel$submitPreferencesInternal$1>) null), 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void N(HomePreferencesState homePreferencesState) {
        Object obj;
        if (!this.f54891p) {
            Iterator it = homePreferencesState.getEnterPopConfigs().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                HomePreferencesConfig homePreferencesConfig = (HomePreferencesConfig) obj;
                if (!this.f54886k.contains(homePreferencesConfig.getLabelId()) && !this.f54887l.contains(homePreferencesConfig.getLabelId()) && !this.f54888m.contains(homePreferencesConfig.getLabelId())) {
                    break;
                }
            }
            HomePreferencesConfig homePreferencesConfig2 = (HomePreferencesConfig) obj;
            if (homePreferencesConfig2 != null) {
                this.f54891p = true;
                s().n(homePreferencesConfig2);
            }
        }
    }

    private final void O(String str) {
        HomePreferencesState homePreferencesState;
        Object obj;
        if (!this.f54885j.contains(str) && (homePreferencesState = this.f54883h) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object next : homePreferencesState.getAllConfigs()) {
                if (StringsKt.H(((HomePreferencesConfig) next).getTabCode(), str, true)) {
                    arrayList.add(next);
                }
            }
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                HomePreferencesConfig homePreferencesConfig = (HomePreferencesConfig) obj;
                if (Intrinsics.c(homePreferencesConfig.getShowStyle(), HomePreferencesShowStyle.POPUP.getValue()) && !this.f54886k.contains(homePreferencesConfig.getLabelId()) && !this.f54887l.contains(homePreferencesConfig.getLabelId()) && !this.f54888m.contains(homePreferencesConfig.getLabelId())) {
                    break;
                }
            }
            HomePreferencesConfig homePreferencesConfig2 = (HomePreferencesConfig) obj;
            if (homePreferencesConfig2 != null && Intrinsics.c(homePreferencesConfig2.getShowStyle(), HomePreferencesShowStyle.POPUP.getValue())) {
                this.f54885j.add(str);
                v().n(TuplesKt.a(str, homePreferencesConfig2));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final b n() {
        return (b) c.f2522e.a().h(b.class);
    }

    private final List o(String str, List list, HomePreferencesState homePreferencesState) {
        int i11;
        int i12;
        String str2;
        String str3 = str;
        ArrayList arrayList = new ArrayList();
        for (Object next : homePreferencesState.getAllConfigs()) {
            if (StringsKt.H(((HomePreferencesConfig) next).getTabCode(), str3, true)) {
                arrayList.add(next);
            }
        }
        ArrayList<HomePreferencesConfig> arrayList2 = new ArrayList<>();
        for (Object next2 : arrayList) {
            HomePreferencesConfig homePreferencesConfig = (HomePreferencesConfig) next2;
            if (Intrinsics.c(homePreferencesConfig.getShowStyle(), HomePreferencesShowStyle.OPT_INSERT.getValue()) && !this.f54886k.contains(homePreferencesConfig.getLabelId()) && !this.f54887l.contains(homePreferencesConfig.getLabelId()) && !this.f54888m.contains(homePreferencesConfig.getLabelId())) {
                arrayList2.add(next2);
            }
        }
        if (arrayList2.isEmpty()) {
            return CollectionsKt.l();
        }
        ArrayList arrayList3 = new ArrayList();
        for (HomePreferencesConfig homePreferencesConfig2 : arrayList2) {
            Integer pos = homePreferencesConfig2.getPos();
            if (pos != null) {
                i11 = pos.intValue();
            } else {
                i11 = -1;
            }
            Integer valueOf = Integer.valueOf(i11);
            if (valueOf.intValue() < 0) {
                valueOf = null;
            }
            if (valueOf != null) {
                i12 = valueOf.intValue();
            } else {
                i12 = list.size();
            }
            boolean z10 = false;
            int m11 = RangesKt.m(i12, 0, list.size());
            Iterable iterable = list;
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator it = iterable.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    OperateItem operateItem = (OperateItem) it.next();
                    if (Intrinsics.c(operateItem.getType(), PostItemType.PREFERENCES.getValue())) {
                        HomePreferencesConfig homePreferencesConfig3 = operateItem.getHomePreferencesConfig();
                        if (homePreferencesConfig3 != null) {
                            str2 = homePreferencesConfig3.getLabelId();
                        } else {
                            str2 = null;
                        }
                        if (Intrinsics.c(str2, homePreferencesConfig2.getLabelId())) {
                            z10 = true;
                            break;
                        }
                    }
                }
            }
            a.C0299a.f(lg.a.f27369a, "HomePreferencesViewModel", "运营位插入 有配置, tabCode:" + str3 + ", pos:" + homePreferencesConfig2.getPos() + "， alreadyExists：" + z10, false, 4, (Object) null);
            if (!z10) {
                arrayList3.add(new el.a(m11, homePreferencesConfig2));
            }
        }
        return arrayList3;
    }

    /* access modifiers changed from: private */
    public final void p(String str) {
        List list = (List) this.f54884i.get(str);
        if (list != null) {
            HomePreferencesState homePreferencesState = this.f54883h;
            if (homePreferencesState == null) {
                u().n(TuplesKt.a(str, CollectionsKt.l()));
                return;
            }
            List o11 = o(str, list, homePreferencesState);
            a.C0299a aVar = lg.a.f27369a;
            int size = o11.size();
            a.C0299a.f(aVar, "HomePreferencesViewModel", "computeInsertForTab, tabCode:" + str + ", size:" + size, false, 4, (Object) null);
            u().n(TuplesKt.a(str, o11));
        }
    }

    /* access modifiers changed from: private */
    public static final b0 q() {
        return new b0();
    }

    private final b r() {
        return (b) this.f54876a.getValue();
    }

    /* access modifiers changed from: private */
    public final HomePreferencesRepository y() {
        return (HomePreferencesRepository) this.f54877b.getValue();
    }

    /* access modifiers changed from: private */
    public static final b0 z() {
        return new b0();
    }

    public final void A() {
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new HomePreferencesViewModel$loadHomePreferencesConfig$1(this, (Continuation<? super HomePreferencesViewModel$loadHomePreferencesConfig$1>) null), 2, (Object) null);
    }

    public final void B(HomePreferencesConfig homePreferencesConfig) {
        Intrinsics.h(homePreferencesConfig, XLogUtil.TAG);
        this.f54888m.add(homePreferencesConfig.getLabelId());
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new HomePreferencesViewModel$markChosen$1(this, homePreferencesConfig, (Continuation<? super HomePreferencesViewModel$markChosen$1>) null), 2, (Object) null);
    }

    public final void C(HomePreferencesConfig homePreferencesConfig) {
        Intrinsics.h(homePreferencesConfig, XLogUtil.TAG);
        this.f54887l.add(homePreferencesConfig.getLabelId());
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new HomePreferencesViewModel$markClosed$1(this, homePreferencesConfig, (Continuation<? super HomePreferencesViewModel$markClosed$1>) null), 2, (Object) null);
    }

    public final void D(HomePreferencesConfig homePreferencesConfig) {
        Intrinsics.h(homePreferencesConfig, XLogUtil.TAG);
        String labelId = homePreferencesConfig.getLabelId();
        if (this.f54886k.contains(labelId)) {
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, "HomePreferencesViewModel", "markShown skip, already marked, labelId=" + labelId, false, 4, (Object) null);
            return;
        }
        this.f54886k.add(labelId);
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new HomePreferencesViewModel$markShown$1(this, homePreferencesConfig, (Continuation<? super HomePreferencesViewModel$markShown$1>) null), 2, (Object) null);
    }

    public final void E(String str, List list) {
        Intrinsics.h(str, "tabCode");
        Intrinsics.h(list, "list");
        this.f54884i.put(str, list);
        p(str);
    }

    public final void J(String str) {
        Intrinsics.h(str, "tabCode");
        O(str);
    }

    public final void L(HomePreferencesConfig homePreferencesConfig, List list) {
        Intrinsics.h(homePreferencesConfig, XLogUtil.TAG);
        Intrinsics.h(list, "selectOptions");
        K(homePreferencesConfig, list, "popup_confirm", true);
    }

    public final void M(HomePreferencesConfig homePreferencesConfig, List list, String str) {
        Intrinsics.h(homePreferencesConfig, XLogUtil.TAG);
        Intrinsics.h(list, "selectOptions");
        Intrinsics.h(str, FrameworkConstants.GLOBAL_DATA_KEY_SCENE);
        K(homePreferencesConfig, list, str, false);
    }

    public final b0 s() {
        return (b0) this.f54882g.getValue();
    }

    public final List t(String str, List list) {
        Intrinsics.h(str, "tabCode");
        Intrinsics.h(list, "list");
        HomePreferencesState homePreferencesState = this.f54883h;
        if (homePreferencesState == null) {
            return CollectionsKt.l();
        }
        return o(str, list, homePreferencesState);
    }

    public final b0 u() {
        return (b0) this.f54879d.getValue();
    }

    public final b0 v() {
        return (b0) this.f54880e.getValue();
    }

    public final b0 w() {
        return (b0) this.f54878c.getValue();
    }

    public final b0 x() {
        return (b0) this.f54881f.getValue();
    }
}
