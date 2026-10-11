/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.viewmodel;

import android.content.Context;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.home.bean.HomePreferencesConfig;
import com.transsion.home.bean.HomePreferencesShowStyle;
import com.transsion.home.bean.HomePreferencesState;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.repository.HomePreferencesRepository;
import com.transsion.home.viewmodel.HomePreferencesViewModel$a;
import com.transsion.home.viewmodel.HomePreferencesViewModel$loadHomePreferencesConfig$1;
import com.transsion.home.viewmodel.HomePreferencesViewModel$markChosen$1;
import com.transsion.home.viewmodel.HomePreferencesViewModel$markClosed$1;
import com.transsion.home.viewmodel.HomePreferencesViewModel$markShown$1;
import com.transsion.home.viewmodel.HomePreferencesViewModel$submitPreferencesInternal$1;
import com.transsion.moviedetailapi.bean.PostItemType;
import el.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lg.a$a;
import ol.b;
import zg.c;

public final class HomePreferencesViewModel
extends t0 {
    public static final HomePreferencesViewModel$a q;
    public static final int r;
    private final Lazy a;
    private final Lazy b;
    private final Lazy c;
    private final Lazy d;
    private final Lazy e;
    private final Lazy f;
    private final Lazy g;
    private HomePreferencesState h;
    private final Map i;
    private final Set j;
    private final Set k;
    private final Set l;
    private final Set m;
    private final Map n;
    private final Map o;
    private boolean p;

    static {
        HomePreferencesViewModel$a homePreferencesViewModel$a;
        q = homePreferencesViewModel$a = new HomePreferencesViewModel$a(null);
        r = 8;
    }

    public HomePreferencesViewModel() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap = LazyKt.b((Function0)((Object)linkedHashMap));
        this.a = linkedHashMap;
        linkedHashMap = new LinkedHashMap(this);
        linkedHashMap = LazyKt.b((Function0)((Object)linkedHashMap));
        this.b = linkedHashMap;
        linkedHashMap = new LinkedHashMap();
        linkedHashMap = LazyKt.b((Function0)((Object)linkedHashMap));
        this.c = linkedHashMap;
        linkedHashMap = new LinkedHashMap();
        linkedHashMap = LazyKt.b((Function0)((Object)linkedHashMap));
        this.d = linkedHashMap;
        linkedHashMap = new LinkedHashMap();
        linkedHashMap = LazyKt.b((Function0)((Object)linkedHashMap));
        this.e = linkedHashMap;
        linkedHashMap = new LinkedHashMap();
        linkedHashMap = LazyKt.b((Function0)((Object)linkedHashMap));
        this.f = linkedHashMap;
        linkedHashMap = new LinkedHashMap();
        linkedHashMap = LazyKt.b((Function0)((Object)linkedHashMap));
        this.g = linkedHashMap;
        linkedHashMap = new LinkedHashMap();
        this.i = linkedHashMap;
        this.j = linkedHashMap;
        super();
        this.k = linkedHashMap;
        super();
        this.l = linkedHashMap;
        super();
        this.m = linkedHashMap;
        this.n = linkedHashMap = new LinkedHashMap();
        this.o = linkedHashMap = new LinkedHashMap();
    }

    private static final b0 F() {
        b0 b02 = new b0();
        return b02;
    }

    private static final b0 G() {
        b0 b02 = new b0();
        return b02;
    }

    private static final b0 H() {
        b0 b02 = new b0();
        return b02;
    }

    private static final HomePreferencesRepository I(HomePreferencesViewModel object) {
        Object object2 = Utils.a();
        Object object3 = AppDatabase.p;
        Intrinsics.e(object2);
        object2 = ((AppDatabase$g1)object3).b((Context)object2);
        object = ((HomePreferencesViewModel)object).r();
        object3 = new HomePreferencesRepository((b)object, (AppDatabase)object2);
        return object3;
    }

    private final void K(HomePreferencesConfig homePreferencesConfig, List list2, String string2, boolean bl) {
        HomePreferencesViewModel$submitPreferencesInternal$1 homePreferencesViewModel$submitPreferencesInternal$1;
        boolean bl2;
        Object object;
        boolean bl3;
        HomePreferencesViewModel homePreferencesViewModel = this;
        String string3 = string2;
        String string4 = homePreferencesConfig.getLabelId();
        Object object2 = list2;
        object2 = list2;
        Object object3 = new ArrayList();
        object2 = object2.iterator();
        while (bl3 = object2.hasNext()) {
            object = object2.next();
            Object object4 = object;
            object4 = (String)object;
            bl2 = StringsKt.q0(object4);
            if (bl2) continue;
            object3.add(object);
        }
        object2 = CollectionsKt.c0(object3);
        object = CollectionsKt.H0((Iterable)object2);
        int n8 = object.isEmpty();
        object3 = ", scene=";
        if (n8 != 0) {
            a$a a$a = lg.a.a;
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("submitPreferences skip: empty selection, labelId=");
            ((StringBuilder)object2).append(string4);
            ((StringBuilder)object2).append((String)object3);
            ((StringBuilder)object2).append(string3);
            String string5 = ((StringBuilder)object2).toString();
            a$a.f(a$a, "HomePreferencesViewModel", string5, false, 4, null);
            return;
        }
        long l8 = System.currentTimeMillis();
        object2 = (List)homePreferencesViewModel.n.get(string4);
        Object object5 = (Long)homePreferencesViewModel.o.get(string4);
        long l9 = object5 != null ? (Long)object5 : 0L;
        if (!bl) {
            long l10;
            long l11;
            int n9;
            int n10;
            if (object2 != null && (n10 = object2.size()) == (n9 = object.size())) {
                object2 = CollectionsKt.W0((Iterable)object2);
                object5 = object;
                object5 = CollectionsKt.W0((Iterable)object);
                n8 = Intrinsics.c(object2, object5) ? 1 : 0;
                if (n8 != 0) {
                    a$a a$a = lg.a.a;
                    object2 = new StringBuilder();
                    ((StringBuilder)object2).append("submitPreferences skip: same as last, labelId=");
                    ((StringBuilder)object2).append(string4);
                    ((StringBuilder)object2).append((String)object3);
                    ((StringBuilder)object2).append(string3);
                    String string6 = ((StringBuilder)object2).toString();
                    a$a.f(a$a, "HomePreferencesViewModel", string6, false, 4, null);
                    return;
                }
            }
            if ((n8 = (l11 = (l9 = l8 - l9) - (l10 = 5000L)) == 0L ? 0 : (l11 < 0L ? -1 : 1)) < 0) {
                a$a a$a = lg.a.a;
                object2 = new StringBuilder();
                ((StringBuilder)object2).append("submitPreferences skip: interval < ");
                ((StringBuilder)object2).append(l10);
                ((StringBuilder)object2).append("ms, labelId=");
                ((StringBuilder)object2).append(string4);
                ((StringBuilder)object2).append((String)object3);
                ((StringBuilder)object2).append(string3);
                String string7 = ((StringBuilder)object2).toString();
                a$a.f(a$a, "HomePreferencesViewModel", string7, false, 4, null);
                return;
            }
        }
        homePreferencesViewModel.n.put(string4, object);
        object2 = l8;
        homePreferencesViewModel.o.put(string4, object2);
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        object2 = homePreferencesViewModel$submitPreferencesInternal$1;
        object3 = this;
        bl2 = bl;
        string3 = string2;
        homePreferencesViewModel$submitPreferencesInternal$1 = new HomePreferencesViewModel$submitPreferencesInternal$1(this, string4, (List)object, bl, homePreferencesConfig, string2, null);
        kotlinx.coroutines.i.d(n02, i02, null, homePreferencesViewModel$submitPreferencesInternal$1, 2, null);
    }

    private final void N(HomePreferencesState object) {
        Object object2;
        block3: {
            boolean bl = this.p;
            if (bl) {
                return;
            }
            object = ((Iterable)((HomePreferencesState)object).getEnterPopConfigs()).iterator();
            while (bl = object.hasNext()) {
                boolean bl2;
                object2 = object.next();
                Object object3 = object2;
                Set set = this.k;
                object3 = (HomePreferencesConfig)object2;
                String string2 = ((HomePreferencesConfig)object3).getLabelId();
                boolean bl3 = set.contains(string2);
                if (bl3 || (bl3 = (set = this.l).contains(string2 = ((HomePreferencesConfig)object3).getLabelId())) || (bl2 = (set = this.m).contains(object3 = ((HomePreferencesConfig)object3).getLabelId()))) continue;
                break block3;
            }
            bl = false;
            object2 = null;
        }
        object2 = (HomePreferencesConfig)object2;
        if (object2 == null) {
            return;
        }
        this.p = true;
        this.s().n(object2);
    }

    private final void O(String object) {
        Object object2;
        Object object3;
        boolean bl;
        Object object4;
        block6: {
            boolean bl2;
            boolean bl3;
            Object object5;
            boolean bl4;
            object4 = this.j;
            bl = object4.contains(object);
            if (bl) {
                return;
            }
            object4 = this.h;
            if (object4 == null) {
                return;
            }
            object4 = ((HomePreferencesState)object4).getAllConfigs();
            object3 = new ArrayList();
            object4 = object4.iterator();
            while (bl4 = object4.hasNext()) {
                boolean bl5;
                object5 = object2 = object4.next();
                object5 = ((HomePreferencesConfig)object2).getTabCode();
                bl3 = StringsKt.H(object5, (String)object, bl5 = true);
                if (!bl3) continue;
                object3.add(object2);
            }
            object4 = object3.iterator();
            while (bl2 = object4.hasNext()) {
                String string2;
                object2 = object3 = object4.next();
                object2 = (HomePreferencesConfig)object3;
                object5 = ((HomePreferencesConfig)object2).getShowStyle();
                bl3 = Intrinsics.c(object5, string2 = HomePreferencesShowStyle.POPUP.getValue());
                if (!bl3 || (bl3 = (object5 = this.k).contains(string2 = ((HomePreferencesConfig)object2).getLabelId())) || (bl3 = (object5 = this.l).contains(string2 = ((HomePreferencesConfig)object2).getLabelId())) || (bl4 = (object5 = this.m).contains(object2 = ((HomePreferencesConfig)object2).getLabelId()))) continue;
                break block6;
            }
            bl2 = false;
            object3 = null;
        }
        object3 = (HomePreferencesConfig)object3;
        if (object3 == null) {
            return;
        }
        object4 = ((HomePreferencesConfig)object3).getShowStyle();
        bl = Intrinsics.c(object4, object2 = HomePreferencesShowStyle.POPUP.getValue());
        if (!bl) {
            return;
        }
        this.j.add(object);
        object4 = this.v();
        object = TuplesKt.a(object, object3);
        ((b0)object4).n(object);
    }

    public static /* synthetic */ b b() {
        return HomePreferencesViewModel.n();
    }

    public static /* synthetic */ HomePreferencesRepository c(HomePreferencesViewModel homePreferencesViewModel) {
        return HomePreferencesViewModel.I(homePreferencesViewModel);
    }

    public static /* synthetic */ b0 d() {
        return HomePreferencesViewModel.z();
    }

    public static /* synthetic */ b0 e() {
        return HomePreferencesViewModel.G();
    }

    public static /* synthetic */ b0 f() {
        return HomePreferencesViewModel.H();
    }

    public static /* synthetic */ b0 g() {
        return HomePreferencesViewModel.q();
    }

    public static /* synthetic */ b0 h() {
        return HomePreferencesViewModel.F();
    }

    public static final /* synthetic */ void i(HomePreferencesViewModel homePreferencesViewModel, String string2) {
        homePreferencesViewModel.p(string2);
    }

    public static final /* synthetic */ Map j(HomePreferencesViewModel homePreferencesViewModel) {
        return homePreferencesViewModel.i;
    }

    public static final /* synthetic */ HomePreferencesRepository k(HomePreferencesViewModel homePreferencesViewModel) {
        return homePreferencesViewModel.y();
    }

    public static final /* synthetic */ void l(HomePreferencesViewModel homePreferencesViewModel, HomePreferencesState homePreferencesState) {
        homePreferencesViewModel.h = homePreferencesState;
    }

    public static final /* synthetic */ void m(HomePreferencesViewModel homePreferencesViewModel, HomePreferencesState homePreferencesState) {
        homePreferencesViewModel.N(homePreferencesState);
    }

    private static final b n() {
        return (b)zg.c.e.a().h(b.class);
    }

    private final List o(String string2, List list2, HomePreferencesState homePreferencesState) {
        int n8;
        int n9;
        CharSequence charSequence;
        Object object;
        Object object2;
        Object object3;
        boolean bl;
        boolean bl2;
        HomePreferencesViewModel homePreferencesViewModel = this;
        String string3 = string2;
        Object object4 = homePreferencesState.getAllConfigs();
        ArrayList<Object> arrayList = new ArrayList<Object>();
        object4 = object4.iterator();
        while (true) {
            bl2 = object4.hasNext();
            bl = true;
            if (!bl2) break;
            object2 = object3 = object4.next();
            object2 = ((HomePreferencesConfig)object3).getTabCode();
            bl = StringsKt.H(object2, string3, bl);
            if (!bl) continue;
            arrayList.add(object3);
        }
        object4 = new ArrayList();
        arrayList = arrayList.iterator();
        while (bl2 = arrayList.hasNext()) {
            object2 = object3 = arrayList.next();
            object2 = (HomePreferencesConfig)object3;
            object = ((HomePreferencesConfig)object2).getShowStyle();
            n9 = Intrinsics.c(object, charSequence = HomePreferencesShowStyle.OPT_INSERT.getValue());
            if (n9 == 0 || (n9 = (object = homePreferencesViewModel.k).contains(charSequence = ((HomePreferencesConfig)object2).getLabelId())) != 0 || (n9 = (int)((object = homePreferencesViewModel.l).contains(charSequence = ((HomePreferencesConfig)object2).getLabelId()) ? 1 : 0)) != 0 || (n8 = (int)((object = homePreferencesViewModel.m).contains(object2 = ((HomePreferencesConfig)object2).getLabelId()) ? 1 : 0)) != 0) continue;
            object4.add(object3);
        }
        boolean bl3 = object4.isEmpty();
        if (bl3) {
            return CollectionsKt.l();
        }
        arrayList = new ArrayList<Object>();
        object4 = object4.iterator();
        while (bl2 = object4.hasNext()) {
            String string4;
            String string5;
            Object object5;
            boolean bl4;
            block12: {
                boolean bl5;
                block11: {
                    object3 = (HomePreferencesConfig)object4.next();
                    object2 = ((HomePreferencesConfig)object3).getPos();
                    n8 = object2 != null ? (Integer)object2 : -1;
                    object2 = n8;
                    n9 = ((Number)object2).intValue();
                    charSequence = null;
                    if (n9 < 0) {
                        n8 = 0;
                        object2 = null;
                    }
                    n8 = object2 != null ? ((Integer)object2).intValue() : list2.size();
                    n9 = list2.size();
                    bl4 = false;
                    n8 = RangesKt.m(n8, 0, n9);
                    object = list2;
                    object = list2;
                    bl5 = object instanceof Collection;
                    if (!bl5) break block11;
                    object5 = object;
                    object5 = (Collection)object;
                    bl5 = object5.isEmpty();
                    if (bl5) break block12;
                }
                object = ((Iterable)object).iterator();
                while (bl5 = object.hasNext()) {
                    object5 = (OperateItem)object.next();
                    string5 = ((OperateItem)object5).getType();
                    boolean bl6 = Intrinsics.c(string5, string4 = PostItemType.PREFERENCES.getValue());
                    if (!bl6) continue;
                    if ((object5 = ((OperateItem)object5).getHomePreferencesConfig()) != null) {
                        object5 = ((HomePreferencesConfig)object5).getLabelId();
                    } else {
                        bl5 = false;
                        object5 = null;
                    }
                    if (!(bl5 = Intrinsics.c(object5, string5 = ((HomePreferencesConfig)object3).getLabelId()))) continue;
                    bl4 = bl;
                    break;
                }
            }
            object5 = lg.a.a;
            object = ((HomePreferencesConfig)object3).getPos();
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append("\u8fd0\u8425\u4f4d\u63d2\u5165 \u6709\u914d\u7f6e, tabCode:");
            ((StringBuilder)charSequence).append(string3);
            ((StringBuilder)charSequence).append(", pos:");
            ((StringBuilder)charSequence).append(object);
            object = "\uff0c alreadyExists\uff1a";
            ((StringBuilder)charSequence).append((String)object);
            ((StringBuilder)charSequence).append(bl4);
            string4 = ((StringBuilder)charSequence).toString();
            int n10 = 4;
            string5 = "HomePreferencesViewModel";
            a$a.f((a$a)object5, string5, string4, false, n10, null);
            if (bl4) continue;
            object = new a(n8, (HomePreferencesConfig)object3);
            arrayList.add(object);
        }
        return arrayList;
    }

    private final void p(String object) {
        Object object2 = (List)this.i.get(object);
        if (object2 == null) {
            return;
        }
        Object object3 = this.h;
        if (object3 == null) {
            object2 = this.u();
            object3 = CollectionsKt.l();
            object = TuplesKt.a(object, object3);
            ((b0)object2).n(object);
            return;
        }
        object2 = this.o((String)object, (List)object2, (HomePreferencesState)object3);
        object3 = lg.a.a;
        int n8 = object2.size();
        CharSequence charSequence = new StringBuilder();
        charSequence.append("computeInsertForTab, tabCode:");
        charSequence.append((String)object);
        charSequence.append(", size:");
        charSequence.append(n8);
        charSequence = charSequence.toString();
        a$a.f((a$a)object3, "HomePreferencesViewModel", (String)charSequence, false, 4, null);
        object3 = this.u();
        object = TuplesKt.a(object, object2);
        ((b0)object3).n(object);
    }

    private static final b0 q() {
        b0 b02 = new b0();
        return b02;
    }

    private final b r() {
        return (b)this.a.getValue();
    }

    private final HomePreferencesRepository y() {
        return (HomePreferencesRepository)this.b.getValue();
    }

    private static final b0 z() {
        b0 b02 = new b0();
        return b02;
    }

    public final void A() {
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        HomePreferencesViewModel$loadHomePreferencesConfig$1 homePreferencesViewModel$loadHomePreferencesConfig$1 = new HomePreferencesViewModel$loadHomePreferencesConfig$1(this, null);
        kotlinx.coroutines.i.d(n02, i02, null, homePreferencesViewModel$loadHomePreferencesConfig$1, 2, null);
    }

    public final void B(HomePreferencesConfig homePreferencesConfig) {
        Intrinsics.h(homePreferencesConfig, "config");
        Set set = this.m;
        String string2 = homePreferencesConfig.getLabelId();
        set.add(string2);
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        HomePreferencesViewModel$markChosen$1 homePreferencesViewModel$markChosen$1 = new HomePreferencesViewModel$markChosen$1(this, homePreferencesConfig, null);
        kotlinx.coroutines.i.d(n02, i02, null, homePreferencesViewModel$markChosen$1, 2, null);
    }

    public final void C(HomePreferencesConfig homePreferencesConfig) {
        Intrinsics.h(homePreferencesConfig, "config");
        Set set = this.l;
        String string2 = homePreferencesConfig.getLabelId();
        set.add(string2);
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        HomePreferencesViewModel$markClosed$1 homePreferencesViewModel$markClosed$1 = new HomePreferencesViewModel$markClosed$1(this, homePreferencesConfig, null);
        kotlinx.coroutines.i.d(n02, i02, null, homePreferencesViewModel$markClosed$1, 2, null);
    }

    public final void D(HomePreferencesConfig object) {
        Intrinsics.h(object, "config");
        String string2 = ((HomePreferencesConfig)object).getLabelId();
        Set set = this.k;
        boolean bl = set.contains(string2);
        if (bl) {
            a$a a$a = lg.a.a;
            object = new StringBuilder();
            ((StringBuilder)object).append("markShown skip, already marked, labelId=");
            ((StringBuilder)object).append(string2);
            String string3 = ((StringBuilder)object).toString();
            a$a.f(a$a, "HomePreferencesViewModel", string3, false, 4, null);
            return;
        }
        this.k.add(string2);
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        HomePreferencesViewModel$markShown$1 homePreferencesViewModel$markShown$1 = new HomePreferencesViewModel$markShown$1(this, (HomePreferencesConfig)object, null);
        kotlinx.coroutines.i.d(n02, i02, null, homePreferencesViewModel$markShown$1, 2, null);
    }

    public final void E(String string2, List list2) {
        Intrinsics.h(string2, "tabCode");
        Intrinsics.h(list2, "list");
        this.i.put(string2, list2);
        this.p(string2);
    }

    public final void J(String string2) {
        Intrinsics.h(string2, "tabCode");
        this.O(string2);
    }

    public final void L(HomePreferencesConfig homePreferencesConfig, List list2) {
        Intrinsics.h(homePreferencesConfig, "config");
        Intrinsics.h(list2, "selectOptions");
        this.K(homePreferencesConfig, list2, "popup_confirm", true);
    }

    public final void M(HomePreferencesConfig homePreferencesConfig, List list2, String string2) {
        Intrinsics.h(homePreferencesConfig, "config");
        Intrinsics.h(list2, "selectOptions");
        Intrinsics.h(string2, "scene");
        this.K(homePreferencesConfig, list2, string2, false);
    }

    public final b0 s() {
        return (b0)this.g.getValue();
    }

    public final List t(String string2, List list2) {
        Intrinsics.h(string2, "tabCode");
        Intrinsics.h(list2, "list");
        HomePreferencesState homePreferencesState = this.h;
        if (homePreferencesState == null) {
            return CollectionsKt.l();
        }
        return this.o(string2, list2, homePreferencesState);
    }

    public final b0 u() {
        return (b0)this.d.getValue();
    }

    public final b0 v() {
        return (b0)this.e.getValue();
    }

    public final b0 w() {
        return (b0)this.c.getValue();
    }

    public final b0 x() {
        return (b0)this.f.getValue();
    }
}

