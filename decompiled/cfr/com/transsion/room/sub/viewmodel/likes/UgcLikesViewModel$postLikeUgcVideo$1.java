/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.viewmodel.likes;

import androidx.lifecycle.b0;
import bh.b;
import bh.b$a;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.room.sub.viewmodel.likes.UgcLikesViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a$a;
import okhttp3.RequestBody;
import vg.a;

final class UgcLikesViewModel$postLikeUgcVideo$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $isLike;
    final /* synthetic */ String $ugcVideoId;
    Object L$0;
    int label;
    final /* synthetic */ UgcLikesViewModel this$0;

    UgcLikesViewModel$postLikeUgcVideo$1(String string2, boolean bl, UgcLikesViewModel ugcLikesViewModel, Continuation continuation) {
        this.$ugcVideoId = string2;
        this.$isLike = bl;
        this.this$0 = ugcLikesViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$ugcVideoId;
        boolean bl = this.$isLike;
        UgcLikesViewModel ugcLikesViewModel = this.this$0;
        object = new UgcLikesViewModel$postLikeUgcVideo$1(string2, bl, ugcLikesViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UgcLikesViewModel$postLikeUgcVideo$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UgcLikesViewModel$postLikeUgcVideo$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3;
        Object object4;
        Object object5 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            object5 = (UgcLikesViewModel)this.L$0;
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = new JsonObject();
            object4 = "ugcVideoId";
            object3 = this.$ugcVideoId;
            ((JsonObject)object).addProperty((String)object4, (String)object3);
            n8 = this.$isLike ^ n9;
            object3 = "reqType";
            object4 = Boxing.d(n8);
            ((JsonObject)object).addProperty((String)object3, (Number)object4);
            object4 = b.a;
            object = ((JsonElement)object).toString();
            object3 = "toString(...)";
            Intrinsics.g(object, (String)object3);
            object = ((b$a)object4).a(object);
            if (object == null) return Unit.a;
            object4 = this.this$0;
            object3 = UgcLikesViewModel.d((UgcLikesViewModel)object4);
            object2 = a.a;
            object2 = ((vg.a$a)object2).a();
            this.L$0 = object4;
            this.label = n9;
            if ((object = object3.a((String)object2, (RequestBody)object, this)) == object5) {
                return object5;
            }
            object5 = object4;
        }
        try {
            object = (BaseDto)object;
            object5 = ((UgcLikesViewModel)object5).e();
            object = ((BaseDto)object).getData();
            ((b0)object5).n(object);
            return Unit.a;
        }
        catch (Exception exception) {}
        exception.printStackTrace();
        object5 = lg.a.a;
        object4 = UgcLikesViewModel.class.getSimpleName();
        Intrinsics.g(object4, "getSimpleName(...)");
        String string2 = exception.getMessage();
        object3 = new StringBuilder();
        object2 = "exceptionHandler ";
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append(string2);
        string2 = ((StringBuilder)object3).toString();
        ((a$a)object5).i((String)object4, string2, n9 != 0);
        return Unit.a;
    }
}

