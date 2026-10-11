/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.adapter;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.BitmapFactory;
import com.transsion.shorttv_pugc.bean.BannerData;
import com.transsion.shorttv_pugc.bean.Image;
import com.transsion.shorttv_pugc.ui.adapter.b;
import java.io.InputStream;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.c;

final class ShortTVBannerAdapter$onBindViewHolder$1$2$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ b $holder;
    final /* synthetic */ BannerData $item;
    private /* synthetic */ Object L$0;
    int label;

    ShortTVBannerAdapter$onBindViewHolder$1$2$1(BannerData bannerData, b b9, Continuation continuation) {
        this.$item = bannerData;
        this.$holder = b9;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        BannerData bannerData = this.$item;
        b b9 = this.$holder;
        ShortTVBannerAdapter$onBindViewHolder$1$2$1 shortTVBannerAdapter$onBindViewHolder$1$2$1 = new ShortTVBannerAdapter$onBindViewHolder$1$2$1(bannerData, b9, continuation);
        shortTVBannerAdapter$onBindViewHolder$1$2$1.L$0 = object;
        return shortTVBannerAdapter$onBindViewHolder$1$2$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (ShortTVBannerAdapter$onBindViewHolder$1$2$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTVBannerAdapter$onBindViewHolder$1$2$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 == n9) {
                object2 = (InputStream)this.L$0;
                ResultKt.b(object);
                return Unit.a;
            }
            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw object;
        }
        ResultKt.b(object);
        object = (c)this.L$0;
        Object object3 = this.$item.getImage();
        if (object3 == null) return Unit.a;
        if ((object3 = ((Image)object3).getUrl()) == null) return Unit.a;
        Object object4 = this.$holder.f().b.getContext();
        if (object4 != null && (object4 = ((Context)object4).getAssets()) != null) {
            object3 = ((AssetManager)object4).open((String)object3);
        } else {
            n8 = 0;
            object3 = null;
        }
        object4 = BitmapFactory.decodeStream((InputStream)object3);
        this.L$0 = object3;
        this.label = n9;
        object = object.emit(object4, this);
        if (object != object2) return Unit.a;
        return object2;
    }
}

