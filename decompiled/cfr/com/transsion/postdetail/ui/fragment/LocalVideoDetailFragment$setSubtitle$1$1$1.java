/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.view.View;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.report.a;
import com.transsion.postdetail.layer.local.c0;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment;
import com.transsion.postdetail.ui.fragment.u0;
import com.transsion.postdetail.ui.fragment.v0;
import com.transsion.postdetail.ui.fragment.w0;
import com.transsion.postdetail.ui.fragment.x0;
import com.transsion.subtitle.VideoSubtitleControl;
import com.transsion.subtitle.h;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a$a;
import nh.m;
import so.l;

final class LocalVideoDetailFragment$setSubtitle$1$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ DownloadBean $dBean;
    final /* synthetic */ List $subtitleList;
    int label;
    final /* synthetic */ LocalVideoDetailFragment this$0;

    LocalVideoDetailFragment$setSubtitle$1$1$1(List list2, LocalVideoDetailFragment localVideoDetailFragment, DownloadBean downloadBean, Continuation continuation) {
        this.$subtitleList = list2;
        this.this$0 = localVideoDetailFragment;
        this.$dBean = downloadBean;
        super(2, continuation);
    }

    public static /* synthetic */ void a(LocalVideoDetailFragment localVideoDetailFragment) {
        LocalVideoDetailFragment$setSubtitle$1$1$1.i(localVideoDetailFragment);
    }

    public static /* synthetic */ Unit d(List list2, LocalVideoDetailFragment localVideoDetailFragment, boolean bl) {
        return LocalVideoDetailFragment$setSubtitle$1$1$1.j(list2, localVideoDetailFragment, bl);
    }

    public static /* synthetic */ void g(LocalVideoDetailFragment localVideoDetailFragment) {
        LocalVideoDetailFragment$setSubtitle$1$1$1.l(localVideoDetailFragment);
    }

    public static /* synthetic */ void h(LocalVideoDetailFragment localVideoDetailFragment) {
        LocalVideoDetailFragment$setSubtitle$1$1$1.k(localVideoDetailFragment);
    }

    private static final void i(LocalVideoDetailFragment localVideoDetailFragment) {
        LocalVideoDetailFragment.h1(localVideoDetailFragment);
    }

    private static final Unit j(List object, LocalVideoDetailFragment localVideoDetailFragment, boolean bl) {
        boolean bl2;
        if (!bl && ((object = (Collection)object) == null || (bl2 = object.isEmpty())) && (object = (l)localVideoDetailFragment.getMViewBinding()) != null && (object = ((l)object).b()) != null) {
            x0 x02 = new x0(localVideoDetailFragment);
            ((View)object).post(x02);
        }
        return Unit.a;
    }

    private static final void k(LocalVideoDetailFragment localVideoDetailFragment) {
        LocalVideoDetailFragment.h1(localVideoDetailFragment);
    }

    private static final void l(LocalVideoDetailFragment localVideoDetailFragment) {
        LocalVideoDetailFragment.h1(localVideoDetailFragment);
    }

    public final Continuation create(Object object, Continuation continuation) {
        List list2 = this.$subtitleList;
        LocalVideoDetailFragment localVideoDetailFragment = this.this$0;
        DownloadBean downloadBean = this.$dBean;
        object = new LocalVideoDetailFragment$setSubtitle$1$1$1(list2, localVideoDetailFragment, downloadBean, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LocalVideoDetailFragment$setSubtitle$1$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LocalVideoDetailFragment$setSubtitle$1$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            Object object2;
            ResultKt.b(object);
            object = this.$subtitleList;
            if (object != null && (object2 = LocalVideoDetailFragment.W0(this.this$0)) != null) {
                ((c0)object2).r((List)object);
            }
            if ((object = LocalVideoDetailFragment.c1(this.this$0)) != null) {
                object2 = this.$subtitleList;
                ((VideoSubtitleControl)object).h0((List)object2);
            }
            object = m.a;
            boolean bl = ((m)object).e();
            object2 = ", subtitleResId:";
            boolean bl2 = true;
            if (bl) {
                object = LocalVideoDetailFragment.Q0(this.this$0);
                if (object != null && (bl = ((DownloadBean)object).isInnerRes()) == bl2) {
                    object = LocalVideoDetailFragment.Q0(this.this$0);
                    if (object != null) {
                        Object object3 = this.$dBean;
                        List list2 = this.$subtitleList;
                        LocalVideoDetailFragment localVideoDetailFragment = this.this$0;
                        a$a a$a = lg.a.a;
                        String string2 = a.a.a();
                        String string3 = ((DownloadBean)object3).getTotalTitleName();
                        object3 = ((DownloadBean)object3).getSubtitleResId();
                        StringBuilder stringBuilder = new StringBuilder();
                        String string4 = "\u89c6\u9891\u64ad\u653e\u5f00\u59cb\u68c0\u6d4b\u5b57\u5e55,name:";
                        stringBuilder.append(string4);
                        stringBuilder.append(string3);
                        stringBuilder.append((String)object2);
                        stringBuilder.append((String)object3);
                        object2 = stringBuilder.toString();
                        a$a.c(string2, (String)object2, bl2);
                        object2 = h.a.b();
                        v0 v02 = new v0(list2, localVideoDetailFragment);
                        object2.e((DownloadBean)object, v02);
                    }
                } else {
                    object = this.$subtitleList;
                    if ((object == null || (bl = object.isEmpty())) && (object = (l)this.this$0.getMViewBinding()) != null && (object = ((l)object).b()) != null) {
                        object2 = this.this$0;
                        u0 u02 = new u0((LocalVideoDetailFragment)object2);
                        bl = ((View)object).post(u02);
                        Boxing.a(bl);
                    }
                }
            } else {
                object = this.$subtitleList;
                if (object == null || (bl = object.isEmpty())) {
                    object = lg.a.a;
                    String string5 = a.a.a();
                    String string6 = this.$dBean.getTotalTitleName();
                    String string7 = this.$dBean.getSubtitleResId();
                    StringBuilder stringBuilder = new StringBuilder();
                    String string8 = "\u5c55\u793a\u65e0\u5b57\u5e55ui,name:";
                    stringBuilder.append(string8);
                    stringBuilder.append(string6);
                    stringBuilder.append((String)object2);
                    stringBuilder.append(string7);
                    object2 = stringBuilder.toString();
                    ((a$a)object).c(string5, (String)object2, bl2);
                    object = (l)this.this$0.getMViewBinding();
                    if (object != null && (object = ((l)object).b()) != null) {
                        object2 = this.this$0;
                        w0 w02 = new w0((LocalVideoDetailFragment)object2);
                        bl = ((View)object).post(w02);
                        Boxing.a(bl);
                    }
                }
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

