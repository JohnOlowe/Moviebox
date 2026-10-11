/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile;

import androidx.lifecycle.b0;
import com.transsion.usercenter.profile.ProfileViewModel;
import com.transsnet.downloader.DownloadManagerApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class ProfileViewModel$fetchLatestDownloadList$1
extends SuspendLambda
implements Function2 {
    Object L$0;
    int label;
    final /* synthetic */ ProfileViewModel this$0;

    ProfileViewModel$fetchLatestDownloadList$1(ProfileViewModel profileViewModel, Continuation continuation) {
        this.this$0 = profileViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ProfileViewModel profileViewModel = this.this$0;
        object = new ProfileViewModel$fetchLatestDownloadList$1(profileViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ProfileViewModel$fetchLatestDownloadList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ProfileViewModel$fetchLatestDownloadList$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            object2 = (b0)this.L$0;
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = ProfileViewModel.e(this.this$0);
            Object object3 = DownloadManagerApi.j.a();
            this.L$0 = object;
            this.label = n9;
            object3 = ((DownloadManagerApi)object3).l0(this);
            if (object3 == object2) {
                return object2;
            }
            object2 = object;
            object = object3;
        }
        ((b0)object2).q(object);
        return Unit.a;
    }
}

