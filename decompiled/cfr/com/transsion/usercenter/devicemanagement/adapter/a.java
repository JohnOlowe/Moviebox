/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.devicemanagement.adapter;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.transsion.baseui.adapter.BaseItemBindingProvider;
import gw.g;
import java.util.List;
import jw.a$a;
import jw.a$b;
import jw.a$c;
import jw.a$d;
import jw.a$e;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

public final class a
extends BaseProviderMultiAdapter {
    public a() {
        super(null, 1, null);
        BaseItemBindingProvider baseItemBindingProvider = new g();
        this.F1(baseItemBindingProvider);
        super();
        this.F1(baseItemBindingProvider);
        super();
        this.F1(baseItemBindingProvider);
        super();
        this.F1(baseItemBindingProvider);
        super();
        this.F1(baseItemBindingProvider);
    }

    protected int N1(List object, int n8) {
        block7: {
            int n9;
            block3: {
                block6: {
                    block5: {
                        block4: {
                            block2: {
                                String string2 = "data";
                                Intrinsics.h(object, string2);
                                object = (jw.a)object.get(n8);
                                n8 = object instanceof a.e;
                                if (n8 == 0) break block2;
                                n9 = 1;
                                break block3;
                            }
                            n8 = object instanceof a.a;
                            if (n8 == 0) break block4;
                            n9 = 2;
                            break block3;
                        }
                        a$d a$d = a$d.a;
                        n8 = Intrinsics.c(object, a$d) ? 1 : 0;
                        if (n8 == 0) break block5;
                        n9 = 3;
                        break block3;
                    }
                    n8 = object instanceof a.c;
                    if (n8 == 0) break block6;
                    n9 = 4;
                    break block3;
                }
                n9 = object instanceof a.b;
                if (n9 == 0) break block7;
                n9 = 5;
            }
            return n9;
        }
        object = new NoWhenBranchMatchedException();
        throw object;
    }
}

