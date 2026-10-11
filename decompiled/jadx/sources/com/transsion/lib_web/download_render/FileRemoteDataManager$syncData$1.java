package com.transsion.lib_web.download_render;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.lib_web.download_render.data.PageData;
import com.transsion.lib_web.download_render.data.PageListData;
import com.transsion.lib_web.download_render.g;
import gm.i;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(c = "com.transsion.lib_web.download_render.FileRemoteDataManager$syncData$1", f = "FileRemoteDataManager.kt", l = {43}, m = "invokeSuspend")
/* compiled from: source */
final class FileRemoteDataManager$syncData$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;

    FileRemoteDataManager$syncData$1(Continuation<? super FileRemoteDataManager$syncData$1> continuation) {
        super(2, continuation);
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileRemoteDataManager$syncData$1(continuation);
    }

    public final Object invokeSuspend(Object obj) {
        String str;
        long j11;
        Long x10;
        Long x11;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            FileRemoteDataManager fileRemoteDataManager = FileRemoteDataManager.f55115a;
            fileRemoteDataManager.h().putLong(FileRemoteDataManager.f55122h, System.currentTimeMillis());
            String k11 = c.f55124a.k();
            g c11 = fileRemoteDataManager.g();
            String i12 = fileRemoteDataManager.i();
            this.L$0 = k11;
            this.label = 1;
            obj = g.a.a(c11, i12, k11, (String) null, this, 4, (Object) null);
            if (obj == f11) {
                return f11;
            }
            str = k11;
        } else if (i11 == 1) {
            str = (String) this.L$0;
            try {
                ResultKt.b(obj);
            } catch (Throwable th2) {
                i.f61582a.b("DR_FileRemoteDataManager", "<syncData> fail:" + th2);
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        PageListData pageListData = (PageListData) ((BaseDto) obj).getData();
        if (!(pageListData == null || pageListData.getVersion() == null || Intrinsics.c(pageListData.getVersion(), str))) {
            HashMap hashMap = new HashMap();
            List<PageData> h5Pages = pageListData.getH5Pages();
            if (h5Pages == null) {
                h5Pages = CollectionsKt.l();
            }
            for (PageData next : h5Pages) {
                String url = next.getUrl();
                if (url != null) {
                    PageData pageData = (PageData) hashMap.get(url);
                    if (pageData == null) {
                        hashMap.put(url, next);
                    } else {
                        String versionCode = pageData.getVersionCode();
                        long j12 = 0;
                        if (versionCode == null || (x11 = StringsKt.x(versionCode)) == null) {
                            j11 = 0;
                        } else {
                            j11 = x11.longValue();
                        }
                        String versionCode2 = next.getVersionCode();
                        if (!(versionCode2 == null || (x10 = StringsKt.x(versionCode2)) == null)) {
                            j12 = x10.longValue();
                        }
                        if (j12 > j11) {
                            hashMap.put(url, next);
                        }
                    }
                }
            }
            Collection values = hashMap.values();
            Intrinsics.g(values, "<get-values>(...)");
            pageListData.setH5Pages(CollectionsKt.U0(values));
            c.f55124a.p(pageListData);
            FileDownloadTaskManager.f55104a.g(pageListData.getH5Pages());
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((FileRemoteDataManager$syncData$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
