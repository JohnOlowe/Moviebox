/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.transsion.member.MemberProvider;
import com.transsion.memberapi.IMemberApi;

public abstract class s0 {
    public static final IMemberApi a() {
        MemberProvider memberProvider = new MemberProvider();
        return memberProvider;
    }
}

