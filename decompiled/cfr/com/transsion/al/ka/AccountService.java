/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.al.ka;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.transsion.al.ka.AccountService$a;

public class AccountService
extends Service {
    AccountService$a mAccountAuthenticator;

    public IBinder onBind(Intent intent) {
        return this.mAccountAuthenticator.getIBinder();
    }

    public void onCreate() {
        AccountService$a accountService$a;
        super.onCreate();
        this.mAccountAuthenticator = accountService$a = new AccountService$a(this, this);
    }
}

