/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.viewmodel.preload;

import android.content.Context;
import androidx.lifecycle.b0;
import com.blankj.utilcode.util.o;
import com.transsion.home.viewmodel.preload.PreloadTrendingBuiltInHelper;
import com.transsion.home.viewmodel.preload.PreloadTrendingData;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import dx.d;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class PreloadTrendingData$preloadVideoCache$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Context $context;
    int label;
    final /* synthetic */ PreloadTrendingData this$0;

    PreloadTrendingData$preloadVideoCache$1(PreloadTrendingData preloadTrendingData, Context context, Continuation continuation) {
        this.this$0 = preloadTrendingData;
        this.$context = context;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PreloadTrendingData preloadTrendingData = this.this$0;
        Context context = this.$context;
        object = new PreloadTrendingData$preloadVideoCache$1(preloadTrendingData, context, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PreloadTrendingData$preloadVideoCache$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PreloadTrendingData$preloadVideoCache$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            block16: {
                ResultKt.b(object);
                object = this.this$0;
                object = PreloadTrendingData.k((PreloadTrendingData)object);
                Object object2 = this.$context;
                object = ((PreloadTrendingBuiltInHelper)object).f((Context)object2);
                if (object == null) break block16;
                n8 = object.length();
                if (n8 <= 0) break block16;
                object2 = PostSubjectItem.class;
                object2 = o.g(object2);
                object = o.e((String)object, (Type)object2);
                object = (List)object;
                object2 = d.a;
                object2 = ((d)object2).d();
                ((b0)object2).n(object);
                object2 = this.this$0;
                object2 = PreloadTrendingData.k((PreloadTrendingData)object2);
                Intrinsics.e(object);
                try {
                    ((PreloadTrendingBuiltInHelper)object2).c((List)object);
                }
                catch (Exception exception) {
                    object2 = a.a;
                    String string2 = exception.getMessage();
                    CharSequence charSequence = new StringBuilder();
                    charSequence.append("preloadVideoCache exception ");
                    charSequence.append(string2);
                    String string3 = charSequence.toString();
                    int n9 = 4;
                    charSequence = "PreloadTrending";
                    a$a.f(object2, (String)charSequence, string3, false, n9, null);
                }
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

