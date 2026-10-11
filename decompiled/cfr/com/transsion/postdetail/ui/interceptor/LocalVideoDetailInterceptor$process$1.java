/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.interceptor;

import bg.b;
import com.therouter.router.RouteItem;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.postdetail.ui.interceptor.LocalVideoDetailInterceptor;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.util.DownloadUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class LocalVideoDetailInterceptor$process$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ b $callback;
    final /* synthetic */ RouteItem $postcard;
    final /* synthetic */ String $resourceId;
    final /* synthetic */ String $subjectId;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ LocalVideoDetailInterceptor this$0;

    LocalVideoDetailInterceptor$process$1(String string2, LocalVideoDetailInterceptor localVideoDetailInterceptor, RouteItem routeItem, b b9, String string3, Continuation continuation) {
        this.$resourceId = string2;
        this.this$0 = localVideoDetailInterceptor;
        this.$postcard = routeItem;
        this.$callback = b9;
        this.$subjectId = string3;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$resourceId;
        LocalVideoDetailInterceptor localVideoDetailInterceptor = this.this$0;
        RouteItem routeItem = this.$postcard;
        b b9 = this.$callback;
        String string3 = this.$subjectId;
        object = new LocalVideoDetailInterceptor$process$1(string2, localVideoDetailInterceptor, routeItem, b9, string3, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LocalVideoDetailInterceptor$process$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LocalVideoDetailInterceptor$process$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3;
        block8: {
            boolean bl;
            Object object4;
            boolean bl2;
            block7: {
                block5: {
                    block6: {
                        object3 = IntrinsicsKt.f();
                        boolean bl3 = this.label;
                        bl2 = true;
                        if (!bl3) break block5;
                        if (bl3 != bl2) break block6;
                        object3 = (String)this.L$1;
                        object2 = (String)this.L$0;
                        ResultKt.b(object);
                        break block7;
                    }
                    object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw object;
                }
                ResultKt.b(object);
                object2 = this.$resourceId;
                if (object2 == null) break block8;
                object = this.$subjectId;
                object4 = DownloadEsHelper.m.a();
                this.L$0 = object2;
                this.L$1 = object;
                this.label = bl2;
                if ((object4 = ((DownloadEsHelper)object4).p((String)object2, this)) == object3) {
                    return object3;
                }
                object3 = object;
                object = object4;
            }
            object = (DownloadBean)object;
            if (object != null && (bl = ((DownloadUtil)(object4 = DownloadUtil.a)).i((DownloadBean)object))) {
                object4 = a.a;
                StringBuilder stringBuilder = new StringBuilder();
                String string2 = "---\u6587\u4ef6\u4e0d\u5b58\u5728\u6216\u8005\u4e0b\u8f7d\u8fdb\u5ea6\u76f8\u5dee10M\u7684\u91cd\u65b0\u4e0b\u8f7d,resourceId:";
                stringBuilder.append(string2);
                stringBuilder.append((String)object2);
                stringBuilder.append(", subjectId:");
                stringBuilder.append((String)object3);
                object3 = stringBuilder.toString();
                object2 = "Download_LocalVideoDetailInterceptor";
                ((a$a)object4).c((String)object2, (String)object3, bl2);
                ((DownloadBean)object).setReDownload(bl2);
            }
        }
        object = this.this$0;
        object3 = this.$postcard;
        object2 = this.$callback;
        LocalVideoDetailInterceptor.e((LocalVideoDetailInterceptor)object, (RouteItem)object3, (b)object2);
        return Unit.a;
    }
}

