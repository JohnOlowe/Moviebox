/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile;

import com.transsion.usercenter.profile.ProfileSubjectListViewModel;
import com.transsion.usercenter.profile.b;
import com.transsion.usercenter.profile.b$a;
import io.reactivex.rxjava3.core.m;
import kotlin.jvm.internal.Intrinsics;
import lz.h;

final class ProfileSubjectListViewModel$a
implements h {
    final /* synthetic */ ProfileSubjectListViewModel a;
    final /* synthetic */ String b;

    ProfileSubjectListViewModel$a(ProfileSubjectListViewModel profileSubjectListViewModel, String string2) {
        this.a = profileSubjectListViewModel;
        this.b = string2;
    }

    public final m a(Integer object) {
        Object object2 = "it";
        Intrinsics.h(object, (String)object2);
        object = this.a;
        int n8 = ProfileSubjectListViewModel.U((ProfileSubjectListViewModel)object);
        if (n8 == 0) {
            object = this.a;
            n8 = ProfileSubjectListViewModel.W((ProfileSubjectListViewModel)object) ? 1 : 0;
            if (n8 != 0) {
                object2 = ProfileSubjectListViewModel.T(this.a);
                String string2 = this.b;
                String string3 = ProfileSubjectListViewModel.S(this.a);
                int n9 = this.a.Z();
                int n10 = 24;
                boolean bl = false;
                object = b$a.d((b)object2, string2, string3, n9, null, null, n10, null);
            } else {
                object2 = ProfileSubjectListViewModel.T(this.a);
                String string4 = this.b;
                String string5 = ProfileSubjectListViewModel.S(this.a);
                int n11 = this.a.Z();
                int n12 = 24;
                boolean bl = false;
                object = b$a.f((b)object2, string4, string5, n11, null, null, n12, null);
            }
        } else {
            object2 = ProfileSubjectListViewModel.T(this.a);
            String string6 = this.b;
            String string7 = ProfileSubjectListViewModel.S(this.a);
            int n13 = this.a.Z();
            int n14 = 8;
            boolean bl = false;
            object = b$a.b((b)object2, string6, string7, n13, null, n14, null);
        }
        return object;
    }
}

