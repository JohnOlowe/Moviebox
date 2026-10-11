/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.report.a;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment$setSubtitle$1$1$1;
import com.transsion.subtitle.h;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lg.a$a;

final class LocalVideoDetailFragment$setSubtitle$1
extends SuspendLambda
implements Function2 {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ LocalVideoDetailFragment this$0;

    LocalVideoDetailFragment$setSubtitle$1(LocalVideoDetailFragment localVideoDetailFragment, Continuation continuation) {
        this.this$0 = localVideoDetailFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        LocalVideoDetailFragment localVideoDetailFragment = this.this$0;
        object = new LocalVideoDetailFragment$setSubtitle$1(localVideoDetailFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LocalVideoDetailFragment$setSubtitle$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LocalVideoDetailFragment$setSubtitle$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final Object invokeSuspend(Object object) {
        Integer n8;
        Object object2;
        LocalVideoDetailFragment localVideoDetailFragment;
        DownloadBean downloadBean;
        Object object3 = IntrinsicsKt.f();
        int n9 = this.label;
        int n10 = 2;
        int n11 = 1;
        if (n9 != 0) {
            if (n9 != n11) {
                if (n9 == n10) {
                    ResultKt.b(object);
                    return Unit.a;
                }
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            downloadBean = (DownloadBean)this.L$1;
            localVideoDetailFragment = (LocalVideoDetailFragment)this.L$0;
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = this.this$0;
            downloadBean = LocalVideoDetailFragment.Q0((LocalVideoDetailFragment)object);
            if (downloadBean == null) return Unit.a;
            localVideoDetailFragment = this.this$0;
            object = h.a.b();
            object2 = downloadBean.getSubtitleResId();
            this.L$0 = localVideoDetailFragment;
            this.L$1 = downloadBean;
            this.label = n11;
            if ((object = object.a((String)object2, this)) == object3) {
                return object3;
            }
        }
        object = (List)object;
        object2 = lg.a.a;
        String string2 = a.a.a();
        String[] stringArray = downloadBean.getTotalTitleName();
        String string3 = downloadBean.getSubtitleResId();
        if (object != null) {
            int n12 = object.size();
            n8 = Boxing.d(n12);
        } else {
            boolean bl = false;
            n8 = null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        String string4 = "----- setSubtitle, name:";
        stringBuilder.append(string4);
        stringBuilder.append((String)stringArray);
        stringBuilder.append(", subtitleResId:");
        stringBuilder.append(string3);
        stringBuilder.append(", size = ");
        stringBuilder.append(n8);
        stringArray = stringBuilder.toString();
        stringArray = new String[]{stringArray};
        ((a$a)object2).p(string2, stringArray, n11 != 0);
        a2 a22 = y0.c();
        object2 = new LocalVideoDetailFragment$setSubtitle$1$1$1((List)object, localVideoDetailFragment, downloadBean, null);
        this.L$0 = null;
        this.L$1 = null;
        this.label = n10;
        object = i.g(a22, (Function2)object2, this);
        if (object != object3) return Unit.a;
        return object3;
    }
}

