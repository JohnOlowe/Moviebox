/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.viewmodel;

import android.content.Context;
import androidx.lifecycle.b0;
import com.tencent.mmkv.MMKV;
import com.transsion.shorttv.bean.OperatingResp;
import com.transsion.shorttv.utils.h;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import com.transsion.shorttv.viewmodel.o;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a$a;
import ps.a;

final class ShortTvViewModel$loadCache$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Context $context;
    int label;
    final /* synthetic */ ShortTvViewModel this$0;

    ShortTvViewModel$loadCache$1$1(ShortTvViewModel shortTvViewModel, Context context, Continuation continuation) {
        this.this$0 = shortTvViewModel;
        this.$context = context;
        super(2, continuation);
    }

    public static /* synthetic */ Unit a() {
        return ShortTvViewModel$loadCache$1$1.d();
    }

    private static final Unit d() {
        a$a.z(lg.a.a, "ShortTvViewModel", "Cache---\u6ca1\u6709\u8fd0\u8425\u4f4d\u7f13\u5b58", false, 4, null);
        return Unit.a;
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShortTvViewModel shortTvViewModel = this.this$0;
        Context context = this.$context;
        object = new ShortTvViewModel$loadCache$1$1(shortTvViewModel, context, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvViewModel$loadCache$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvViewModel$loadCache$1$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        Object object2;
        block8: {
            String string2;
            Object object3;
            Object object4;
            block7: {
                IntrinsicsKt.f();
                int n8 = this.label;
                if (n8 != 0) {
                    object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw object;
                }
                ResultKt.b(object);
                object = this.this$0;
                object2 = this.$context;
                try {
                    int n9;
                    object4 = Result.Companion;
                    object4 = h.a;
                    object4 = ((h)object4).d();
                    object3 = "short_tv_operating_data";
                    string2 = "";
                    object4 = ((MMKV)object4).getString((String)object3, string2);
                    if (object4 != null && (n9 = object4.length()) != 0) break block7;
                }
                catch (Throwable throwable2) {
                    break block8;
                }
                object4 = ShortTvViewModel.s((ShortTvViewModel)object);
                object4 = ((a)object4).a((Context)object2);
            }
            object2 = OperatingResp.class;
            object2 = com.blankj.utilcode.util.o.d((String)object4, object2);
            if ((object2 = (OperatingResp)object2) != null) {
                boolean bl;
                object4 = "from_cache";
                ((OperatingResp)object2).setSourceFrom((String)object4);
                object3 = lg.a.a;
                string2 = "ShortTvViewModel";
                object4 = ((OperatingResp)object2).getBanners();
                if (object4 != null) {
                    bl = object4.size();
                    object4 = Boxing.d(bl ? 1 : 0);
                } else {
                    bl = false;
                    object4 = null;
                }
                String[] stringArray = new StringBuilder();
                String string3 = "Cache---\u6709\u8fd0\u8425\u4f4d\u7f13\u5b58 banner:";
                stringArray.append(string3);
                stringArray.append(object4);
                object4 = " ";
                stringArray.append((String)object4);
                object4 = stringArray.toString();
                stringArray = new String[]{object4};
                int n10 = 4;
                string3 = null;
                a$a.r((a$a)object3, string2, stringArray, false, n10, null);
                bl = true;
                ((OperatingResp)object2).setCache(bl);
                ShortTvViewModel.F((ShortTvViewModel)object, (OperatingResp)object2);
                object = ((ShortTvViewModel)object).i0();
                ((b0)object).n(object2);
                object = Unit.a;
            } else {
                object = new o();
            }
            Result.constructor-impl(object);
            return Unit.a;
        }
        object2 = Result.Companion;
        Object object5 = ResultKt.a(throwable2);
        Result.constructor-impl(object5);
        return Unit.a;
    }
}

