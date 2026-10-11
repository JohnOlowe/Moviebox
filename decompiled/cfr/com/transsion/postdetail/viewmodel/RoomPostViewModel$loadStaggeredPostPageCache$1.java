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
import nh.m;

final class RoomPostViewModel$loadStaggeredPostPageCache$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $tabId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RoomPostViewModel this$0;

    RoomPostViewModel$loadStaggeredPostPageCache$1(String string2, RoomPostViewModel roomPostViewModel, Continuation continuation) {
        this.$tabId = string2;
        this.this$0 = roomPostViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$tabId;
        RoomPostViewModel roomPostViewModel = this.this$0;
        RoomPostViewModel$loadStaggeredPostPageCache$1 roomPostViewModel$loadStaggeredPostPageCache$1 = new RoomPostViewModel$loadStaggeredPostPageCache$1(string2, roomPostViewModel, continuation);
        roomPostViewModel$loadStaggeredPostPageCache$1.L$0 = object;
        return roomPostViewModel$loadStaggeredPostPageCache$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (RoomPostViewModel$loadStaggeredPostPageCache$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RoomPostViewModel$loadStaggeredPostPageCache$1)object).invokeSuspend(object2);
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
                block4: {
                    String string2;
                    a$a a$a;
                    Object object3;
                    Object object4;
                    Object object5;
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
                                object = this.$tabId;
                                object2 = this.this$0;
                                try {
                                    int n9;
                                    object5 = Result.Companion;
                                    object5 = b.a;
                                    object5 = ((b)object5).b();
                                    object4 = new StringBuilder();
                                    object3 = "post_staggered_page_cache_";
                                    ((StringBuilder)object4).append((String)object3);
                                    ((StringBuilder)object4).append((String)object);
                                    object4 = ((StringBuilder)object4).toString();
                                    int n10 = 0;
                                    object3 = null;
                                    object5 = ((MMKV)object5).getString((String)object4, null);
                                    if (object5 == null || (n9 = object5.length()) == 0) break block4;
                                    object4 = PostSubjectBean.class;
                                    object5 = o.d((String)object5, (Class)object4);
                                    object5 = (PostSubjectBean)object5;
                                    a$a = a.a;
                                    string2 = "RoomPostVM";
                                    object4 = ((PostSubjectBean)object5).getItems();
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
                    String string3 = "loadPostSubPageCache, hase cache,show cache, tabId:";
                    ((StringBuilder)object4).append(string3);
                    ((StringBuilder)object4).append((String)object);
                    object = ", content:";
                    ((StringBuilder)object4).append((String)object);
                    ((StringBuilder)object4).append((String)object3);
                    string3 = ((StringBuilder)object4).toString();
                    int n11 = 4;
                    a$a.f(a$a, string2, string3, false, n11, null);
                    object = RoomPostViewModel.q((RoomPostViewModel)object2);
                    ((b0)object).n(object5);
                    break block9;
                }
                object = m.a;
                boolean bl = ((m)object).e();
                if (!bl) {
                    object = RoomPostViewModel.q((RoomPostViewModel)object2);
                    ((b0)object).n(null);
                }
            }
            object = Unit.a;
            Result.constructor-impl(object);
            return Unit.a;
        }
        object2 = Result.Companion;
        Object object6 = ResultKt.a(throwable2);
        Result.constructor-impl(object6);
        return Unit.a;
    }
}

