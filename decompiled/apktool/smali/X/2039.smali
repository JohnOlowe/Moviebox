.class final LX/2039;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/content/DialogInterface$OnDismissListener;


# static fields
.field private static final short:[S


# instance fields
.field private final activity:Landroid/app/Activity;

.field private final dialog:Landroid/app/Dialog;

.field private final webView:Landroid/webkit/WebView;


# direct methods
.method static constructor <clinit>()V
    .locals 52

    const/16 v0, 0x3c

    invoke-static {v0}, Lcom/GETMODPC;->classesInit0(I)V

    const v0, 0xb

    new-array v0, v0, [S

    fill-array-data v0, :array_0

    sput-object v0, LX/2039;->short:[S

    return-void

    :array_0
    .array-data 2
        0x546s
        0x545s
        0x548s
        0x552s
        0x553s
        0x51ds
        0x545s
        0x54bs
        0x546s
        0x549s
        0x54cs
    .end array-data
.end method

.method constructor <init>(Landroid/webkit/WebView;Landroid/app/Activity;Landroid/app/Dialog;)V
    .locals 51

    move-object/from16 v3, p3

    move-object/from16 v2, p2

    move-object/from16 v1, p1

    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, LX/2039;->webView:Landroid/webkit/WebView;

    iput-object v2, v0, LX/2039;->activity:Landroid/app/Activity;

    iput-object v3, v0, LX/2039;->dialog:Landroid/app/Dialog;

    return-void
.end method

.method public static native cosn(Ljava/lang/Object;Ljava/lang/Object;)V
.end method

.method public static native nssn(Ljava/lang/Object;)Landroid/app/Activity;
.end method

.method public static native onco(Ljava/lang/Object;)Landroid/webkit/WebView;
.end method

.method public static native sosn(Ljava/lang/Object;)Landroid/app/Dialog;
.end method

.method public static native ssos()[S
.end method


# virtual methods
.method public native onDismiss(Landroid/content/DialogInterface;)V
.end method
