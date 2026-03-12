package com.rarely.dld.other.auto;

import android.Manifest;
import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.core.content.FileProvider;

import com.rarely.dld.R;
import com.rarely.dld.base.BaseActivity;

import java.io.File;

public class AutoUploadActivity extends BaseActivity {

    private Button downloadButton;
    private ProgressBar progressBar;
    private TextView statusText;

    private DownloadManager downloadManager;
    private long downloadId;
    private BroadcastReceiver downloadReceiver;

    // 下载链接
    private static final String APK_URL = "https://whyloveyou.com/image/file/ndxy.apk";
    private static final String APK_NAME = "ndxy.apk";

    // 添加版本检查 URL（如果有版本信息接口）
    private static final String VERSION_CHECK_URL = "https://whyloveyou.com/image/file/version.json";

    private boolean isAutoUpdating = false; // 标记是否正在自动更新

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_auto_upload);
        setupActionBar();

        initViews();
        initDownloadManager();
        setupDownloadReceiver();

        // 启动自动更新流程
        startAutoUpdate();
    }

    private void initViews() {
        downloadButton = findViewById(R.id.btn_download);
        progressBar = findViewById(R.id.progress_bar);
        statusText = findViewById(R.id.tv_status);

        downloadButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 如果正在自动更新，不响应点击
                if (isAutoUpdating) {
                    Toast.makeText(AutoUploadActivity.this, "正在自动更新中...", Toast.LENGTH_SHORT).show();
                    return;
                }
                
                String buttonText = downloadButton.getText().toString();
                
                // 根据按钮文字判断执行什么操作
                if ("立即安装".equals(buttonText)) {
                    // 用户点击"立即安装"按钮
                    if (checkAndRequestPermissions()) {
                        installApk();
                    }
                } else if ("下载更新".equals(buttonText) || "重试下载".equals(buttonText)) {
                    // 用户手动点击下载或重试
                    statusText.setText("准备下载新版本...");
                    if (checkAndRequestPermissions()) {
                        autoDownload();
                    }
                } else {
                    // 默认情况（比如初始状态）
                    if (checkAndRequestPermissions()) {
                        performDownloadOrInstall();
                    }
                }
            }
        });
    }

    private boolean checkAndRequestPermissions() {
        // Android 8.0 及以上版本检查安装权限
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            if (!getPackageManager().canRequestPackageInstalls()) {
                Toast.makeText(AutoUploadActivity.this, "需要允许安装未知应用权限", Toast.LENGTH_LONG).show();
                // 引导用户到设置页面开启权限
                Intent intent = new Intent(android.provider.Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES);
                intent.setData(Uri.parse("package:" + getPackageName()));
                startActivity(intent);
                statusText.setText("需要安装权限");
                return false;
            }
        }
    
        // Android 13+ (API 33+) 使用新的媒体权限
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            // API 33+ 不需要请求存储权限，但需要 READ_MEDIA_*权限（如果需要访问媒体文件）
            // 对于 APK 下载，主要需要 POST_NOTIFICATIONS 权限（如果需要通知）
        } else if (Build.VERSION.SDK_INT < Build.VERSION_CODES.Q) {
            // Android 9 及以下需要存储权限
            if (checkSelfPermission(Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED ||
                    checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
                requestPermissions(new String[]{
                        Manifest.permission.READ_EXTERNAL_STORAGE,
                        Manifest.permission.WRITE_EXTERNAL_STORAGE
                }, 2);
                return false;
            }
        } else {
            // Android 10-12 (API 29-32) 需要存储权限
            if (checkSelfPermission(Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED ||
                    checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
                requestPermissions(new String[]{
                        Manifest.permission.READ_EXTERNAL_STORAGE,
                        Manifest.permission.WRITE_EXTERNAL_STORAGE
                }, 2);
                return false;
            }
        }
    
        return true; // 所有权限都已授予
    }

    /**
     * 启动自动更新流程
     */
    private void startAutoUpdate() {
        isAutoUpdating = true;
        downloadButton.setEnabled(false);
        statusText.setText("检查更新中...");
        progressBar.setVisibility(View.VISIBLE);

        // 延迟 1 秒后开始检查，让用户看到界面
        new android.os.Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                checkAndUpdate();
            }
        }, 1000);
    }

    /**
     * 检查并更新
     */
    private void checkAndUpdate() {
        // 检查 APK 是否已经存在
        File apkFile = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), APK_NAME);
        if (checkApkFile(apkFile)) {
            // 文件已存在且完整，设置为可安装状态
            statusText.setText("发现已下载的安装包");
            downloadButton.setEnabled(true);
            downloadButton.setText("立即安装");
            isAutoUpdating = false;

            // 自动弹出安装确认
            new AlertDialog.Builder(this)
                    .setTitle("应用更新")
                    .setMessage("发现已下载的新版本安装包，是否立即安装？")
                    .setPositiveButton("立即安装", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            if (checkAndRequestPermissions()) {
                                installApk();
                            }
                        }
                    })
                    .setNegativeButton("稍后再说", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            dialog.dismiss();
                            downloadButton.setText("下载更新");
                            statusText.setText("点击按钮开始下载");
                            isAutoUpdating = false;
                        }
                    })
                    .setCancelable(false)
                    .show();
        } else {
            // 文件不存在，显示"下载更新"按钮，等待用户点击
            statusText.setText("检测到新版本");
            downloadButton.setEnabled(true);
            downloadButton.setText("下载更新");
            isAutoUpdating = false;
        }
    }

    /**
     * 自动下载（无需用户确认）
     */
   private void autoDownload() {
       // 对于 Android 10 以下版本检查存储权限
       if (Build.VERSION.SDK_INT < Build.VERSION_CODES.Q) {
           if (checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
               requestPermissions(new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, 1);
               return;
           }
       }
       
       // 直接开始下载
      proceedWithDownload();
   }

    private void performDownloadOrInstall() {
        // 检查 APK 是否已经下载
        File apkFile = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), APK_NAME);
        if (checkApkFile(apkFile)) {
            // 文件已存在且完整，直接安装
            statusText.setText("APK 已存在，直接安装...");
            installApk();
        } else {
            // 文件不存在或不完整，开始下载
            startDownload();
        }
    }

    private boolean checkApkFile(File apkFile) {
        // 检查文件是否存在
        if (!apkFile.exists()) {
            return false;
        }

        // 检查文件大小是否合理（至少 5MB，因为这是一个游戏 APK）
        long fileSize = apkFile.length();
        if (fileSize < 5 * 1024 * 1024) {
            return false;
        }

        // 检查文件是否可读
        if (!apkFile.canRead()) {
            return false;
        }

        return true;
    }


    private void initDownloadManager() {
        downloadManager = (DownloadManager) getSystemService(Context.DOWNLOAD_SERVICE);
    }

    private void setupDownloadReceiver() {
        downloadReceiver= new BroadcastReceiver() {
            @Override
            public void onReceive(Context context, Intent intent) {
                long receivedDownloadId= intent.getLongExtra(DownloadManager.EXTRA_DOWNLOAD_ID, -1);
                if (downloadId == receivedDownloadId) {
                    // 下载完成，延迟 500ms 后再安装，确保文件已完全写入
                    new android.os.Handler().postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            installApk();
                        }
                    }, 500);
                }
            }
        };

        IntentFilter filter = new IntentFilter(DownloadManager.ACTION_DOWNLOAD_COMPLETE);
        registerReceiver(downloadReceiver, filter);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 1) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // 存储权限被授予，继续下载
                proceedWithDownload();
            } else {
                // 权限被拒绝
                Toast.makeText(this, "需要存储权限才能下载更新", Toast.LENGTH_SHORT).show();
                downloadButton.setEnabled(true);
            }
        } else if (requestCode == 2) {
            // 初始化时的存储权限
            boolean allGranted = true;
            for (int result : grantResults) {
                if (result != PackageManager.PERMISSION_GRANTED) {
                    allGranted = false;
                    break;
                }
            }

            if (allGranted) {
                // 权限被授予，继续检查 APK 或开始下载
                performDownloadOrInstall();
            } else {
                Toast.makeText(this, "需要存储权限才能访问下载的文件", Toast.LENGTH_SHORT).show();
                downloadButton.setEnabled(true);
            }
        } else if (requestCode == 3) {
            // 下载完成后的读取权限
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                installApk();
            } else {
                Toast.makeText(this, "需要存储权限才能安装更新", Toast.LENGTH_SHORT).show();
                downloadButton.setEnabled(true);
                statusText.setText("需要权限才能安装");
            }
        }
    }

    private void startDownload() {
        // 检查 DownloadManager 是否可用
        if (!isDownloadManagerAvailable()) {
            Toast.makeText(this, "系统下载管理器不可用", Toast.LENGTH_SHORT).show();
            downloadButton.setEnabled(true);
            return;
        }

        // 检查网络连接
        if (!isNetworkAvailable()) {
            Toast.makeText(this, "无网络连接", Toast.LENGTH_SHORT).show();
            downloadButton.setEnabled(true);
            return;
        }

        // 对于 Android 10 以下版本检查存储权限
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.Q) {
            if (checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
                requestPermissions(new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, 1);
                return;
            }
        }

        // 如果已经有权限，直接开始下载
        proceedWithDownload();
    }


    private boolean isDownloadManagerAvailable() {
        int state = getPackageManager().getApplicationEnabledSetting("com.android.providers.downloads");
        return !(state == PackageManager.COMPONENT_ENABLED_STATE_DISABLED ||
                state == PackageManager.COMPONENT_ENABLED_STATE_DISABLED_USER ||
                state == PackageManager.COMPONENT_ENABLED_STATE_DISABLED_UNTIL_USED);
    }

    /**
     * 开始下载（带进度显示）
     */
   private void proceedWithDownload() {
       downloadButton.setEnabled(false);
      downloadButton.setText("下载中...");
      progressBar.setVisibility(View.VISIBLE);
      progressBar.setProgress(0);
      statusText.setText("准备下载...");

       // 创建下载请求
       DownloadManager.Request request = new DownloadManager.Request(Uri.parse(APK_URL));
       request.setTitle("应用更新");
       request.setDescription("正在下载新版本...");
       request.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED);
       request.setMimeType("application/vnd.android.package-archive");

       // 设置下载限制
       request.setAllowedNetworkTypes(DownloadManager.Request.NETWORK_WIFI | DownloadManager.Request.NETWORK_MOBILE);
       request.setAllowedOverRoaming(true);
       request.allowScanningByMediaScanner(); // 允许媒体扫描

       // 对于不同 Android 版本设置不同的下载路径
       request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, APK_NAME);

       try {
           // 开始下载
          downloadId= downloadManager.enqueue(request);
          statusText.setText("已添加到下载队列...");

           // 更新进度（包含百分比）
           updateProgressWithPercentage();
       } catch (Exception e) {
           e.printStackTrace();
           statusText.setText("下载启动失败：" + e.getMessage());
           downloadButton.setEnabled(true);
           downloadButton.setText("重试下载");
           isAutoUpdating = false;
       }
   }

    // 检查网络连接
    private boolean isNetworkAvailable() {
        ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        if (connectivityManager != null) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                Network network = connectivityManager.getActiveNetwork();
                NetworkCapabilities capabilities = connectivityManager.getNetworkCapabilities(network);
                return capabilities != null && (capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) ||
                        capabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR));
            } else {
                NetworkInfo networkInfo = connectivityManager.getActiveNetworkInfo();
                return networkInfo != null && networkInfo.isConnected();
            }
        }
        return false;
    }

    /**
     * 更新进度（带百分比显示）
     */
    private void updateProgressWithPercentage() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                boolean downloading = true;
                int waitCount = 0;
                final int maxWaitCount = 60; // 最多等待 60 秒
                long lastDownloadedBytes = 0;
                int stuckCount = 0; // 卡住次数

                while (downloading) {
                    DownloadManager.Query query = new DownloadManager.Query();
                    query.setFilterById(downloadId);
                    Cursor cursor = downloadManager.query(query);

                    if (cursor.moveToFirst()) {
                        try {
                            int statusIndex = cursor.getColumnIndex(DownloadManager.COLUMN_STATUS);
                            if (statusIndex != -1) {
                                int status = cursor.getInt(statusIndex);

                                switch (status) {
                                    case DownloadManager.STATUS_PENDING:
                                        waitCount++;
                                        if (waitCount > maxWaitCount) {
                                            // 等待超时
                                            downloading = false;
                                            runOnUiThread(new Runnable() {
                                                @Override
                                                public void run() {
                                                    statusText.setText("下载等待超时，请重试");
                                                    downloadButton.setEnabled(true);
                                                    downloadButton.setText("重试下载");
                                                    isAutoUpdating = false;
                                                }
                                            });
                                        } else {
                                            int finalWaitCount = waitCount;
                                            runOnUiThread(new Runnable() {
                                                @Override
                                                public void run() {
                                                    statusText.setText("等待下载启动... (" + finalWaitCount + "s)");
                                                }
                                            });
                                        }
                                        break;

                                    case DownloadManager.STATUS_RUNNING:
                                        waitCount = 0; // 重置等待计数
                                        int downloadedBytesIndex = cursor.getColumnIndex(DownloadManager.COLUMN_BYTES_DOWNLOADED_SO_FAR);
                                        long downloadedBytes = 0;
                                        int runningTotalBytesIndex = cursor.getColumnIndex(DownloadManager.COLUMN_TOTAL_SIZE_BYTES);
                                        long runningTotalBytes = 0;

                                        if (downloadedBytesIndex != -1) {
                                            downloadedBytes = cursor.getLong(downloadedBytesIndex);
                                        }
                                        if (runningTotalBytesIndex != -1) {
                                            runningTotalBytes = cursor.getLong(runningTotalBytesIndex);
                                        }

                                        // 检测下载是否卡住
                                        if (downloadedBytes == lastDownloadedBytes && downloadedBytes > 0) {
                                            stuckCount++;
                                            if (stuckCount > 10) {
                                                // 下载卡住超过 10 秒
                                                runOnUiThread(new Runnable() {
                                                    @Override
                                                    public void run() {
                                                        statusText.setText("下载似乎卡住了，建议重试");
                                                    }
                                                });
                                            }
                                        } else {
                                            stuckCount = 0;
                                            lastDownloadedBytes = downloadedBytes;
                                        }

                                        // 计算百分比
                                        final long finalRunningTotalBytes = runningTotalBytes;
                                        final int progress = finalRunningTotalBytes > 0 ? (int) ((downloadedBytes * 100.0) / finalRunningTotalBytes) : 0;
                                        final double downloadedMB = downloadedBytes / (1024.0 * 1024.0);
                                        final double totalMB = finalRunningTotalBytes / (1024.0 * 1024.0);

                                        runOnUiThread(new Runnable() {
                                            @Override
                                            public void run() {
                                             progressBar.setProgress(progress);
                                             progressBar.setVisibility(View.VISIBLE); // 确保进度条可见
                                                if (finalRunningTotalBytes > 0) {
                                                    statusText.setText(String.format("下载中：%.1f%% (%.2f MB / %.2f MB)",
                                                            (double) progress, downloadedMB, totalMB));
                                                } else {
                                                    statusText.setText(String.format("已下载：%.2f MB", downloadedMB));
                                                }
                                            }
                                        });
                                        break;

                                    case DownloadManager.STATUS_SUCCESSFUL:
                                        downloading = false;
                                        // 获取总大小用于显示
                                        int successTotalBytesIndex = cursor.getColumnIndex(DownloadManager.COLUMN_TOTAL_SIZE_BYTES);
                                        long successTotalBytes = 0;
                                        if (successTotalBytesIndex != -1) {
                                            successTotalBytes = cursor.getLong(successTotalBytesIndex);
                                        }
                                        final double successTotalMB = successTotalBytes / (1024.0 * 1024.0);
                                        runOnUiThread(new Runnable() {
                                            @Override
                                            public void run() {
                                                statusText.setText(String.format("✓ 下载完成：%.2f MB", successTotalMB));
                                               progressBar.setProgress(100);
                                                // 不自动安装，等待 BroadcastReceiver 处理
                                                // 这样可以确保文件已完全写入存储
                                            }
                                        });
                                        break;

                                    case DownloadManager.STATUS_FAILED:
                                        downloading = false;
                                        // 获取失败原因
                                        int reasonIndex = cursor.getColumnIndex(DownloadManager.COLUMN_REASON);
                                        int reason= 0;
                                        if (reasonIndex != -1) {
                                            reason = cursor.getInt(reasonIndex);
                                        }
                                        final int finalReason= reason;
                                        runOnUiThread(new Runnable() {
                                            @Override
                                            public void run() {
                                                String errorMsg = getDownloadErrorMessage(finalReason);
                                                statusText.setText("下载失败：" + errorMsg);
                                                downloadButton.setEnabled(true);
                                                downloadButton.setText("重试下载");
                                                isAutoUpdating = false;
                                            }
                                        });
                                        break;

                                    case DownloadManager.STATUS_PAUSED:
                                        runOnUiThread(new Runnable() {
                                            @Override
                                            public void run() {
                                                statusText.setText("下载已暂停");
                                            }
                                        });
                                        break;
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            downloading = false;
                        }
                    } else {
                        // 查询不到下载记录
                        waitCount++;
                        if (waitCount > maxWaitCount) {
                            downloading = false;
                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    statusText.setText("下载未启动，请重试");
                                    downloadButton.setEnabled(true);
                                    downloadButton.setText("重试下载");
                                    isAutoUpdating = false;
                                }
                            });
                        }
                    }
                    cursor.close();

                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                        downloading = false;
                    }
                }
            }
        }).start();
    }

    /**
     * 获取下载失败错误信息
     */
    private String getDownloadErrorMessage(int reason) {
        switch (reason) {
            case DownloadManager.ERROR_UNKNOWN:
                return "未知错误";
            case DownloadManager.ERROR_FILE_ERROR:
                return "文件错误";
            case DownloadManager.ERROR_UNHANDLED_HTTP_CODE:
                return "HTTP 响应码无法处理";
            case DownloadManager.ERROR_HTTP_DATA_ERROR:
                return "HTTP 数据错误";
            case DownloadManager.ERROR_TOO_MANY_REDIRECTS:
                return "重定向过多";
            case DownloadManager.ERROR_INSUFFICIENT_SPACE:
                return "存储空间不足";
            case DownloadManager.ERROR_DEVICE_NOT_FOUND:
                return "找不到存储设备";
            case DownloadManager.ERROR_CANNOT_RESUME:
                return "无法恢复下载";
            default:
                return "错误码：" + reason;
        }
    }

    private void installApk() {
        // 先通过 DownloadManager 查询下载文件的 URI
        Uri downloadedFileUri = getDownloadedFileUri();
        
        if (downloadedFileUri == null) {
            // 如果无法获取 URI，尝试使用传统方式
            android.util.Log.d("AutoUpload", "无法通过 DownloadManager 获取 URI，使用传统方式");
            File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), APK_NAME);
            installApkFromFile(file);
        } else {
            android.util.Log.d("AutoUpload", "通过 DownloadManager 获取到文件 URI: " + downloadedFileUri);
            installApkFromUri(downloadedFileUri);
        }
    }
    
    /**
     * 通过 DownloadManager 获取下载文件的 URI
     */
    private Uri getDownloadedFileUri() {
        try {
            DownloadManager.Query query = new DownloadManager.Query();
            query.setFilterById(downloadId);
            Cursor cursor = downloadManager.query(query);
            
            if (cursor != null && cursor.moveToFirst()) {
                int uriIndex = cursor.getColumnIndex(DownloadManager.COLUMN_LOCAL_URI);
                if (uriIndex != -1) {
                    String uriString = cursor.getString(uriIndex);
                    if (uriString != null && !uriString.isEmpty()) {
                        return Uri.parse(uriString);
                    }
                }
                cursor.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
            android.util.Log.e("AutoUpload", "获取下载文件 URI 失败：" + e.getMessage());
        }
        return null;
    }
    
    /**
     * 从 File 安装 APK（传统方式，用于 Android 10 以下）
     */
    private void installApkFromFile(File file) {
        // 检查文件是否存在
        if (!file.exists()) {
            Toast.makeText(this, "安装包文件不存在", Toast.LENGTH_SHORT).show();
            downloadButton.setEnabled(true);
            downloadButton.setText("重新下载");
            isAutoUpdating = false;
            return;
        }
            
        // 验证 APK 文件是否完整（至少 5MB）
        long fileSize = file.length();
        if (fileSize < 5 * 1024 * 1024) {
            Toast.makeText(this, "APK 文件不完整，请重新下载（当前大小：" + (fileSize / 1024 / 1024) + "MB）", Toast.LENGTH_LONG).show();
            statusText.setText("APK 文件不完整");
            downloadButton.setEnabled(true);
            downloadButton.setText("重新下载");
            isAutoUpdating = false;
            return;
        }
            
        android.util.Log.d("AutoUpload", "APK 文件大小：" + (fileSize / 1024 / 1024) + "MB, 路径：" + file.getAbsolutePath());
            
        // 检查 Android 8.0+ 的安装权限
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            if (!getPackageManager().canRequestPackageInstalls()) {
                Toast.makeText(this, "请先允许安装未知应用权限", Toast.LENGTH_LONG).show();
                Intent intent = new Intent(android.provider.Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES);
                intent.setData(Uri.parse("package:" + getPackageName()));
                startActivity(intent);
                downloadButton.setEnabled(true);
                downloadButton.setText("继续安装");
                isAutoUpdating = false;
                return;
            }
        }
                
        Intent installIntent = new Intent(Intent.ACTION_VIEW);
        installIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            // 使用 FileProvider 共享文件
            Uri apkUri = FileProvider.getUriForFile(this, getPackageName() + ".fileprovider", file);
            installIntent.setDataAndType(apkUri, "application/vnd.android.package-archive");
            installIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            android.util.Log.d("AutoUpload", "APK URI: " + apkUri.toString());
        } else {
            installIntent.setDataAndType(Uri.fromFile(file), "application/vnd.android.package-archive");
            installIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        }
            
        if (installIntent.resolveActivity(getPackageManager()) != null) {
            isAutoUpdating = false;
            startActivity(installIntent);
        } else {
            Toast.makeText(this, "无法找到应用安装器", Toast.LENGTH_SHORT).show();
            downloadButton.setEnabled(true);
            downloadButton.setText("立即安装");
            isAutoUpdating = false;
        }
    }
    
    /**
     * 从 URI 安装 APK（推荐方式，用于 Android 10+）
     */
    private void installApkFromUri(Uri fileUri) {
        // 检查 Android 8.0+ 的安装权限
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            if (!getPackageManager().canRequestPackageInstalls()) {
                Toast.makeText(this, "请先允许安装未知应用权限", Toast.LENGTH_LONG).show();
                Intent intent = new Intent(android.provider.Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES);
                intent.setData(Uri.parse("package:" + getPackageName()));
                startActivity(intent);
                downloadButton.setEnabled(true);
                downloadButton.setText("继续安装");
                isAutoUpdating = false;
                return;
            }
        }
            
        Intent installIntent = new Intent(Intent.ACTION_VIEW);
        installIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        installIntent.setDataAndType(fileUri, "application/vnd.android.package-archive");
        installIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            
        android.util.Log.d("AutoUpload", "使用 URI 安装：" + fileUri.toString());
            
        if (installIntent.resolveActivity(getPackageManager()) != null) {
            isAutoUpdating = false;
            startActivity(installIntent);
        } else {
            Toast.makeText(this, "无法找到应用安装器", Toast.LENGTH_SHORT).show();
            downloadButton.setEnabled(true);
            downloadButton.setText("立即安装");
            isAutoUpdating = false;
        }
    }


    @Override
    protected void onDestroy() {
        super.onDestroy();
        // 取消下载
        if (downloadManager != null && downloadId > 0) {
            try {
                downloadManager.remove(downloadId);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        if (downloadReceiver != null) {
            unregisterReceiver(downloadReceiver);
        }
    }
}
