/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.ugcvideodetail.viewmodel.UGCLocalVideoDetailViewModel;
import com.transsnet.downloader.manager.DownloadEsHelper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.c;

final class UGCLocalVideoDetailViewModel$getPlayInfo$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $resourceId;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ UGCLocalVideoDetailViewModel this$0;

    UGCLocalVideoDetailViewModel$getPlayInfo$1$1(String string2, UGCLocalVideoDetailViewModel uGCLocalVideoDetailViewModel, Continuation continuation) {
        this.$resourceId = string2;
        this.this$0 = uGCLocalVideoDetailViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$resourceId;
        UGCLocalVideoDetailViewModel uGCLocalVideoDetailViewModel = this.this$0;
        UGCLocalVideoDetailViewModel$getPlayInfo$1$1 uGCLocalVideoDetailViewModel$getPlayInfo$1$1 = new UGCLocalVideoDetailViewModel$getPlayInfo$1$1(string2, uGCLocalVideoDetailViewModel, continuation);
        uGCLocalVideoDetailViewModel$getPlayInfo$1$1.L$0 = object;
        return uGCLocalVideoDetailViewModel$getPlayInfo$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (UGCLocalVideoDetailViewModel$getPlayInfo$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCLocalVideoDetailViewModel$getPlayInfo$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block11: {
            Object object2;
            Object object3;
            int n8;
            int n9;
            Object object4;
            block14: {
                block12: {
                    String string2;
                    Object object5;
                    Object object6;
                    block13: {
                        int n10;
                        block7: {
                            block8: {
                                block9: {
                                    block10: {
                                        object4 = IntrinsicsKt.f();
                                        int n11 = this.label;
                                        n9 = 3;
                                        n8 = 2;
                                        n10 = 1;
                                        if (n11 == 0) break block7;
                                        if (n11 == n10) break block8;
                                        if (n11 == n8) break block9;
                                        if (n11 != n9) break block10;
                                        ResultKt.b(object);
                                        break block11;
                                    }
                                    object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    throw object;
                                }
                                object3 = (DownloadBean)this.L$1;
                                object2 = (c)this.L$0;
                                ResultKt.b(object);
                                break block12;
                            }
                            object3 = (c)this.L$0;
                            ResultKt.b(object);
                            break block13;
                        }
                        ResultKt.b(object);
                        object = (c)this.L$0;
                        object3 = DownloadEsHelper.m.a();
                        object6 = this.$resourceId;
                        this.L$0 = object;
                        this.label = n10;
                        object3 = ((DownloadEsHelper)object3).p((String)object6, this);
                        if (object3 == object4) {
                            return object4;
                        }
                        object5 = object3;
                        object3 = object;
                        object = object5;
                    }
                    object = (DownloadBean)object;
                    if (object == null || (string2 = ((DownloadBean)object).getUgcVideoId()) == null) break block14;
                    object6 = UGCLocalVideoDetailViewModel.c(this.this$0);
                    this.L$0 = object3;
                    this.L$1 = object;
                    this.label = n8;
                    object2 = object6.r(string2, this);
                    if (object2 == object4) {
                        return object4;
                    }
                    object5 = object3;
                    object3 = object;
                    object = object2;
                    object2 = object5;
                }
                object = (UGCVideoDetailPlayBean)object;
                if (object != null) {
                    long l8 = ((UGCVideoDetailPlayBean)object).getProgress();
                    ((DownloadBean)object3).setReadProgress(l8);
                }
                object = object3;
                object3 = object2;
            }
            n8 = 0;
            object2 = null;
            this.L$0 = null;
            this.L$1 = null;
            this.label = n9;
            if ((object = object3.emit(object, this)) == object4) {
                return object4;
            }
        }
        return Unit.a;
    }
}

