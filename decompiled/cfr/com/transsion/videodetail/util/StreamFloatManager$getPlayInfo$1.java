/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.util;

import android.content.Context;
import com.blankj.utilcode.util.Utils;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.videodetail.b;
import com.transsion.videodetail.b$a;
import com.transsion.videodetail.bean.VideoDetailStream;
import com.transsion.videodetail.bean.VideoDetailStreamList;
import com.transsion.videodetail.util.StreamFloatManager;
import com.transsion.videodetail.util.StreamFloatManager$getPlayInfo$1$2$1$2;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.manager.p$a;
import java.io.Serializable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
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
import lg.a;
import lg.a$a;

final class StreamFloatManager$getPlayInfo$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function1 $callback;
    final /* synthetic */ int $ep;
    final /* synthetic */ int $se;
    final /* synthetic */ String $subjectId;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    StreamFloatManager$getPlayInfo$1(String string2, int n8, int n9, Function1 function1, Continuation continuation) {
        this.$subjectId = string2;
        this.$se = n8;
        this.$ep = n9;
        this.$callback = function1;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$subjectId;
        int n8 = this.$se;
        int n9 = this.$ep;
        Function1 function1 = this.$callback;
        StreamFloatManager$getPlayInfo$1 streamFloatManager$getPlayInfo$1 = new StreamFloatManager$getPlayInfo$1(string2, n8, n9, function1, continuation);
        streamFloatManager$getPlayInfo$1.L$0 = object;
        return streamFloatManager$getPlayInfo$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (StreamFloatManager$getPlayInfo$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((StreamFloatManager$getPlayInfo$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        block21: {
            block19: {
                Object object3;
                Object object4;
                Object object5;
                String string2;
                int n8;
                Serializable serializable;
                boolean bl;
                Object object6;
                Object object7;
                Object object8;
                Serializable serializable2;
                Object object9;
                int n9;
                int n10;
                block20: {
                    Throwable throwable2;
                    int n11;
                    int n12;
                    int n13;
                    block14: {
                        block13: {
                            block16: {
                                block17: {
                                    block18: {
                                        object2 = IntrinsicsKt.f();
                                        n13 = this.label;
                                        n10 = 3;
                                        n12 = 2;
                                        n9 = 1;
                                        if (n13 == 0) break block16;
                                        if (n13 == n9) break block17;
                                        if (n13 == n12) break block18;
                                        if (n13 != n10) {
                                            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            throw object;
                                        }
                                        object2 = (VideoDetailStreamList)this.L$1;
                                        object2 = this.L$0;
                                        ResultKt.b(object);
                                        break block19;
                                    }
                                    object9 = (VideoDetailStreamList)this.L$4;
                                    serializable2 = (VideoDetailStreamList)this.L$3;
                                    object8 = (BaseDto)this.L$2;
                                    object7 = (Function1)this.L$1;
                                    object6 = this.L$0;
                                    ResultKt.b(object);
                                    break block20;
                                }
                                try {
                                    ResultKt.b(object);
                                    break block13;
                                }
                                finally {
                                    break block14;
                                }
                            }
                            ResultKt.b(object);
                            object = (n0)this.L$0;
                            object7 = this.$subjectId;
                            int n14 = this.$se;
                            n11 = this.$ep;
                            try {
                                object = Result.Companion;
                                object = StreamFloatManager.b;
                                object8 = StreamFloatManager.e((StreamFloatManager)object);
                                this.label = n9;
                                bl = false;
                                serializable = null;
                                n8 = 8;
                                string2 = null;
                                object5 = this;
                                object = b$a.a((b)object8, (String)object7, n14, n11, null, this, n8, null);
                                if (object != object2) break block13;
                                return object2;
                            }
                            catch (Throwable throwable2) {}
                        }
                        object = (BaseDto)object;
                        return Result.constructor-impl(object);
                    }
                    object9 = Result.Companion;
                    object = Result.constructor-impl(ResultKt.a(throwable2));
                    n13 = this.$se;
                    int n15 = this.$ep;
                    object7 = this.$subjectId;
                    object6 = this.$callback;
                    n11 = Result.isSuccess-impl(object) ? 1 : 0;
                    if (n11 == 0) break block21;
                    object4 = object;
                    object4 = (BaseDto)object;
                    serializable = (VideoDetailStreamList)((BaseDto)object4).getData();
                    if (serializable == null) break block21;
                    ((VideoDetailStreamList)serializable).setSe(n13);
                    ((VideoDetailStreamList)serializable).setEp(n15);
                    object5 = p.a;
                    object3 = Utils.a();
                    object5 = ((p$a)object5).a((Context)object3);
                    this.L$0 = object;
                    this.L$1 = object6;
                    this.L$2 = object4;
                    this.L$3 = serializable;
                    this.L$4 = serializable;
                    this.label = n12;
                    object9 = object5.u((String)object7, n13, n15, this);
                    if (object9 == object2) {
                        return object2;
                    }
                    object7 = object6;
                    object8 = object4;
                    serializable2 = serializable;
                    object6 = object;
                    object = object9;
                    object9 = serializable;
                }
                object = (DownloadBean)object;
                if (object != null && (object4 = ((DownloadBean)object).getPath()) != null) {
                    block15: {
                        object9 = ((Iterable)((VideoDetailStreamList)object9).getStreams()).iterator();
                        while (bl = object9.hasNext()) {
                            boolean bl2;
                            serializable = object9.next();
                            object5 = serializable;
                            object5 = (VideoDetailStream)serializable;
                            object3 = ((VideoDetailStream)object5).getFormat();
                            n8 = Intrinsics.c(object3, string2 = "DEFAULT") ? 1 : 0;
                            if (n8 == 0 || !(bl2 = Intrinsics.c(object5 = ((VideoDetailStream)object5).getResolutions(), object3 = String.valueOf(n8 = ((DownloadBean)object).getResolution())))) continue;
                            break block15;
                        }
                        bl = false;
                        serializable = null;
                    }
                    serializable = (VideoDetailStream)serializable;
                    if (serializable != null) {
                        ((VideoDetailStream)serializable).setUrl((String)object4);
                        object = a.a;
                        object9 = "VideoFloat";
                        object4 = "getVideoPlayInfo \u6709\u4e0b\u8f7d\u5730\u5740\uff0c\u76f4\u63a5\u7528\u4e0b\u8f7d\u5730\u5740";
                        ((a$a)object).c((String)object9, (String)object4, n9 != 0);
                    }
                }
                object = y0.c();
                object9 = new StreamFloatManager$getPlayInfo$1$2$1$2((Function1)object7, (BaseDto)object8, null);
                this.L$0 = object6;
                this.L$1 = serializable2;
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.label = n10;
                if ((object = i.g((CoroutineContext)object, object9, this)) == object2) {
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

