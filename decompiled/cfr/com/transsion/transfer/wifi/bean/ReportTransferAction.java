/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class ReportTransferAction
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ReportTransferAction[] $VALUES;
    public static final /* enum */ ReportTransferAction REPORT_TRANSFER_ACTION;
    public static final /* enum */ ReportTransferAction REPORT_TRANSFER_ACTION_CLIENT_CONNECT_START;
    public static final /* enum */ ReportTransferAction REPORT_TRANSFER_ACTION_CLIENT_CONNECT_SUCCESS;
    public static final /* enum */ ReportTransferAction REPORT_TRANSFER_ACTION_CLIENT_DISCONNECT;
    public static final /* enum */ ReportTransferAction REPORT_TRANSFER_ACTION_CLIENT_DISCONNECT_BY_USER;
    public static final /* enum */ ReportTransferAction REPORT_TRANSFER_ACTION_CLIENT_DOWNLOAD_FILE_END;
    public static final /* enum */ ReportTransferAction REPORT_TRANSFER_ACTION_CLIENT_DOWNLOAD_FILE_START;
    public static final /* enum */ ReportTransferAction REPORT_TRANSFER_ACTION_CLIENT_FETCH_FILES_START;
    public static final /* enum */ ReportTransferAction REPORT_TRANSFER_ACTION_CLIENT_NOTIFY_FINISH;
    public static final /* enum */ ReportTransferAction REPORT_TRANSFER_ACTION_CLIENT_RECEIVE_FILE_CMD;
    public static final /* enum */ ReportTransferAction REPORT_TRANSFER_ACTION_CLIENT_SEND_FILE_NOTIFY;
    public static final /* enum */ ReportTransferAction REPORT_TRANSFER_ACTION_CONNECT_CANCEL;
    public static final /* enum */ ReportTransferAction REPORT_TRANSFER_ACTION_CONNECT_FAIL;
    public static final /* enum */ ReportTransferAction REPORT_TRANSFER_ACTION_CONNECT_PAGE_PV;
    public static final /* enum */ ReportTransferAction REPORT_TRANSFER_ACTION_CONNECT_SUCCESS;
    public static final /* enum */ ReportTransferAction REPORT_TRANSFER_ACTION_CONNECT_TRIGGER;
    public static final /* enum */ ReportTransferAction REPORT_TRANSFER_ACTION_CREATE_CANCEL;
    public static final /* enum */ ReportTransferAction REPORT_TRANSFER_ACTION_CREATE_FAIL;
    public static final /* enum */ ReportTransferAction REPORT_TRANSFER_ACTION_CREATE_PAGE_PV;
    public static final /* enum */ ReportTransferAction REPORT_TRANSFER_ACTION_CREATE_SUCCESS;
    public static final /* enum */ ReportTransferAction REPORT_TRANSFER_ACTION_CREATE_TRIGGER;
    public static final /* enum */ ReportTransferAction REPORT_TRANSFER_ACTION_PERMISSION_PAGE_PV;
    public static final /* enum */ ReportTransferAction REPORT_TRANSFER_ACTION_PERMISSION_REQUEST;
    public static final /* enum */ ReportTransferAction REPORT_TRANSFER_ACTION_SERVER_CONNECT_SUCCESS;
    public static final /* enum */ ReportTransferAction REPORT_TRANSFER_ACTION_SERVER_DISCONNECT;
    public static final /* enum */ ReportTransferAction REPORT_TRANSFER_ACTION_SERVER_DISCONNECT_BY_USER;
    public static final /* enum */ ReportTransferAction REPORT_TRANSFER_ACTION_SERVER_FETCH_FILES_HANDLE;
    public static final /* enum */ ReportTransferAction REPORT_TRANSFER_ACTION_SERVER_OPEN;
    public static final /* enum */ ReportTransferAction REPORT_TRANSFER_ACTION_SERVER_RECEIVE_FILE_READY;
    public static final /* enum */ ReportTransferAction REPORT_TRANSFER_ACTION_SERVER_SEND_FILE_CMD;
    public static final /* enum */ ReportTransferAction REPORT_TRANSFER_ACTION_SHARE_APK_DIALOG;
    public static final /* enum */ ReportTransferAction xREPORT_TRANSFER_ACTION_CLIENT_CONNECT_FAILED;
    private final String action;

    private static final /* synthetic */ ReportTransferAction[] $values() {
        ReportTransferAction reportTransferAction = REPORT_TRANSFER_ACTION;
        reportTransferAction = REPORT_TRANSFER_ACTION_SHARE_APK_DIALOG;
        reportTransferAction = REPORT_TRANSFER_ACTION_CREATE_PAGE_PV;
        reportTransferAction = REPORT_TRANSFER_ACTION_CREATE_TRIGGER;
        reportTransferAction = REPORT_TRANSFER_ACTION_CREATE_CANCEL;
        reportTransferAction = REPORT_TRANSFER_ACTION_CREATE_SUCCESS;
        reportTransferAction = REPORT_TRANSFER_ACTION_CREATE_FAIL;
        reportTransferAction = REPORT_TRANSFER_ACTION_CONNECT_PAGE_PV;
        reportTransferAction = REPORT_TRANSFER_ACTION_CONNECT_TRIGGER;
        reportTransferAction = REPORT_TRANSFER_ACTION_CONNECT_CANCEL;
        reportTransferAction = REPORT_TRANSFER_ACTION_CONNECT_SUCCESS;
        reportTransferAction = REPORT_TRANSFER_ACTION_CONNECT_FAIL;
        reportTransferAction = REPORT_TRANSFER_ACTION_PERMISSION_REQUEST;
        reportTransferAction = REPORT_TRANSFER_ACTION_PERMISSION_PAGE_PV;
        reportTransferAction = REPORT_TRANSFER_ACTION_SERVER_OPEN;
        reportTransferAction = REPORT_TRANSFER_ACTION_CLIENT_CONNECT_START;
        reportTransferAction = REPORT_TRANSFER_ACTION_CLIENT_CONNECT_SUCCESS;
        reportTransferAction = xREPORT_TRANSFER_ACTION_CLIENT_CONNECT_FAILED;
        reportTransferAction = REPORT_TRANSFER_ACTION_SERVER_CONNECT_SUCCESS;
        reportTransferAction = REPORT_TRANSFER_ACTION_SERVER_DISCONNECT;
        reportTransferAction = REPORT_TRANSFER_ACTION_CLIENT_DISCONNECT;
        reportTransferAction = REPORT_TRANSFER_ACTION_SERVER_SEND_FILE_CMD;
        reportTransferAction = REPORT_TRANSFER_ACTION_CLIENT_RECEIVE_FILE_CMD;
        reportTransferAction = REPORT_TRANSFER_ACTION_CLIENT_FETCH_FILES_START;
        reportTransferAction = REPORT_TRANSFER_ACTION_SERVER_FETCH_FILES_HANDLE;
        reportTransferAction = REPORT_TRANSFER_ACTION_CLIENT_DOWNLOAD_FILE_START;
        reportTransferAction = REPORT_TRANSFER_ACTION_CLIENT_DOWNLOAD_FILE_END;
        reportTransferAction = REPORT_TRANSFER_ACTION_CLIENT_NOTIFY_FINISH;
        reportTransferAction = REPORT_TRANSFER_ACTION_CLIENT_SEND_FILE_NOTIFY;
        reportTransferAction = REPORT_TRANSFER_ACTION_SERVER_RECEIVE_FILE_READY;
        reportTransferAction = REPORT_TRANSFER_ACTION_CLIENT_DISCONNECT_BY_USER;
        reportTransferAction = REPORT_TRANSFER_ACTION_SERVER_DISCONNECT_BY_USER;
        ReportTransferAction[] reportTransferActionArray = new ReportTransferAction[]{reportTransferAction, reportTransferAction, reportTransferAction, reportTransferAction, reportTransferAction, reportTransferAction, reportTransferAction, reportTransferAction, reportTransferAction, reportTransferAction, reportTransferAction, reportTransferAction, reportTransferAction, reportTransferAction, reportTransferAction, reportTransferAction, reportTransferAction, reportTransferAction, reportTransferAction, reportTransferAction, reportTransferAction, reportTransferAction, reportTransferAction, reportTransferAction, reportTransferAction, reportTransferAction, reportTransferAction, reportTransferAction, reportTransferAction, reportTransferAction, reportTransferAction, reportTransferAction};
        return reportTransferActionArray;
    }

    static {
        Enum[] enumArray = new ReportTransferAction("REPORT_TRANSFER_ACTION", 0, "action");
        REPORT_TRANSFER_ACTION = enumArray;
        enumArray = new ReportTransferAction("REPORT_TRANSFER_ACTION_SHARE_APK_DIALOG", 1, "share_apk_dialog");
        REPORT_TRANSFER_ACTION_SHARE_APK_DIALOG = enumArray;
        enumArray = new ReportTransferAction("REPORT_TRANSFER_ACTION_CREATE_PAGE_PV", 2, "create_page");
        REPORT_TRANSFER_ACTION_CREATE_PAGE_PV = enumArray;
        enumArray = new ReportTransferAction("REPORT_TRANSFER_ACTION_CREATE_TRIGGER", 3, "create_trigger");
        REPORT_TRANSFER_ACTION_CREATE_TRIGGER = enumArray;
        enumArray = new ReportTransferAction("REPORT_TRANSFER_ACTION_CREATE_CANCEL", 4, "create_cancel");
        REPORT_TRANSFER_ACTION_CREATE_CANCEL = enumArray;
        enumArray = new ReportTransferAction("REPORT_TRANSFER_ACTION_CREATE_SUCCESS", 5, "create_success");
        REPORT_TRANSFER_ACTION_CREATE_SUCCESS = enumArray;
        enumArray = new ReportTransferAction("REPORT_TRANSFER_ACTION_CREATE_FAIL", 6, "create_fail");
        REPORT_TRANSFER_ACTION_CREATE_FAIL = enumArray;
        enumArray = new ReportTransferAction("REPORT_TRANSFER_ACTION_CONNECT_PAGE_PV", 7, "connect_page");
        REPORT_TRANSFER_ACTION_CONNECT_PAGE_PV = enumArray;
        enumArray = new ReportTransferAction("REPORT_TRANSFER_ACTION_CONNECT_TRIGGER", 8, "connect_trigger");
        REPORT_TRANSFER_ACTION_CONNECT_TRIGGER = enumArray;
        enumArray = new ReportTransferAction("REPORT_TRANSFER_ACTION_CONNECT_CANCEL", 9, "connect_cancel");
        REPORT_TRANSFER_ACTION_CONNECT_CANCEL = enumArray;
        enumArray = new ReportTransferAction("REPORT_TRANSFER_ACTION_CONNECT_SUCCESS", 10, "connect_success");
        REPORT_TRANSFER_ACTION_CONNECT_SUCCESS = enumArray;
        enumArray = new ReportTransferAction("REPORT_TRANSFER_ACTION_CONNECT_FAIL", 11, "connect_fail");
        REPORT_TRANSFER_ACTION_CONNECT_FAIL = enumArray;
        enumArray = new ReportTransferAction("REPORT_TRANSFER_ACTION_PERMISSION_REQUEST", 12, "permission");
        REPORT_TRANSFER_ACTION_PERMISSION_REQUEST = enumArray;
        enumArray = new ReportTransferAction("REPORT_TRANSFER_ACTION_PERMISSION_PAGE_PV", 13, "permission_page");
        REPORT_TRANSFER_ACTION_PERMISSION_PAGE_PV = enumArray;
        enumArray = new ReportTransferAction("REPORT_TRANSFER_ACTION_SERVER_OPEN", 14, "server_open_success");
        REPORT_TRANSFER_ACTION_SERVER_OPEN = enumArray;
        enumArray = new ReportTransferAction("REPORT_TRANSFER_ACTION_CLIENT_CONNECT_START", 15, "client_connect_start");
        REPORT_TRANSFER_ACTION_CLIENT_CONNECT_START = enumArray;
        enumArray = new ReportTransferAction("REPORT_TRANSFER_ACTION_CLIENT_CONNECT_SUCCESS", 16, "client_connect_success");
        REPORT_TRANSFER_ACTION_CLIENT_CONNECT_SUCCESS = enumArray;
        enumArray = new ReportTransferAction("xREPORT_TRANSFER_ACTION_CLIENT_CONNECT_FAILED", 17, "client_connect_failed");
        xREPORT_TRANSFER_ACTION_CLIENT_CONNECT_FAILED = enumArray;
        enumArray = new ReportTransferAction("REPORT_TRANSFER_ACTION_SERVER_CONNECT_SUCCESS", 18, "server_connect_success");
        REPORT_TRANSFER_ACTION_SERVER_CONNECT_SUCCESS = enumArray;
        enumArray = new ReportTransferAction("REPORT_TRANSFER_ACTION_SERVER_DISCONNECT", 19, "server_receive_disconnect");
        REPORT_TRANSFER_ACTION_SERVER_DISCONNECT = enumArray;
        enumArray = new ReportTransferAction("REPORT_TRANSFER_ACTION_CLIENT_DISCONNECT", 20, "client_receive_disconnect");
        REPORT_TRANSFER_ACTION_CLIENT_DISCONNECT = enumArray;
        enumArray = new ReportTransferAction("REPORT_TRANSFER_ACTION_SERVER_SEND_FILE_CMD", 21, "server_send_file_cmd");
        REPORT_TRANSFER_ACTION_SERVER_SEND_FILE_CMD = enumArray;
        enumArray = new ReportTransferAction("REPORT_TRANSFER_ACTION_CLIENT_RECEIVE_FILE_CMD", 22, "client_receive_file_cmd");
        REPORT_TRANSFER_ACTION_CLIENT_RECEIVE_FILE_CMD = enumArray;
        enumArray = new ReportTransferAction("REPORT_TRANSFER_ACTION_CLIENT_FETCH_FILES_START", 23, "client_fetch_files_req_start");
        REPORT_TRANSFER_ACTION_CLIENT_FETCH_FILES_START = enumArray;
        enumArray = new ReportTransferAction("REPORT_TRANSFER_ACTION_SERVER_FETCH_FILES_HANDLE", 24, "server_fetch_files_req_handle");
        REPORT_TRANSFER_ACTION_SERVER_FETCH_FILES_HANDLE = enumArray;
        enumArray = new ReportTransferAction("REPORT_TRANSFER_ACTION_CLIENT_DOWNLOAD_FILE_START", 25, "client_download_file_req_start");
        REPORT_TRANSFER_ACTION_CLIENT_DOWNLOAD_FILE_START = enumArray;
        enumArray = new ReportTransferAction("REPORT_TRANSFER_ACTION_CLIENT_DOWNLOAD_FILE_END", 26, "client_download_file_req_end");
        REPORT_TRANSFER_ACTION_CLIENT_DOWNLOAD_FILE_END = enumArray;
        enumArray = new ReportTransferAction("REPORT_TRANSFER_ACTION_CLIENT_NOTIFY_FINISH", 27, "client_notify_server_file_finish");
        REPORT_TRANSFER_ACTION_CLIENT_NOTIFY_FINISH = enumArray;
        enumArray = new ReportTransferAction("REPORT_TRANSFER_ACTION_CLIENT_SEND_FILE_NOTIFY", 28, "client_send_file_notify");
        REPORT_TRANSFER_ACTION_CLIENT_SEND_FILE_NOTIFY = enumArray;
        enumArray = new ReportTransferAction("REPORT_TRANSFER_ACTION_SERVER_RECEIVE_FILE_READY", 29, "server_receive_file_ready");
        REPORT_TRANSFER_ACTION_SERVER_RECEIVE_FILE_READY = enumArray;
        enumArray = new ReportTransferAction("REPORT_TRANSFER_ACTION_CLIENT_DISCONNECT_BY_USER", 30, "client_disconnect_byuser");
        REPORT_TRANSFER_ACTION_CLIENT_DISCONNECT_BY_USER = enumArray;
        enumArray = new ReportTransferAction("REPORT_TRANSFER_ACTION_SERVER_DISCONNECT_BY_USER", 31, "server_disconnect_byuser");
        REPORT_TRANSFER_ACTION_SERVER_DISCONNECT_BY_USER = enumArray;
        enumArray = ReportTransferAction.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ReportTransferAction() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.action = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ReportTransferAction valueOf(String string2) {
        return Enum.valueOf(ReportTransferAction.class, string2);
    }

    public static ReportTransferAction[] values() {
        return (ReportTransferAction[])$VALUES.clone();
    }

    public final String getAction() {
        return this.action;
    }
}

