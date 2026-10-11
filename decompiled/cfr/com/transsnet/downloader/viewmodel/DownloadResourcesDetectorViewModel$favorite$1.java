/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.viewmodel;

import androidx.lifecycle.b0;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.moviedetailapi.bean.ShortTVFavInfo;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel;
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
import qy.a;
import qy.a$a;
import uy.c;

final class DownloadResourcesDetectorViewModel$favorite$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $favorite;
    final /* synthetic */ ShortTVFavInfo $favoriteInfo;
    final /* synthetic */ Subject $shortTvInfo;
    int label;
    final /* synthetic */ DownloadResourcesDetectorViewModel this$0;

    DownloadResourcesDetectorViewModel$favorite$1(Subject subject, boolean bl, DownloadResourcesDetectorViewModel downloadResourcesDetectorViewModel, ShortTVFavInfo shortTVFavInfo, Continuation continuation) {
        this.$shortTvInfo = subject;
        this.$favorite = bl;
        this.this$0 = downloadResourcesDetectorViewModel;
        this.$favoriteInfo = shortTVFavInfo;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Subject subject = this.$shortTvInfo;
        boolean bl = this.$favorite;
        DownloadResourcesDetectorViewModel downloadResourcesDetectorViewModel = this.this$0;
        ShortTVFavInfo shortTVFavInfo = this.$favoriteInfo;
        object = new DownloadResourcesDetectorViewModel$favorite$1(subject, bl, downloadResourcesDetectorViewModel, shortTVFavInfo, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadResourcesDetectorViewModel$favorite$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadResourcesDetectorViewModel$favorite$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3;
        int n8;
        String string2;
        Throwable throwable2;
        Object object4;
        Object object5;
        Object object6;
        int n9;
        Object object7;
        int n10;
        block16: {
            block15: {
                n10 = 1;
                object7 = IntrinsicsKt.f();
                n9 = this.label;
                if (n9 != 0) {
                    if (n9 != n10) {
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    try {
                        ResultKt.b(object);
                        break block15;
                    }
                    finally {
                        break block16;
                    }
                }
                ResultKt.b(object);
                object = this.$shortTvInfo;
                n9 = this.$favorite ? 1 : 0;
                object6 = this.this$0;
                try {
                    object5 = Result.Companion;
                    object5 = new JSONObject();
                    object4 = "subjectId";
                    object = ((Subject)object).getSubjectId();
                    ((JSONObject)object5).put((String)object4, object);
                    object = "action";
                    n9 ^= n10;
                }
                catch (Throwable throwable2) {}
                ((JSONObject)object5).put((String)object, n9);
                object4 = DownloadResourcesDetectorViewModel.e((DownloadResourcesDetectorViewModel)object6);
                object = RequestBody.Companion;
                string2 = ((JSONObject)object5).toString();
                object6 = "toString(...)";
                Intrinsics.g(string2, (String)object6);
                object6 = MediaType.Companion;
                object5 = "application/json";
                object6 = ((MediaType$Companion)object6).parse((String)object5);
                RequestBody requestBody = ((RequestBody$Companion)object).create(string2, (MediaType)object6);
                this.label = n10;
                n8 = 0;
                object3 = null;
                int n11 = 2;
                object = a$a.a((a)object4, requestBody, null, this, n11, null);
                if (object != object7) break block15;
                return object7;
            }
            object = (BaseDto)object;
            return Result.constructor-impl(object);
        }
        object7 = Result.Companion;
        object = Result.constructor-impl(ResultKt.a(throwable2));
        object7 = this.$favoriteInfo;
        n9 = this.$favorite ? 1 : 0;
        object6 = this.this$0;
        object5 = this.$shortTvInfo;
        int n12 = Result.isSuccess-impl(object);
        if (n12 != 0) {
            int n13;
            object4 = object;
            object4 = (BaseDto)object;
            n12 = ((ShortTVFavInfo)object7).getHasFavorite();
            if (n12 != (n13 = n9 ^ 1)) {
                n12 = n9 ^ 1;
                ((ShortTVFavInfo)object7).setHasFavorite(n12 != 0);
                long l8 = 0L;
                long l9 = 1L;
                if (n9 != 0) {
                    String string3 = ((ShortTVFavInfo)object7).getFavoriteNum();
                    long l10 = string3 != null ? Long.parseLong(string3) : l9;
                    object3 = String.valueOf(l10 -= l9);
                    ((ShortTVFavInfo)object7).setFavoriteNum((String)object3);
                } else {
                    String string4 = ((ShortTVFavInfo)object7).getFavoriteNum();
                    long l11 = string4 != null ? Long.parseLong(string4) : l8;
                    object3 = String.valueOf(l11 += l9);
                    ((ShortTVFavInfo)object7).setFavoriteNum((String)object3);
                }
                object6 = ((DownloadResourcesDetectorViewModel)object6).E();
                if (n9 == 0) {
                    object3 = Boxing.d(n10);
                } else {
                    n8 = 2;
                    object3 = Boxing.d(n8);
                }
                ((b0)object6).q(object3);
                object5 = ((Subject)object5).getSubjectId();
                if (object5 == null) {
                    object5 = "";
                }
                object7 = String.valueOf(((ShortTVFavInfo)object7).getFavoriteNum());
                object6 = new c((String)object5, (n10 ^= n9) != 0, (String)object7);
                object2 = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
                object7 = c.class.getName();
                string2 = "getName(...)";
                Intrinsics.g(object7, string2);
                ((FlowEventBus)object2).postEvent((String)object7, object6, l8);
            }
        }
        object2 = this.this$0;
        if ((object = Result.exceptionOrNull-impl(object)) == null) return Unit.a;
        object = ((DownloadResourcesDetectorViewModel)object2).E();
        object2 = Boxing.d(0);
        ((b0)object).q(object2);
        return Unit.a;
    }
}

