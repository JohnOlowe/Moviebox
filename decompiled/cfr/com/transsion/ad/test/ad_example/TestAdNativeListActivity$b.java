/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_example;

import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.test.ad_example.TestAdNativeListActivity$b$a;
import kotlin.jvm.internal.Intrinsics;

public final class TestAdNativeListActivity$b {
    public static final TestAdNativeListActivity$b$a c;
    private final String a;
    private final BiddingNativeManager b;

    static {
        TestAdNativeListActivity$b$a testAdNativeListActivity$b$a;
        c = testAdNativeListActivity$b$a = new TestAdNativeListActivity$b$a(null);
    }

    public TestAdNativeListActivity$b(String string2, BiddingNativeManager biddingNativeManager) {
        Intrinsics.h(string2, "title");
        this.a = string2;
        this.b = biddingNativeManager;
    }

    public final BiddingNativeManager a() {
        return this.b;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof TestAdNativeListActivity$b;
        if (!bl2) {
            return false;
        }
        object = (TestAdNativeListActivity$b)object;
        Object object2 = this.a;
        String string2 = ((TestAdNativeListActivity$b)object).a;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.b;
        object = ((TestAdNativeListActivity$b)object).b;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        int n8;
        String string2 = this.a;
        int n9 = string2.hashCode() * 31;
        BiddingNativeManager biddingNativeManager = this.b;
        if (biddingNativeManager == null) {
            n8 = 0;
            biddingNativeManager = null;
        } else {
            n8 = biddingNativeManager.hashCode();
        }
        return n9 + n8;
    }

    public String toString() {
        String string2 = this.a;
        BiddingNativeManager biddingNativeManager = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TestAdNativeListBean(title=");
        stringBuilder.append(string2);
        stringBuilder.append(", adManager=");
        stringBuilder.append(biddingNativeManager);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

