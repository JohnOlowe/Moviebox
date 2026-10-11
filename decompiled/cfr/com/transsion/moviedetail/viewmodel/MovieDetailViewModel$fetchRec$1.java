/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.viewmodel;

import bh.b;
import com.google.gson.JsonObject;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.postdetail.bean.ForYouBean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a$a;
import okhttp3.RequestBody;
import vg.a;

final class MovieDetailViewModel$fetchRec$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $isTablet;
    final /* synthetic */ int $page;
    final /* synthetic */ String $subjectId;
    final /* synthetic */ Integer $subjectType;
    int label;
    final /* synthetic */ MovieDetailViewModel this$0;

    MovieDetailViewModel$fetchRec$1(String string2, Integer n8, int n9, boolean bl, MovieDetailViewModel movieDetailViewModel, Continuation continuation) {
        this.$subjectId = string2;
        this.$subjectType = n8;
        this.$page = n9;
        this.$isTablet = bl;
        this.this$0 = movieDetailViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$subjectId;
        Integer n8 = this.$subjectType;
        int n9 = this.$page;
        boolean bl = this.$isTablet;
        MovieDetailViewModel movieDetailViewModel = this.this$0;
        object = new MovieDetailViewModel$fetchRec$1(string2, n8, n9, bl, movieDetailViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MovieDetailViewModel$fetchRec$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MovieDetailViewModel$fetchRec$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block58: {
            block57: {
                block53: {
                    block55: {
                        block56: {
                            block54: {
                                var2_2 = IntrinsicsKt.f();
                                var3_3 = this.label;
                                var4_4 = 1;
                                if (var3_3 != 0) {
                                    if (var3_3 == var4_4) {
                                        ResultKt.b(var1_1);
                                        break block53;
                                    }
                                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    throw var1_1;
                                }
                                ResultKt.b(var1_1);
                                var5_5 = lg.a.a;
                                var6_6 = "MovieDetailViewModel";
                                var1_1 = this.$subjectId;
                                var7_7 = this.$subjectType;
                                var8_8 = this.$page;
                                var9_9 = new StringBuilder();
                                var10_10 = "fetchRec,subjectId:";
                                var9_9.append(var10_10);
                                var9_9.append((String)var1_1);
                                var1_1 = ", subjectType:";
                                var9_9.append((String)var1_1);
                                var9_9.append(var7_7);
                                var1_1 = ",page: ";
                                var9_9.append((String)var1_1);
                                var9_9.append(var8_8);
                                var11_11 = var9_9.toString();
                                var12_12 = 4;
                                var9_9 = null;
                                a$a.f((a$a)var5_5, var6_6, var11_11, false, var12_12, null);
                                var1_1 = new JsonObject();
                                var7_7 = this.$subjectType;
                                var5_5 = SubjectType.MUSIC;
                                var13_13 = var5_5.getValue();
                                var14_14 = 8;
                                if (var7_7 == null) break block54;
                                var3_3 = var7_7.intValue();
                                if (var3_3 == var13_13) break block55;
                            }
                            var7_7 = this.$subjectType;
                            var5_5 = SubjectType.EDUCATION;
                            var13_13 = var5_5.getValue();
                            if (var7_7 == null) break block56;
                            var3_3 = var7_7.intValue();
                            if (var3_3 == var13_13) break block55;
                        }
                        var3_3 = (int)this.$isTablet;
                        if (var3_3 != 0) break block55;
                        var14_14 = 6;
                    }
                    var7_7 = "subjectId";
                    var5_5 = this.$subjectId;
                    var1_1.addProperty((String)var7_7, (String)var5_5);
                    var7_7 = "perPage";
                    var5_5 = Boxing.d(var14_14);
                    var1_1.addProperty((String)var7_7, (Number)var5_5);
                    var7_7 = "page";
                    var13_13 = this.$page;
                    var5_5 = Boxing.d(var13_13);
                    var1_1.addProperty((String)var7_7, (Number)var5_5);
                    var7_7 = b.a;
                    var1_1 = var1_1.toString();
                    var5_5 = "toString(...)";
                    Intrinsics.g(var1_1, (String)var5_5);
                    var1_1 = var7_7.a(var1_1);
                    if (var1_1 == null) ** GOTO lbl-1000
                    var7_7 = this.this$0;
                    var7_7 = MovieDetailViewModel.n((MovieDetailViewModel)var7_7);
                    var5_5 = a.a;
                    var5_5 = var5_5.a();
                    this.label = var4_4;
                    var1_1 = var7_7.d((String)var5_5, (RequestBody)var1_1, this);
                    if (var1_1 != var2_2) break block53;
                    return var2_2;
                }
                var1_1 = (BaseDto)var1_1;
                if (var1_1 == null) ** GOTO lbl-1000
                var2_2 = var1_1.getCode();
                var7_7 = "0";
                var15_15 = Intrinsics.c(var2_2, var7_7);
                if (!var15_15) break block57;
                var1_1 = var1_1.getData();
                var1_1 = (ForYouBean)var1_1;
                break block58;
            }
            var1_1 = null;
        }
        if (var1_1 != null) {
            var1_1 = var1_1.getItems();
        } else lbl-1000:
        // 3 sources

        {
            var1_1 = null;
        }
        var2_2 = this.this$0;
        var2_2 = MovieDetailViewModel.m((MovieDetailViewModel)var2_2);
        try {
            var2_2.n(var1_1);
        }
        catch (Exception v0) {
            var1_1 = MovieDetailViewModel.m(this.this$0);
            var1_1.n(null);
        }
        return Unit.a;
    }
}

