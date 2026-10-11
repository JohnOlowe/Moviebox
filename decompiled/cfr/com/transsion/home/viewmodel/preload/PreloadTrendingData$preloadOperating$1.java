/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.viewmodel.preload;

import android.content.Context;
import androidx.lifecycle.b0;
import com.blankj.utilcode.util.o;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.report.launch.b;
import com.transsion.home.bean.MainOperateData;
import com.transsion.home.viewmodel.preload.PreloadTrendingBuiltInHelper;
import com.transsion.home.viewmodel.preload.PreloadTrendingData;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class PreloadTrendingData$preloadOperating$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Context $context;
    int label;
    final /* synthetic */ PreloadTrendingData this$0;

    PreloadTrendingData$preloadOperating$1(PreloadTrendingData preloadTrendingData, Context context, Continuation continuation) {
        this.this$0 = preloadTrendingData;
        this.$context = context;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PreloadTrendingData preloadTrendingData = this.this$0;
        Context context = this.$context;
        object = new PreloadTrendingData$preloadOperating$1(preloadTrendingData, context, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PreloadTrendingData$preloadOperating$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PreloadTrendingData$preloadOperating$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Exception exception2;
        String string2;
        String string3;
        boolean bl;
        block9: {
            block6: {
                IntrinsicsKt.f();
                bl = this.label;
                if (bl) {
                    object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw object;
                }
                ResultKt.b(object);
                object = b.a.b();
                Object object2 = "main_operating_data";
                string3 = "";
                object = ((MMKV)object).getString((String)object2, string3);
                if (object == null || !(bl = object.length())) {
                    object = PreloadTrendingData.k(this.this$0);
                    object2 = this.$context;
                    object = ((PreloadTrendingBuiltInHelper)object).e((Context)object2);
                }
                bl = true;
                string2 = "PreloadTrending";
                if (object != null) {
                    Object object3;
                    Object object4;
                    Object object5;
                    block8: {
                        block7: {
                            try {
                                int n8 = object.length();
                                if (n8 == 0) break block6;
                                object5 = MainOperateData.class;
                                object = o.d((String)object, object5);
                                if ((object = (MainOperateData)object) == null) return Unit.a;
                                object5 = this.this$0;
                                object4 = "from_cache";
                                ((MainOperateData)object).setSourceFrom((String)object4);
                                object4 = a.a;
                                object3 = ((MainOperateData)object).getItems();
                                if (object3 == null) break block7;
                                int n9 = object3.size();
                                object3 = Boxing.d(n9);
                                break block8;
                            }
                            catch (Exception exception2) {
                                break block9;
                            }
                        }
                        boolean bl2 = false;
                        object3 = null;
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    String string4 = "load operating cache size=";
                    stringBuilder.append(string4);
                    stringBuilder.append(object3);
                    object3 = "}";
                    stringBuilder.append((String)object3);
                    object3 = stringBuilder.toString();
                    ((a$a)object4).c(string2, (String)object3, bl);
                    object4 = ((PreloadTrendingData)object5).J();
                    ((b0)object4).n(object);
                    object = ((MainOperateData)object).getVersion();
                    if (object == null) {
                        object = string3;
                    }
                    boolean bl3 = ((PreloadTrendingData)object5).Q((String)object);
                    Boxing.a(bl3);
                    return Unit.a;
                }
            }
            object = this.this$0;
            ((PreloadTrendingData)object).Q(string3);
            object = a.a;
            String string5 = "preloadOperatingCache json is null";
            ((a$a)object).c(string2, string5, bl);
            return Unit.a;
        }
        a$a a$a = a.a;
        Object object6 = exception2.getMessage();
        StringBuilder stringBuilder = new StringBuilder();
        String string6 = "exception when from json ";
        stringBuilder.append(string6);
        stringBuilder.append((String)object6);
        object6 = stringBuilder.toString();
        a$a.c(string2, (String)object6, bl);
        object6 = this.this$0;
        boolean bl4 = ((PreloadTrendingData)object6).Q(string3);
        Boxing.a(bl4);
        return Unit.a;
    }
}

