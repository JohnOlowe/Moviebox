/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsnet.downloader.util.UGCHistoricalPlayRecordOpenHelper;
import com.transsnet.downloader.util.UGCHistoricalPlayRecordOpenHelper$a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n0;

final class UGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Object $data;
    final /* synthetic */ String $logTag;
    int label;

    UGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$2(Object object, String string2, Continuation continuation) {
        this.$data = object;
        this.$logTag = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Object object2 = this.$data;
        String string2 = this.$logTag;
        object = new UGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$2(object2, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$2)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block9: {
            block6: {
                String string2;
                Object object2;
                Object object3;
                Object object4;
                Object object5;
                int n8;
                Object object6;
                UGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$2 uGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$2;
                block8: {
                    boolean bl;
                    int n9;
                    block7: {
                        block4: {
                            block5: {
                                uGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$2 = this;
                                object6 = IntrinsicsKt.f();
                                n9 = this.label;
                                n8 = 1;
                                if (n9 == 0) break block4;
                                if (n9 != n8) break block5;
                                ResultKt.b(object);
                                break block6;
                            }
                            IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw illegalStateException;
                        }
                        ResultKt.b(object);
                        object5 = this.$data;
                        bl = object5 instanceof VideoDetailPlayBean;
                        if (!bl) break block7;
                        String string3 = ((VideoDetailPlayBean)object5).getSubjectId();
                        Integer n10 = ((VideoDetailPlayBean)this.$data).getSubjectType();
                        String string4 = ((VideoDetailPlayBean)this.$data).getId();
                        object5 = (VideoDetailPlayBean)this.$data;
                        String string5 = ((VideoDetailPlayBean)object5).getOps();
                        Object var13_18 = null;
                        Object var14_20 = null;
                        Object var15_22 = null;
                        object3 = object4;
                        object4 = new UGCHistoricalPlayRecordOpenHelper$a(string3, n10, string4, null, null, null, string5, null);
                        break block8;
                    }
                    bl = object5 instanceof UGCVideoDetailPlayBean;
                    if (!bl) break block9;
                    object5 = ((UGCVideoDetailPlayBean)object5).getCollectionId();
                    bl = false;
                    object4 = null;
                    int n11 = 2;
                    object2 = "SINGLE_";
                    string2 = null;
                    n9 = StringsKt.W((String)object5, (String)object2, false, n11, null) ? 1 : 0;
                    if (n9 == 0) {
                        object5 = (UGCVideoDetailPlayBean)this.$data;
                        string2 = ((UGCVideoDetailPlayBean)object5).getCollectionId();
                    }
                    String string6 = ((UGCVideoDetailPlayBean)uGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$2.$data).getUgcVideoId();
                    String string7 = ((UGCVideoDetailPlayBean)uGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$2.$data).getUgcVideoId();
                    String string8 = ((UGCVideoDetailPlayBean)uGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$2.$data).getType();
                    String string9 = ((UGCVideoDetailPlayBean)uGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$2.$data).getOps();
                    object5 = (UGCVideoDetailPlayBean)uGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$2.$data;
                    String string10 = ((UGCVideoDetailPlayBean)object5).getVideoStyle();
                    Object var9_11 = null;
                    Object var10_13 = null;
                    object3 = object4;
                    object4 = new UGCHistoricalPlayRecordOpenHelper$a(null, null, string6, string7, string2, string8, string9, string10);
                }
                String string11 = ((UGCHistoricalPlayRecordOpenHelper$a)object4).a();
                object2 = ((UGCHistoricalPlayRecordOpenHelper$a)object4).b();
                string2 = ((UGCHistoricalPlayRecordOpenHelper$a)object4).c();
                String string12 = ((UGCHistoricalPlayRecordOpenHelper$a)object4).d();
                String string13 = ((UGCHistoricalPlayRecordOpenHelper$a)object4).e();
                String string14 = ((UGCHistoricalPlayRecordOpenHelper$a)object4).f();
                Object object7 = ((UGCHistoricalPlayRecordOpenHelper$a)object4).g();
                Object object8 = ((UGCHistoricalPlayRecordOpenHelper$a)object4).h();
                object5 = UGCHistoricalPlayRecordOpenHelper.a;
                object3 = uGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$2.$logTag;
                uGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$2.label = n8;
                String string15 = string11;
                object4 = object2;
                string11 = string2;
                object2 = string12;
                string2 = string13;
                string12 = string14;
                string13 = object7;
                string14 = object8;
                object7 = object3;
                object8 = this;
                object5 = UGCHistoricalPlayRecordOpenHelper.a((UGCHistoricalPlayRecordOpenHelper)object5, string15, (Integer)object4, string11, (String)object2, string2, string12, string13, string14, (String)object3, this);
                if (object5 == object6) {
                    return object6;
                }
            }
            return Unit.a;
        }
        return Unit.a;
    }
}

