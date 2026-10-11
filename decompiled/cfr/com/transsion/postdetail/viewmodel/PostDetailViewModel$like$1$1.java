/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import bh.b$a;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.moviedetailapi.bean.LikeBean;
import com.transsion.postdetail.viewmodel.PostDetailViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;
import okhttp3.RequestBody;
import ty.b;
import vg.a;

final class PostDetailViewModel$like$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $postId;
    final /* synthetic */ int $reqType;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ PostDetailViewModel this$0;

    PostDetailViewModel$like$1$1(String string2, int n8, PostDetailViewModel postDetailViewModel, Continuation continuation) {
        this.$postId = string2;
        this.$reqType = n8;
        this.this$0 = postDetailViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$postId;
        int n8 = this.$reqType;
        PostDetailViewModel postDetailViewModel = this.this$0;
        PostDetailViewModel$like$1$1 postDetailViewModel$like$1$1 = new PostDetailViewModel$like$1$1(string2, n8, postDetailViewModel, continuation);
        postDetailViewModel$like$1$1.L$0 = object;
        return postDetailViewModel$like$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (PostDetailViewModel$like$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PostDetailViewModel$like$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block10: {
            Object object2;
            Object object3;
            Object object4;
            int n8;
            int n9;
            Object object5;
            block11: {
                String string2;
                int n10;
                block7: {
                    block8: {
                        block9: {
                            object5 = IntrinsicsKt.f();
                            n9 = this.label;
                            n8 = 2;
                            n10 = 1;
                            if (n9 == 0) break block7;
                            if (n9 == n10) break block8;
                            if (n9 != n8) break block9;
                            ResultKt.b(object);
                            break block10;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    object4 = (String)this.L$1;
                    object3 = (c)this.L$0;
                    ResultKt.b(object);
                    break block11;
                }
                ResultKt.b(object);
                object = (c)this.L$0;
                object4 = new JsonObject();
                String string3 = this.$postId;
                ((JsonObject)object4).addProperty("postId", string3);
                int n11 = this.$reqType;
                object2 = Boxing.d(n11);
                string3 = "reqType";
                ((JsonObject)object4).addProperty(string3, (Number)object2);
                object2 = this.$postId;
                if (object2 != null) {
                    object2 = b.a.a();
                    int n12 = this.$reqType;
                    string2 = this.$postId;
                    ((b)object2).g(n12, string2);
                }
                object2 = bh.b.a;
                object4 = ((JsonElement)object4).toString();
                string3 = "toString(...)";
                Intrinsics.g(object4, string3);
                object4 = ((b$a)object2).a(object4);
                if (object4 == null) break block10;
                object2 = this.this$0;
                string3 = this.$postId;
                object2 = PostDetailViewModel.j((PostDetailViewModel)object2);
                string2 = a.a.a();
                this.L$0 = object;
                this.L$1 = string3;
                this.label = n10;
                if ((object4 = object2.c(string2, (RequestBody)object4, this)) == object5) {
                    return object5;
                }
                object3 = object;
                object = object4;
                object4 = string3;
            }
            object = (BaseDto)object;
            object2 = (LikeBean)((BaseDto)object).getData();
            if (object2 != null) {
                ((LikeBean)object2).setPostId((String)object4);
            }
            object = ((BaseDto)object).getData();
            n9 = 0;
            object4 = null;
            this.L$0 = null;
            this.L$1 = null;
            this.label = n8;
            if ((object = object3.emit(object, this)) == object5) {
                return object5;
            }
        }
        return Unit.a;
    }
}

