/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import com.google.gson.Gson;
import com.tencent.mmkv.MMKV;
import com.transsion.commercialization.pslink.c;
import com.transsion.home.R$string;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.SubOperateData;
import com.transsion.home.tv.TVChannelHomeViewModel$a;
import com.transsion.home.tv.TVChannelHomeViewModel$b;
import com.transsion.home.tv.TVChannelHomeViewModel$c;
import com.transsion.home.tv.TVChannelHomeViewModel$convertOperateDataToList$$inlined$sortedBy$1;
import com.transsion.home.tv.TVChannelHomeViewModel$d;
import com.transsion.home.tv.TVChannelHomeViewModel$e;
import com.transsion.home.tv.TVChannelHomeViewModel$localeChangedReceiver$1;
import com.transsion.home.tv.a;
import com.transsion.home.tv.bean.CountryItem;
import com.transsion.home.tv.bean.Pager;
import com.transsion.home.tv.bean.PendingRefreshResult;
import com.transsion.home.tv.bean.TvChannelItem;
import com.transsion.home.tv.bean.TvChannelListDataBean;
import com.transsion.home.tv.bean.TvChannelRefreshResult;
import com.transsion.moviedetailapi.bean.PostItemType;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.n;
import io.reactivex.rxjava3.core.o;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import rl.e;
import rl.h;
import sg.d;

