/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.viewmodel.preload;

import androidx.lifecycle.b0;
import com.tencent.mmkv.MMKV;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.baselib.report.launch.b;
import com.transsion.home.bean.AppTab;
import com.transsion.home.viewmodel.preload.PreloadTrendingData;
import java.util.List;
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
import vg.a;

final class PreloadTrendingData$getAppTab$1
extends SuspendLambda
implements Function2 {
    Object L$0;
    int label;
    final /* synthetic */ PreloadTrendingData this$0;

    PreloadTrendingData$getAppTab$1(PreloadTrendingData preloadTrendingData, Continuation continuation) {
        this.this$0 = preloadTrendingData;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PreloadTrendingData preloadTrendingData = this.this$0;
        object = new PreloadTrendingData$getAppTab$1(preloadTrendingData, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PreloadTrendingData$getAppTab$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PreloadTrendingData$getAppTab$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Exception exception2;
        Object object2;
        boolean bl;
        String string2;
        String string3;
        Object object3;
        block38: {
            int n8;
            int n9;
            String string4;
            CharSequence charSequence;
            CharSequence charSequence2;
            int n10;
            Object object4;
            Object object5;
            Integer n11;
            Object object6;
            block37: {
                block36: {
                    object3 = IntrinsicsKt.f();
                    boolean bl2 = this.label;
                    string3 = null;
                    object6 = " version=";
                    string2 = "PreloadTrending";
                    bl = true;
                    n11 = null;
                    if (bl2) {
                        if (bl2 != bl) {
                            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw object;
                        }
                        object3 = (AppTab)this.L$0;
                        ResultKt.b(object);
                    } else {
                        ResultKt.b(object);
                        object = this.this$0;
                        object = PreloadTrendingData.j((PreloadTrendingData)object);
                        if (object != null) {
                            object2 = this.this$0;
                            object5 = ((AppTab)object).getHomeTabs();
                            object5 = PreloadTrendingData.i((PreloadTrendingData)object2, (List)object5);
                            ((AppTab)object).resetHomeTabs((List)object5);
                            object5 = PreloadTrendingData.h((PreloadTrendingData)object2, (AppTab)object);
                            ((AppTab)object).setBottomTabs((List)object5);
                            object5 = lg.a.a;
                            object4 = ((AppTab)object).getBottomTabs();
                            if (object4 != null) {
                                n10 = object4.size();
                                object4 = Boxing.d(n10);
                            } else {
                                n10 = 0;
                                object4 = null;
                            }
                            charSequence2 = ((AppTab)object).getVersion();
                            charSequence = new StringBuilder();
                            string4 = "get tab cache ";
                            ((StringBuilder)charSequence).append(string4);
                            ((StringBuilder)charSequence).append(object4);
                            ((StringBuilder)charSequence).append((String)object6);
                            ((StringBuilder)charSequence).append((String)charSequence2);
                            object4 = ((StringBuilder)charSequence).toString();
                            ((a$a)object5).c(string2, (String)object4, bl);
                            PreloadTrendingData.s((PreloadTrendingData)object2, (AppTab)object);
                            object5 = ((PreloadTrendingData)object2).C();
                            ((b0)object5).n(object);
                            PreloadTrendingData.o((PreloadTrendingData)object2, (AppTab)object);
                        } else {
                            object = null;
                        }
                        object2 = b.a;
                        object2 = ((b)object2).b();
                        object5 = "key_or_content_mode_local";
                        n10 = -1;
                        bl2 = ((MMKV)object2).getInt((String)object5, n10);
                        if (bl2 >= false) {
                            if (bl2 == bl) {
                                bl2 = bl;
                            } else {
                                bl2 = false;
                                object2 = null;
                            }
                            object2 = Boxing.a(bl2);
                        } else {
                            bl2 = false;
                            object2 = null;
                        }
                        object5 = lg.a.a;
                        object4 = new StringBuilder();
                        charSequence2 = "homeTab getAppTab ,isUGCMode:";
                        ((StringBuilder)object4).append((String)charSequence2);
                        ((StringBuilder)object4).append(object2);
                        object4 = ((StringBuilder)object4).toString();
                        ((a$a)object5).c(string2, (String)object4, bl);
                        object5 = this.this$0;
                        object5 = PreloadTrendingData.n((PreloadTrendingData)object5);
                        object4 = a.a;
                        object4 = ((vg.a$a)object4).a();
                        this.L$0 = object;
                        this.label = bl;
                        object2 = object5.g((Boolean)object2, (String)object4, this);
                        if (object2 == object3) {
                            return object3;
                        }
                        object3 = object;
                        object = object2;
                    }
                    try {
                        object2 = this.this$0;
                        object = (BaseDto)object;
                        object = ((BaseDto)object).getData();
                        object = (AppTab)object;
                        if (object == null) break block36;
                        object5 = ((AppTab)object).getHomeTabs();
                        break block37;
                    }
                    catch (Exception exception2) {}
                    break block38;
                }
                n9 = 0;
                object5 = null;
            }
            object5 = PreloadTrendingData.i((PreloadTrendingData)object2, (List)object5);
            if (object != null) {
                ((AppTab)object).resetHomeTabs((List)object5);
            }
            if (object != null) {
                object5 = PreloadTrendingData.h((PreloadTrendingData)object2, (AppTab)object);
                ((AppTab)object).setBottomTabs((List)object5);
            }
            object5 = lg.a.a;
            if (object != null && (object4 = ((AppTab)object).getHomeTabs()) != null) {
                n10 = object4.size();
                object4 = Boxing.d(n10);
            } else {
                n10 = 0;
                object4 = null;
            }
            charSequence2 = new StringBuilder();
            charSequence = "homeTab size=";
            ((StringBuilder)charSequence2).append((String)charSequence);
            ((StringBuilder)charSequence2).append(object4);
            object4 = ((StringBuilder)charSequence2).toString();
            ((a$a)object5).c(string2, (String)object4, bl);
            if (object != null && (object4 = ((AppTab)object).getBottomTabs()) != null) {
                n10 = object4.size();
                object4 = Boxing.d(n10);
            } else {
                n10 = 0;
                object4 = null;
            }
            charSequence2 = object != null ? ((AppTab)object).getVersion() : null;
            charSequence = new StringBuilder();
            string4 = "bottomTab size=";
            ((StringBuilder)charSequence).append(string4);
            ((StringBuilder)charSequence).append(object4);
            ((StringBuilder)charSequence).append((String)object6);
            ((StringBuilder)charSequence).append((String)charSequence2);
            object6 = ((StringBuilder)charSequence).toString();
            ((a$a)object5).c(string2, (String)object6, bl);
            object6 = ((PreloadTrendingData)object2).D();
            ((b0)object6).n(object);
            PreloadTrendingData.o((PreloadTrendingData)object2, (AppTab)object);
            if (object3 != null) {
                object6 = ((AppTab)object3).getVersion();
            } else {
                n8 = 0;
                object6 = null;
            }
            if (object != null) {
                object5 = ((AppTab)object).getVersion();
            } else {
                n9 = 0;
                object5 = null;
            }
            n8 = Intrinsics.c(object6, object5);
            if (n8 != 0) {
                if (object3 != null && (object6 = ((AppTab)object3).getHomeTabs()) != null) {
                    n8 = object6.size();
                    object6 = Boxing.d(n8);
                } else {
                    n8 = 0;
                    object6 = null;
                }
                if (object != null && (object5 = ((AppTab)object).getHomeTabs()) != null) {
                    n9 = object5.size();
                    object5 = Boxing.d(n9);
                } else {
                    n9 = 0;
                    object5 = null;
                }
                n8 = Intrinsics.c(object6, object5) ? 1 : 0;
                if (n8 != 0) {
                    int n12;
                    if (object3 != null && (object3 = ((AppTab)object3).getBottomTabs()) != null) {
                        n12 = object3.size();
                        object3 = Boxing.d(n12);
                    } else {
                        n12 = 0;
                        object3 = null;
                    }
                    if (object != null && (object6 = ((AppTab)object).getBottomTabs()) != null) {
                        n8 = object6.size();
                        n11 = Boxing.d(n8);
                    }
                    if ((n12 = (int)(Intrinsics.c(object3, n11) ? 1 : 0)) != 0) return Unit.a;
                }
            }
            PreloadTrendingData.q((PreloadTrendingData)object2, (AppTab)object);
            return Unit.a;
        }
        object3 = this.this$0.D().f();
        if (object3 == null) {
            object3 = this.this$0;
            PreloadTrendingData.r((PreloadTrendingData)object3, false);
        }
        object3 = lg.a.a;
        String string5 = exception2.getMessage();
        object2 = new StringBuilder();
        string3 = "getHomeTab error ";
        ((StringBuilder)object2).append(string3);
        ((StringBuilder)object2).append(string5);
        string5 = ((StringBuilder)object2).toString();
        ((a$a)object3).i(string2, string5, bl);
        return Unit.a;
    }
}

