/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.ui.viewmodel;

import androidx.lifecycle.b0;
import bh.b;
import bh.b$a;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.shorttv._channel.model.ShortTvCategoryBean;
import com.transsion.shorttv._channel.ui.viewmodel.ShortTvCategoryViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import okhttp3.RequestBody;
import vg.a;
import vg.a$a;

final class ShortTvCategoryViewModel$getCategoryList$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $type;
    Object L$0;
    int label;
    final /* synthetic */ ShortTvCategoryViewModel this$0;

    ShortTvCategoryViewModel$getCategoryList$1(String string2, ShortTvCategoryViewModel shortTvCategoryViewModel, Continuation continuation) {
        this.$type = string2;
        this.this$0 = shortTvCategoryViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$type;
        ShortTvCategoryViewModel shortTvCategoryViewModel = this.this$0;
        object = new ShortTvCategoryViewModel$getCategoryList$1(string2, shortTvCategoryViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvCategoryViewModel$getCategoryList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvCategoryViewModel$getCategoryList$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            object3 = (ShortTvCategoryViewModel)this.L$0;
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = new JsonObject();
            object2 = "type";
            Object object4 = this.$type;
            ((JsonObject)object).addProperty((String)object2, (String)object4);
            object2 = "page";
            object4 = this.this$0;
            int n10 = ((ShortTvCategoryViewModel)object4).k();
            object4 = Boxing.d(n10);
            ((JsonObject)object).addProperty((String)object2, (Number)object4);
            object2 = "perPage";
            object4 = this.this$0;
            n10 = ShortTvCategoryViewModel.e((ShortTvCategoryViewModel)object4);
            object4 = Boxing.d(n10);
            ((JsonObject)object).addProperty((String)object2, (Number)object4);
            object2 = b.a;
            object = ((JsonElement)object).toString();
            object4 = "toString(...)";
            Intrinsics.g(object, (String)object4);
            object = ((b$a)object2).a(object);
            if (object == null) return Unit.a;
            object2 = this.this$0;
            object4 = ShortTvCategoryViewModel.f((ShortTvCategoryViewModel)object2);
            Object object5 = a.a;
            object5 = ((a$a)object5).a();
            this.L$0 = object2;
            this.label = n9;
            if ((object = object4.c((String)object5, (RequestBody)object, this)) == object3) {
                return object3;
            }
            object3 = object2;
        }
        try {
            object = (BaseDto)object;
            object2 = ((BaseDto)object).getData();
            object2 = (ShortTvCategoryBean)object2;
            ShortTvCategoryViewModel.g((ShortTvCategoryViewModel)object3, (ShortTvCategoryBean)object2);
            object2 = ((ShortTvCategoryViewModel)object3).j();
            ((b0)object2).n(object);
            int n11 = ((ShortTvCategoryViewModel)object3).k();
            n8 = n11 + 1;
            ((ShortTvCategoryViewModel)object3).o(n8);
            Boxing.d(n11);
            return Unit.a;
        }
        catch (Exception exception) {}
        object3 = this.this$0.j();
        object2 = new BaseDto();
        ((b0)object3).n(object2);
        exception.printStackTrace();
        return Unit.a;
    }
}

