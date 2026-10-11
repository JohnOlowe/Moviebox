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
import com.transsion.shorttv._channel.model.ShortTvMovieBean;
import com.transsion.shorttv._channel.model.ShortTvMovieItem;
import com.transsion.shorttv._channel.model.ShortTvRefreshBaseDto;
import com.transsion.shorttv._channel.ui.viewmodel.ShortTvMovieViewModel;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import nr.a;
import okhttp3.RequestBody;
import vg.a$a;

final class ShortTvMovieViewModel$getMovieList$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $channelId;
    final /* synthetic */ boolean $isRefresh;
    final /* synthetic */ JsonObject $jsonObject;
    final /* synthetic */ Map $selectItems;
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    final /* synthetic */ ShortTvMovieViewModel this$0;

    ShortTvMovieViewModel$getMovieList$2(JsonObject jsonObject, ShortTvMovieViewModel shortTvMovieViewModel, boolean bl, String string2, Map map2, Continuation continuation) {
        this.$jsonObject = jsonObject;
        this.this$0 = shortTvMovieViewModel;
        this.$isRefresh = bl;
        this.$channelId = string2;
        this.$selectItems = map2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        JsonObject jsonObject = this.$jsonObject;
        ShortTvMovieViewModel shortTvMovieViewModel = this.this$0;
        boolean bl = this.$isRefresh;
        String string2 = this.$channelId;
        Map map2 = this.$selectItems;
        object = new ShortTvMovieViewModel$getMovieList$2(jsonObject, shortTvMovieViewModel, bl, string2, map2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvMovieViewModel$getMovieList$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvMovieViewModel$getMovieList$2)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Exception exception2;
        Object object2;
        Object object3;
        ShortTvMovieViewModel shortTvMovieViewModel;
        Object object4;
        Object object5;
        Object object6;
        block10: {
            block9: {
                int n8;
                int n9;
                object6 = IntrinsicsKt.f();
                int n10 = this.label;
                int n11 = 1;
                if (n10 != 0) {
                    if (n10 != n11) {
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    n9 = this.Z$0;
                    object5 = (Map)this.L$2;
                    object4 = (String)this.L$1;
                    shortTvMovieViewModel = (ShortTvMovieViewModel)this.L$0;
                    ResultKt.b(object);
                } else {
                    ResultKt.b(object);
                    object = b.a;
                    object5 = this.$jsonObject;
                    object5 = ((JsonElement)object5).toString();
                    object4 = "toString(...)";
                    Intrinsics.g(object5, (String)object4);
                    object = ((b$a)object).a(object5);
                    if (object == null) return Unit.a;
                    shortTvMovieViewModel = this.this$0;
                    n10 = this.$isRefresh ? 1 : 0;
                    object4 = this.$channelId;
                    object3 = this.$selectItems;
                    a a9 = ShortTvMovieViewModel.f(shortTvMovieViewModel);
                    object2 = vg.a.a;
                    object2 = ((a$a)object2).a();
                    this.L$0 = shortTvMovieViewModel;
                    this.L$1 = object4;
                    this.L$2 = object3;
                    this.Z$0 = n10;
                    this.label = n11;
                    if ((object = a9.a((String)object2, (RequestBody)object, this)) == object6) {
                        return object6;
                    }
                    n9 = n10;
                    object5 = object3;
                }
                try {
                    object = (ShortTvRefreshBaseDto)object;
                    ((ShortTvRefreshBaseDto)object).setRefresh(n9 != 0);
                    object6 = ((BaseDto)object).getData();
                    object6 = (ShortTvMovieBean)object6;
                    if (object6 == null || (object6 = ((ShortTvMovieBean)object6).getItems()) == null || (n8 = object6.size()) <= n11) break block9;
                    n8 = object6.size() - n11;
                }
                catch (Exception exception2) {}
                object6 = object6.get(n8);
                object6 = (ShortTvMovieItem)object6;
                ((ShortTvMovieItem)object6).setChannelId((String)object4);
                ((ShortTvMovieItem)object6).setSelectItems((Map)object5);
                break block10;
            }
            object6 = shortTvMovieViewModel.m();
            ((b0)object6).n(object);
            return Unit.a;
        }
        exception2.printStackTrace();
        object6 = this.this$0.m();
        object5 = exception2.getMessage();
        Object object7 = "";
        object4 = object5 == null ? object7 : object5;
        String string2 = exception2.getMessage();
        object3 = string2 == null ? object7 : string2;
        boolean bl = this.$isRefresh;
        string2 = "-1";
        shortTvMovieViewModel = null;
        object5 = object2;
        object7 = object4;
        object4 = string2;
        object2 = new ShortTvRefreshBaseDto((String)object7, string2, null, (String)object3, bl);
        ((b0)object6).n(object2);
        return Unit.a;
    }
}

