/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv;

import androidx.lifecycle.b0;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.moviedetailapi.bean.ShortTVFavInfo;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.postdetail.shorttv.ShortTvPlayListViewModel;
import com.transsion.postdetail.shorttv.a;
import com.transsion.postdetail.shorttv.a$a;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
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
import uy.c;

final class ShortTvPlayListViewModel$favorite$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $favorite;
    final /* synthetic */ ShortTVFavInfo $favoriteInfo;
    final /* synthetic */ Subject $shortTvInfo;
    int label;
    final /* synthetic */ ShortTvPlayListViewModel this$0;

    ShortTvPlayListViewModel$favorite$1(Subject subject, boolean bl, ShortTvPlayListViewModel shortTvPlayListViewModel, ShortTVFavInfo shortTVFavInfo, Continuation continuation) {
        this.$shortTvInfo = subject;
        this.$favorite = bl;
        this.this$0 = shortTvPlayListViewModel;
        this.$favoriteInfo = shortTVFavInfo;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Subject subject = this.$shortTvInfo;
        boolean bl = this.$favorite;
        ShortTvPlayListViewModel shortTvPlayListViewModel = this.this$0;
        ShortTVFavInfo shortTVFavInfo = this.$favoriteInfo;
        object = new ShortTvPlayListViewModel$favorite$1(subject, bl, shortTvPlayListViewModel, shortTVFavInfo, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvPlayListViewModel$favorite$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvPlayListViewModel$favorite$1)object).invokeSuspend(object2);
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
        String string2;
        Throwable throwable2;
        Object object5;
        Object object6;
        Object object7;
        int n8;
        Object object8;
        block14: {
            block13: {
                int n9 = 1;
                object8 = IntrinsicsKt.f();
                n8 = this.label;
                if (n8 != 0) {
                    if (n8 != n9) {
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
                object = this.$shortTvInfo;
                n8 = this.$favorite ? 1 : 0;
                object7 = this.this$0;
                try {
                    object6 = Result.Companion;
                    object6 = new JSONObject();
                    object5 = "subjectId";
                    object = ((Subject)object).getSubjectId();
                    ((JSONObject)object6).put((String)object5, object);
                    object = "action";
                    n8 ^= n9;
                }
                catch (Throwable throwable2) {}
                ((JSONObject)object6).put((String)object, n8);
                object5 = ((ShortTvPlayListViewModel)object7).g();
                object = RequestBody.Companion;
                string2 = ((JSONObject)object6).toString();
                object7 = "toString(...)";
                Intrinsics.g(string2, (String)object7);
                object7 = MediaType.Companion;
                object6 = "application/json";
                object7 = ((MediaType$Companion)object7).parse((String)object6);
                RequestBody requestBody = ((RequestBody$Companion)object).create(string2, (MediaType)object7);
                this.label = n9;
                object4 = null;
                int n10 = 2;
                object3 = this;
                object = a$a.a((a)object5, requestBody, null, this, n10, null);
                if (object != object8) break block13;
                return object8;
            }
            object = (BaseDto)object;
            return Result.constructor-impl(object);
        }
        object8 = Result.Companion;
        object = Result.constructor-impl(ResultKt.a(throwable2));
        object8 = this.$favoriteInfo;
        n8 = this.$favorite ? 1 : 0;
        object7 = this.this$0;
        object6 = this.$shortTvInfo;
        int n11 = Result.isSuccess-impl(object);
        if (n11 != 0) {
            int n12;
            object5 = object;
            object5 = (BaseDto)object;
            n11 = ((ShortTVFavInfo)object8).getHasFavorite();
            if (n11 != (n12 = n8 ^ 1)) {
                n11 = n8 ^ 1;
                ((ShortTVFavInfo)object8).setHasFavorite(n11 != 0);
                long l8 = 0L;
                long l9 = 1L;
                if (n8 != 0) {
                    String string3 = ((ShortTVFavInfo)object8).getFavoriteNum();
                    long l10 = string3 != null ? Long.parseLong(string3) : l9;
                    object4 = String.valueOf(l10 -= l9);
                    ((ShortTVFavInfo)object8).setFavoriteNum((String)object4);
                } else {
                    String string4 = ((ShortTVFavInfo)object8).getFavoriteNum();
                    long l11 = string4 != null ? Long.parseLong(string4) : l8;
                    object4 = String.valueOf(l11 += l9);
                    ((ShortTVFavInfo)object8).setFavoriteNum((String)object4);
                }
                object4 = ((ShortTvPlayListViewModel)object7).e();
                boolean bl = n8 ^ 1;
                object3 = Boxing.a(bl);
                ((b0)object4).q(object3);
                object4 = ((ShortTvPlayListViewModel)object7).f();
                object3 = n8 == 0 ? "favorite_add" : "favorite_cancel";
                ((b0)object4).q(object3);
                object3 = ((Subject)object6).getSubjectId();
                if (object3 == null) {
                    object3 = "";
                }
                object8 = String.valueOf(((ShortTVFavInfo)object8).getFavoriteNum());
                object4 = new c((String)object3, (n9 ^= n8) != 0, (String)object8);
                object2 = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
                object8 = c.class.getName();
                string2 = "getName(...)";
                Intrinsics.g(object8, string2);
                ((FlowEventBus)object2).postEvent((String)object8, object4, l8);
                ShortTvPlayListViewModel.c((ShortTvPlayListViewModel)object7, (Subject)object6);
            }
        }
        object2 = this.this$0;
        boolean bl = this.$favorite;
        if ((object = Result.exceptionOrNull-impl(object)) == null) return Unit.a;
        object = ((ShortTvPlayListViewModel)object2).e();
        object8 = Boxing.a(bl);
        ((b0)object).q(object8);
        object = ((ShortTvPlayListViewModel)object2).f();
        object2 = "favorite_fail";
        ((b0)object).q(object2);
        return Unit.a;
    }
}

