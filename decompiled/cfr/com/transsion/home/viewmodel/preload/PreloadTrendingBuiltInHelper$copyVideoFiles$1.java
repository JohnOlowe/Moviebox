/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.viewmodel.preload;

import com.transsion.home.viewmodel.preload.PreloadTrendingBuiltInHelper;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.Video;
import com.transsnet.downloader.manager.DownloadEsHelper;
import java.util.Collection;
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

final class PreloadTrendingBuiltInHelper$copyVideoFiles$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ List $list;
    int label;
    final /* synthetic */ PreloadTrendingBuiltInHelper this$0;

    PreloadTrendingBuiltInHelper$copyVideoFiles$1(List list2, PreloadTrendingBuiltInHelper preloadTrendingBuiltInHelper, Continuation continuation) {
        this.$list = list2;
        this.this$0 = preloadTrendingBuiltInHelper;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        List list2 = this.$list;
        PreloadTrendingBuiltInHelper preloadTrendingBuiltInHelper = this.this$0;
        object = new PreloadTrendingBuiltInHelper$copyVideoFiles$1(list2, preloadTrendingBuiltInHelper, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PreloadTrendingBuiltInHelper$copyVideoFiles$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PreloadTrendingBuiltInHelper$copyVideoFiles$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            boolean bl;
            ResultKt.b(object);
            object = DownloadEsHelper.m.a().g().getAbsolutePath();
            Object object2 = this.$list;
            PreloadTrendingBuiltInHelper preloadTrendingBuiltInHelper = this.this$0;
            object2 = object2.iterator();
            while (bl = object2.hasNext()) {
                Object object3;
                Object object4 = (PostSubjectItem)object2.next();
                boolean bl2 = ((PostSubjectItem)object4).getBuiltIn();
                if (!bl2 || (object3 = ((PostSubjectItem)object4).getMedia()) == null || (object3 = ((Media)object3).getVideo()) == null) continue;
                object3 = (Collection)object3;
                bl2 = object3.isEmpty();
                boolean bl3 = true;
                if ((bl2 ^= bl3) != bl3) continue;
                object3 = ((PostSubjectItem)object4).getMedia();
                bl3 = false;
                Object object5 = null;
                if (object3 != null) {
                    object3 = ((Media)object3).getVideo();
                } else {
                    bl2 = false;
                    object3 = null;
                }
                Intrinsics.e(object3);
                String string2 = ((Video)(object3 = (Video)object3.get(0))).getUrl();
                if (string2 == null) continue;
                Object object6 = ((PostSubjectItem)object4).getTitle();
                if (object6 == null) {
                    if ((object4 = ((PostSubjectItem)object4).getSubject()) != null) {
                        object5 = ((Subject)object4).getTitle();
                    }
                    object6 = object5 == null ? "" : object5;
                }
                object4 = new StringBuilder();
                ((StringBuilder)object4).append((String)object6);
                object5 = ".mp4";
                ((StringBuilder)object4).append((String)object5);
                object4 = ((StringBuilder)object4).toString();
                Intrinsics.e(object);
                bl3 = PreloadTrendingBuiltInHelper.a(preloadTrendingBuiltInHelper, (String)object, (String)object4, string2);
                if (!bl3) continue;
                object5 = new StringBuilder();
                ((StringBuilder)object5).append((String)object);
                ((StringBuilder)object5).append("/");
                ((StringBuilder)object5).append((String)object4);
                object4 = ((StringBuilder)object5).toString();
                ((Video)object3).setUrl((String)object4);
                object5 = a.a;
                object4 = ((Video)object3).getUrl();
                object3 = new StringBuilder();
                ((StringBuilder)object3).append("copyFile success,new url = ");
                ((StringBuilder)object3).append((String)object4);
                object4 = " ";
                ((StringBuilder)object3).append((String)object4);
                object6 = ((StringBuilder)object3).toString();
                int n9 = 4;
                string2 = "copyFile";
                a$a.f((a$a)object5, string2, (String)object6, false, n9, null);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

