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
import java.util.Collection;
import java.util.List;
import kotlin.Result;
import kotlin.Result$Companion;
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

final class RoomPostViewModel$loadPostExploreActiveSaveCache$1
extends SuspendLambda
implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RoomPostViewModel this$0;

    RoomPostViewModel$loadPostExploreActiveSaveCache$1(RoomPostViewModel roomPostViewModel, Continuation continuation) {
        this.this$0 = roomPostViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        RoomPostViewModel roomPostViewModel = this.this$0;
        RoomPostViewModel$loadPostExploreActiveSaveCache$1 roomPostViewModel$loadPostExploreActiveSaveCache$1 = new RoomPostViewModel$loadPostExploreActiveSaveCache$1(roomPostViewModel, continuation);
        roomPostViewModel$loadPostExploreActiveSaveCache$1.L$0 = object;
        return roomPostViewModel$loadPostExploreActiveSaveCache$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (RoomPostViewModel$loadPostExploreActiveSaveCache$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RoomPostViewModel$loadPostExploreActiveSaveCache$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        block8: {
            block9: {
                String string2;
                Object object2;
                Object object3;
                block4: {
                    int n8;
                    CharSequence charSequence;
                    Object object4;
                    int n9;
                    block7: {
                        block5: {
                            block6: {
                                IntrinsicsKt.f();
                                int n10 = this.label;
                                if (n10 != 0) {
                                    object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    throw object;
                                }
                                ResultKt.b(object);
                                object = (n0)this.L$0;
                                object = this.this$0;
                                try {
                                    object3 = Result.Companion;
                                    object3 = b.a;
                                    object3 = ((b)object3).b();
                                    object2 = "room_cache_data";
                                    string2 = "";
                                    object3 = ((MMKV)object3).getString((String)object2, string2);
                                    if (object3 == null || (n9 = object3.length()) == 0) break block4;
                                    object2 = PostSubjectBean.class;
                                    object3 = o.d((String)object3, (Class)object2);
                                    object3 = (PostSubjectBean)object3;
                                    object2 = a.a;
                                    string2 = "RoomPostVM";
                                    object4 = ((PostSubjectBean)object3).getItems();
                                    if (object4 == null) break block5;
                                    object4 = CollectionsKt.k0((List)object4);
                                    if ((object4 = (PostSubjectItem)object4) == null) break block5;
                                    charSequence = ((PostSubjectItem)object4).getTitle();
                                    if (charSequence == null || (n8 = charSequence.length()) == 0) break block6;
                                    object4 = ((PostSubjectItem)object4).getTitle();
                                    break block7;
                                }
                                catch (Throwable throwable2) {
                                    break block8;
                                }
                            }
                            object4 = ((PostSubjectItem)object4).getContent();
                            break block7;
                        }
                        object4 = null;
                    }
                    charSequence = new StringBuilder();
                    String string3 = "loadPostExploreActiveSaveCache,\u624b\u52a8\u7f13\u5b58  hase cache,show cachefirstContent:";
                    ((StringBuilder)charSequence).append(string3);
                    ((StringBuilder)charSequence).append((String)object4);
                    object4 = ((StringBuilder)charSequence).toString();
                    int n11 = 4;
                    n8 = 0;
                    charSequence = null;
                    a$a.f((a$a)object2, string2, (String)object4, false, n11, null);
                    object2 = ((PostSubjectBean)object3).getItems();
                    object2 = (Collection)object2;
                    if (object2 != null && (n9 = (int)(object2.isEmpty() ? 1 : 0)) == 0) {
                        object = RoomPostViewModel.j((RoomPostViewModel)object);
                        ((b0)object).n(object3);
                    }
                    break block9;
                }
                object3 = a.a;
                object2 = "RoomPostVM";
                string2 = "loadPostExploreActiveSaveCache, \u65e0\u624b\u52a8\u7f13\u5b58";
                int n12 = 4;
                boolean bl = false;
                Object var10_16 = null;
                Object var7_11 = null;
                a$a.f((a$a)object3, (String)object2, string2, false, n12, null);
            }
            object = Unit.a;
            Result.constructor-impl(object);
            return Unit.a;
        }
        Result$Companion result$Companion = Result.Companion;
        Object object5 = ResultKt.a(throwable2);
        Result.constructor-impl(object5);
        return Unit.a;
    }
}

