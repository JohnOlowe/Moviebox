/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.hepler;

import android.content.Context;
import com.blankj.utilcode.util.Utils;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayStream;
import com.transsion.ugcvideodetail.hepler.UGCVideoFloatManager;
import com.transsion.ugcvideodetail.hepler.UGCVideoFloatManager$getPlayInfo$1$2$1$2;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.manager.p$a;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lg.a$a;
import rv.a;

final class UGCVideoFloatManager$getPlayInfo$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function1 $callback;
    final /* synthetic */ String $ugcVideoId;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    UGCVideoFloatManager$getPlayInfo$1(String string2, Function1 function1, Continuation continuation) {
        this.$ugcVideoId = string2;
        this.$callback = function1;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$ugcVideoId;
        Function1 function1 = this.$callback;
        UGCVideoFloatManager$getPlayInfo$1 uGCVideoFloatManager$getPlayInfo$1 = new UGCVideoFloatManager$getPlayInfo$1(string2, function1, continuation);
        uGCVideoFloatManager$getPlayInfo$1.L$0 = object;
        return uGCVideoFloatManager$getPlayInfo$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCVideoFloatManager$getPlayInfo$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCVideoFloatManager$getPlayInfo$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        block19: {
            block17: {
                boolean bl;
                boolean bl2;
                Object object3;
                Object object4;
                Object object5;
                Object object6;
                Object object7;
                Object object8;
                Object object9;
                boolean bl3;
                boolean bl4;
                block18: {
                    Throwable throwable2;
                    boolean bl5;
                    block13: {
                        block12: {
                            block14: {
                                block15: {
                                    block16: {
                                        object2 = IntrinsicsKt.f();
                                        boolean bl6 = this.label;
                                        bl4 = 3 != 0;
                                        bl5 = 2 != 0;
                                        bl3 = true;
                                        if (!bl6) break block14;
                                        if (bl6 == bl3) break block15;
                                        if (bl6 == bl5) break block16;
                                        if (bl6 != bl4) {
                                            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            throw object;
                                        }
                                        object2 = this.L$0;
                                        ResultKt.b(object);
                                        break block17;
                                    }
                                    object9 = (UGCVideoPlayStream)this.L$3;
                                    object8 = (BaseDto)this.L$2;
                                    object7 = (Function1)this.L$1;
                                    object6 = this.L$0;
                                    ResultKt.b(object);
                                    break block18;
                                }
                                try {
                                    ResultKt.b(object);
                                    break block12;
                                }
                                finally {
                                    break block13;
                                }
                            }
                            ResultKt.b(object);
                            object = (n0)this.L$0;
                            object6 = this.$ugcVideoId;
                            try {
                                object = Result.Companion;
                                object = UGCVideoFloatManager.b;
                                object7 = UGCVideoFloatManager.e((UGCVideoFloatManager)object);
                                this.label = bl3;
                                object5 = null;
                                int n8 = 2;
                                object4 = this;
                                object = rv.a$a.i((a)object7, (String)object6, null, this, n8, null);
                                if (object != object2) break block12;
                                return object2;
                            }
                            catch (Throwable throwable2) {}
                        }
                        object = (BaseDto)object;
                        return Result.constructor-impl(object);
                    }
                    object9 = Result.Companion;
                    object = Result.constructor-impl(ResultKt.a(throwable2));
                    object9 = this.$ugcVideoId;
                    object7 = this.$callback;
                    boolean bl7 = Result.isSuccess-impl(object);
                    if (!bl7) break block19;
                    object6 = object;
                    object6 = (BaseDto)object;
                    object5 = (UGCVideoPlayInfo)((BaseDto)object6).getData();
                    if (object5 == null || (object5 = (UGCVideoPlayStream)CollectionsKt.k0(((UGCVideoPlayInfo)object5).getResources())) == null) break block19;
                    object4 = p.a;
                    object3 = Utils.a();
                    object4 = ((p$a)object4).a((Context)object3);
                    this.L$0 = object;
                    this.L$1 = object7;
                    this.L$2 = object6;
                    this.L$3 = object5;
                    this.label = bl5;
                    if ((object9 = object4.j((String)object9, this)) == object2) {
                        return object2;
                    }
                    object8 = object6;
                    object6 = object;
                    object = object9;
                    object9 = object5;
                }
                object = (DownloadBean)object;
                if (object != null && (object5 = ((DownloadBean)object).getPath()) != null && (bl2 = Intrinsics.c(object4 = ((UGCVideoPlayStream)object9).getFormat(), object3 = "DEFAULT")) && (bl = Intrinsics.c(object4 = ((UGCVideoPlayStream)object9).getResolutions(), object = String.valueOf(((DownloadBean)object).getResolution())))) {
                    ((UGCVideoPlayStream)object9).setUrl((String)object5);
                    object = lg.a.a;
                    object9 = "VideoFloat";
                    object5 = "getVideoPlayInfo \u6709\u4e0b\u8f7d\u5730\u5740\uff0c\u76f4\u63a5\u7528\u4e0b\u8f7d\u5730\u5740";
                    ((a$a)object).c((String)object9, (String)object5, bl3);
                }
                object = y0.c();
                object9 = new UGCVideoFloatManager$getPlayInfo$1$2$1$2((Function1)object7, (BaseDto)object8, null);
                this.L$0 = object6;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.label = bl4;
                if ((object = i.g((CoroutineContext)object, (Function2)object9, this)) == object2) {
                    return object2;
                }
                object2 = object6;
            }
            object = object2;
        }
        object2 = this.$callback;
        if ((object = Result.exceptionOrNull-impl(object)) == null) return Unit.a;
        object2.invoke(null);
        return Unit.a;
    }
}

