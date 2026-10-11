/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.nativead.BiddingListManager;
import com.transsion.moviedetail.fragment.SubjectListFragment;
import di.a;
import java.util.List;
import kotlin.Unit;

public final class SubjectListFragment$insertLast$1$a
extends a {
    final /* synthetic */ SubjectListFragment d;
    final /* synthetic */ List e;

    SubjectListFragment$insertLast$1$a(SubjectListFragment subjectListFragment, List list2) {
        this.d = subjectListFragment;
        this.e = list2;
    }

    public void i(TAdErrorCode tAdErrorCode) {
        super.i(tAdErrorCode);
    }

    public void j(BiddingIntermediateMaterialBean object) {
        super.j((BiddingIntermediateMaterialBean)object);
        object = SubjectListFragment.access$getNativeManager$p(this.d);
        if (object != null) {
            SubjectListFragment subjectListFragment = this.d;
            Object object2 = this.e;
            Object object3 = SubjectListFragment.access$getMiddleListManager$p(subjectListFragment);
            if (object3 != null && (object3 = ((BiddingListManager)object3).r()) != null) {
                int n8 = object2.size();
                object2 = n8;
                object = (Unit)object3.invoke(object2, object);
            }
            if ((object = SubjectListFragment.access$getMiddleListManager$p(subjectListFragment)) != null) {
                subjectListFragment = null;
                ((BiddingListManager)object).D(null);
            }
        }
    }
}

