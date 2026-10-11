/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import android.content.Context;
import androidx.lifecycle.b0;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.o;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.report.launch.b;
import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.viewmodel.RoomPostViewModel;
import java.util.Collection;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a$a;
import yo.a;

final class RoomPostViewModel$loadPostExploreBuiltInCache$1
extends SuspendLambda
implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RoomPostViewModel this$0;

    RoomPostViewModel$loadPostExploreBuiltInCache$1(RoomPostViewModel roomPostViewModel, Continuation continuation) {
        this.this$0 = roomPostViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        RoomPostViewModel roomPostViewModel = this.this$0;
        RoomPostViewModel$loadPostExploreBuiltInCache$1 roomPostViewModel$loadPostExploreBuiltInCache$1 = new RoomPostViewModel$loadPostExploreBuiltInCache$1(roomPostViewModel, continuation);
        roomPostViewModel$loadPostExploreBuiltInCache$1.L$0 = object;
        return roomPostViewModel$loadPostExploreBuiltInCache$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (RoomPostViewModel$loadPostExploreBuiltInCache$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RoomPostViewModel$loadPostExploreBuiltInCache$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        Object object2;
        block12: {
            block13: {
                Object object3;
                Object object4;
                String string2;
                block8: {
                    int n8;
                    CharSequence charSequence;
                    int n9;
                    block11: {
                        block9: {
                            block10: {
                                IntrinsicsKt.f();
                                int n10 = this.label;
                                if (n10 != 0) {
                                    object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    throw object;
                                }
                                ResultKt.b(object);
                                object = (n0)this.L$0;
                                object = b.a;
                                object2 = ((b)object).b();
                                string2 = "";
                                object2 = ((MMKV)object2).getString("room_cache_data", string2);
                                object4 = this.this$0;
                                n9 = ((RoomPostViewModel)object4).X();
                                if (n9 != 0) {
                                    int n11;
                                    object4 = ((b)object).b().getString("post_explore_net_cache_exp", string2);
                                    object = ((b)object).b();
                                    object3 = "post_explore_exposed_cache";
                                    object = ((MMKV)object).getString((String)object3, string2);
                                    if (object2 != null && (n10 = object2.length()) != 0 || object4 != null && (n10 = object4.length()) != 0 || object != null && (n11 = object.length()) != 0) {
                                        a$a.f(lg.a.a, "RoomPostVM", "loadPostExploreBuiltInCache, \u6709\u7f13\u5b58\u6570\u636e\uff0c\u4e0d\u4f7f\u7528\u5185\u7f6e", false, 4, null);
                                        return Unit.a;
                                    }
                                } else {
                                    int n12;
                                    object = ((b)object).b();
                                    object4 = "post_explore_net_cache";
                                    object = ((MMKV)object).getString((String)object4, string2);
                                    if (object2 != null && (n10 = object2.length()) != 0 || object != null && (n12 = object.length()) != 0) {
                                        a$a.f(lg.a.a, "RoomPostVM", "loadPostExploreBuiltInCache, \u6709\u624b\u52a8\u7f13\u5b58\u6216\u7f51\u7edc\u7f13\u5b58\uff0c\u4e0d\u4f7f\u7528\u5185\u7f6e", false, 4, null);
                                        return Unit.a;
                                    }
                                }
                                object = this.this$0;
                                try {
                                    object2 = Result.Companion;
                                    long l8 = System.currentTimeMillis();
                                    RoomPostViewModel.w((RoomPostViewModel)object, l8);
                                    object2 = RoomPostViewModel.f((RoomPostViewModel)object);
                                    object4 = Utils.a();
                                    string2 = "getApp(...)";
                                    Intrinsics.g(object4, string2);
                                    object2 = ((a)object2).a((Context)object4);
                                    if (object2 == null || (n9 = object2.length()) == 0) break block8;
                                    object4 = PostSubjectBean.class;
                                    object2 = o.d((String)object2, object4);
                                    object2 = (PostSubjectBean)object2;
                                    object4 = lg.a.a;
                                    string2 = "RoomPostVM";
                                    object3 = ((PostSubjectBean)object2).getItems();
                                    if (object3 == null) break block9;
                                    object3 = CollectionsKt.k0((List)object3);
                                    if ((object3 = (PostSubjectItem)object3) == null) break block9;
                                    charSequence = ((PostSubjectItem)object3).getTitle();
                                    if (charSequence == null || (n8 = charSequence.length()) == 0) break block10;
                                    object3 = ((PostSubjectItem)object3).getTitle();
                                    break block11;
                                }
                                catch (Throwable throwable2) {
                                    break block12;
                                }
                            }
                            object3 = ((PostSubjectItem)object3).getContent();
                            break block11;
                        }
                        object3 = null;
                    }
                    charSequence = new StringBuilder();
                    String string3 = "loadPostExploreBuiltInCache, \u5185\u7f6e--hase cache,show cache, firstContent:";
                    ((StringBuilder)charSequence).append(string3);
                    ((StringBuilder)charSequence).append((String)object3);
                    object3 = ((StringBuilder)charSequence).toString();
                    int n13 = 4;
                    n8 = 0;
                    charSequence = null;
                    a$a.f((a$a)object4, string2, (String)object3, false, n13, null);
                    object4 = ((PostSubjectBean)object2).getItems();
                    object4 = (Collection)object4;
                    if (object4 != null && (n9 = (int)(object4.isEmpty() ? 1 : 0)) == 0) {
                        object = RoomPostViewModel.j((RoomPostViewModel)object);
                        ((b0)object).n(object2);
                    }
                    break block13;
                }
                object2 = lg.a.a;
                object4 = "RoomPostVM";
                string2 = "loadPostExploreBuiltInCache, \u65e0\u5185\u7f6e";
                int n14 = 4;
                boolean bl = false;
                Object var13_17 = null;
                object3 = null;
                a$a.f((a$a)object2, (String)object4, string2, false, n14, null);
            }
            object = Unit.a;
            Result.constructor-impl(object);
            return Unit.a;
        }
        object2 = Result.Companion;
        Object object5 = ResultKt.a(throwable2);
        Result.constructor-impl(object5);
        return Unit.a;
    }
}

