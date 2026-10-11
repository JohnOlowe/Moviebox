package com.transsion.home.viewmodel;

import android.app.Application;
import android.net.Uri;
import android.os.Bundle;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.o;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.transsion.baselib.report.h;
import com.transsion.home.bean.RoomEntranceResponse;
import com.transsion.home.bean.TrendingRequestEntity;
import com.transsion.home.p000enum.HomeTabId;
import com.transsion.moviedetailapi.AbsSubjectListViewModel;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.p007enum.PostListSource;
import com.transsion.web.api.WebConstants;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import ol.e;
import yg.b;
import zg.c;

/* compiled from: source */
public final class TrendingViewModel extends AbsSubjectListViewModel {

    /* renamed from: p  reason: collision with root package name */
    public static final a f1818p = new a((DefaultConstructorMarker) null);

    /* renamed from: q  reason: collision with root package name */
    public static final int f1819q = 8;

    /* renamed from: k  reason: collision with root package name */
    private final Lazy f1820k = LazyKt.b(new v());

    /* renamed from: l  reason: collision with root package name */
    private final Lazy f1821l = LazyKt.b(new w());

    /* renamed from: m  reason: collision with root package name */
    private final Lazy f1822m = LazyKt.b(new x());

    /* renamed from: n  reason: collision with root package name */
    private int f1823n = 12;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public final e f1824o = ((e) c.f2522e.a().h(e.class));

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TrendingViewModel(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    /* access modifiers changed from: private */
    public static final Unit U(TrendingViewModel trendingViewModel) {
        String string = rl.e.f63050a.b().getString("trending_room_entrance_cache_v2", "");
        if (string == null || string.length() == 0) {
            lg.a.f27369a.c("TrendingViewModel", "fetchGroupInfo failed without cache", true);
        } else {
            trendingViewModel.W().n((RoomEntranceResponse) o.d(string, RoomEntranceResponse.class));
            lg.a.f27369a.c("TrendingViewModel", "fetchGroupInfo use cache", true);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final b0 Z() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final b0 b0() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final b0 c0() {
        return new b0();
    }

    public PostListSource A() {
        return PostListSource.POSTLIST;
    }

    public void E(boolean z10) {
    }

    public void F(Bundle bundle) {
    }

    public final void T(boolean z10) {
        y yVar = new y(this);
        if (z10) {
            yVar.invoke();
        } else {
            t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new TrendingViewModel$fetchGroupInfo$1(this, yVar, (Continuation<? super TrendingViewModel$fetchGroupInfo$1>) null), 2, (Object) null);
        }
    }

    public final b0 V() {
        return (b0) this.f1821l.getValue();
    }

    public final b0 W() {
        return (b0) this.f1822m.getValue();
    }

    public final b0 X() {
        return (b0) this.f1820k.getValue();
    }

    public final void Y(String str, int i11, boolean z10) {
        String str2;
        Intrinsics.h(str, "nextPage");
        TrendingRequestEntity trendingRequestEntity = new TrendingRequestEntity();
        trendingRequestEntity.setPage(str);
        trendingRequestEntity.setPerPage(i11);
        trendingRequestEntity.setSessionId(b.f27678a.h());
        Uri c11 = h.f52571a.c();
        if (c11 == null || (str2 = c11.toString()) == null) {
            str2 = "";
        }
        trendingRequestEntity.setDeepLink(str2);
        trendingRequestEntity.setLatest_events(new wj.a(wj.b.f64003a.e()));
        trendingRequestEntity.setTabId(String.valueOf(HomeTabId.Trending.getValue()));
        trendingRequestEntity.setDisablePlaylist(Boolean.valueOf(z10));
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new TrendingViewModel$getTrendingList$1(trendingRequestEntity, this, str, (Continuation<? super TrendingViewModel$getTrendingList$1>) null), 2, (Object) null);
    }

    public final void a0(Subject subject, int i11, String str) {
        Intrinsics.h(subject, "subject");
        Intrinsics.h(str, "moduleName");
        HashMap hashMap = new HashMap();
        hashMap.put("module_name", str);
        String subjectId = subject.getSubjectId();
        if (subjectId == null) {
            subjectId = "";
        }
        hashMap.put("subject_id", subjectId);
        hashMap.put("has_resource", String.valueOf(subject.getHasResource()));
        hashMap.put("item_type", "rec");
        String title = subject.getTitle();
        if (title == null) {
            title = "";
        }
        hashMap.put(CampaignEx.JSON_KEY_TITLE, title);
        String ops = subject.getOps();
        if (ops == null) {
            ops = "";
        }
        hashMap.put("ops", ops);
        hashMap.put(WebConstants.PAGE_FROM, v());
        hashMap.put("sequence", String.valueOf(i11));
        Map u11 = u(t().ordinal());
        if (u11 != null) {
            for (Map.Entry entry : u11.entrySet()) {
                String str2 = (String) entry.getKey();
                String str3 = (String) entry.getValue();
                if (str3 == null) {
                    str3 = "";
                }
                hashMap.put(str2, str3);
            }
        }
        com.transsion.baselib.helper.a.f52514a.g(w(t().ordinal()), hashMap);
    }

    public String w(int i11) {
        return "Trending";
    }
}
