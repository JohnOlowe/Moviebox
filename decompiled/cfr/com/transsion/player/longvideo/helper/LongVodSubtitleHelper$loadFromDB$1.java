/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.helper;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.player.longvideo.helper.LongVodSubtitleHelper;
import com.transsion.player.longvideo.helper.LongVodSubtitleHelper$loadFromDB$1$3;
import com.transsion.subtitle.h;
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
import lg.a$a;

final class LongVodSubtitleHelper$loadFromDB$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ DownloadBean $bean;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ LongVodSubtitleHelper this$0;

    LongVodSubtitleHelper$loadFromDB$1(DownloadBean downloadBean, LongVodSubtitleHelper longVodSubtitleHelper, Continuation continuation) {
        this.$bean = downloadBean;
        this.this$0 = longVodSubtitleHelper;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadBean downloadBean = this.$bean;
        LongVodSubtitleHelper longVodSubtitleHelper = this.this$0;
        object = new LongVodSubtitleHelper$loadFromDB$1(downloadBean, longVodSubtitleHelper, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LongVodSubtitleHelper$loadFromDB$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LongVodSubtitleHelper$loadFromDB$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        Object object6;
        int n8;
        int n9;
        Object object7;
        block17: {
            block18: {
                block13: {
                    int n10;
                    block16: {
                        block14: {
                            int n11;
                            block15: {
                                int n12;
                                block10: {
                                    block11: {
                                        block12: {
                                            object7 = IntrinsicsKt.f();
                                            n9 = this.label;
                                            n8 = 4;
                                            n10 = 3;
                                            n11 = 2;
                                            n12 = 1;
                                            if (n9 == 0) break block10;
                                            if (n9 == n12) break block11;
                                            if (n9 == n11) break block12;
                                            if (n9 != n10) {
                                                if (n9 == n8) {
                                                    ResultKt.b(object);
                                                    return Unit.a;
                                                }
                                                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                throw object;
                                            }
                                            object6 = (DownloadBean)this.L$1;
                                            object5 = (List)this.L$0;
                                            ResultKt.b(object);
                                            break block13;
                                        }
                                        object6 = (DownloadBean)this.L$1;
                                        object5 = (List)this.L$0;
                                        ResultKt.b(object);
                                        break block14;
                                    }
                                    ResultKt.b(object);
                                    break block15;
                                }
                                ResultKt.b(object);
                                object = h.a.b();
                                object6 = this.$bean.getSubtitleResId();
                                this.label = n12;
                                object = object.a((String)object6, this);
                                if (object == object7) {
                                    return object7;
                                }
                            }
                            object = (List)object;
                            object6 = this.$bean;
                            n9 = ((DownloadBean)object6).isUGCVideo() ? 1 : 0;
                            if (n9 == 0) break block16;
                            object6 = this.$bean.getUgcVideoCollectionId();
                            if (object6 == null) break block17;
                            object5 = this.$bean;
                            object4 = LongVodSubtitleHelper.C(this.this$0);
                            this.L$0 = object;
                            this.L$1 = object5;
                            this.label = n11;
                            if ((object6 = object4.c((String)object6, this)) == object7) {
                                return object7;
                            }
                            Object object8 = object5;
                            object5 = object;
                            object = object6;
                            object6 = object8;
                        }
                        object = (UGCVideoDetailPlayBean)object;
                        object = object != null ? ((UGCVideoDetailPlayBean)object).getSubtitleSelectId() : null;
                        ((DownloadBean)object6).setSubtitleSelectId((String)object);
                        break block18;
                    }
                    object6 = this.$bean.getSubjectId();
                    if (object6 == null) break block17;
                    object3 = this.$bean;
                    object4 = LongVodSubtitleHelper.D(this.this$0);
                    this.L$0 = object;
                    this.L$1 = object3;
                    this.label = n10;
                    if ((object6 = object4.c((String)object6, this)) == object7) {
                        return object7;
                    }
                    object5 = object;
                    object = object6;
                    object6 = object3;
                }
                object = (VideoDetailPlayBean)object;
                object = object != null ? ((VideoDetailPlayBean)object).getSubtitleSelectId() : null;
                ((DownloadBean)object6).setSubtitleSelectId((String)object);
            }
            object = object5;
        }
        object6 = LongVodSubtitleHelper.z(this.this$0);
        object5 = this.$bean.getSubtitleSelectId();
        object6.f((String)object5);
        a$a a$a = a.a;
        object6 = this.$bean;
        n9 = ((DownloadBean)object6).isUGCVideo() ? 1 : 0;
        object5 = this.$bean.getSubtitleSelectId();
        object3 = this.$bean.getSubjectId();
        object4 = this.$bean.getSubtitleResId();
        if (object != null) {
            int n13 = object.size();
            object2 = Boxing.d(n13);
        } else {
            boolean bl = false;
            object2 = null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("loadFromDB ,isUGCVideo:");
        stringBuilder.append(n9 != 0);
        stringBuilder.append(",subtitleSelectId:");
        stringBuilder.append((String)object5);
        stringBuilder.append(", subjectId:");
        stringBuilder.append((String)object3);
        stringBuilder.append(", id:");
        stringBuilder.append((String)object4);
        stringBuilder.append(", size:");
        stringBuilder.append(object2);
        String string2 = stringBuilder.toString();
        int n14 = 4;
        object2 = "LongVodPlayerView";
        a$a.f(a$a, (String)object2, string2, false, n14, null);
        object6 = y0.c();
        object3 = this.this$0;
        object4 = this.$bean;
        object5 = new LongVodSubtitleHelper$loadFromDB$1$3((List)object, (LongVodSubtitleHelper)object3, (DownloadBean)object4, null);
        this.L$0 = null;
        this.L$1 = null;
        this.label = n8;
        object = i.g((CoroutineContext)object6, (Function2)object5, this);
        if (object != object7) return Unit.a;
        return object7;
    }
}

