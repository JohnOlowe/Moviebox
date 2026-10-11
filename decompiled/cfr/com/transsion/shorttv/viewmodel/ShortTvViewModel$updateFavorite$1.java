/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.viewmodel;

import com.transsion.shorttv.bean.ShortTVFavInfo;
import com.transsion.shorttv.db.ShortTvFavoriteStateBean;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class ShortTvViewModel$updateFavorite$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ ShortTVFavInfo $shortTVFavInfo;
    final /* synthetic */ String $subjectId;
    int label;
    final /* synthetic */ ShortTvViewModel this$0;

    ShortTvViewModel$updateFavorite$1(ShortTvViewModel shortTvViewModel, ShortTVFavInfo shortTVFavInfo, String string2, Continuation continuation) {
        this.this$0 = shortTvViewModel;
        this.$shortTVFavInfo = shortTVFavInfo;
        this.$subjectId = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShortTvViewModel shortTvViewModel = this.this$0;
        ShortTVFavInfo shortTVFavInfo = this.$shortTVFavInfo;
        String string2 = this.$subjectId;
        object = new ShortTvViewModel$updateFavorite$1(shortTvViewModel, shortTVFavInfo, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvViewModel$updateFavorite$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvViewModel$updateFavorite$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 == 0) {
            ResultKt.b(object);
            int n10 = 15;
            Object object3 = object;
            object = new ShortTvFavoriteStateBean(null, null, false, null, n10, null);
            Object object4 = this.$shortTVFavInfo;
            object3 = this.$subjectId;
            String string2 = ((ShortTVFavInfo)object4).getFavoriteNum();
            ((ShortTvFavoriteStateBean)object).setFavoriteNum(string2);
            boolean bl = ((ShortTVFavInfo)object4).getHasFavorite();
            ((ShortTvFavoriteStateBean)object).setHasFavorite(bl);
            object4 = ((ShortTVFavInfo)object4).getFavoriteTime();
            ((ShortTvFavoriteStateBean)object).setFavoriteTime((String)object4);
            ((ShortTvFavoriteStateBean)object).setSubjectId((String)object3);
            object4 = ShortTvViewModel.p(this.this$0);
            if (object4 == null) return Unit.a;
            this.label = n9;
            if ((object = object4.d((ShortTvFavoriteStateBean)object, this)) != object2) return Unit.a;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

