/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.result;

import androidx.lifecycle.b0;
import com.transsion.publish.model.PostEntity;
import com.transsion.search.fragment.result.SearchResultViewModel;
import lg.a$a;
import sg.a;

public final class SearchResultViewModel$a
extends a {
    final /* synthetic */ SearchResultViewModel d;

    SearchResultViewModel$a(SearchResultViewModel searchResultViewModel) {
        this.d = searchResultViewModel;
    }

    public void a(String charSequence, String string2) {
        a$a a$a = lg.a.a;
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("SearchValuesFragment --> postRequestResource --> failed to post request resources ");
        ((StringBuilder)charSequence).append(string2);
        String string3 = ((StringBuilder)charSequence).toString();
        a$a.l(a$a, "search", string3, false, 4, null);
        this.d.i().n(null);
    }

    public void e(PostEntity postEntity) {
        if (postEntity != null) {
            b0 b02 = this.d.i();
            b02.n(postEntity);
        }
    }
}