public final class TVChannelHomeViewModel
extends b {
    public static final TVChannelHomeViewModel$a p;
    public static final int q;
    private final b0 b;
    private final b0 c;
    private final b0 d;
    private final b0 e;
    private final Lazy f;
    private final Gson g;
    private String h;
    private Pager i;
    private boolean j;
    private long k;
    private PendingRefreshResult l;
    private boolean m;
    private boolean n;
    private final TVChannelHomeViewModel$localeChangedReceiver$1 o;

    static {
        TVChannelHomeViewModel$a tVChannelHomeViewModel$a;
        p = tVChannelHomeViewModel$a = new TVChannelHomeViewModel$a(null);
        q = 8;
    }

    public TVChannelHomeViewModel(Application object) {
        boolean bl;
        Intrinsics.h(object, "app");
        super((Application)object);
        this.b = object = new b0();
        this.c = object = new b0();
        this.d = object = new b0();
        this.e = object = new b0();
        object = new a();
        this.f = object = LazyKt.b((Function0)object);
        this.g = object = new Gson();
        this.h = "";
        this.j = bl = true;
        this.o = object = new TVChannelHomeViewModel$localeChangedReceiver$1(this);
        Object object2 = ((Context)this.b()).getPackageName();
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append("_LOCALE_CHANGED_ACTION");
        object2 = ((StringBuilder)object3).toString();
        object3 = new IntentFilter((String)object2);
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 33;
        if (n8 >= n9) {
            object2 = this.b();
            n9 = 2;
            com.transsion.commercialization.pslink.c.a((Application)object2, (BroadcastReceiver)object, (IntentFilter)object3, n9);
        } else {
            object2 = this.b();
            ((Context)object2).registerReceiver((BroadcastReceiver)object, (IntentFilter)object3);
        }
    }

    private final void A(long l8, String object) {
        object = this.r().c((String)object);
        Object object2 = sg.d.a.c();
        object = ((j)object).f((n)object2);
        object2 = new TVChannelHomeViewModel$e(this, l8);
        ((j)object).subscribe((o)object2);
    }

    private static final ql.a C() {
        return (ql.a)zg.c.e.a().h(ql.a.class);
    }

    private final void D(long l8) {
        long l9 = this.k;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 != false) {
            return;
        }
        Object object = this.l;
        if (object == null) {
            return;
        }
        boolean bl = ((PendingRefreshResult)object).getChannelDone();
        if (bl && (bl = ((PendingRefreshResult)object).getOperateDone())) {
            Object object2;
            bl = false;
            TvChannelRefreshResult tvChannelRefreshResult = null;
            this.m = false;
            boolean bl2 = ((PendingRefreshResult)object).getChannelFailed();
            Boolean bl3 = null;
            if (!bl2 && (object2 = ((PendingRefreshResult)object).getChannelData()) != null) {
                object2 = ((PendingRefreshResult)object).getChannelData();
                if (object2 != null) {
                    object2 = ((TvChannelListDataBean)object2).getPager();
                } else {
                    boolean bl4 = false;
                    object2 = null;
                }
                this.i = object2;
                object2 = ((PendingRefreshResult)object).getOperateData();
                object2 = this.l((SubOperateData)object2);
                object = ((PendingRefreshResult)object).getChannelData();
                if (object == null || (object = ((TvChannelListDataBean)object).getItems()) == null) {
                    object = CollectionsKt.l();
                }
                boolean bl5 = true;
                object = this.k((List)object, bl5);
                ArrayList arrayList = new ArrayList();
                Object object3 = object2;
                object3 = (Collection)object2;
                arrayList.addAll(object3);
                object3 = object;
                object3 = (Collection)object;
                arrayList.addAll(object3);
                object3 = lg.a.a;
                int n8 = object2.size();
                l11 = object.size();
                Object object4 = this.i;
                if (object4 != null) {
                    bl3 = ((Pager)object4).getHasMore();
                }
                object4 = new StringBuilder();
                ((StringBuilder)object4).append("refresh merge success operate=");
                ((StringBuilder)object4).append(n8);
                ((StringBuilder)object4).append(" channels=");
                ((StringBuilder)object4).append((int)l11);
                ((StringBuilder)object4).append(" hasMore=");
                ((StringBuilder)object4).append(bl3);
                object = ((StringBuilder)object4).toString();
                ((a$a)object3).c("TVChannelHomeViewModel", (String)object, false);
                object = this.d;
                boolean bl6 = this.s();
                tvChannelRefreshResult = new TvChannelRefreshResult(arrayList, bl6);
                ((b0)object).q(tvChannelRefreshResult);
                return;
            }
            object = this.d;
            ((b0)object).q(null);
        }
    }

    public static /* synthetic */ ql.a c() {
        return TVChannelHomeViewModel.C();
    }

    public static final /* synthetic */ List d(TVChannelHomeViewModel tVChannelHomeViewModel, List list2, boolean bl) {
        return tVChannelHomeViewModel.k(list2, bl);
    }

    public static final /* synthetic */ Pager e(TVChannelHomeViewModel tVChannelHomeViewModel) {
        return tVChannelHomeViewModel.i;
    }

    public static final /* synthetic */ void f(TVChannelHomeViewModel tVChannelHomeViewModel, long l8, TvChannelListDataBean tvChannelListDataBean) {
        tVChannelHomeViewModel.v(l8, tvChannelListDataBean);
    }

    public static final /* synthetic */ void g(TVChannelHomeViewModel tVChannelHomeViewModel, long l8, SubOperateData subOperateData) {
        tVChannelHomeViewModel.w(l8, subOperateData);
    }

    public static final /* synthetic */ void h(TVChannelHomeViewModel tVChannelHomeViewModel, String string2) {
        tVChannelHomeViewModel.y(string2);
    }

    public static final /* synthetic */ void i(TVChannelHomeViewModel tVChannelHomeViewModel, boolean bl) {
        tVChannelHomeViewModel.n = bl;
    }

    public static final /* synthetic */ void j(TVChannelHomeViewModel tVChannelHomeViewModel, Pager pager) {
        tVChannelHomeViewModel.i = pager;
    }

    private final List k(List list2, boolean bl) {
        String string2;
        int n8;
        Object object;
        String string3;
        Object object2;
        Object object3;
        Object object4;
        boolean bl2 = list2.isEmpty();
        if (bl2) {
            return CollectionsKt.l();
        }
        ArrayList<Object> arrayList = new ArrayList<Object>();
        if (bl) {
            object4 = this.b();
            int n9 = R$string.home_tv_all_channels;
            object3 = object4 = ((Context)object4).getString(n9);
            object2 = "getString(...)";
            Intrinsics.g(object4, (String)object2);
            string3 = PostItemType.TV_CHANNEL_HEADER.getValue();
            object = object4;
            int n10 = 0x7FFFFFFC;
            n8 = 0;
            string2 = null;
            object4 = new OperateItem((String)object3, string3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, n10, null);
            arrayList.add(object4);
        }
        object4 = list2;
        object4 = list2;
        int n11 = CollectionsKt.v((Iterable)object4, 10);
        object2 = new ArrayList(n11);
        object4 = object4.iterator();
        while ((n11 = (int)(object4.hasNext() ? 1 : 0)) != 0) {
            Object object5 = object = object4.next();
            object5 = (TvChannelItem)object;
            object3 = object;
            string2 = PostItemType.TV_CHANNEL_ITEM.getValue();
            n8 = 0x3FFFFFFD;
            string3 = null;
            object = new OperateItem(null, string2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, (TvChannelItem)object5, n8, null);
            object2.add(object);
        }
        arrayList.addAll((Collection<Object>)object2);
        return arrayList;
    }

    private final List l(SubOperateData subOperateData) {
        int n8;
        Object object;
        Object object2;
        Iterable<Object> iterable;
        block8: {
            block7: {
                if (subOperateData == null || (iterable = subOperateData.getItems()) == null) break block7;
                iterable = iterable;
                object2 = new TVChannelHomeViewModel$convertOperateDataToList$$inlined$sortedBy$1();
                if ((iterable = CollectionsKt.I0(iterable, (Comparator)object2)) != null && (iterable = CollectionsKt.U0((Collection)iterable)) != null) break block8;
            }
            iterable = new Iterable<Object>();
        }
        object2 = null;
        if (subOperateData != null) {
            object = subOperateData.getTrendingTitle();
        } else {
            n8 = 0;
            object = null;
        }
        if (object != null && (n8 = object.length()) != 0) {
            object = PostItemType.FEEDS_TITLE;
            String string2 = ((PostItemType)((Object)object)).getValue();
            Object object3 = subOperateData != null ? (object = subOperateData.getTrendingTitle()) : null;
            int n9 = 0x7FFFFFFC;
            object = new OperateItem((String)object3, string2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, n9, null);
            iterable.add(object);
        }
        if (subOperateData != null) {
            object2 = subOperateData.getOps();
        }
        rl.h.c((List)iterable, (String)object2);
        return iterable;
    }

    private final ql.a r() {
        return (ql.a)this.f.getValue();
    }

    private final void v(long l8, TvChannelListDataBean tvChannelListDataBean) {
        long l9 = this.k;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 != false) {
            return;
        }
        PendingRefreshResult pendingRefreshResult = this.l;
        if (pendingRefreshResult == null) {
            return;
        }
        boolean bl = true;
        pendingRefreshResult.setChannelDone(bl);
        pendingRefreshResult.setChannelData(tvChannelListDataBean);
        if (tvChannelListDataBean != null) {
            bl = false;
        }
        pendingRefreshResult.setChannelFailed(bl);
        this.D(l8);
    }

    private final void w(long l8, SubOperateData subOperateData) {
        long l9 = this.k;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 != false) {
            return;
        }
        PendingRefreshResult pendingRefreshResult = this.l;
        if (pendingRefreshResult == null) {
            return;
        }
        pendingRefreshResult.setOperateDone(true);
        pendingRefreshResult.setOperateData(subOperateData);
        this.D(l8);
    }

    private final void y(String string2) {
        PendingRefreshResult pendingRefreshResult;
        long l8;
        boolean bl = this.m;
        if (bl) {
            return;
        }
        this.m = bl = true;
        this.h = string2;
        this.i = null;
        this.j = bl;
        this.k = l8 = this.k + 1L;
        this.l = pendingRefreshResult = new PendingRefreshResult(string2, false, false, false, null, null, 62, null);
        this.A(l8, string2);
        this.z(l8, string2);
    }

    private final void z(long l8, String object) {
        object = this.r().d("1", 10, (String)object);
        Object object2 = sg.d.a.c();
        object = ((j)object).f((n)object2);
        object2 = new TVChannelHomeViewModel$d(this, l8);
        ((j)object).subscribe((o)object2);
    }

    public final void B(CountryItem object) {
        Intrinsics.h(object, "country");
        this.b.q(object);
        MMKV mMKV = rl.e.a.b();
        String string2 = this.g.toJson(object);
        String string3 = "default_tv_country";
        mMKV.putString(string3, string2);
        object = ((CountryItem)object).getCountryCode();
        if (object != null) {
            this.y((String)object);
        }
    }

    public final b0 m() {
        return this.c;
    }

    public final String n() {
        Object object = this.l;
        object = object != null && (object = ((PendingRefreshResult)object).getChannelData()) != null && (object = ((TvChannelListDataBean)object).getItems()) != null && (object = (TvChannelItem)CollectionsKt.k0((List)object)) != null ? ((TvChannelItem)object).getChannelId() : null;
        return object;
    }

    public final b0 o() {
        return this.e;
    }

    protected void onCleared() {
        super.onCleared();
        Application application = this.b();
        TVChannelHomeViewModel$localeChangedReceiver$1 tVChannelHomeViewModel$localeChangedReceiver$1 = this.o;
        ((Context)application).unregisterReceiver(tVChannelHomeViewModel$localeChangedReceiver$1);
    }

    public final b0 p() {
        return this.d;
    }

    public final b0 q() {
        return this.b;
    }

    public final boolean s() {
        boolean bl;
        Object object = this.i;
        if (object != null) {
            object = ((Pager)object).getHasMore();
            Boolean bl2 = Boolean.TRUE;
            bl = Intrinsics.c(object, bl2);
        } else {
            bl = false;
            object = null;
        }
        return bl;
    }

    public final void t() {
        boolean bl;
        Object object;
        Object object2;
        block16: {
            int n8;
            object2 = "TVChannelHomeViewModel";
            object = rl.e.a.b();
            Object object3 = "";
            if ((object = ((MMKV)object).getString("default_tv_country", (String)object3)) != null && (n8 = object.length()) != 0) {
                n8 = 0;
                object3 = null;
            } else {
                n8 = 1;
            }
            bl = n8 ^ 1;
            if (n8 == 0) {
                object3 = this.g;
                Object object4 = CountryItem.class;
                object = ((Gson)object3).fromJson((String)object, (Class)object4);
                object = (CountryItem)object;
                if (object == null) break block16;
                object3 = this.b;
                ((b0)object3).q(object);
                object3 = lg.a.a;
                object4 = ((CountryItem)object).getCountryName();
                CharSequence charSequence = new StringBuilder();
                String string2 = "loadCountryList use cache country=";
                ((StringBuilder)charSequence).append(string2);
                ((StringBuilder)charSequence).append((String)object4);
                object4 = ((StringBuilder)charSequence).toString();
                ((a$a)object3).c((String)object2, (String)object4, false);
                object = ((CountryItem)object).getCountryCode();
                if (object == null) break block16;
                try {
                    this.y((String)object);
                }
                catch (Exception exception) {
                    object3 = lg.a.a;
                    object = exception.getMessage();
                    object4 = new StringBuilder();
                    charSequence = "restore country from cache failed: ";
                    ((StringBuilder)object4).append((String)charSequence);
                    ((StringBuilder)object4).append((String)object);
                    object = ((StringBuilder)object4).toString();
                    ((a$a)object3).i((String)object2, (String)object, false);
                }
            }
        }
        object2 = this.r().a();
        object = sg.d.a.c();
        object2 = ((j)object2).f((n)object);
        object = new TVChannelHomeViewModel$b(this, bl);
        ((j)object2).subscribe((o)object);
    }

    public final void u() {
        boolean bl = this.m;
        if (!bl && !(bl = this.n)) {
            int n8;
            Object object = this.i;
            if (object != null) {
                object = ((Pager)object).getNextPage();
            } else {
                bl = false;
                object = null;
            }
            Object object2 = null;
            if (object != null && (n8 = object.length()) != 0) {
                this.n = true;
                this.j = false;
                object2 = this.r();
                String string2 = this.h;
                object2 = object2.d((String)object, 10, string2);
                Object object3 = sg.d.a.c();
                object2 = ((j)object2).f((n)object3);
                object3 = new TVChannelHomeViewModel$c(this, (String)object);
                ((j)object2).subscribe((o)object3);
                return;
            }
            object = lg.a.a;
            String string3 = "TVChannelHomeViewModel";
            String string4 = "loadMoreChannels: nextPage is null, ignore";
            ((a$a)object).x(string3, string4, false);
        }
    }

    public final void x() {
        String string2 = this.h;
        int n8 = string2.length();
        if (n8 == 0 || (n8 = (int)(this.m ? 1 : 0)) != 0) {
            return;
        }
        string2 = this.h;
        this.y(string2);
    }
}

