package com.transsion.postdetail.ui.fragment.preload;

import androidx.lifecycle.b0;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.ShortTVItem;
import com.transsion.moviedetailapi.bean.ShortTVRespData;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.Video;
import com.transsion.player.orplayer.ORPlayerPreloadManager;
import com.transsion.postdetail.viewmodel.ImmVideoRequestEntity;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.i;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import qm.b;
import xo.d;
import zg.c;

/* compiled from: source */
public final class ShortTvVideoImmersiveDataLoader extends b {

    /* renamed from: f  reason: collision with root package name */
    private ImmVideoRequestEntity f58672f;

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f58673g;

    public ShortTvVideoImmersiveDataLoader() {
        this((ImmVideoRequestEntity) null, 1, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: private */
    public final d o() {
        return (d) this.f58673g.getValue();
    }

    /* access modifiers changed from: private */
    public final Object p(ShortTVRespData shortTVRespData, Continuation continuation) {
        String str;
        List<Subject> list;
        Object obj;
        Media video;
        Video videoAddress;
        String url;
        Unit unit;
        Media video2;
        Video videoAddress2;
        String url2;
        Object g11;
        ImmVideoRequestEntity immVideoRequestEntity = this.f58672f;
        Unit unit2 = null;
        if (immVideoRequestEntity != null) {
            str = immVideoRequestEntity.getPage();
        } else {
            str = null;
        }
        if (!Intrinsics.c(str, "1")) {
            return Unit.f74408a;
        }
        if (shortTVRespData != null) {
            list = shortTVRespData.getItems();
        } else {
            list = null;
        }
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            return Unit.f74408a;
        }
        if (ap.b.f50196a.b()) {
            Intrinsics.e(shortTVRespData);
            List<Subject> items = shortTVRespData.getItems();
            Intrinsics.e(items);
            ShortTVItem shortTVFirstEp = items.get(0).getShortTVFirstEp();
            if (shortTVFirstEp != null && (g11 = i.g(y0.c(), new ShortTvVideoImmersiveDataLoader$initVideoPreload$2$1(shortTVFirstEp, (Continuation<? super ShortTvVideoImmersiveDataLoader$initVideoPreload$2$1>) null), continuation)) == IntrinsicsKt.f()) {
                return g11;
            }
        } else {
            try {
                Result.Companion companion = Result.Companion;
                Intrinsics.e(shortTVRespData);
                List<Subject> items2 = shortTVRespData.getItems();
                Intrinsics.e(items2);
                ShortTVItem shortTVFirstEp2 = items2.get(0).getShortTVFirstEp();
                if (shortTVFirstEp2 == null || (video2 = shortTVFirstEp2.getVideo()) == null || (videoAddress2 = video2.getVideoAddress()) == null || (url2 = videoAddress2.getUrl()) == null) {
                    unit = null;
                } else {
                    ORPlayerPreloadManager.f57298i.a().i(url2);
                    unit = Unit.f74408a;
                }
                Result.m1constructorimpl(unit);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
            try {
                Intrinsics.e(shortTVRespData);
                List<Subject> items3 = shortTVRespData.getItems();
                Intrinsics.e(items3);
                ShortTVItem shortTVFirstEp3 = items3.get(1).getShortTVFirstEp();
                if (!(shortTVFirstEp3 == null || (video = shortTVFirstEp3.getVideo()) == null || (videoAddress = video.getVideoAddress()) == null || (url = videoAddress.getUrl()) == null)) {
                    ORPlayerPreloadManager.f57298i.a().i(url);
                    unit2 = Unit.f74408a;
                }
                obj = Result.m1constructorimpl(unit2);
            } catch (Throwable th3) {
                Result.Companion companion3 = Result.Companion;
                obj = Result.m1constructorimpl(ResultKt.a(th3));
            }
            Result.m0boximpl(obj);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final d q() {
        return (d) c.f2522e.a().h(d.class);
    }

    public void h(b0 b0Var) {
        j(k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new ShortTvVideoImmersiveDataLoader$loadDataFromService$1(this, (Continuation<? super ShortTvVideoImmersiveDataLoader$loadDataFromService$1>) null), 3, (Object) null));
    }

    public final ImmVideoRequestEntity n() {
        return this.f58672f;
    }

    public final void r(ImmVideoRequestEntity immVideoRequestEntity) {
        this.f58672f = immVideoRequestEntity;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ShortTvVideoImmersiveDataLoader(ImmVideoRequestEntity immVideoRequestEntity, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : immVideoRequestEntity);
    }

    public ShortTvVideoImmersiveDataLoader(ImmVideoRequestEntity immVideoRequestEntity) {
        this.f58672f = immVideoRequestEntity;
        this.f58673g = LazyKt.b(new a());
    }
}
