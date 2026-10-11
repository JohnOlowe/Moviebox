/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.viewmodel;

import android.app.Application;
import android.net.Uri;
import android.os.Bundle;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.o;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.helper.a;
import com.transsion.baselib.report.h;
import com.transsion.home.bean.RoomEntranceResponse;
import com.transsion.home.bean.TrendingRequestEntity;
import com.transsion.home.enum.HomeTabId;
import com.transsion.home.viewmodel.TrendingViewModel$a;
import com.transsion.home.viewmodel.TrendingViewModel$fetchGroupInfo$1;
import com.transsion.home.viewmodel.TrendingViewModel$getTrendingList$1;
import com.transsion.home.viewmodel.v;
import com.transsion.home.viewmodel.w;
import com.transsion.home.viewmodel.x;
import com.transsion.home.viewmodel.y;
import com.transsion.moviedetailapi.AbsSubjectListViewModel;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.enum.PostListSource;
import java.util.HashMap;
import java.util.Queue;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lg.a$a;
import ol.e;
import wj.b;
import zg.c;

public final class TrendingViewModel
extends AbsSubjectListViewModel {
    public static final TrendingViewModel$a p;
    public static final int q;
    private final Lazy k;
    private final Lazy l;
    private final Lazy m;
    private int n;
    private final e o;

    static {
        TrendingViewModel$a trendingViewModel$a;
        p = trendingViewModel$a = new TrendingViewModel$a(null);
        q = 8;
    }

    public TrendingViewModel(Application object) {
        Intrinsics.h(object, "application");
        super((Application)object);
        object = new v();
        this.k = object = LazyKt.b((Function0)object);
        object = new w();
        this.l = object = LazyKt.b((Function0)object);
        object = new x();
        this.m = object = LazyKt.b((Function0)object);
        this.n = 12;
        this.o = object = (e)c.e.a().h(e.class);
    }

    public static /* synthetic */ b0 O() {
        return TrendingViewModel.Z();
    }

    public static /* synthetic */ b0 P() {
        return TrendingViewModel.b0();
    }

    public static /* synthetic */ b0 Q() {
        return TrendingViewModel.c0();
    }

    public static /* synthetic */ Unit R(TrendingViewModel trendingViewModel) {
        return TrendingViewModel.U(trendingViewModel);
    }

    public static final /* synthetic */ e S(TrendingViewModel trendingViewModel) {
        return trendingViewModel.o;
    }

    private static final Unit U(TrendingViewModel object) {
        int n8;
        Object object2 = rl.e.a.b();
        String string2 = "trending_room_entrance_cache_v2";
        object2 = ((MMKV)object2).getString(string2, "");
        boolean bl = true;
        String string3 = "TrendingViewModel";
        if (object2 != null && (n8 = object2.length()) != 0) {
            Class<RoomEntranceResponse> clazz = RoomEntranceResponse.class;
            object2 = (RoomEntranceResponse)com.blankj.utilcode.util.o.d((String)object2, clazz);
            ((TrendingViewModel)object).W().n(object2);
            object = lg.a.a;
            object2 = "fetchGroupInfo use cache";
            ((a$a)object).c(string3, (String)object2, bl);
        } else {
            object = lg.a.a;
            object2 = "fetchGroupInfo failed without cache";
            ((a$a)object).c(string3, (String)object2, bl);
        }
        return Unit.a;
    }

    private static final b0 Z() {
        b0 b02 = new b0();
        return b02;
    }

    private static final b0 b0() {
        b0 b02 = new b0();
        return b02;
    }

    private static final b0 c0() {
        b0 b02 = new b0();
        return b02;
    }

    public PostListSource A() {
        return PostListSource.POSTLIST;
    }

    public void E(boolean bl) {
    }

    public void F(Bundle bundle) {
    }

    public final void T(boolean bl) {
        y y8 = new y(this);
        if (bl) {
            y8.invoke();
            return;
        }
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        TrendingViewModel$fetchGroupInfo$1 trendingViewModel$fetchGroupInfo$1 = new TrendingViewModel$fetchGroupInfo$1(this, y8, null);
        i.d(n02, i02, null, trendingViewModel$fetchGroupInfo$1, 2, null);
    }

    public final b0 V() {
        return (b0)this.l.getValue();
    }

    public final b0 W() {
        return (b0)this.m.getValue();
    }

    public final b0 X() {
        return (b0)this.k.getValue();
    }

    public final void Y(String string2, int n8, boolean bl) {
        Intrinsics.h(string2, "nextPage");
        TrendingRequestEntity trendingRequestEntity = new TrendingRequestEntity();
        trendingRequestEntity.setPage(string2);
        trendingRequestEntity.setPerPage(n8);
        Object object = yg.b.a.h();
        trendingRequestEntity.setSessionId((String)object);
        object = h.a.c();
        if (object == null || (object = ((Uri)object).toString()) == null) {
            object = "";
        }
        trendingRequestEntity.setDeepLink((String)object);
        Object object2 = b.a.e();
        object = new wj.a((Queue)object2);
        trendingRequestEntity.setLatest_events((Queue)object);
        object = String.valueOf(HomeTabId.Trending.getValue());
        trendingRequestEntity.setTabId((String)object);
        object = bl;
        trendingRequestEntity.setDisablePlaylist((Boolean)object);
        object2 = u0.a(this);
        i0 i02 = y0.b();
        TrendingViewModel$getTrendingList$1 trendingViewModel$getTrendingList$1 = new TrendingViewModel$getTrendingList$1(trendingRequestEntity, this, string2, null);
        i.d((n0)object2, i02, null, trendingViewModel$getTrendingList$1, 2, null);
    }

    public final void a0(Subject iterator, int n8, String string2) {
        Intrinsics.h(iterator, "subject");
        Intrinsics.h(string2, "moduleName");
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        hashMap.put("module_name", string2);
        string2 = ((Subject)((Object)iterator)).getSubjectId();
        String string3 = "";
        if (string2 == null) {
            string2 = string3;
        }
        hashMap.put("subject_id", string2);
        string2 = String.valueOf(((Subject)((Object)iterator)).getHasResource());
        hashMap.put("has_resource", string2);
        String string4 = "rec";
        hashMap.put("item_type", string4);
        string2 = ((Subject)((Object)iterator)).getTitle();
        if (string2 == null) {
            string2 = string3;
        }
        string4 = "title";
        hashMap.put(string4, string2);
        iterator = ((Subject)((Object)iterator)).getOps();
        if (iterator == null) {
            iterator = string3;
        }
        hashMap.put("ops", iterator);
        string2 = this.v();
        hashMap.put("page_from", string2);
        Object object = String.valueOf(n8);
        hashMap.put("sequence", object);
        int n9 = this.t().ordinal();
        iterator = this.u(n9);
        if (iterator != null) {
            iterator = iterator.entrySet().iterator();
            while ((n8 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                object = iterator.next();
                string2 = (String)object.getKey();
                if ((object = (String)object.getValue()) == null) {
                    object = string3;
                }
                hashMap.put(string2, object);
            }
        }
        iterator = a.a;
        n8 = this.t().ordinal();
        object = this.w(n8);
        ((a)((Object)iterator)).g((String)object, hashMap);
    }

    public String w(int n8) {
        return "Trending";
    }
}

