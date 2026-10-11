/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.download_render;

import com.tencent.mmkv.MMKV;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.lib_web.download_render.FileDownloadTaskManager;
import com.transsion.lib_web.download_render.FileRemoteDataManager;
import com.transsion.lib_web.download_render.c;
import com.transsion.lib_web.download_render.data.PageData;
import com.transsion.lib_web.download_render.data.PageListData;
import com.transsion.lib_web.download_render.g;
import com.transsion.lib_web.download_render.g$a;
import gm.i;
import java.util.HashMap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n0;

final class FileRemoteDataManager$syncData$1
extends SuspendLambda
implements Function2 {
    Object L$0;
    int label;

    FileRemoteDataManager$syncData$1(Continuation continuation) {
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        object = new FileRemoteDataManager$syncData$1(continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (FileRemoteDataManager$syncData$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((FileRemoteDataManager$syncData$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        Object object2;
        Object object3;
        block13: {
            Object object4;
            Object object5;
            object3 = IntrinsicsKt.f();
            int n8 = this.label;
            int n9 = 1;
            if (n8 != 0) {
                if (n8 != n9) {
                    object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw object;
                }
                object3 = (String)this.L$0;
                ResultKt.b(object);
            } else {
                ResultKt.b(object);
                object = FileRemoteDataManager.a;
                object2 = FileRemoteDataManager.e((FileRemoteDataManager)object);
                object5 = FileRemoteDataManager.d();
                long l8 = System.currentTimeMillis();
                ((MMKV)object2).putLong((String)object5, l8);
                object2 = c.a;
                object2 = ((c)object2).k();
                object5 = FileRemoteDataManager.c((FileRemoteDataManager)object);
                object4 = ((FileRemoteDataManager)object).i();
                this.L$0 = object2;
                this.label = n9;
                int n10 = 4;
                object = g$a.a((g)object5, (String)object4, (String)object2, null, this, n10, null);
                if (object == object3) {
                    return object3;
                }
                object3 = object2;
            }
            try {
                object = (BaseDto)object;
                object = ((BaseDto)object).getData();
                object = (PageListData)object;
                if (object == null) return Unit.a;
                object2 = ((PageListData)object).getVersion();
                if (object2 == null) return Unit.a;
                object2 = ((PageListData)object).getVersion();
                boolean bl = Intrinsics.c(object2, object3);
                if (bl) return Unit.a;
                object3 = new HashMap();
                object2 = ((PageListData)object).getH5Pages();
                if (object2 == null) {
                    object2 = CollectionsKt.l();
                }
                object2 = object2.iterator();
            }
            catch (Throwable throwable2) {}
            break block13;
            while (true) {
                long l9;
                if ((n9 = (int)(object2.hasNext() ? 1 : 0)) == 0) {
                    object3 = ((HashMap)object3).values();
                    object2 = "<get-values>(...)";
                    Intrinsics.g(object3, (String)object2);
                    object3 = CollectionsKt.U0(object3);
                    ((PageListData)object).setH5Pages((List)object3);
                    object3 = c.a;
                    ((c)object3).p((PageListData)object);
                    object3 = FileDownloadTaskManager.a;
                    object = ((PageListData)object).getH5Pages();
                    ((FileDownloadTaskManager)object3).g((List)object);
                    return Unit.a;
                }
                Object object6 = object2.next();
                object5 = ((PageData)(object6 = (PageData)object6)).getUrl();
                if (object5 == null) continue;
                object4 = ((HashMap)object3).get(object5);
                if ((object4 = (PageData)object4) == null) {
                    object3.put(object5, object6);
                    continue;
                }
                object4 = ((PageData)object4).getVersionCode();
                long l10 = 0L;
                long l11 = object4 != null && (object4 = StringsKt.x((String)object4)) != null ? (Long)object4 : l10;
                object4 = ((PageData)object6).getVersionCode();
                if (object4 != null && (object4 = StringsKt.x((String)object4)) != null) {
                    l10 = (Long)object4;
                }
                if ((l9 = l10 == l11 ? 0 : (l10 < l11 ? -1 : 1)) <= 0) continue;
                object3.put(object5, object6);
            }
        }
        object3 = i.a;
        object2 = new StringBuilder();
        String string2 = "<syncData> fail:";
        ((StringBuilder)object2).append(string2);
        ((StringBuilder)object2).append(throwable2);
        String string3 = ((StringBuilder)object2).toString();
        object2 = "DR_FileRemoteDataManager";
        ((i)object3).b((String)object2, string3);
        return Unit.a;
    }
}

