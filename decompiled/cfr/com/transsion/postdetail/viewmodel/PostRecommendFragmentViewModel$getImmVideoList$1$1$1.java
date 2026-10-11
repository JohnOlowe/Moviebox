/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.postdetail.viewmodel.PostRecommendFragmentViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;
import okhttp3.RequestBody;
import vg.a;

final class PostRecommendFragmentViewModel$getImmVideoList$1$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ RequestBody $it;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PostRecommendFragmentViewModel this$0;

    PostRecommendFragmentViewModel$getImmVideoList$1$1$1(PostRecommendFragmentViewModel postRecommendFragmentViewModel, RequestBody requestBody, Continuation continuation) {
        this.this$0 = postRecommendFragmentViewModel;
        this.$it = requestBody;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PostRecommendFragmentViewModel postRecommendFragmentViewModel = this.this$0;
        RequestBody requestBody = this.$it;
        PostRecommendFragmentViewModel$getImmVideoList$1$1$1 postRecommendFragmentViewModel$getImmVideoList$1$1$1 = new PostRecommendFragmentViewModel$getImmVideoList$1$1$1(postRecommendFragmentViewModel, requestBody, continuation);
        postRecommendFragmentViewModel$getImmVideoList$1$1$1.L$0 = object;
        return postRecommendFragmentViewModel$getImmVideoList$1$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (PostRecommendFragmentViewModel$getImmVideoList$1$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PostRecommendFragmentViewModel$getImmVideoList$1$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block8: {
            String string2;
            Object object2;
            int n8;
            int n9;
            int n10;
            Object object3;
            block9: {
                block6: {
                    block7: {
                        object3 = IntrinsicsKt.f();
                        int n11 = this.label;
                        n10 = 3;
                        n9 = 2;
                        n8 = 1;
                        if (n11 == 0) break block6;
                        if (n11 == n8) break block7;
                        if (n11 != n9 && n11 != n10) {
                            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw object;
                        }
                        ResultKt.b(object);
                        break block8;
                    }
                    object2 = (c)this.L$0;
                    ResultKt.b(object);
                    break block9;
                }
                ResultKt.b(object);
                object2 = object = this.L$0;
                object2 = (c)object;
                object = PostRecommendFragmentViewModel.e(this.this$0);
                string2 = a.a.a();
                RequestBody requestBody = this.$it;
                this.L$0 = object2;
                this.label = n8;
                object = object.h(string2, requestBody, this);
                if (object == object3) {
                    return object3;
                }
            }
            object = (BaseDto)object;
            String string3 = ((BaseDto)object).getCode();
            n8 = Intrinsics.c(string3, "0") ? 1 : 0;
            string2 = null;
            if (n8 == 0) {
                this.L$0 = null;
                this.label = n9;
                object = object2.emit(null, this);
                if (object == object3) {
                    return object3;
                }
            } else {
                object = ((BaseDto)object).getData();
                this.L$0 = null;
                this.label = n10;
                if ((object = object2.emit(object, this)) == object3) {
                    return object3;
                }
            }
        }
        return Unit.a;
    }
}

