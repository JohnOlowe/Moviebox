/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.helper;

import com.blankj.utilcode.util.o;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.report.launch.b;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.helper.ImmVideoHelper;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class ImmVideoHelper$saveCache$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ List $videoList;
    int label;
    final /* synthetic */ ImmVideoHelper this$0;

    ImmVideoHelper$saveCache$1(List list2, ImmVideoHelper immVideoHelper, Continuation continuation) {
        this.$videoList = list2;
        this.this$0 = immVideoHelper;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        List list2 = this.$videoList;
        ImmVideoHelper immVideoHelper = this.this$0;
        object = new ImmVideoHelper$saveCache$1(list2, immVideoHelper, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ImmVideoHelper$saveCache$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ImmVideoHelper$saveCache$1)object).invokeSuspend(object2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        int n8;
        IntrinsicsKt.f();
        int n9 = this.label;
        if (n9 != 0) {
            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw object;
        }
        ResultKt.b(object);
        try {
            object = this.$videoList;
            n9 = object.size();
            n8 = 1;
        }
        catch (Exception exception) {
            return Unit.a;
        }
        {
            Object object2 = this.$videoList;
            int n10 = object2.size();
            object = object.subList(n9 -= n8, n10);
            Object object3 = this.this$0;
            object2 = object;
            object2 = (Iterable)object;
            object2 = object2.iterator();
            while (true) {
                boolean bl;
                if (!(bl = object2.hasNext())) {
                    object = o.j(object);
                    object3 = b.a;
                    object3 = ((b)object3).b();
                    String string2 = "k_save_video";
                    ((MMKV)object3).putString(string2, (String)object);
                    return Unit.a;
                }
                Object object4 = object2.next();
                boolean bl2 = ((PostSubjectItem)(object4 = (PostSubjectItem)object4)).isCache();
                if (bl2) {
                    return Unit.a;
                }
                ((PostSubjectItem)object4).setCache(n8 != 0);
                a$a a$a = a.a;
                String string3 = "postdetail_video";
                String string4 = ((PostSubjectItem)object4).getTitle();
                StringBuilder stringBuilder = new StringBuilder();
                String string5 = "save cache ";
                stringBuilder.append(string5);
                stringBuilder.append(string4);
                string4 = stringBuilder.toString();
                int n11 = 4;
                stringBuilder = null;
                a$a.f(a$a, string3, string4, false, n11, null);
                object4 = ((PostSubjectItem)object4).getMedia();
                if (object4 != null) {
                    object4 = ((Media)object4).getVideo();
                } else {
                    bl = false;
                    object4 = null;
                }
                ImmVideoHelper.e((ImmVideoHelper)object3, (List)object4);
            }
        }
    }
}

