/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment.preload;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.ui.fragment.preload.VideoDataLoader;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;
import vg.a;

final class VideoDataLoader$loadDataFromService$1$1
extends SuspendLambda
implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ VideoDataLoader this$0;

    VideoDataLoader$loadDataFromService$1$1(VideoDataLoader videoDataLoader, Continuation continuation) {
        this.this$0 = videoDataLoader;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        VideoDataLoader videoDataLoader = this.this$0;
        VideoDataLoader$loadDataFromService$1$1 videoDataLoader$loadDataFromService$1$1 = new VideoDataLoader$loadDataFromService$1$1(videoDataLoader, continuation);
        videoDataLoader$loadDataFromService$1$1.L$0 = object;
        return videoDataLoader$loadDataFromService$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (VideoDataLoader$loadDataFromService$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((VideoDataLoader$loadDataFromService$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block8: {
            String string2;
            Object object2;
            Object object3;
            int n8;
            int n9;
            Object object4;
            int n10;
            block9: {
                block6: {
                    block7: {
                        n10 = 1;
                        object4 = IntrinsicsKt.f();
                        int n11 = this.label;
                        n9 = 3;
                        n8 = 2;
                        if (n11 == 0) break block6;
                        if (n11 == n10) break block7;
                        if (n11 != n8 && n11 != n9) {
                            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw object;
                        }
                        ResultKt.b(object);
                        break block8;
                    }
                    object3 = (c)this.L$0;
                    ResultKt.b(object);
                    break block9;
                }
                ResultKt.b(object);
                object3 = object = this.L$0;
                object3 = (c)object;
                object = VideoDataLoader.l(this.this$0);
                object2 = a.a.a();
                string2 = this.this$0.m();
                this.L$0 = object3;
                this.label = n10;
                object = object.a((String)object2, string2, this);
                if (object == object4) {
                    return object4;
                }
            }
            object = (BaseDto)object;
            object2 = ((BaseDto)object).getData();
            string2 = null;
            if (object2 == null) {
                this.L$0 = null;
                this.label = n8;
                object = object3.emit(null, this);
                if (object == object4) {
                    return object4;
                }
            } else {
                object = ((BaseDto)object).getData();
                Intrinsics.f(object, "null cannot be cast to non-null type com.transsion.moviedetailapi.bean.PostSubjectItem");
                object = (PostSubjectItem)object;
                object2 = new PostSubjectItem[n10];
                object2[0] = object;
                object = CollectionsKt.q(object2);
                Boolean bl = Boxing.a(false);
                Integer n12 = Boxing.d(0);
                Integer n13 = Boxing.d(n10);
                String string3 = "1";
                String string4 = "1";
                object2 = new Pager(bl, string3, string4, n12, n13);
                PostSubjectBean postSubjectBean = new PostSubjectBean((List)object, (Pager)object2, null, null);
                this.L$0 = null;
                this.label = n9;
                object = object3.emit(postSubjectBean, this);
                if (object == object4) {
                    return object4;
                }
            }
        }
        return Unit.a;
    }
}

