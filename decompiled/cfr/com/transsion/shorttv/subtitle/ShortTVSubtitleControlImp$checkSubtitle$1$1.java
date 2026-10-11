/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.subtitle;

import com.transsion.shorttv.bean.ShortTVItem;
import com.transsion.shorttv.bean.ShortTvInnerPlayBean;
import com.transsion.shorttv.subtitle.ShortTVSubtitleControlImp;
import com.transsion.shorttv.subtitle.manager.b;
import com.transsion.shorttv.subtitle.manager.b$b;
import java.util.ArrayList;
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
import nh.m;

final class ShortTVSubtitleControlImp$checkSubtitle$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ ShortTvInnerPlayBean $history;
    final /* synthetic */ List $list;
    int label;
    final /* synthetic */ ShortTVSubtitleControlImp this$0;

    ShortTVSubtitleControlImp$checkSubtitle$1$1(List list2, ShortTVSubtitleControlImp shortTVSubtitleControlImp, ShortTvInnerPlayBean shortTvInnerPlayBean, Continuation continuation) {
        this.$list = list2;
        this.this$0 = shortTVSubtitleControlImp;
        this.$history = shortTvInnerPlayBean;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        List list2 = this.$list;
        ShortTVSubtitleControlImp shortTVSubtitleControlImp = this.this$0;
        ShortTvInnerPlayBean shortTvInnerPlayBean = this.$history;
        object = new ShortTVSubtitleControlImp$checkSubtitle$1$1(list2, shortTVSubtitleControlImp, shortTvInnerPlayBean, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTVSubtitleControlImp$checkSubtitle$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTVSubtitleControlImp$checkSubtitle$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object list2) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            Object object;
            CharSequence charSequence;
            CharSequence charSequence2;
            ArrayList arrayList;
            boolean bl;
            ResultKt.b(list2);
            list2 = this.$list;
            n8 = 2;
            int n9 = 0;
            b b9 = null;
            if (list2 != null && !(bl = list2.isEmpty())) {
                list2 = (List)ShortTVSubtitleControlImp.v(this.this$0).d().f();
                if (list2 == null) {
                    list2 = new List();
                }
                list2.clear();
                arrayList = this.$list;
                list2.addAll(arrayList);
                arrayList = a.a;
                int n10 = list2.size();
                charSequence2 = new StringBuilder();
                charSequence = "checkSubtitle setList, size:";
                charSequence2.append((String)charSequence);
                charSequence2.append(n10);
                object = charSequence2.toString();
                a$a.g((a$a)((Object)arrayList), (String)object, false, n8, null);
                ShortTVSubtitleControlImp.v(this.this$0).d().q(list2);
                arrayList = this.this$0;
                object = this.$history;
                if (object != null) {
                    object = ((ShortTvInnerPlayBean)object).getSubtitleSelectId();
                } else {
                    n10 = 0;
                    object = null;
                }
                ShortTVSubtitleControlImp.w((ShortTVSubtitleControlImp)((Object)arrayList), list2, (String)object);
            }
            if (bl = ((m)((Object)(list2 = m.a))).e()) {
                object = ShortTVSubtitleControlImp.q(this.this$0).e();
                arrayList = ShortTVSubtitleControlImp.q(this.this$0).e();
                int n11 = ShortTVSubtitleControlImp.q(this.this$0).c();
                charSequence = new StringBuilder();
                ((StringBuilder)charSequence).append((String)((Object)arrayList));
                ((StringBuilder)charSequence).append("_");
                ((StringBuilder)charSequence).append(n11);
                ((StringBuilder)charSequence).append("short");
                charSequence2 = ((StringBuilder)charSequence).toString();
                arrayList = ShortTVSubtitleControlImp.q(this.this$0).d();
                ArrayList arrayList2 = arrayList != null ? (arrayList = ((ShortTVItem)((Object)arrayList)).getId()) : null;
                int n12 = ShortTVSubtitleControlImp.q(this.this$0).c();
                arrayList = ShortTVSubtitleControlImp.q(this.this$0).d();
                if (arrayList != null) {
                    n9 = ((ShortTVItem)((Object)arrayList)).getSe();
                }
                String string2 = ShortTVSubtitleControlImp.s(this.this$0);
                charSequence = "";
                String string3 = "";
                arrayList = list2;
                list2 = new List((String)object, (String)charSequence2, (String)charSequence, string3, (String)arrayList2, n12, n9, string2);
                b9 = b.a.b();
                b$b.a(b9, list2, null, n8, null);
            }
            return Unit.a;
        }
        list2 = new List("call to 'resume' before 'invoke' with coroutine");
        throw list2;
    }
}

