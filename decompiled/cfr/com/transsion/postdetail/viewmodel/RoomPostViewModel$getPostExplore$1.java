/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import com.tencent.mmkv.MMKV;
import com.transsion.baselib.report.launch.b;
import com.transsion.postdetail.viewmodel.RoomPostViewModel;
import com.transsion.postdetail.viewmodel.RoomPostViewModel$getPostExplore$1$1;
import com.transsion.postdetail.viewmodel.RoomPostViewModel$getPostExplore$1$2;
import com.transsion.postdetail.viewmodel.RoomPostViewModel$getPostExplore$1$a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.flow.d;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;

final class RoomPostViewModel$getPostExplore$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $insertPostId;
    final /* synthetic */ boolean $isFirstLoad;
    final /* synthetic */ boolean $isRefresh;
    final /* synthetic */ String $page;
    final /* synthetic */ int $perPage;
    int label;
    final /* synthetic */ RoomPostViewModel this$0;

    RoomPostViewModel$getPostExplore$1(boolean bl, RoomPostViewModel roomPostViewModel, boolean bl2, String string2, int n8, String string3, Continuation continuation) {
        this.$isFirstLoad = bl;
        this.this$0 = roomPostViewModel;
        this.$isRefresh = bl2;
        this.$page = string2;
        this.$perPage = n8;
        this.$insertPostId = string3;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        boolean bl = this.$isFirstLoad;
        RoomPostViewModel roomPostViewModel = this.this$0;
        boolean bl2 = this.$isRefresh;
        String string2 = this.$page;
        int n8 = this.$perPage;
        String string3 = this.$insertPostId;
        object = new RoomPostViewModel$getPostExplore$1(bl, roomPostViewModel, bl2, string2, n8, string3, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (RoomPostViewModel$getPostExplore$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RoomPostViewModel$getPostExplore$1)object).invokeSuspend(object2);
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        RoomPostViewModel$getPostExplore$1$1 roomPostViewModel$getPostExplore$1$1;
        boolean bl;
        String string2;
        String string3;
        int n8;
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        Object object6;
        int n9;
        Object object7;
        RoomPostViewModel$getPostExplore$1 roomPostViewModel$getPostExplore$1;
        block17: {
            block16: {
                roomPostViewModel$getPostExplore$1 = this;
                object7 = IntrinsicsKt.f();
                int n10 = this.label;
                n9 = 1;
                if (n10 != 0) {
                    if (n10 == n9) {
                        ResultKt.b(object);
                        return Unit.a;
                    }
                    object7 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw object7;
                }
                ResultKt.b(object);
                object6 = new Ref$BooleanRef();
                int n11 = this.$isFirstLoad;
                if (n11 == 0) break block16;
                object5 = b.a;
                object4 = ((b)object5).b();
                object3 = "";
                object4 = ((MMKV)object4).getString("room_cache_data", (String)object3);
                object2 = this.this$0;
                n8 = ((RoomPostViewModel)object2).X();
                string3 = ",\u7f51\u7edc\u7f13\u5b58\uff1a";
                string2 = "getPostExplore  \u624b\u52a8\u7f13\u5b58\uff1a";
                bl = false;
                roomPostViewModel$getPostExplore$1$1 = null;
                if (n8 != 0) {
                    int n12;
                    String string4;
                    int n13;
                    int n14;
                    void var18_22;
                    int n15;
                    object2 = ((b)object5).b().getString("post_explore_net_cache_exp", (String)object3);
                    object5 = ((b)object5).b().getString("post_explore_exposed_cache", (String)object3);
                    a$a a$a = a.a;
                    if (object4 != null && (n15 = object4.length()) != 0) {
                        boolean bl2 = false;
                        object3 = null;
                    } else {
                        int n16 = n9;
                    }
                    boolean bl3 = var18_22 ^ n9;
                    if (object2 != null && (n14 = object2.length()) != 0) {
                        n14 = 0;
                        Object var20_32 = null;
                    } else {
                        n14 = n9;
                    }
                    n14 ^= n9;
                    if (object5 != null && (n13 = object5.length()) != 0) {
                        n13 = 0;
                        string4 = null;
                    } else {
                        n13 = n9;
                    }
                    n13 ^= n9;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string2);
                    stringBuilder.append(bl3);
                    stringBuilder.append(string3);
                    stringBuilder.append(n14 != 0);
                    object3 = ",\u5df2\u66dd\u5149\u7f13\u5b58\uff1a";
                    stringBuilder.append((String)object3);
                    stringBuilder.append(n13 != 0);
                    string4 = stringBuilder.toString();
                    int n17 = 4;
                    String string5 = "RoomPostVM";
                    stringBuilder = null;
                    a$a.f(a$a, string5, string4, false, n17, null);
                    if (!(object4 != null && (n12 = object4.length()) != 0 || object2 != null && (n12 = object2.length()) != 0 || object5 != null && (n11 = object5.length()) != 0)) {
                        bl = roomPostViewModel$getPostExplore$1.$isRefresh;
                    }
                    break block17;
                } else {
                    int n18;
                    void var18_27;
                    int n19;
                    object5 = ((b)object5).b();
                    object2 = "post_explore_net_cache";
                    object5 = ((MMKV)object5).getString((String)object2, (String)object3);
                    a$a a$a = a.a;
                    if (object4 != null && (n8 = object4.length()) != 0) {
                        n8 = 0;
                        object2 = null;
                    } else {
                        n8 = n9;
                    }
                    n8 ^= n9;
                    if (object5 != null && (n19 = object5.length()) != 0) {
                        boolean bl4 = false;
                        object3 = null;
                    } else {
                        int n20 = n9;
                    }
                    boolean bl5 = var18_27 ^ n9;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string2);
                    stringBuilder.append(n8 != 0);
                    stringBuilder.append(string3);
                    stringBuilder.append(bl5);
                    String string6 = stringBuilder.toString();
                    int n21 = 4;
                    String string7 = "RoomPostVM";
                    Object var23_40 = null;
                    a$a.f(a$a, string7, string6, false, n21, null);
                    if (!(object4 != null && (n18 = object4.length()) != 0 || object5 != null && (n11 = object5.length()) != 0)) {
                        bl = roomPostViewModel$getPostExplore$1.$isRefresh;
                    }
                }
                break block17;
            }
            bl = this.$isRefresh;
        }
        ((Ref$BooleanRef)object6).element = bl;
        object4 = roomPostViewModel$getPostExplore$1.this$0;
        object2 = roomPostViewModel$getPostExplore$1.$page;
        int n22 = roomPostViewModel$getPostExplore$1.$perPage;
        string3 = roomPostViewModel$getPostExplore$1.$insertPostId;
        string2 = null;
        object5 = roomPostViewModel$getPostExplore$1$1;
        roomPostViewModel$getPostExplore$1$1 = new RoomPostViewModel$getPostExplore$1$1((RoomPostViewModel)object4, (String)object2, n22, string3, null);
        object5 = d.s(roomPostViewModel$getPostExplore$1$1);
        object4 = y0.b();
        object5 = d.u((kotlinx.coroutines.flow.b)object5, (CoroutineContext)object4);
        object2 = null;
        object4 = new RoomPostViewModel$getPostExplore$1$2(null);
        object5 = d.f((kotlinx.coroutines.flow.b)object5, (Function3)object4);
        n8 = roomPostViewModel$getPostExplore$1.$isFirstLoad ? 1 : 0;
        object3 = roomPostViewModel$getPostExplore$1.this$0;
        object4 = new RoomPostViewModel$getPostExplore$1$a(n8 != 0, (Ref$BooleanRef)object6, (RoomPostViewModel)object3);
        roomPostViewModel$getPostExplore$1.label = n9;
        object6 = object5.a((c)object4, roomPostViewModel$getPostExplore$1);
        if (object6 != object7) return Unit.a;
        return object7;
    }
}

