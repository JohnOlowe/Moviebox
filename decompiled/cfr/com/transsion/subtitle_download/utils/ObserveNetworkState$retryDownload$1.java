/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle_download.utils;

import android.content.Context;
import com.blankj.utilcode.util.Utils;
import com.transsion.subtitle_download.db.SubtitleDownloadDatabase;
import com.transsion.subtitle_download.db.SubtitleDownloadDatabase$d;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.subtitle_download.task.p;
import com.transsion.subtitle_download.utils.ObserveNetworkState;
import com.transsion.subtitle_download.utils.b;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;
import mu.a;
import mu.a$a;
import nh.m;

final class ObserveNetworkState$retryDownload$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $msg;
    int label;

    ObserveNetworkState$retryDownload$1(String string2, Continuation continuation) {
        this.$msg = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$msg;
        object = new ObserveNetworkState$retryDownload$1(string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ObserveNetworkState$retryDownload$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ObserveNetworkState$retryDownload$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object iterator) {
        Object object;
        int n8;
        Object object2;
        block8: {
            int n9;
            block9: {
                block5: {
                    block6: {
                        block7: {
                            object2 = IntrinsicsKt.f();
                            int n10 = this.label;
                            n8 = 2;
                            n9 = 1;
                            if (n10 == 0) break block5;
                            if (n10 == n9) break block6;
                            if (n10 != n8) break block7;
                            ResultKt.b(iterator);
                            break block8;
                        }
                        iterator = new Iterator("call to 'resume' before 'invoke' with coroutine");
                        throw iterator;
                    }
                    ResultKt.b(iterator);
                    break block9;
                }
                ResultKt.b(iterator);
                this.label = n9;
                long l8 = 5000L;
                iterator = u0.a(l8, this);
                if (iterator == object2) {
                    return object2;
                }
            }
            iterator = m.a;
            boolean bl = ((m)((Object)iterator)).e();
            if (!bl) {
                return Unit.a;
            }
            iterator = SubtitleDownloadDatabase.p;
            object = Utils.a();
            String string2 = "getApp(...)";
            Intrinsics.g(object, string2);
            iterator = ((SubtitleDownloadDatabase$d)((Object)iterator)).b((Context)object).l0();
            this.label = n8;
            iterator = a$a.a((a)((Object)iterator), 0, this, n9, null);
            if (iterator == object2) {
                return object2;
            }
        }
        iterator = (List)((Object)iterator);
        if (iterator != null) {
            boolean bl;
            object2 = this.$msg;
            object = b.a;
            String string3 = ObserveNetworkState.a(ObserveNetworkState.a);
            int n11 = iterator.size();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string3);
            string3 = " --> retryDownload() --> ";
            stringBuilder.append(string3);
            stringBuilder.append((String)object2);
            stringBuilder.append(" --> \u6570\u636e\u5e93\u83b7\u53d6\u5230\u7684\u5931\u8d25\u7684\u4efb\u52a1\u6570\u91cf it.size = ");
            stringBuilder.append(n11);
            object2 = stringBuilder.toString();
            ((b)object).a((String)object2);
            iterator = ((Iterable)((Object)iterator)).iterator();
            while (bl = iterator.hasNext()) {
                object2 = (SubtitleDownloadTable)iterator.next();
                object = p.a;
                p.e((p)object, (SubtitleDownloadTable)object2, false, n8, null);
            }
        }
        return Unit.a;
    }
}

