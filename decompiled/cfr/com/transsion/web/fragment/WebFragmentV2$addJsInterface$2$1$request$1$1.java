/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.fragment;

import bh.b;
import com.blankj.utilcode.util.o;
import com.transsion.web.bean.ApiRequestData;
import com.transsion.web.fragment.WebFragmentV2;
import java.util.LinkedHashMap;
import java.util.Locale;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.j0;

final class WebFragmentV2$addJsInterface$2$1$request$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ ApiRequestData $requestData;
    final /* synthetic */ String $url;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ WebFragmentV2 this$0;

    WebFragmentV2$addJsInterface$2$1$request$1$1(ApiRequestData apiRequestData, WebFragmentV2 webFragmentV2, String string2, Continuation continuation) {
        this.$requestData = apiRequestData;
        this.this$0 = webFragmentV2;
        this.$url = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ApiRequestData apiRequestData = this.$requestData;
        WebFragmentV2 webFragmentV2 = this.this$0;
        String string2 = this.$url;
        WebFragmentV2$addJsInterface$2$1$request$1$1 webFragmentV2$addJsInterface$2$1$request$1$1 = new WebFragmentV2$addJsInterface$2$1$request$1$1(apiRequestData, webFragmentV2, string2, continuation);
        webFragmentV2$addJsInterface$2$1$request$1$1.L$0 = object;
        return webFragmentV2$addJsInterface$2$1$request$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (WebFragmentV2$addJsInterface$2$1$request$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((WebFragmentV2$addJsInterface$2$1$request$1$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object invokeSuspend(Object var1_1) {
        block16: {
            block20: {
                block17: {
                    block19: {
                        block18: {
                            block13: {
                                block14: {
                                    block15: {
                                        var2_2 = IntrinsicsKt.f();
                                        var3_3 = this.label;
                                        var4_4 = 4;
                                        var5_5 = 3;
                                        var6_6 = 2;
                                        var7_7 = 1;
                                        if (var3_3 == 0) break block13;
                                        if (var3_3 == var7_7) break block14;
                                        if (var3_3 == var6_6) break block15;
                                        if (var3_3 != var5_5 && var3_3 != var4_4) {
                                            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            throw var1_1;
                                        }
                                        ResultKt.b(var1_1);
                                        break block16;
                                    }
                                    var8_8 = (c)this.L$0;
                                    ResultKt.b(var1_1);
                                    break block17;
                                }
                                var8_8 = (c)this.L$0;
                                ResultKt.b(var1_1);
                                break block18;
                            }
                            ResultKt.b(var1_1);
                            var8_8 = var1_1 = this.L$0;
                            var8_8 = (c)var1_1;
                            var1_1 = this.$requestData.getMethods();
                            var9_9 /* !! */  = Locale.ROOT;
                            var1_1 = var1_1.toUpperCase((Locale)var9_9 /* !! */ );
                            Intrinsics.g(var1_1, "toUpperCase(...)");
                            var9_9 /* !! */  = "POST";
                            var10_10 = Intrinsics.c(var1_1, var9_9 /* !! */ );
                            if (var10_10) {
                                var1_1 = this.$requestData.getQueryParams();
                                if (var1_1 != null) {
                                    var1_1 = b.a;
                                    var11_11 = o.j(this.$requestData.getQueryParams());
                                    var9_9 /* !! */  = "toJson(...)";
                                    Intrinsics.g(var11_11, var9_9 /* !! */ );
                                    var1_1 = var1_1.a(var11_11);
                                } else {
                                    var10_10 = false;
                                    var1_1 = null;
                                }
                                var11_11 = WebFragmentV2.g1(this.this$0);
                                var9_9 /* !! */  = this.$url;
                                var12_12 = this.$requestData.getHeaders();
                                if (var12_12 == null) {
                                    var12_12 = new LinkedHashMap<K, V>();
                                }
                                this.L$0 = var8_8;
                                this.label = var7_7;
                                if ((var1_1 = var11_11.a((String)var9_9 /* !! */ , var12_12, (RequestBody)var1_1, this)) == var2_2) {
                                    return var2_2;
                                } else {
                                    ** GOTO lbl54
                                }
                            }
                            break block19;
                        }
                        var1_1 = (j0)var1_1;
                        break block20;
                    }
                    var1_1 = WebFragmentV2.g1(this.this$0);
                    var13_14 = this.$url;
                    var9_9 /* !! */  = this.$requestData.getHeaders();
                    if (var9_9 /* !! */  == null) {
                        var9_9 /* !! */  = new LinkedHashMap<K, V>();
                    }
                    if ((var12_13 = this.$requestData.getQueryParams()) == null) {
                        var12_13 = new LinkedHashMap<K, V>();
                    }
                    this.L$0 = var8_8;
                    this.label = var6_6;
                    if ((var1_1 = var1_1.b(var13_14, var9_9 /* !! */ , var12_13, this)) == var2_2) {
                        return var2_2;
                    }
                }
                var1_1 = (j0)var1_1;
            }
            var6_6 = (int)var1_1.e();
            if (var6_6 != 0 && (var11_11 = var1_1.a()) != null) {
                var1_1 = var1_1.a();
                Intrinsics.e(var1_1);
                var1_1 = ((ResponseBody)var1_1).string();
                this.L$0 = null;
                this.label = var5_5;
                var1_1 = var8_8.emit(var1_1, this);
                if (var1_1 == var2_2) {
                    return var2_2;
                }
            } else {
                this.L$0 = null;
                this.label = var4_4;
                var1_1 = var8_8.emit(null, this);
                if (var1_1 == var2_2) {
                    return var2_2;
                }
            }
        }
        return Unit.a;
    }
}

