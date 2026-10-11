/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import androidx.lifecycle.b0;
import com.blankj.utilcode.util.o;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.report.launch.b;
import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.viewmodel.RoomPostViewModel;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class RoomPostViewModel$loadPostExploreNetCache$1
extends SuspendLambda
implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RoomPostViewModel this$0;

    RoomPostViewModel$loadPostExploreNetCache$1(RoomPostViewModel roomPostViewModel, Continuation continuation) {
        this.this$0 = roomPostViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        RoomPostViewModel roomPostViewModel = this.this$0;
        RoomPostViewModel$loadPostExploreNetCache$1 roomPostViewModel$loadPostExploreNetCache$1 = new RoomPostViewModel$loadPostExploreNetCache$1(roomPostViewModel, continuation);
        roomPostViewModel$loadPostExploreNetCache$1.L$0 = object;
        return roomPostViewModel$loadPostExploreNetCache$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (RoomPostViewModel$loadPostExploreNetCache$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RoomPostViewModel$loadPostExploreNetCache$1)object).invokeSuspend(object2);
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
            block9: {
                Object object3;
                Object object4;
                block4: {
                    String string2;
                    a$a a$a;
                    block5: {
                        block7: {
                            block6: {
                                IntrinsicsKt.f();
                                int n8 = this.label;
                                if (n8 != 0) {
                                    object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    throw object;
                                }
                                ResultKt.b(object);
                                object = (n0)this.L$0;
                                object = b.a;
                                object2 = ((b)object).b();
                                object4 = "room_cache_data";
                                object3 = "";
                                object2 = ((MMKV)object2).getString((String)object4, (String)object3);
                                if (object2 != null && (n8 = object2.length()) != 0) {
                                    a$a.f(a.a, "RoomPostVM", "loadPostExploreNetCache, \u6709\u624b\u52a8\u7f13\u5b58\u4e0d\u5904\u7406\u7f51\u7edc\u7f13\u5b58", false, 4, null);
                                    return Unit.a;
                                }
                                object2 = this.this$0;
                                try {
                                    int n9;
                                    object4 = Result.Companion;
                                    object = ((b)object).b();
                                    object4 = "post_explore_net_cache";
                                    int n10 = 0;
                                    object3 = null;
                                    object = ((MMKV)object).getString((String)object4, null);
                                    if (object == null || (n9 = object.length()) == 0) break block4;
                                    object4 = PostSubjectBean.class;
                                    object = o.d((String)object, object4);
                                    object = (PostSubjectBean)object;
                                    a$a = a.a;
                                    string2 = "RoomPostVM";
                                    object4 = ((PostSubjectBean)object).getItems();
                                    if (object4 == null) break block5;
                                    object4 = CollectionsKt.k0((List)object4);
                                    if ((object4 = (PostSubjectItem)object4) == null) break block5;
                                    object3 = ((PostSubjectItem)object4).getTitle();
                                    if (object3 == null || (n10 = object3.length()) == 0) break block6;
                                    object4 = ((PostSubjectItem)object4).getTitle();
                                    break block7;
                                }
                                catch (Throwable throwable2) {
                                    break block8;
                                }
                            }
                            object4 = ((PostSubjectItem)object4).getContent();
                        }
                        object3 = object4;
                    }
                    object4 = new StringBuilder();
                    String string3 = "loadPostExploreNetCache, \u7f51\u7edc\u672a\u66dd\u5149\u7f13\u5b58-hase cache,show cache,firstContent:";
                    ((StringBuilder)object4).append(string3);
                    ((StringBuilder)object4).append((String)object3);
                    string3 = ((StringBuilder)object4).toString();
                    int n11 = 4;
                    a$a.f(a$a, string2, string3, false, n11, null);
                    object2 = RoomPostViewModel.j((RoomPostViewModel)object2);
                    ((b0)object2).n(object);
                    break block9;
                }
                object2 = a.a;
                object4 = "RoomPostVM";
                object3 = "loadPostExploreNetCache, \u6ca1\u6709\u7f51\u7edc\u7f13\u5b58";
                int n12 = 4;
                Object var10_14 = null;
                Object var8_11 = null;
                a$a.f((a$a)object2, object4, (String)object3, false, n12, null);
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

