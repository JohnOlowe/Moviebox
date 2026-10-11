/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment.preload;

import androidx.lifecycle.b0;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.ShortTVItem;
import com.transsion.moviedetailapi.bean.ShortTVRespData;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.Video;
import com.transsion.player.orplayer.ORPlayerPreloadManager;
import com.transsion.player.orplayer.ORPlayerPreloadManager$a;
import com.transsion.postdetail.ui.fragment.preload.ShortTvVideoImmersiveDataLoader$initVideoPreload$2$1;
import com.transsion.postdetail.ui.fragment.preload.ShortTvVideoImmersiveDataLoader$loadDataFromService$1;
import com.transsion.postdetail.ui.fragment.preload.a;
import com.transsion.postdetail.viewmodel.ImmVideoRequestEntity;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import qm.b;
import xo.d;
import zg.c;

public final class ShortTvVideoImmersiveDataLoader
extends b {
    private ImmVideoRequestEntity f;
    private final Lazy g;

    public ShortTvVideoImmersiveDataLoader() {
        this(null, 1, null);
    }

    public ShortTvVideoImmersiveDataLoader(ImmVideoRequestEntity object) {
        this.f = object;
        object = new a();
        this.g = object = LazyKt.b((Function0)object);
    }

    public /* synthetic */ ShortTvVideoImmersiveDataLoader(ImmVideoRequestEntity immVideoRequestEntity, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            immVideoRequestEntity = null;
        }
        this(immVideoRequestEntity);
    }

    public static /* synthetic */ d k() {
        return ShortTvVideoImmersiveDataLoader.q();
    }

    public static final /* synthetic */ d l(ShortTvVideoImmersiveDataLoader shortTvVideoImmersiveDataLoader) {
        return shortTvVideoImmersiveDataLoader.o();
    }

    public static final /* synthetic */ Object m(ShortTvVideoImmersiveDataLoader shortTvVideoImmersiveDataLoader, ShortTVRespData shortTVRespData, Continuation continuation) {
        return shortTvVideoImmersiveDataLoader.p(shortTVRespData, continuation);
    }

    private final d o() {
        return (d)this.g.getValue();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final Object p(ShortTVRespData object, Continuation object2) {
        block17: {
            Throwable throwable3;
            block15: {
                Unit unit;
                block14: {
                    int n8;
                    block16: {
                        Throwable throwable22;
                        Object object3;
                        block13: {
                            block12: {
                                block11: {
                                    boolean bl;
                                    object3 = this.f;
                                    unit = null;
                                    if (object3 != null) {
                                        object3 = ((ImmVideoRequestEntity)object3).getPage();
                                    } else {
                                        bl = false;
                                        object3 = null;
                                    }
                                    Object object4 = "1";
                                    bl = Intrinsics.c(object3, object4);
                                    if (!bl) {
                                        return Unit.a;
                                    }
                                    if (object != null) {
                                        object3 = ((ShortTVRespData)object).getItems();
                                    } else {
                                        bl = false;
                                        object3 = null;
                                    }
                                    object3 = (Collection)object3;
                                    if (object3 == null) return Unit.a;
                                    bl = object3.isEmpty();
                                    if (bl) {
                                        return Unit.a;
                                    }
                                    object3 = ap.b.a;
                                    bl = ((ap.b)object3).b();
                                    object4 = null;
                                    if (bl) {
                                        Intrinsics.e(object);
                                        object = ((ShortTVRespData)object).getItems();
                                        Intrinsics.e(object);
                                        object = ((Subject)object.get(0)).getShortTVFirstEp();
                                        if (object == null) return Unit.a;
                                        object3 = y0.c();
                                        object = i.g((CoroutineContext)object3, (Function2)(object4 = new ShortTvVideoImmersiveDataLoader$initVideoPreload$2$1((ShortTVItem)object, null)), (Continuation)object2);
                                        if (object != (object2 = IntrinsicsKt.f())) return Unit.a;
                                        return object;
                                    }
                                    try {
                                        object2 = Result.Companion;
                                        Intrinsics.e(object);
                                        object2 = ((ShortTVRespData)object).getItems();
                                        Intrinsics.e(object2);
                                        object2 = object2.get(0);
                                        object2 = (Subject)object2;
                                        object2 = ((Subject)object2).getShortTVFirstEp();
                                        if (object2 == null || (object2 = ((ShortTVItem)object2).getVideo()) == null || (object2 = ((Media)object2).getVideoAddress()) == null || (object2 = ((Video)object2).getUrl()) == null) break block11;
                                        object3 = ORPlayerPreloadManager.i;
                                        object3 = ((ORPlayerPreloadManager$a)object3).a();
                                        ((ORPlayerPreloadManager)object3).i((String)object2);
                                        object2 = Unit.a;
                                        break block12;
                                    }
                                    catch (Throwable throwable22) {
                                        break block13;
                                    }
                                }
                                n8 = 0;
                                object2 = null;
                            }
                            Result.constructor-impl(object2);
                            break block16;
                        }
                        object3 = Result.Companion;
                        object2 = ResultKt.a(throwable22);
                        Result.constructor-impl(object2);
                    }
                    try {
                        Intrinsics.e(object);
                        object = ((ShortTVRespData)object).getItems();
                        Intrinsics.e(object);
                        n8 = 1;
                        object = object.get(n8);
                        object = (Subject)object;
                        object = ((Subject)object).getShortTVFirstEp();
                        if (object == null || (object = ((ShortTVItem)object).getVideo()) == null || (object = ((Media)object).getVideoAddress()) == null || (object = ((Video)object).getUrl()) == null) break block14;
                        object2 = ORPlayerPreloadManager.i;
                        object2 = ((ORPlayerPreloadManager$a)object2).a();
                        ((ORPlayerPreloadManager)object2).i((String)object);
                        unit = Unit.a;
                    }
                    catch (Throwable throwable3) {
                        break block15;
                    }
                }
                object = Result.constructor-impl(unit);
                break block17;
            }
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable3));
        }
        Result.box-impl(object);
        return Unit.a;
    }

    private static final d q() {
        return (d)c.e.a().h(d.class);
    }

    public void h(b0 object) {
        n0 n02 = o0.a(y0.b());
        ShortTvVideoImmersiveDataLoader$loadDataFromService$1 shortTvVideoImmersiveDataLoader$loadDataFromService$1 = new ShortTvVideoImmersiveDataLoader$loadDataFromService$1(this, null);
        object = i.d(n02, null, null, shortTvVideoImmersiveDataLoader$loadDataFromService$1, 3, null);
        this.j((t1)object);
    }

    public final ImmVideoRequestEntity n() {
        return this.f;
    }

    public final void r(ImmVideoRequestEntity immVideoRequestEntity) {
        this.f = immVideoRequestEntity;
    }
}

