/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.viewmodel;

import androidx.lifecycle.b0;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.ugcvideodetail.api.bean.UGCVideoList;
import com.transsion.usercenter.profile.viewmodel.UserProfileVideoViewModel;
import com.transsion.usercenter.profile.viewmodel.UserProfileVideoViewModel$requestPage$1$dto$1;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;

final class UserProfileVideoViewModel$requestPage$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $isRefresh;
    final /* synthetic */ boolean $isSelf;
    final /* synthetic */ String $pageToken;
    final /* synthetic */ String $uid;
    int label;
    final /* synthetic */ UserProfileVideoViewModel this$0;

    UserProfileVideoViewModel$requestPage$1(UserProfileVideoViewModel userProfileVideoViewModel, boolean bl, boolean bl2, String string2, String string3, Continuation continuation) {
        this.this$0 = userProfileVideoViewModel;
        this.$isRefresh = bl;
        this.$isSelf = bl2;
        this.$pageToken = string2;
        this.$uid = string3;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        UserProfileVideoViewModel userProfileVideoViewModel = this.this$0;
        boolean bl = this.$isRefresh;
        boolean bl2 = this.$isSelf;
        String string2 = this.$pageToken;
        String string3 = this.$uid;
        object = new UserProfileVideoViewModel$requestPage$1(userProfileVideoViewModel, bl, bl2, string2, string3, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UserProfileVideoViewModel$requestPage$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UserProfileVideoViewModel$requestPage$1)object).invokeSuspend(object2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        Object object2;
        Object object3;
        block17: {
            block16: {
                Object object4;
                boolean bl;
                String string2;
                boolean bl2;
                block15: {
                    object3 = IntrinsicsKt.f();
                    bl2 = this.label;
                    string2 = "UserProfileVideoVM";
                    bl = true;
                    if (bl2) {
                        if (bl2 != bl) {
                            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw object;
                        }
                        ResultKt.b(object);
                        break block15;
                    }
                    ResultKt.b(object);
                    object = y0.b();
                    boolean bl3 = this.$isSelf;
                    UserProfileVideoViewModel userProfileVideoViewModel = this.this$0;
                    String string3 = this.$pageToken;
                    String string4 = this.$uid;
                    object4 = object2;
                    object2 = new UserProfileVideoViewModel$requestPage$1$dto$1(bl3, userProfileVideoViewModel, string3, string4, null);
                    this.label = bl;
                    object = i.g((CoroutineContext)object, (Function2)object2, this);
                    if (object != object3) break block15;
                    return object3;
                }
                try {
                    object = (BaseDto)object;
                    object3 = ((BaseDto)object).getCode();
                    object2 = "0";
                    int n8 = Intrinsics.c(object3, object2);
                    if (n8 != 0) {
                        Comparable<Boolean> comparable;
                        object = ((BaseDto)object).getData();
                        object = (UGCVideoList)object;
                        object3 = this.this$0;
                        object3 = UserProfileVideoViewModel.i((UserProfileVideoViewModel)object3);
                        ((b0)object3).q(object);
                        if (object == null || (object3 = ((UGCVideoList)object).getItems()) == null) {
                            object3 = new ArrayList();
                        }
                        if (bl2 = (boolean)this.$isRefresh) {
                            object2 = this.this$0;
                            object2 = UserProfileVideoViewModel.d((UserProfileVideoViewModel)object2);
                            object2.clear();
                        }
                        object2 = object3;
                        object2 = (Collection)object3;
                        bl2 = object2.isEmpty();
                        if (!bl2) {
                            object2 = this.this$0;
                            object2 = UserProfileVideoViewModel.d((UserProfileVideoViewModel)object2);
                            object4 = object3;
                            object4 = (Collection)object3;
                            object2.addAll(object4);
                        }
                        object = object != null ? ((UGCVideoList)object).getPager() : null;
                        object2 = this.this$0;
                        if (object != null) {
                            object4 = ((Pager)object).getHasMore();
                            comparable = Boxing.a(bl);
                            bl = Intrinsics.c(object4, comparable);
                        } else {
                            bl = false;
                            comparable = null;
                        }
                        UserProfileVideoViewModel.l((UserProfileVideoViewModel)object2, bl);
                        object2 = this.this$0;
                        object = object != null ? ((Pager)object).getNextPage() : null;
                        UserProfileVideoViewModel.k((UserProfileVideoViewModel)object2, (String)object);
                        object = this.this$0;
                        object = UserProfileVideoViewModel.h((UserProfileVideoViewModel)object);
                        ((b0)object).q(null);
                        object = a.a;
                        n8 = object3.size();
                        object3 = Boxing.d(n8);
                        object2 = this.this$0;
                        bl2 = UserProfileVideoViewModel.f((UserProfileVideoViewModel)object2);
                        comparable = new Comparable<Boolean>();
                        object4 = "requestPage success size=";
                        ((StringBuilder)comparable).append((String)object4);
                        ((StringBuilder)comparable).append(object3);
                        object3 = " hasMore=";
                        ((StringBuilder)comparable).append((String)object3);
                        ((StringBuilder)comparable).append(bl2);
                        object3 = ((StringBuilder)comparable).toString();
                        ((a$a)object).c(string2, (String)object3, false);
                        break block16;
                    } else {
                        object3 = this.this$0;
                        object3 = UserProfileVideoViewModel.h((UserProfileVideoViewModel)object3);
                        object2 = ((BaseDto)object).getCode();
                        ((b0)object3).q(object2);
                        object3 = this.this$0;
                        object3 = UserProfileVideoViewModel.i((UserProfileVideoViewModel)object3);
                        ((b0)object3).q(null);
                        object3 = a.a;
                        object = ((BaseDto)object).getCode();
                        object2 = new StringBuilder();
                        String string5 = "requestPage failure code=";
                        ((StringBuilder)object2).append(string5);
                        ((StringBuilder)object2).append((String)object);
                        object = ((StringBuilder)object2).toString();
                        ((a$a)object3).i(string2, (String)object, false);
                    }
                    break block16;
                }
                catch (Throwable throwable2) {
                    break block17;
                }
                catch (Exception exception) {}
                {
                    object3 = this.this$0;
                    object3 = UserProfileVideoViewModel.h((UserProfileVideoViewModel)object3);
                    object2 = "-1";
                    ((b0)object3).q(object2);
                    object3 = this.this$0;
                    object3 = UserProfileVideoViewModel.i((UserProfileVideoViewModel)object3);
                    ((b0)object3).q(null);
                    object3 = a.a;
                    object = exception.getMessage();
                    object2 = new StringBuilder();
                    String string6 = "requestPage exception: ";
                    ((StringBuilder)object2).append(string6);
                    ((StringBuilder)object2).append((String)object);
                    object = ((StringBuilder)object2).toString();
                    ((a$a)object3).i(string2, (String)object, false);
                }
            }
            object = UserProfileVideoViewModel.j(this.this$0);
            object3 = Boxing.a(false);
            ((b0)object).q(object3);
            object = this.this$0;
            UserProfileVideoViewModel.m((UserProfileVideoViewModel)object, false);
            return Unit.a;
        }
        object3 = UserProfileVideoViewModel.j(this.this$0);
        object2 = Boxing.a(false);
        ((b0)object3).q(object2);
        UserProfileVideoViewModel.m(this.this$0, false);
        throw throwable2;
    }
}

