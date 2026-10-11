/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile;

import androidx.lifecycle.b0;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.usercenter.profile.ProfileSubjectListViewModel;
import com.transsion.usercenter.profile.b;
import com.transsion.usercenter.profile.b$a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class ProfileSubjectListViewModel$loadNewSubject$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $postId;
    int label;
    final /* synthetic */ ProfileSubjectListViewModel this$0;

    ProfileSubjectListViewModel$loadNewSubject$1(ProfileSubjectListViewModel profileSubjectListViewModel, String string2, Continuation continuation) {
        this.this$0 = profileSubjectListViewModel;
        this.$postId = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ProfileSubjectListViewModel profileSubjectListViewModel = this.this$0;
        String string2 = this.$postId;
        object = new ProfileSubjectListViewModel$loadNewSubject$1(profileSubjectListViewModel, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ProfileSubjectListViewModel$loadNewSubject$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ProfileSubjectListViewModel$loadNewSubject$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final Object invokeSuspend(Object object) {
        block19: {
            b b9;
            int n8;
            Object object2;
            int n9;
            block18: {
                n9 = 1;
                object2 = IntrinsicsKt.f();
                n8 = this.label;
                if (n8 != 0) {
                    if (n8 == n9) {
                        ResultKt.b(object);
                        break block18;
                    }
                    object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw object;
                }
                ResultKt.b(object);
                try {
                    object = this.this$0;
                }
                catch (Exception exception) {
                    return Unit.a;
                }
                b9 = ProfileSubjectListViewModel.T((ProfileSubjectListViewModel)object);
                String string2 = this.$postId;
                this.label = n9;
                int n10 = 2;
                object = b$a.e(b9, string2, null, this, n10, null);
                if (object != object2) break block18;
                return object2;
            }
            object = (BaseDto)object;
            object = ((BaseDto)object).getData();
            object = (PostSubjectItem)object;
            if (object == null) break block19;
            object2 = this.this$0;
            object2 = ProfileSubjectListViewModel.R((ProfileSubjectListViewModel)object2);
            Object[] objectArray = new PostSubjectItem[n9];
            n8 = 0;
            b9 = null;
            objectArray[0] = object;
            object = CollectionsKt.h(objectArray);
            ((b0)object2).q(object);
        }
        return Unit.a;
    }
}

