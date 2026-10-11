/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.viewmodel;

import bh.b;
import com.google.gson.JsonObject;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;
import okhttp3.RequestBody;
import vg.a;

final class MovieDetailViewModel$postRequestResource$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $before;
    final /* synthetic */ String $subjectId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MovieDetailViewModel this$0;

    MovieDetailViewModel$postRequestResource$1$1(String string2, boolean bl, MovieDetailViewModel movieDetailViewModel, Continuation continuation) {
        this.$subjectId = string2;
        this.$before = bl;
        this.this$0 = movieDetailViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$subjectId;
        boolean bl = this.$before;
        MovieDetailViewModel movieDetailViewModel = this.this$0;
        MovieDetailViewModel$postRequestResource$1$1 movieDetailViewModel$postRequestResource$1$1 = new MovieDetailViewModel$postRequestResource$1$1(string2, bl, movieDetailViewModel, continuation);
        movieDetailViewModel$postRequestResource$1$1.L$0 = object;
        return movieDetailViewModel$postRequestResource$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (MovieDetailViewModel$postRequestResource$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MovieDetailViewModel$postRequestResource$1$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block11: {
            block14: {
                block13: {
                    block12: {
                        block9: {
                            block10: {
                                var2_2 = IntrinsicsKt.f();
                                var3_3 = this.label;
                                var4_4 = 3;
                                var5_5 = 2;
                                var6_6 = 1;
                                if (var3_3 == 0) break block9;
                                if (var3_3 == var6_6) break block10;
                                if (var3_3 != var5_5 && var3_3 != var4_4) {
                                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    throw var1_1;
                                }
                                ResultKt.b(var1_1);
                                break block11;
                            }
                            var7_7 = (c)this.L$0;
                            ResultKt.b(var1_1);
                            break block12;
                        }
                        ResultKt.b(var1_1);
                        var7_7 = var1_1 = this.L$0;
                        var7_7 = (c)var1_1;
                        var1_1 = new JsonObject();
                        var8_8 = this.$subjectId;
                        var1_1.addProperty("subjectId", var8_8);
                        var9_9 = this.$before;
                        var10_10 = Boxing.a(var9_9);
                        var1_1.addProperty("before", (Boolean)var10_10);
                        var10_10 = b.a;
                        var1_1 = var1_1.toString();
                        var8_8 = "toString(...)";
                        Intrinsics.g(var1_1, var8_8);
                        var1_1 = var10_10.a(var1_1);
                        if (var1_1 != null) {
                            var10_10 = MovieDetailViewModel.n(this.this$0);
                            var8_8 = a.a.a();
                            this.L$0 = var7_7;
                            this.label = var6_6;
                            if ((var1_1 = var10_10.f(var8_8, (RequestBody)var1_1, this)) == var2_2) {
                                return var2_2;
                            } else {
                                ** GOTO lbl40
                            }
                        }
                        break block13;
                    }
                    var1_1 = (BaseDto)var1_1;
                    break block14;
                }
                var1_1 = null;
            }
            if (var1_1 != null) {
                var11_11 = var1_1.getCode();
            } else {
                var6_6 = 0;
                var11_11 = null;
            }
            var10_10 = "0";
            var6_6 = (int)Intrinsics.c(var11_11, var10_10);
            if (var6_6 == 0) {
                this.L$0 = null;
                this.label = var5_5;
                var1_1 = var7_7.emit(null, this);
                if (var1_1 == var2_2) {
                    return var2_2;
                }
            } else {
                var1_1 = var1_1.getData();
                this.L$0 = null;
                this.label = var4_4;
                if ((var1_1 = var7_7.emit(var1_1, this)) == var2_2) {
                    return var2_2;
                }
            }
        }
        return Unit.a;
    }
}

