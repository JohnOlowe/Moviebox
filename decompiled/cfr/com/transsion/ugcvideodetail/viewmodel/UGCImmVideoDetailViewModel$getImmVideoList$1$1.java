/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoList;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;
import rv.a;
import rv.a$a;

final class UGCImmVideoDetailViewModel$getImmVideoList$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $collectionId;
    final /* synthetic */ int $endPosition;
    final /* synthetic */ int $startPosition;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ UGCImmVideoDetailViewModel this$0;

    UGCImmVideoDetailViewModel$getImmVideoList$1$1(UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel, String string2, int n8, int n9, Continuation continuation) {
        this.this$0 = uGCImmVideoDetailViewModel;
        this.$collectionId = string2;
        this.$startPosition = n8;
        this.$endPosition = n9;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel = this.this$0;
        String string2 = this.$collectionId;
        int n8 = this.$startPosition;
        int n9 = this.$endPosition;
        UGCImmVideoDetailViewModel$getImmVideoList$1$1 uGCImmVideoDetailViewModel$getImmVideoList$1$1 = new UGCImmVideoDetailViewModel$getImmVideoList$1$1(uGCImmVideoDetailViewModel, string2, n8, n9, continuation);
        uGCImmVideoDetailViewModel$getImmVideoList$1$1.L$0 = object;
        return uGCImmVideoDetailViewModel$getImmVideoList$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (UGCImmVideoDetailViewModel$getImmVideoList$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCImmVideoDetailViewModel$getImmVideoList$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block18: {
            Object object2;
            Object object3;
            int n8;
            Object object4;
            UGCImmVideoDetailViewModel$getImmVideoList$1$1 uGCImmVideoDetailViewModel$getImmVideoList$1$1;
            block17: {
                Object object5;
                String string2;
                int n9;
                Object object6;
                int n10;
                block22: {
                    block21: {
                        int n11;
                        int n12;
                        block20: {
                            int n13;
                            block19: {
                                int n14;
                                block13: {
                                    block14: {
                                        block15: {
                                            int n15;
                                            block16: {
                                                uGCImmVideoDetailViewModel$getImmVideoList$1$1 = this;
                                                object4 = IntrinsicsKt.f();
                                                n15 = this.label;
                                                n8 = 4;
                                                n10 = 3;
                                                n13 = 2;
                                                n14 = 1;
                                                if (n15 == 0) break block13;
                                                if (n15 == n14) break block14;
                                                if (n15 == n13) break block15;
                                                if (n15 != n10) break block16;
                                                object3 = (BaseDto)this.L$1;
                                                object2 = (c)this.L$0;
                                                ResultKt.b(object);
                                                break block17;
                                            }
                                            if (n15 != n8) {
                                                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                throw illegalStateException;
                                            }
                                        }
                                        ResultKt.b(object);
                                        break block18;
                                    }
                                    object3 = (c)this.L$0;
                                    ResultKt.b(object);
                                    object2 = object3;
                                    object3 = object;
                                    break block19;
                                }
                                ResultKt.b(object);
                                Object object7 = object3 = this.L$0;
                                object7 = (c)object3;
                                object3 = UGCImmVideoDetailViewModel.t0(this.this$0);
                                object6 = this.$collectionId;
                                n9 = this.$startPosition;
                                n12 = this.$endPosition;
                                this.L$0 = object7;
                                this.label = n14;
                                int n16 = 24;
                                object2 = object6;
                                n11 = n9;
                                n9 = n12;
                                n12 = 0;
                                string2 = null;
                                object3 = a$a.j((a)object3, (String)object6, n11, n9, 0, null, this, n16, null);
                                if (object3 == object4) {
                                    return object4;
                                }
                                object2 = object7;
                            }
                            object3 = (BaseDto)object3;
                            object6 = ((BaseDto)object3).getCode();
                            object5 = "0";
                            n11 = Intrinsics.c(object6, object5);
                            if (n11 != 0) break block20;
                            uGCImmVideoDetailViewModel$getImmVideoList$1$1.L$0 = null;
                            uGCImmVideoDetailViewModel$getImmVideoList$1$1.label = n13;
                            object3 = object2.emit(null, uGCImmVideoDetailViewModel$getImmVideoList$1$1);
                            if (object3 == object4) {
                                return object4;
                            }
                            break block18;
                        }
                        object6 = (UGCVideoList)((BaseDto)object3).getData();
                        if (object6 != null) {
                            object6 = ((UGCVideoList)object6).getItems();
                        } else {
                            n11 = 0;
                            object6 = null;
                        }
                        object6 = (Collection)object6;
                        if (object6 == null || (n11 = (int)(object6.isEmpty() ? 1 : 0)) != 0) break block17;
                        object6 = (UGCVideoList)((BaseDto)object3).getData();
                        if (object6 == null || (object6 = ((UGCVideoList)object6).getItems()) == null) break block21;
                        object6 = (Iterable)object6;
                        object5 = new ArrayList();
                        object6 = object6.iterator();
                        while ((n12 = (int)(object6.hasNext() ? 1 : 0)) != 0) {
                            string2 = ((UGCVideo)object6.next()).getUgcVideoId();
                            if (string2 == null) continue;
                            object5.add(string2);
                        }
                        object6 = CollectionsKt.U0((Collection)object5);
                        if (object6 != null) break block22;
                    }
                    object6 = new ArrayList();
                }
                object5 = object6;
                object5 = (Collection)object6;
                n9 = object5.isEmpty() ? 1 : 0;
                if (n9 == 0) {
                    object5 = uGCImmVideoDetailViewModel$getImmVideoList$1$1.this$0.z();
                    string2 = uGCImmVideoDetailViewModel$getImmVideoList$1$1.$collectionId;
                    uGCImmVideoDetailViewModel$getImmVideoList$1$1.L$0 = object2;
                    uGCImmVideoDetailViewModel$getImmVideoList$1$1.L$1 = object3;
                    uGCImmVideoDetailViewModel$getImmVideoList$1$1.label = n10;
                    if ((object6 = object5.a(string2, (List)object6, uGCImmVideoDetailViewModel$getImmVideoList$1$1)) == object4) {
                        return object4;
                    }
                }
            }
            object3 = ((BaseDto)object3).getData();
            uGCImmVideoDetailViewModel$getImmVideoList$1$1.L$0 = null;
            uGCImmVideoDetailViewModel$getImmVideoList$1$1.L$1 = null;
            uGCImmVideoDetailViewModel$getImmVideoList$1$1.label = n8;
            object3 = object2.emit(object3, uGCImmVideoDetailViewModel$getImmVideoList$1$1);
            if (object3 == object4) {
                return object4;
            }
        }
        return Unit.a;
    }
}

