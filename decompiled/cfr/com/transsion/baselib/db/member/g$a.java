/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.member;

import com.transsion.baselib.db.member.MemberResolutionBean;
import com.transsion.baselib.db.member.g;
import z3.e;

class g$a
extends androidx.room.g {
    final /* synthetic */ g a;

    g$a(g g9) {
        this.a = g9;
    }

    protected String b() {
        return "INSERT OR ABORT INTO `member_resolution` (`subjectId`,`ep`,`se`,`vipResolutionTip`,`isUnlock`) VALUES (?,?,?,?,?)";
    }

    protected void f(e e9, MemberResolutionBean object) {
        int n8;
        Object object2 = ((MemberResolutionBean)object).getSubjectId();
        int n9 = 1;
        if (object2 == null) {
            e9.g(n9);
        } else {
            object2 = ((MemberResolutionBean)object).getSubjectId();
            e9.j(n9, (String)object2);
        }
        long l8 = ((MemberResolutionBean)object).getEp();
        e9.c(2, l8);
        int n10 = ((MemberResolutionBean)object).getSe();
        l8 = n10;
        int n11 = 3;
        e9.c(n11, l8);
        object2 = ((MemberResolutionBean)object).getVipResolutionTip();
        n9 = 0;
        Integer n12 = null;
        if (object2 == null) {
            n10 = 0;
            object2 = null;
        } else {
            n10 = ((MemberResolutionBean)object).getVipResolutionTip().booleanValue() ? 1 : 0;
            object2 = n10;
        }
        n11 = 4;
        if (object2 == null) {
            e9.g(n11);
        } else {
            n10 = (Integer)object2;
            long l9 = n10;
            e9.c(n11, l9);
        }
        object2 = ((MemberResolutionBean)object).isUnlock();
        if (object2 != null) {
            object = ((MemberResolutionBean)object).isUnlock();
            n8 = ((Boolean)object).booleanValue() ? 1 : 0;
            n12 = n8;
        }
        n8 = 5;
        if (n12 == null) {
            e9.g(n8);
        } else {
            n10 = n12;
            l8 = n10;
            e9.c(n8, l8);
        }
    }
}

