package com.transsion.home.tv.adapter;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;
import com.transsion.home.bean.BannerData;
import com.transsion.moviedetailapi.bean.Image;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.home.tv.adapter.TvMultilineSubjectsCardAdapter$convert$2", f = "TvMultilineSubjectsCardAdapter.kt", l = {56}, m = "invokeSuspend")
/* compiled from: source */
final class TvMultilineSubjectsCardAdapter$convert$2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ ImageView $imageView;
    final /* synthetic */ BannerData $item;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TvMultilineSubjectsCardAdapter$convert$2(BannerData bannerData, ImageView imageView, Continuation<? super TvMultilineSubjectsCardAdapter$convert$2> continuation) {
        super(2, continuation);
        this.$item = bannerData;
        this.$imageView = imageView;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TvMultilineSubjectsCardAdapter$convert$2(this.$item, this.$imageView, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        String url;
        InputStream inputStream;
        AssetManager assets;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            Image image = this.$item.getImage();
            if (!(image == null || (url = image.getUrl()) == null)) {
                ImageView imageView = this.$imageView;
                Context context = imageView.getContext();
                if (context == null || (assets = context.getAssets()) == null) {
                    inputStream = null;
                } else {
                    inputStream = assets.open(url);
                }
                Bitmap decodeStream = BitmapFactory.decodeStream(inputStream);
                a2 c11 = y0.c();
                TvMultilineSubjectsCardAdapter$convert$2$1$1 tvMultilineSubjectsCardAdapter$convert$2$1$1 = new TvMultilineSubjectsCardAdapter$convert$2$1$1(imageView, decodeStream, (Continuation<? super TvMultilineSubjectsCardAdapter$convert$2$1$1>) null);
                this.label = 1;
                if (i.g(c11, tvMultilineSubjectsCardAdapter$convert$2$1$1, this) == f11) {
                    return f11;
                }
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((TvMultilineSubjectsCardAdapter$convert$2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
