/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.fragment;

import ao.e;
import com.transsion.shorttv.bean.Media;
import com.transsion.shorttv.bean.ShortTVItem;
import com.transsion.shorttv.bean.Video;
import com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lo.f;
import qs.d;

final class ShortTvDetailListFragment$downloadListener$1$onDownloadSuccess$2$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ js.e $it;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ ShortTvDetailListFragment this$0;

    ShortTvDetailListFragment$downloadListener$1$onDownloadSuccess$2$1(js.e e9, ShortTvDetailListFragment shortTvDetailListFragment, Continuation continuation) {
        this.$it = e9;
        this.this$0 = shortTvDetailListFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        js.e e9 = this.$it;
        ShortTvDetailListFragment shortTvDetailListFragment = this.this$0;
        object = new ShortTvDetailListFragment$downloadListener$1$onDownloadSuccess$2$1(e9, shortTvDetailListFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvDetailListFragment$downloadListener$1$onDownloadSuccess$2$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvDetailListFragment$downloadListener$1$onDownloadSuccess$2$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        block8: {
            f f9;
            int n8;
            String string2;
            d d9;
            Object object2;
            Object object3;
            Object object4;
            Object object5;
            block7: {
                int n9;
                block6: {
                    object5 = IntrinsicsKt.f();
                    int n10 = this.label;
                    n9 = 1;
                    if (n10 == 0) break block6;
                    if (n10 != n9) {
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    object5 = (String)this.L$2;
                    object4 = (js.e)this.L$1;
                    object3 = (ShortTvDetailListFragment)this.L$0;
                    ResultKt.b(object);
                    ShortTvDetailListFragment shortTvDetailListFragment = object3;
                    object3 = object5;
                    object5 = shortTvDetailListFragment;
                    break block7;
                }
                ResultKt.b(object);
                object = this.$it.d();
                if (object == null || (object = ((ShortTVItem)object).getVideo()) == null || (object = ((Media)object).getVideo()) == null || (object = ((Video)object).getUrl()) == null) break block8;
                object4 = this.this$0;
                object2 = this.$it;
                d9 = ShortTvDetailListFragment.y0((ShortTvDetailListFragment)object4).s0();
                if (d9 == null) break block8;
                string2 = ((js.e)object2).e();
                n8 = ((js.e)object2).c();
                this.L$0 = object4;
                this.L$1 = object2;
                this.L$2 = object;
                this.label = n9;
                object3 = d9.a(string2, n8, (String)object, this);
                if (object3 == object5) {
                    return object5;
                }
                object5 = object4;
                object4 = object2;
                Object object6 = object3;
                object3 = object;
                object = object6;
            }
            object = (String)object;
            if (object != null && (f9 = ShortTvDetailListFragment.x0((ShortTvDetailListFragment)object5)) != null) {
                e e9;
                object5 = ((js.e)object4).d();
                object5 = object5 != null ? ((ShortTVItem)object5).getId() : null;
                object2 = object5;
                int n11 = ((js.e)object4).c();
                n8 = 24;
                object5 = e9;
                object4 = object2;
                int n12 = n11;
                n11 = 0;
                d9 = null;
                string2 = null;
                e9 = new e((String)object2, (String)object3, n12, null, null, n8, null);
                e9.t((String)object);
                boolean bl = f9.b(e9);
                Boxing.a(bl);
            }
        }
        return Unit.a;
    }
}

