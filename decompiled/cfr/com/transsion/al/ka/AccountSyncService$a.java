/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.al.ka;

import android.accounts.Account;
import android.content.AbstractThreadedSyncAdapter;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.SyncResult;
import android.os.Bundle;
import com.transsion.al.ka.AccountSyncService;
import com.transsion.al.ka.c;

class AccountSyncService$a
extends AbstractThreadedSyncAdapter {
    final /* synthetic */ AccountSyncService a;

    public AccountSyncService$a(AccountSyncService accountSyncService, Context context, boolean bl) {
        this.a = accountSyncService;
        super(context, bl);
    }

    public void onPerformSync(Account account, Bundle bundle, String string2, ContentProviderClient contentProviderClient, SyncResult syncResult) {
        c.a("AccountSyncService", "onPerformSync");
    }
}

