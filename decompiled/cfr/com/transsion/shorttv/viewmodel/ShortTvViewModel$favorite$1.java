/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.viewmodel;

import androidx.lifecycle.b0;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.shorttv.bean.ShortTVFavInfo;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import js.g;
import js.h;
import js.i;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import okhttp3.MediaType;
import okhttp3.MediaType$Companion;
import okhttp3.RequestBody;
import okhttp3.RequestBody$Companion;
import org.json.JSONObject;
import os.a;
import os.a$a;
import uy.c;

final class ShortTvViewModel$favorite$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $favorite;
    final /* synthetic */ ShortTVFavInfo $favoriteInfo;
    final /* synthetic */ Subject $subjectDetail;
    final /* synthetic */ String $subjectId;
    int label;
    final /* synthetic */ ShortTvViewModel this$0;

    ShortTvViewModel$favorite$1(ShortTvViewModel shortTvViewModel, Subject subject, String string2, boolean bl, ShortTVFavInfo shortTVFavInfo, Continuation continuation) {
        this.this$0 = shortTvViewModel;
        this.$subjectDetail = subject;
        this.$subjectId = string2;
        this.$favorite = bl;
        this.$favoriteInfo = shortTVFavInfo;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShortTvViewModel shortTvViewModel = this.this$0;
        Subject subject = this.$subjectDetail;
        String string2 = this.$subjectId;
        boolean bl = this.$favorite;
        ShortTVFavInfo shortTVFavInfo = this.$favoriteInfo;
        object = new ShortTvViewModel$favorite$1(shortTvViewModel, subject, string2, bl, shortTVFavInfo, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvViewModel$favorite$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvViewModel$favorite$1)object).invokeSuspend(object2);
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
        int n8;
        Object object5;
        Throwable throwable2;
        Object object6;
        Object object7;
        Object object8;
        int n9;
        Object object9;
        block14: {
            block13: {
                int n10 = 1;
                object9 = IntrinsicsKt.f();
                n9 = this.label;
                if (n9 != 0) {
                    if (n9 != n10) {
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    try {
                        ResultKt.b(object);
                        break block13;
                    }
                    finally {
                        break block14;
                    }
                }
                ResultKt.b(object);
                object = this.$subjectId;
                n9 = this.$favorite ? 1 : 0;
                object8 = this.this$0;
                try {
                    object7 = Result.Companion;
                    object7 = new JSONObject();
                    object6 = "subjectId";
                    ((JSONObject)object7).put((String)object6, object);
                    object = "action";
                    n9 ^= n10;
                }
                catch (Throwable throwable2) {}
                ((JSONObject)object7).put((String)object, n9);
                object6 = ShortTvViewModel.t((ShortTvViewModel)object8);
                object = RequestBody.Companion;
                object5 = ((JSONObject)object7).toString();
                object8 = "toString(...)";
                Intrinsics.g(object5, (String)object8);
                object8 = MediaType.Companion;
                object7 = "application/json";
                object8 = ((MediaType$Companion)object8).parse((String)object7);
                RequestBody requestBody = ((RequestBody$Companion)object).create((String)object5, (MediaType)object8);
                this.label = n10;
                n8 = 0;
                object4 = null;
                int n11 = 2;
                object3 = this;
                object = a$a.a((a)object6, requestBody, null, this, n11, null);
                if (object != object9) break block13;
                return object9;
            }
            object = (BaseDto)object;
            return Result.constructor-impl(object);
        }
        object9 = Result.Companion;
        object = Result.constructor-impl(ResultKt.a(throwable2));
        object9 = this.$favoriteInfo;
        n9 = this.$favorite ? 1 : 0;
        object8 = this.this$0;
        object7 = this.$subjectId;
        int n12 = Result.isSuccess-impl(object);
        if (n12 != 0) {
            int n13;
            object6 = object;
            object6 = (BaseDto)object;
            n12 = ((ShortTVFavInfo)object9).getHasFavorite();
            if (n12 != (n13 = n9 ^ 1)) {
                n12 = n9 ^ 1;
                ((ShortTVFavInfo)object9).setHasFavorite(n12 != 0);
                long l8 = 0L;
                long l9 = 1L;
                if (n9 != 0) {
                    String string2 = ((ShortTVFavInfo)object9).getFavoriteNum();
                    long l10 = string2 != null ? Long.parseLong(string2) : l9;
                    object4 = String.valueOf(l10 -= l9);
                    ((ShortTVFavInfo)object9).setFavoriteNum((String)object4);
                } else {
                    String string3 = ((ShortTVFavInfo)object9).getFavoriteNum();
                    long l11 = string3 != null ? Long.parseLong(string3) : l8;
                    object4 = String.valueOf(l11 += l9);
                    ((ShortTVFavInfo)object9).setFavoriteNum((String)object4);
                }
                object4 = ShortTvViewModel.x((ShortTvViewModel)object8);
                boolean bl = n9 ^ 1;
                object3 = Boxing.a(bl);
                ((b0)object4).q(object3);
                object4 = ShortTvViewModel.y((ShortTvViewModel)object8);
                object5 = n9 == 0 ? g.a : h.a;
                ((b0)object4).q(object5);
                n8 = ((ShortTVFavInfo)object9).getHasFavorite();
                object4 = String.valueOf(((ShortTVFavInfo)object9).getFavoriteNum());
                object5 = new c((String)object7, (n10 ^= n8) != 0, (String)object4);
                object2 = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
                object4 = c.class.getName();
                object3 = "getName(...)";
                Intrinsics.g(object4, (String)object3);
                ((FlowEventBus)object2).postEvent((String)object4, object5, l8);
                ShortTvViewModel.I((ShortTvViewModel)object8, (String)object7, (ShortTVFavInfo)object9);
            }
        }
        object2 = this.this$0;
        boolean bl = this.$favorite;
        if ((object = Result.exceptionOrNull-impl(object)) != null) {
            object = ShortTvViewModel.x((ShortTvViewModel)object2);
            object9 = Boxing.a(bl);
            ((b0)object).q(object9);
            object = ShortTvViewModel.y((ShortTvViewModel)object2);
            object2 = i.a;
            ((b0)object).q(object2);
        }
        this.this$0.x0();
        return Unit.a;
    }
}

