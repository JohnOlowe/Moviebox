package com.transsion.home.viewmodel;

import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.transsion.home.bean.UGCRankAllData;
import com.transsion.ugcvideodetail.api.bean.UGCCollection;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import ol.d;
import zg.c;

/* compiled from: source */
public final class UGCRankingViewModel extends t0 {

    /* renamed from: g  reason: collision with root package name */
    public static final a f54940g = new a((DefaultConstructorMarker) null);

    /* renamed from: h  reason: collision with root package name */
    public static final int f54941h = 8;

    /* renamed from: a  reason: collision with root package name */
    private final b0 f54942a = new b0();

    /* renamed from: b  reason: collision with root package name */
    private final b0 f54943b = new b0();
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public String f54944c = "1";
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final d f54945d = ((d) c.f2522e.a().h(d.class));
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public String f54946e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public String f54947f = "";

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public final void i(UGCRankAllData uGCRankAllData) {
        ArrayList arrayList;
        if (uGCRankAllData != null) {
            List<UGCContent> items = uGCRankAllData.getItems();
            if (items != null) {
                arrayList = new ArrayList();
                for (Object next : items) {
                    UGCContent uGCContent = (UGCContent) next;
                    if (Intrinsics.c(uGCContent.getTopicType(), "UGC_VIDEO") && uGCContent.getVideo() != null) {
                        arrayList.add(next);
                    }
                }
            } else {
                arrayList = null;
            }
            uGCRankAllData.setItems(arrayList);
        }
    }

    /* access modifiers changed from: private */
    public final void o(UGCRankAllData uGCRankAllData) {
        String str;
        List<UGCContent> items;
        String ops;
        String ops2;
        if (uGCRankAllData != null) {
            str = uGCRankAllData.getOps();
        } else {
            str = null;
        }
        if (str != null && str.length() != 0 && uGCRankAllData != null && (items = uGCRankAllData.getItems()) != null) {
            for (UGCContent uGCContent : items) {
                UGCVideo video = uGCContent.getVideo();
                UGCCollection collection = uGCContent.getCollection();
                if (video != null && ((ops2 = video.getOps()) == null || ops2.length() == 0)) {
                    video.setOps(str);
                }
                if (collection != null && ((ops = collection.getOps()) == null || ops.length() == 0)) {
                    collection.setOps(str);
                }
            }
        }
    }

    private final void p(boolean z10) {
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new UGCRankingViewModel$startRequest$1(z10, this, (Continuation<? super UGCRankingViewModel$startRequest$1>) null), 2, (Object) null);
    }

    public final b0 j() {
        return this.f54943b;
    }

    public final b0 k() {
        return this.f54942a;
    }

    public final void l(String str, String str2) {
        Intrinsics.h(str2, "tabId");
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "UGCRankingViewModel", "getRankData: category=" + str + ", tabId=" + str2, false, 4, (Object) null);
        this.f54946e = str;
        this.f54947f = str2;
        this.f54944c = "1";
        p(false);
    }

    public final void m() {
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f54944c;
        a.C0299a.f(aVar, "UGCRankingViewModel", "loadMore: currentPage=" + str, false, 4, (Object) null);
        p(true);
    }

    public final void n() {
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f54946e;
        String str2 = this.f54947f;
        a.C0299a.f(aVar, "UGCRankingViewModel", "refresh: category=" + str + ", tabId=" + str2, false, 4, (Object) null);
        this.f54944c = "1";
        p(false);
    }
}
