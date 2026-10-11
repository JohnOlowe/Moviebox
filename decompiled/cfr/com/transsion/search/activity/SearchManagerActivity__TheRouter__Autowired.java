/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.activity;

import bg.a;
import com.therouter.TheRouter;
import com.therouter.router.b;
import com.transsion.search.activity.SearchManagerActivity;
import java.util.AbstractCollection;
import java.util.Iterator;

public class SearchManagerActivity__TheRouter__Autowired {
    public static final String TAG = "Created by kymjs, and APT Version is 1.3.0.";
    public static final String THEROUTER_APT_VERSION = "1.3.0";

    public static void autowiredInject(Object object) {
        boolean bl = object instanceof SearchManagerActivity;
        if (bl) {
            boolean bl2;
            object = (SearchManagerActivity)object;
            Iterator iterator = ((AbstractCollection)TheRouter.g()).iterator();
            while (bl2 = iterator.hasNext()) {
                int n8;
                b b9;
                String string2;
                String string3;
                String string4;
                String string5;
                String string6;
                String string7;
                Object object2;
                Object object3;
                block23: {
                    boolean bl3;
                    block22: {
                        object3 = (a)iterator.next();
                        object2 = "boolean";
                        string7 = "boolean";
                        string6 = "back_exit";
                        string5 = "";
                        string4 = "com.transsion.search.activity.SearchManagerActivity";
                        string3 = "backExitSearch";
                        string2 = "No desc.";
                        b9 = new b(string7, string6, 0, string5, string4, string3, false, string2);
                        object2 = object3.a((String)object2, object, b9);
                        object2 = (Boolean)object2;
                        if (object2 == null) break block22;
                        n8 = ((Boolean)object2).booleanValue();
                        try {
                            ((SearchManagerActivity)object).l = n8;
                        }
                        catch (Exception exception) {
                            bl3 = TheRouter.m();
                            if (!bl3) break block22;
                            exception.printStackTrace();
                        }
                    }
                    object2 = "int";
                    string7 = "int";
                    string6 = "type";
                    string5 = "";
                    string4 = "com.transsion.search.activity.SearchManagerActivity";
                    string3 = "searchType";
                    string2 = "No desc.";
                    b9 = new b(string7, string6, 0, string5, string4, string3, false, string2);
                    object2 = object3.a((String)object2, object, b9);
                    object2 = (Integer)object2;
                    if (object2 == null) break block23;
                    n8 = (Integer)object2;
                    try {
                        ((SearchManagerActivity)object).k = n8;
                    }
                    catch (Exception exception) {
                        bl3 = TheRouter.m();
                        if (!bl3) break block23;
                        exception.printStackTrace();
                    }
                }
                object2 = "java.lang.String";
                string7 = "java.lang.String";
                string6 = "keyword";
                string5 = "";
                string4 = "com.transsion.search.activity.SearchManagerActivity";
                string3 = "keyWord";
                string2 = "No desc.";
                b9 = new b(string7, string6, 0, string5, string4, string3, false, string2);
                object3 = object3.a((String)object2, object, b9);
                if ((object3 = (String)object3) == null) continue;
                try {
                    ((SearchManagerActivity)object).j = object3;
                }
                catch (Exception exception) {
                    n8 = TheRouter.m();
                    if (n8 == 0) continue;
                    exception.printStackTrace();
                }
            }
        }
    }
}

