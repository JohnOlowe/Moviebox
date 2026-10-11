/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import android.content.Context;
import com.transsnet.downloader.util.DownloadTransferUtils$loadPath$1$networkBitmapDeferreds$1$1;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.f;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;

final class DownloadTransferUtils$loadPath$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ Function1 $onComplete;
    final /* synthetic */ List $urls;
    private /* synthetic */ Object L$0;
    int label;

    DownloadTransferUtils$loadPath$1(List list2, Function1 function1, Context context, Continuation continuation) {
        this.$urls = list2;
        this.$onComplete = function1;
        this.$context = context;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        List list2 = this.$urls;
        Function1 function1 = this.$onComplete;
        Context context = this.$context;
        DownloadTransferUtils$loadPath$1 downloadTransferUtils$loadPath$1 = new DownloadTransferUtils$loadPath$1(list2, function1, context, continuation);
        downloadTransferUtils$loadPath$1.L$0 = object;
        return downloadTransferUtils$loadPath$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadTransferUtils$loadPath$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadTransferUtils$loadPath$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        String[] stringArray;
        Object object2;
        Object object3;
        Object object4 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            object4 = (Map)this.L$0;
            ResultKt.b(object);
        } else {
            boolean bl;
            ResultKt.b(object);
            object = (n0)this.L$0;
            object3 = new LinkedHashMap();
            object2 = this.$urls;
            Context context = this.$context;
            int n10 = CollectionsKt.v((Iterable)object2, 10);
            ArrayList<Object> arrayList = new ArrayList<Object>(n10);
            Iterator iterator = object2.iterator();
            while (bl = iterator.hasNext()) {
                object2 = (String)iterator.next();
                i0 i02 = y0.b();
                DownloadTransferUtils$loadPath$1$networkBitmapDeferreds$1$1 downloadTransferUtils$loadPath$1$networkBitmapDeferreds$1$1 = new DownloadTransferUtils$loadPath$1$networkBitmapDeferreds$1$1((String)object2, context, null);
                int n11 = 2;
                stringArray = null;
                object2 = object;
                object2 = i.b((n0)object, i02, null, downloadTransferUtils$loadPath$1$networkBitmapDeferreds$1$1, n11, null);
                arrayList.add(object2);
            }
            this.L$0 = object3;
            this.label = n9;
            object = f.a(arrayList, this);
            if (object == object4) {
                return object4;
            }
            object4 = object3;
        }
        object = ((Iterable)((List)object)).iterator();
        while (true) {
            if ((n8 = (int)(object.hasNext() ? 1 : 0)) == 0) {
                object2 = a.a;
                stringArray = new String[]{"\u6240\u6709\u5c01\u9762\u52a0\u8f7d--\u5b8c\u6210"};
                a$a.r((a$a)object2, "Transfer_d", stringArray, false, 4, null);
                this.$onComplete.invoke(object4);
                return Unit.a;
            }
            object3 = (Pair)object.next();
            String string2 = (String)((Pair)object3).component1();
            if ((object3 = (File)((Pair)object3).component2()) != null) {
                object3 = ((File)object3).getAbsolutePath();
            } else {
                n8 = 0;
                object3 = null;
            }
            object4.put(string2, object3);
        }
    }
}

