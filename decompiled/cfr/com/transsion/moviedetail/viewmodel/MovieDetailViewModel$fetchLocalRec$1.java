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

final class MovieDetailViewModel$fetchLocalRec$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $isTablet;
    final /* synthetic */ int $page;
    final /* synthetic */ String $requestKey;
    final /* synthetic */ Integer $subjectType;
    final /* synthetic */ boolean $useName;
    int label;
    final /* synthetic */ MovieDetailViewModel this$0;

    MovieDetailViewModel$fetchLocalRec$1(boolean bl, String string2, Integer n8, int n9, boolean bl2, MovieDetailViewModel movieDetailViewModel, Continuation continuation) {
        this.$useName = bl;
        this.$requestKey = string2;
        this.$subjectType = n8;
        this.$page = n9;
        this.$isTablet = bl2;
        this.this$0 = movieDetailViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        boolean bl = this.$useName;
        String string2 = this.$requestKey;
        Integer n8 = this.$subjectType;
        int n9 = this.$page;
        boolean bl2 = this.$isTablet;
        MovieDetailViewModel movieDetailViewModel = this.this$0;
        object = new MovieDetailViewModel$fetchLocalRec$1(bl, string2, n8, n9, bl2, movieDetailViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MovieDetailViewModel$fetchLocalRec$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MovieDetailViewModel$fetchLocalRec$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block75: {
            block74: {
                block66: {
                    block73: {
                        block72: {
                            block71: {
                                block70: {
                                    block68: {
                                        block69: {
                                            block67: {
                                                var2_2 = IntrinsicsKt.f();
                                                var3_3 = this.label;
                                                var4_4 = "0";
                                                var5_5 = 1;
                                                if (var3_3 != 0) {
                                                    if (var3_3 == var5_5) {
                                                        ResultKt.b(var1_1);
                                                        break block66;
                                                    }
                                                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                    throw var1_1;
                                                }
                                                ResultKt.b(var1_1);
                                                var6_6 = lg.a.a;
                                                var7_7 = "MovieDetailViewModel";
                                                var8_8 = this.$useName;
                                                var9_9 = this.$requestKey;
                                                var10_10 = this.$subjectType;
                                                var11_11 = this.$page;
                                                var12_12 = new StringBuilder();
                                                var13_13 = "fetchLocalRec,useName:";
                                                var12_12.append(var13_13);
                                                var12_12.append((boolean)var8_8);
                                                var1_1 = ", requestKey:";
                                                var12_12.append((String)var1_1);
                                                var12_12.append((String)var9_9);
                                                var1_1 = ",subjectType";
                                                var12_12.append((String)var1_1);
                                                var12_12.append(var10_10);
                                                var1_1 = ", page:";
                                                var12_12.append((String)var1_1);
                                                var12_12.append(var11_11);
                                                var10_10 = var12_12.toString();
                                                var14_14 = 4;
                                                var13_13 = null;
                                                var11_11 = 0;
                                                a$a.f((a$a)var6_6, (String)var7_7, (String)var10_10, false, var14_14, null);
                                                var1_1 = this.$subjectType;
                                                var9_9 = SubjectType.MUSIC;
                                                var3_3 = var9_9.getValue();
                                                var15_15 = 8;
                                                if (var1_1 == null) break block67;
                                                var8_8 = var1_1.intValue();
                                                if (var8_8 == var3_3) break block68;
                                            }
                                            var1_1 = this.$subjectType;
                                            var9_9 = SubjectType.EDUCATION;
                                            var3_3 = var9_9.getValue();
                                            if (var1_1 == null) break block69;
                                            var8_8 = var1_1.intValue();
                                            if (var8_8 == var3_3) break block68;
                                        }
                                        var8_8 = (int)this.$isTablet;
                                        if (var8_8 != 0) break block68;
                                        var15_15 = 6;
                                    }
                                    var1_1 = new JsonObject();
                                    var9_9 = "subjectId";
                                    var16_16 = this.$useName;
                                    if (var16_16 == 0) break block70;
                                    var7_7 = var4_4;
                                    break block71;
                                }
                                var7_7 = this.$requestKey;
                            }
                            var1_1.addProperty((String)var9_9, (String)var7_7);
                            var9_9 = "name";
                            var16_16 = this.$useName;
                            if (var16_16 == 0) break block72;
                            var7_7 = this.$requestKey;
                            break block73;
                        }
                        var7_7 = "";
                    }
                    var1_1.addProperty((String)var9_9, (String)var7_7);
                    var9_9 = "page";
                    var16_16 = this.$page;
                    var7_7 = Boxing.d(var16_16);
                    var1_1.addProperty((String)var9_9, (Number)var7_7);
                    var9_9 = "perPage";
                    var6_6 = Boxing.d(var15_15);
                    var1_1.addProperty((String)var9_9, (Number)var6_6);
                    var9_9 = b.a;
                    var1_1 = var1_1.toString();
                    var6_6 = "toString(...)";
                    Intrinsics.g(var1_1, (String)var6_6);
                    var1_1 = var9_9.a(var1_1);
                    if (var1_1 == null) ** GOTO lbl-1000
                    var9_9 = this.this$0;
                    var9_9 = MovieDetailViewModel.n((MovieDetailViewModel)var9_9);
                    var6_6 = a.a;
                    var6_6 = var6_6.a();
                    this.label = var5_5;
                    var1_1 = var9_9.h((String)var6_6, (RequestBody)var1_1, this);
                    if (var1_1 != var2_2) break block66;
                    return var2_2;
                }
                var1_1 = (BaseDto)var1_1;
                if (var1_1 == null) ** GOTO lbl-1000
                var2_2 = var1_1.getCode();
                var17_17 = Intrinsics.c(var2_2, var4_4);
                if (!var17_17) break block74;
                var1_1 = var1_1.getData();
                var1_1 = (ForYouBean)var1_1;
                break block75;
            }
            var8_8 = 0;
            var1_1 = null;
        }
        if (var1_1 != null) {
            var1_1 = var1_1.getItems();
        } else lbl-1000:
        // 3 sources

        {
            var8_8 = 0;
            var1_1 = null;
        }
        var6_6 = lg.a.a;
        var7_7 = "MovieDetailViewModel";
        var2_2 = new StringBuilder();
        var9_9 = "fetchLocalRec,items: ";
        var2_2.append((String)var9_9);
        var2_2.append(var1_1);
        var10_10 = var2_2.toString();
        var14_14 = 4;
        var13_13 = null;
        var11_11 = 0;
        a$a.f((a$a)var6_6, (String)var7_7, (String)var10_10, false, var14_14, null);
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

