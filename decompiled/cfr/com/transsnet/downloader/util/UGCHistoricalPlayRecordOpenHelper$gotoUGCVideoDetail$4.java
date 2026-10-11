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

final class UGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$4
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $logTag;
    final /* synthetic */ VideoDetailPlayBean $streamVideo;
    final /* synthetic */ UGCVideoDetailPlayBean $ugcVideo;
    int label;

    UGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$4(UGCVideoDetailPlayBean uGCVideoDetailPlayBean, VideoDetailPlayBean videoDetailPlayBean, String string2, Continuation continuation) {
        this.$ugcVideo = uGCVideoDetailPlayBean;
        this.$streamVideo = videoDetailPlayBean;
        this.$logTag = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        UGCVideoDetailPlayBean uGCVideoDetailPlayBean = this.$ugcVideo;
        VideoDetailPlayBean videoDetailPlayBean = this.$streamVideo;
        String string2 = this.$logTag;
        object = new UGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$4(uGCVideoDetailPlayBean, videoDetailPlayBean, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$4)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$4)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block9: {
            block6: {
                String string2;
                String string3;
                String string4;
                Object object2;
                String string5;
                Object object3;
                String string6;
                Object object4;
                Object object5;
                Object object6;
                int n8;
                Object object7;
                UGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$4 uGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$4;
                block8: {
                    UGCHistoricalPlayRecordOpenHelper$a uGCHistoricalPlayRecordOpenHelper$a;
                    block7: {
                        int n9;
                        block4: {
                            block5: {
                                uGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$4 = this;
                                object7 = IntrinsicsKt.f();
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
                        object6 = this.$ugcVideo;
                        if (object6 == null) break block7;
                        object6 = ((UGCVideoDetailPlayBean)object6).getCollectionId();
                        object5 = null;
                        int n10 = 2;
                        object4 = "SINGLE_";
                        string6 = null;
                        n9 = StringsKt.W((String)object6, (String)object4, false, n10, null) ? 1 : 0;
                        if (n9 == 0) {
                            object6 = this.$ugcVideo;
                            string6 = ((UGCVideoDetailPlayBean)object6).getCollectionId();
                        }
                        String string7 = uGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$4.$ugcVideo.getUgcVideoId();
                        String string8 = uGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$4.$ugcVideo.getUgcVideoId();
                        String string9 = uGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$4.$ugcVideo.getType();
                        String string10 = uGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$4.$ugcVideo.getOps();
                        object5 = uGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$4.$ugcVideo;
                        String string11 = ((UGCVideoDetailPlayBean)object5).getVideoStyle();
                        Object object8 = object6;
                        object6 = new UGCHistoricalPlayRecordOpenHelper$a(null, null, string7, string8, string6, string9, string10, string11);
                        break block8;
                    }
                    object6 = this.$streamVideo;
                    if (object6 == null) break block9;
                    object3 = ((VideoDetailPlayBean)object6).getSubjectId();
                    object4 = this.$streamVideo.getSubjectType();
                    string6 = this.$streamVideo.getId();
                    string5 = this.$streamVideo.getOps();
                    object2 = null;
                    string4 = null;
                    string3 = null;
                    string2 = null;
                    object5 = uGCHistoricalPlayRecordOpenHelper$a;
                    uGCHistoricalPlayRecordOpenHelper$a = new UGCHistoricalPlayRecordOpenHelper$a((String)object3, (Integer)object4, string6, null, null, null, string5, null);
                    object6 = uGCHistoricalPlayRecordOpenHelper$a;
                }
                object5 = ((UGCHistoricalPlayRecordOpenHelper$a)object6).a();
                object3 = ((UGCHistoricalPlayRecordOpenHelper$a)object6).b();
                object4 = ((UGCHistoricalPlayRecordOpenHelper$a)object6).c();
                string6 = ((UGCHistoricalPlayRecordOpenHelper$a)object6).d();
                string4 = ((UGCHistoricalPlayRecordOpenHelper$a)object6).e();
                string3 = ((UGCHistoricalPlayRecordOpenHelper$a)object6).f();
                string2 = ((UGCHistoricalPlayRecordOpenHelper$a)object6).g();
                string5 = ((UGCHistoricalPlayRecordOpenHelper$a)object6).h();
                object6 = UGCHistoricalPlayRecordOpenHelper.a;
                object2 = uGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$4.$logTag;
                uGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$4.label = n8;
                Object object9 = object5;
                object5 = object3;
                object3 = object4;
                object4 = string6;
                string6 = string4;
                string4 = string3;
                string3 = string2;
                string2 = string5;
                string5 = object2;
                object2 = this;
                object6 = UGCHistoricalPlayRecordOpenHelper.a((UGCHistoricalPlayRecordOpenHelper)object6, (String)object9, (Integer)object5, (String)object3, (String)object4, string6, string4, string3, string2, string5, this);
                if (object6 == object7) {
                    return object7;
                }
            }
            return Unit.a;
        }
        return Unit.a;
    }
}

