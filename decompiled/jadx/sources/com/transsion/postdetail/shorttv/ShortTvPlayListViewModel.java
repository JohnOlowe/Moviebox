package com.transsion.postdetail.shorttv;

import android.app.Application;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.transsion.baselib.db.video.ShortTvFavoriteState;
import com.transsion.moviedetailapi.bean.ShortTVFavInfo;
import com.transsion.moviedetailapi.bean.Subject;
import java.util.HashMap;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import zg.c;

/* compiled from: source */
public final class ShortTvPlayListViewModel extends b {

    /* renamed from: n  reason: collision with root package name */
    public static final a f58066n = new a((DefaultConstructorMarker) null);

    /* renamed from: b  reason: collision with root package name */
    private final a f58067b = ((a) c.f2522e.a().h(a.class));

    /* renamed from: c  reason: collision with root package name */
    private final b0 f58068c = new b0();

    /* renamed from: d  reason: collision with root package name */
    private final b0 f58069d = new b0();

    /* renamed from: e  reason: collision with root package name */
    private final b0 f58070e = new b0();

    /* renamed from: f  reason: collision with root package name */
    private final b0 f58071f = new b0();

    /* renamed from: g  reason: collision with root package name */
    private final b0 f58072g = new b0();

    /* renamed from: h  reason: collision with root package name */
    private final b0 f58073h = new b0();

    /* renamed from: i  reason: collision with root package name */
    private final b0 f58074i = new b0();

    /* renamed from: j  reason: collision with root package name */
    private final b0 f58075j = new b0();

    /* renamed from: k  reason: collision with root package name */
    private final b0 f58076k = new b0();

    /* renamed from: l  reason: collision with root package name */
    private final b0 f58077l = new b0();

    /* renamed from: m  reason: collision with root package name */
    private final HashMap f58078m = new HashMap();

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShortTvPlayListViewModel(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    /* access modifiers changed from: private */
    public final void k(Subject subject) {
        ShortTVFavInfo shortTVFavInfo;
        if (subject != null && (shortTVFavInfo = subject.getShortTVFavInfo()) != null) {
            ShortTvFavoriteState shortTvFavoriteState = new ShortTvFavoriteState();
            shortTvFavoriteState.setFavoriteNum(shortTVFavInfo.getFavoriteNum());
            shortTvFavoriteState.setHasFavorite(shortTVFavInfo.getHasFavorite());
            shortTvFavoriteState.setFavoriteTime(shortTVFavInfo.getFavoriteTime());
            String subjectId = subject.getSubjectId();
            if (subjectId == null) {
                subjectId = "";
            }
            shortTvFavoriteState.setSubjectId(subjectId);
            t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new ShortTvPlayListViewModel$updateFavorite$1$1(this, shortTvFavoriteState, (Continuation<? super ShortTvPlayListViewModel$updateFavorite$1$1>) null), 3, (Object) null);
        }
    }

    public final void d(Subject subject) {
        ShortTVFavInfo shortTVFavInfo;
        if (subject != null && (shortTVFavInfo = subject.getShortTVFavInfo()) != null) {
            boolean hasFavorite = shortTVFavInfo.getHasFavorite();
            t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new ShortTvPlayListViewModel$favorite$1(subject, hasFavorite, this, shortTVFavInfo, (Continuation<? super ShortTvPlayListViewModel$favorite$1>) null), 3, (Object) null);
        }
    }

    public final b0 e() {
        return this.f58071f;
    }

    public final b0 f() {
        return this.f58072g;
    }

    public final a g() {
        return this.f58067b;
    }

    public final b0 h() {
        return this.f58068c;
    }

    public final void i(String str) {
        Intrinsics.h(str, NativeComponentConstants.KEY_COMPONENT_TYPE);
        this.f58074i.q(str);
    }

    public final void j() {
        this.f58074i.q("ad_cancel");
    }
}
