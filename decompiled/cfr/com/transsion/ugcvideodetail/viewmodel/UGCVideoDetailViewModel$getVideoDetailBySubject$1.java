/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import androidx.lifecycle.b0;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a$a;
import rv.a;

final class UGCVideoDetailViewModel$getVideoDetailBySubject$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $subjectId;
    Object L$0;
    int label;
    final /* synthetic */ UGCVideoDetailViewModel this$0;

    UGCVideoDetailViewModel$getVideoDetailBySubject$1(UGCVideoDetailViewModel uGCVideoDetailViewModel, String string2, Continuation continuation) {
        this.this$0 = uGCVideoDetailViewModel;
        this.$subjectId = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        UGCVideoDetailViewModel uGCVideoDetailViewModel = this.this$0;
        String string2 = this.$subjectId;
        object = new UGCVideoDetailViewModel$getVideoDetailBySubject$1(uGCVideoDetailViewModel, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCVideoDetailViewModel$getVideoDetailBySubject$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCVideoDetailViewModel$getVideoDetailBySubject$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        int n8;
        Object object2;
        int n9;
        String string2;
        String string3;
        Object object3;
        int n10;
        Object object4;
        boolean bl;
        int n11;
        Object object5;
        block25: {
            block22: {
                block21: {
                    block16: {
                        int n12;
                        block20: {
                            int n13;
                            block24: {
                                block19: {
                                    Throwable throwable2;
                                    block23: {
                                        block18: {
                                            block17: {
                                                object5 = IntrinsicsKt.f();
                                                n13 = this.label;
                                                n11 = 2;
                                                bl = false;
                                                object4 = null;
                                                n10 = 1;
                                                if (n13 != 0) {
                                                    if (n13 != n10) {
                                                        if (n13 != n11) {
                                                            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                            throw object;
                                                        }
                                                        object5 = (UGCVideo)this.L$0;
                                                        ResultKt.b(object);
                                                        break block16;
                                                    }
                                                    ResultKt.b(object);
                                                    break block17;
                                                }
                                                ResultKt.b(object);
                                                try {
                                                    object = this.this$0;
                                                    object3 = UGCVideoDetailViewModel.h((UGCVideoDetailViewModel)object);
                                                    string3 = this.$subjectId;
                                                    this.label = n10;
                                                    string2 = null;
                                                    n9 = 2;
                                                    object = rv.a$a.e((a)object3, string3, null, this, n9, null);
                                                    if (object != object5) break block17;
                                                    return object5;
                                                }
                                                catch (Throwable throwable2) {}
                                            }
                                            object = (BaseDto)object;
                                            object2 = ((BaseDto)object).getCode();
                                            object3 = "0";
                                            n13 = Intrinsics.c(object2, object3) ? 1 : 0;
                                            if (n13 != 0) break block18;
                                            break block19;
                                            break block23;
                                        }
                                        object = ((BaseDto)object).getData();
                                        object = (UGCVideo)object;
                                        break block24;
                                    }
                                    object3 = lg.a.a;
                                    object2 = new StringBuilder();
                                    ((StringBuilder)object2).append("getVideoDetailBySubject error:");
                                    ((StringBuilder)object2).append(throwable2);
                                    string2 = ((StringBuilder)object2).toString();
                                    n9 = 4;
                                    string3 = "UGCVideoDetailViewModel";
                                    a$a.l((a$a)object3, string3, string2, false, n9, null);
                                }
                                n8 = 0;
                                object = null;
                            }
                            if (object != null) {
                                try {
                                    object2 = ((UGCVideo)object).getUgcVideoId();
                                    break block20;
                                }
                                catch (Throwable throwable) {
                                    object5 = object;
                                    object = throwable;
                                    break block21;
                                }
                            }
                            n13 = 0;
                            object2 = null;
                        }
                        if (object2 == null || (n12 = object2.length()) == 0) break block22;
                        object3 = this.this$0;
                        this.L$0 = object;
                        this.label = n11;
                        if ((object2 = UGCVideoDetailViewModel.e((UGCVideoDetailViewModel)object3, (String)object2, this)) == object5) {
                            return object5;
                        }
                        object5 = object;
                        object = object2;
                    }
                    try {
                        object4 = (UGCVideoPlayInfo)object;
                        object = object5;
                        break block22;
                    }
                    catch (Throwable throwable) {}
                }
                object3 = lg.a.a;
                object2 = new StringBuilder();
                String string4 = "getVideoPlayInfoBySubject error:";
                ((StringBuilder)object2).append(string4);
                ((StringBuilder)object2).append(object);
                string2 = ((StringBuilder)object2).toString();
                n9 = 4;
                string3 = "UGCVideoDetailViewModel";
                a$a.l((a$a)object3, string3, string2, false, n9, null);
                break block25;
            }
            object5 = object;
        }
        UGCVideoDetailViewModel.j(this.this$0).q(object5);
        object = UGCVideoDetailViewModel.l(this.this$0);
        ((b0)object).q(object4);
        if (object5 == null) return Unit.a;
        object = ((UGCVideo)object5).getBelongToCollection();
        if (object == null) return Unit.a;
        object5 = this.this$0;
        object2 = (String)((UGCVideoDetailViewModel)object5).B().f();
        if (object2 == null && (object2 = ((UGCVideoBelongToCollection)object).getCollectionId()) == null) {
            return Unit.a;
        }
        n8 = (object = ((UGCVideoBelongToCollection)object).getPosition()) != null ? (Integer)object : n10;
        n11 = Math.max(n8 + -5, n10);
        bl = UGCVideoDetailViewModel.t((UGCVideoDetailViewModel)object5, (String)object2, n11, n8 += 5);
        if (bl) {
            ((UGCVideoDetailViewModel)object5).X((String)object2, n11, n8, n10 != 0);
            return Unit.a;
        }
        object3 = lg.a.a;
        object5 = new StringBuilder();
        object4 = "Skip duplicate playList request: collectionId=";
        ((StringBuilder)object5).append((String)object4);
        ((StringBuilder)object5).append((String)object2);
        ((StringBuilder)object5).append(", start=");
        ((StringBuilder)object5).append(n11);
        object2 = ", end=";
        ((StringBuilder)object5).append((String)object2);
        ((StringBuilder)object5).append(n8);
        string2 = ((StringBuilder)object5).toString();
        n9 = 4;
        string3 = "UGCVideoDetailViewModel";
        a$a.f((a$a)object3, string3, string2, false, n9, null);
        return Unit.a;
    }
}

