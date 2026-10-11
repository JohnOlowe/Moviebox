/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videofloat.manager;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.subtitle.h;
import com.transsion.videofloat.bean.FloatPlayType;
import com.transsion.videofloat.manager.VideoFloatSubtitleControl;
import com.transsion.videofloat.manager.VideoFloatSubtitleControl$initSubtitle$2$1;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lg.a;

final class VideoFloatSubtitleControl$initSubtitle$2
extends SuspendLambda
implements Function2 {
    Object L$0;
    int label;
    final /* synthetic */ VideoFloatSubtitleControl this$0;

    VideoFloatSubtitleControl$initSubtitle$2(VideoFloatSubtitleControl videoFloatSubtitleControl, Continuation continuation) {
        this.this$0 = videoFloatSubtitleControl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        VideoFloatSubtitleControl videoFloatSubtitleControl = this.this$0;
        object = new VideoFloatSubtitleControl$initSubtitle$2(videoFloatSubtitleControl, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (VideoFloatSubtitleControl$initSubtitle$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((VideoFloatSubtitleControl$initSubtitle$2)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block16: {
            block17: {
                block10: {
                    block18: {
                        block20: {
                            block19: {
                                block11: {
                                    block12: {
                                        block13: {
                                            block14: {
                                                block15: {
                                                    var2_2 = IntrinsicsKt.f();
                                                    var3_3 = this.label;
                                                    var4_4 = 4;
                                                    var5_5 = 3;
                                                    var6_6 = 2;
                                                    var7_7 = 1;
                                                    if (var3_3 == 0) break block11;
                                                    if (var3_3 == var7_7) break block12;
                                                    if (var3_3 == var6_6) break block13;
                                                    if (var3_3 == var5_5) break block14;
                                                    if (var3_3 != var4_4) break block15;
                                                    ResultKt.b(var1_1);
                                                    break block16;
                                                }
                                                var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                throw var1_1;
                                            }
                                            var8_8 = (String)this.L$0;
                                            ResultKt.b(var1_1);
                                            break block17;
                                        }
                                        ResultKt.b(var1_1);
                                        break block18;
                                    }
                                    ResultKt.b(var1_1);
                                    break block19;
                                }
                                ResultKt.b(var1_1);
                                var1_1 = VideoFloatSubtitleControl.d(this.this$0).i();
                                var8_8 = FloatPlayType.STREAM;
                                if (var1_1 == var8_8) {
                                    var1_1 = VideoFloatSubtitleControl.f(this.this$0);
                                    var8_8 = VideoFloatSubtitleControl.d(this.this$0).r();
                                    this.label = var7_7;
                                    if ((var1_1 = var1_1.c((String)var8_8, this)) == var2_2) {
                                        return var2_2;
                                    } else {
                                        ** GOTO lbl38
                                    }
                                }
                                break block20;
                            }
                            var1_1 = (VideoDetailPlayBean)var1_1;
                            if (var1_1 != null) {
                                var1_1 = var1_1.getSubtitleSelectId();
lbl42:
                                // 2 sources

                                while (true) {
                                    var8_8 = var1_1;
                                    break block10;
                                    break;
                                }
                            }
lbl45:
                            // 4 sources

                            while (true) {
                                var3_3 = 0;
                                var8_8 = null;
                                break block10;
                                break;
                            }
                        }
                        var1_1 = VideoFloatSubtitleControl.d(this.this$0).p();
                        if (var1_1 == null) ** GOTO lbl45
                        var8_8 = VideoFloatSubtitleControl.c(this.this$0);
                        this.label = var6_6;
                        if ((var1_1 = var8_8.f((String)var1_1, this)) == var2_2) {
                            return var2_2;
                        }
                    }
                    var1_1 = (DownloadBean)var1_1;
                    if ((var1_1 = var1_1 != null ? var1_1.getSubtitleSelectId() : null) != null) ** break;
                    ** while (true)
                    var1_1 = "";
                    ** while (true)
                }
                var1_1 = h.a.b();
                var9_9 = VideoFloatSubtitleControl.d(this.this$0).t();
                this.L$0 = var8_8;
                this.label = var5_5;
                var1_1 = var1_1.a((String)var9_9, this);
                if (var1_1 == var2_2) {
                    return var2_2;
                }
            }
            var1_1 = (List)var1_1;
            var10_10 = a.a;
            var9_9 = VideoFloatSubtitleControl.e(this.this$0);
            var11_11 = VideoFloatSubtitleControl.d(this.this$0).t();
            if (var1_1 != null) {
                var12_12 = var1_1.size();
                var13_14 = Boxing.d(var12_12);
            } else {
                var12_13 = false;
                var13_14 = null;
            }
            var14_15 = new StringBuilder();
            var15_16 = "float subtitle----loadFromDB id:";
            var14_15.append(var15_16);
            var14_15.append(var11_11);
            var14_15.append(", size:");
            var14_15.append(var13_14);
            var11_11 = var14_15.toString();
            var10_10.c((String)var9_9, var11_11, (boolean)var7_7);
            var10_10 = y0.c();
            var16_17 = this.this$0;
            var9_9 = new VideoFloatSubtitleControl$initSubtitle$2$1((List)var1_1, var16_17, (String)var8_8, null);
            this.L$0 = null;
            this.label = var4_4;
            var1_1 = i.g((CoroutineContext)var10_10, (Function2)var9_9, this);
            if (var1_1 == var2_2) {
                return var2_2;
            }
        }
        return Unit.a;
    }
}

