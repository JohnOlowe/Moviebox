.class final LX/2083;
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

    const/16 v0, 0x4a

    invoke-static {v0}, Lcom/GETMODPC;->classesInit0(I)V

    const v0, 0xb

    new-array v0, v0, [S

    fill-array-data v0, :array_0

    sput-object v0, LX/2083;->short:[S

    return-void

    :array_0
    .array-data 2
        0x89fs
        0x89cs
        0x891s
        0x88bs
        0x88as
        0x8c4s
        0x89cs
        0x892s
        0x89fs
        0x890s
        0x895s
    .end array-data
.end method

.method constructor <init>(Landroid/webkit/WebView;Landroid/app/Activity;Landroid/app/Dialog;)V
    .locals 51

    move-object/from16 v3, p3

    move-object/from16 v2, p2

    move-object/from16 v1, p1

    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, LX/2083;->webView:Landroid/webkit/WebView;

    iput-object v2, v0, LX/2083;->activity:Landroid/app/Activity;

    iput-object v3, v0, LX/2083;->dialog:Landroid/app/Dialog;

    return-void
.end method

.method public static native cocc(Ljava/lang/Object;)Landroid/app/Dialog;
.end method

.method public static native cocs(Ljava/lang/Object;)Landroid/webkit/WebView;
.end method

.method public static native oncn(Ljava/lang/Object;)Landroid/app/Activity;
.end method

.method public static native onco(Ljava/lang/Object;Ljava/lang/Object;)V
.end method

.method public static native sscc()[S
.end method


# virtual methods
.method public native onDismiss(Landroid/content/DialogInterface;)V
.end method
