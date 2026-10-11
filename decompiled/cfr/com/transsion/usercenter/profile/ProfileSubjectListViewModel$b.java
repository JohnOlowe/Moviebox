/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile;

import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.usercenter.profile.ProfileSubjectListViewModel;
import sg.a;

public final class ProfileSubjectListViewModel$b
extends a {
    final /* synthetic */ ProfileSubjectListViewModel d;

    ProfileSubjectListViewModel$b(ProfileSubjectListViewModel profileSubjectListViewModel) {
        this.d = profileSubjectListViewModel;
    }

    public void a(String string2, String string3) {
        ProfileSubjectListViewModel.V(this.d).q(null);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void e(PostSubjectBean postSubjectBean) {
        super.c(postSubjectBean);
        if (postSubjectBean != null) {
            ProfileSubjectListViewModel profileSubjectListViewModel = this.d;
            try {
                Object object = postSubjectBean.getPager();
                int n8 = object != null && (object = ((Pager)object).getPerPage()) != null ? (Integer)object : 10;
                profileSubjectListViewModel.h0(n8);
                object = postSubjectBean.getPager();
                if (object == null || (object = ((Pager)object).getNextPage()) == null) {
                    object = "";
                }
                ProfileSubjectListViewModel.X(profileSubjectListViewModel, (String)object);
            }
            catch (Exception exception) {}
        }
        ProfileSubjectListViewModel.V(this.d).q(postSubjectBean);
    }
}

