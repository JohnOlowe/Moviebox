/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.values;

import androidx.lifecycle.b0;
import com.transsion.publish.model.PostEntity;
import com.transsion.search.fragment.values.SearchValuesFragment;
import lg.a$a;
import sg.a;

public final class SearchValuesFragment$b
extends a {
    final /* synthetic */ SearchValuesFragment d;

    SearchValuesFragment$b(SearchValuesFragment searchValuesFragment) {
        this.d = searchValuesFragment;
    }

    public void a(String charSequence, String string2) {
        a$a a$a = lg.a.a;
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("SearchValuesFragment --> postRequestResource --> failed to post request resources ");
        ((StringBuilder)charSequence).append(string2);
        String string3 = ((StringBuilder)charSequence).toString();
        a$a.l(a$a, "search", string3, false, 4, null);
        this.d.p0().n(null);
    }

    public void e(PostEntity postEntity) {
        if (postEntity != null) {
            b0 b02 = this.d.p0();
            b02.n(postEntity);
        }
    }
}

