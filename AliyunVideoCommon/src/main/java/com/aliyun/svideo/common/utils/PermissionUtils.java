package com.aliyun.svideo.common.utils;

import android.Manifest;
import android.app.Activity;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.Build;

import androidx.annotation.RequiresApi;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.util.Log;
import android.widget.Toast;

import com.aliyun.svideo.common.R;

/**
 * 检查权限/权限数组
 * request权限
 */
public class PermissionUtils {

    private static final String TAG = PermissionUtils.class.getName();


    public static final String[] PERMISSION_STORAGE = {
            Manifest.permission.READ_EXTERNAL_STORAGE,
            Manifest.permission.WRITE_EXTERNAL_STORAGE,
    };

    //去掉存储权限，防止出现华为审核被拒
    public static final String[] PERMISSION_STORAGE_CAMERA = {
            Manifest.permission.CAMERA
    };
    public static final String[] PERMISSION_IMAGE_33 = {
            Manifest.permission.READ_MEDIA_IMAGES
    };

    public static final String[] PERMISSION_IMAGE_CAMERA_33 = {
            Manifest.permission.CAMERA,
            Manifest.permission.READ_MEDIA_IMAGES
    };

    public static final String[] PERMISSION_STORAGE_33 = {
            Manifest.permission.READ_MEDIA_IMAGES,
            Manifest.permission.READ_MEDIA_VIDEO,
            Manifest.permission.READ_MEDIA_AUDIO
    };

    public static final String[] PERMISSION_LOCATION = {
            Manifest.permission.ACCESS_COARSE_LOCATION,
            Manifest.permission.ACCESS_FINE_LOCATION
    };


    public static final String[] PERMISSION_CAMERA_AUDIO = {
            Manifest.permission.CAMERA,
            Manifest.permission.RECORD_AUDIO,
    };

    /**
     * 无权限时对应的提示内容
     */
    public static final int[] NO_PERMISSION_TIP = {
            R.string.alivc_common_no_camera_permission,
            R.string.alivc_common_no_record_bluetooth_permission,
            R.string.alivc_common_no_record_audio_permission,
            R.string.alivc_common_no_read_phone_state_permission,
            R.string.alivc_common_no_write_external_storage_permission,
            R.string.alivc_common_no_read_external_storage_permission,
    };

    /**
     * 位置权限
     *
     * @param mActivity
     * @param requestCode
     * @return
     */
    public static boolean checkPermissionLocation(Activity mActivity, int requestCode) {
        boolean checkResult;

        checkResult = PermissionUtils.checkPermissionsGroup(mActivity, PERMISSION_LOCATION);
        if (!checkResult) {
            if (SharedPreferenceUtils.isFirstPermission(mActivity, PermissonDialog.LOCATION_PERMISSION)) {
                PermissonDialog permissonDialog = PermissonDialog.getInstance(mActivity, PermissonDialog.LOCATION_PERMISSION);
                permissonDialog.show();
                SharedPreferenceUtils.setFirstPermission(mActivity, PermissonDialog.LOCATION_PERMISSION, false);
            } else {
                ToastUtils.show(mActivity, "获取定位权限被拒绝,请到设置里去开启");
            }

            PermissionUtils.requestPermissions(mActivity, PERMISSION_LOCATION, requestCode);
        }
        return checkResult;
    }

    /**
     * 照相和音频
     *
     * @param mActivity
     * @param requestCode
     * @return
     */
    public static boolean checkPermissionCameraAudio(Activity mActivity, int requestCode) {
        boolean checkResult;

        checkResult = PermissionUtils.checkPermissionsGroup(mActivity, PERMISSION_CAMERA_AUDIO);
        if (!checkResult) {
            if (SharedPreferenceUtils.isFirstPermission(mActivity, PermissonDialog.PERMISSION_CAMERA_AUDIO)) {
                PermissonDialog permissonDialog = PermissonDialog.getInstance(mActivity, PermissonDialog.PERMISSION_CAMERA_AUDIO);
                permissonDialog.show();
                SharedPreferenceUtils.setFirstPermission(mActivity, PermissonDialog.PERMISSION_CAMERA_AUDIO, false);
            } else {
                ToastUtils.show(mActivity, "获取拍摄或录音权限被拒绝,请到设置里去开启");
            }

            PermissionUtils.requestPermissions(mActivity, PERMISSION_CAMERA_AUDIO, requestCode);
        }
        return checkResult;
    }

    /**
     * 只有图片权限
     *
     * @param mActivity
     * @param requestCode
     * @return
     */
    public static boolean checkPermissionImage(Activity mActivity, int requestCode) {
        boolean checkResult;

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            checkResult = PermissionUtils.checkPermissionsGroup(mActivity, PERMISSION_IMAGE_33);
            if (!checkResult) {
                if (SharedPreferenceUtils.isFirstPermission(mActivity, PermissonDialog.STORAGE_PERMISSION)) {
                    PermissonDialog permissonDialog = PermissonDialog.getInstance(mActivity, PermissonDialog.STORAGE_PERMISSION);
                    permissonDialog.show();
                    SharedPreferenceUtils.setFirstPermission(mActivity, PermissonDialog.STORAGE_PERMISSION, false);
                } else {
                    ToastUtils.show(mActivity, "获取存储权限被拒绝,请到设置里去开启");
                }
                PermissionUtils.requestPermissions(mActivity, PERMISSION_IMAGE_33, requestCode);
            }
        } else {
            checkResult = PermissionUtils.checkPermissionsGroup(mActivity, PERMISSION_STORAGE);
            if (!checkResult) {
                if (SharedPreferenceUtils.isFirstPermission(mActivity, PermissonDialog.STORAGE_PERMISSION)) {
                    PermissonDialog permissonDialog = PermissonDialog.getInstance(mActivity, PermissonDialog.STORAGE_PERMISSION);
                    permissonDialog.show();
                    SharedPreferenceUtils.setFirstPermission(mActivity, PermissonDialog.STORAGE_PERMISSION, false);
                } else {
                    ToastUtils.show(mActivity, "获取存储权限被拒绝,请到设置里去开启");
                }

                PermissionUtils.requestPermissions(mActivity, PERMISSION_STORAGE, requestCode);
            }
        }
        return checkResult;
    }

    /**
     * 音视频和图片的访问权限
     *
     * @param mActivity
     * @param requestCode
     * @return
     */
    public static boolean checkPermissionStorage(Activity mActivity, int requestCode) {
        boolean checkResult;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            checkResult = PermissionUtils.checkPermissionsGroup(mActivity, PERMISSION_STORAGE_33);
            if (!checkResult) {
                if (SharedPreferenceUtils.isFirstPermission(mActivity, PermissonDialog.STORAGE_AUDIO_PERMISSION)) {
                    PermissonDialog permissonDialog = PermissonDialog.getInstance(mActivity, PermissonDialog.STORAGE_AUDIO_PERMISSION);
                    permissonDialog.show();
                    SharedPreferenceUtils.setFirstPermission(mActivity, PermissonDialog.STORAGE_AUDIO_PERMISSION, false);
                } else {
                    ToastUtils.show(mActivity, "获取音视频权限被拒绝,请到设置里去开启");
                }
                PermissionUtils.requestPermissions(mActivity, PERMISSION_STORAGE_33, requestCode);
            }
        } else {
            checkResult = PermissionUtils.checkPermissionsGroup(mActivity, PERMISSION_STORAGE);
            if (!checkResult) {
                if (SharedPreferenceUtils.isFirstPermission(mActivity, PermissonDialog.STORAGE_PERMISSION)) {
                    PermissonDialog permissonDialog = PermissonDialog.getInstance(mActivity, PermissonDialog.STORAGE_PERMISSION);
                    permissonDialog.show();
                    SharedPreferenceUtils.setFirstPermission(mActivity, PermissonDialog.STORAGE_PERMISSION, false);
                } else {
                    ToastUtils.show(mActivity, "获取音视频权限被拒绝,请到设置里去开启");
                }
                PermissionUtils.requestPermissions(mActivity, PERMISSION_STORAGE, requestCode);
            }
        }
        return checkResult;
    }

    /**
     * 拍照和相册权限
     *
     * @param mActivity
     * @param requestCode
     * @return
     */
    public static boolean checkPermissionCamera(Activity mActivity, int requestCode) {
        boolean checkResult;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            checkResult = PermissionUtils.checkPermissionsGroup(mActivity, PERMISSION_IMAGE_CAMERA_33);
            if (!checkResult) {
                if (SharedPreferenceUtils.isFirstPermission(mActivity, PermissonDialog.CAMERA_PERMISSION)) {
                    PermissonDialog permissonDialog = PermissonDialog.getInstance(mActivity, PermissonDialog.CAMERA_PERMISSION);
                    permissonDialog.show();
                    SharedPreferenceUtils.setFirstPermission(mActivity, PermissonDialog.CAMERA_PERMISSION, false);
                } else {
                    ToastUtils.show(mActivity, "获取拍摄权限被拒绝,请到设置里去开启");
                }
                PermissionUtils.requestPermissions(mActivity, PERMISSION_IMAGE_CAMERA_33, requestCode);
            }
        } else {
            checkResult = PermissionUtils.checkPermissionsGroup(mActivity, PERMISSION_STORAGE_CAMERA);
            if (!checkResult) {
                if (SharedPreferenceUtils.isFirstPermission(mActivity, PermissonDialog.CAMERA_PERMISSION)) {
                    PermissonDialog permissonDialog = PermissonDialog.getInstance(mActivity, PermissonDialog.CAMERA_PERMISSION);
                    permissonDialog.show();
                    SharedPreferenceUtils.setFirstPermission(mActivity, PermissonDialog.CAMERA_PERMISSION, false);
                } else {
                    ToastUtils.show(mActivity, "获取拍摄权限被拒绝,请到设置里去开启");
                }
                PermissionUtils.requestPermissions(mActivity, PERMISSION_STORAGE_CAMERA, requestCode);
            }
        }
        return checkResult;
    }

    /**
     * 检查多个权限
     * <p>
     * 检查权限
     *
     * @param permissions 权限数组
     * @param context     Context
     * @return true 已经拥有所有check的权限 false存在一个或多个未获得的权限
     */
    public static boolean checkPermissionsGroup(Context context, String[] permissions) {

        for (String permission : permissions) {
            if (!checkPermission(context, permission)) {
                return false;
            }
        }
        return true;
    }

    /**
     * 检查单个权限
     *
     * @param context    Context
     * @param permission 权限
     * @return boolean
     */
    public static boolean checkPermission(Context context, String permission) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.M) {
            return true;
        }

        return ContextCompat.checkSelfPermission(context, permission) == PackageManager.PERMISSION_GRANTED;
    }

    /**
     * 申请权限
     *
     * @param activity    Activity
     * @param permissions 权限数组
     * @param requestCode 请求码
     */
    public static void requestPermissions(Activity activity, String[] permissions, int requestCode) {
        // 先检查是否已经授权
        if (!checkPermissionsGroup(activity, permissions)) {
            ActivityCompat.requestPermissions(activity, permissions, requestCode);
        }
    }


    /**
     * 通过AppOpsManager判断小米手机授权情况
     *
     * @return boolean
     */
    @RequiresApi(api = Build.VERSION_CODES.KITKAT)
    public static boolean checkXiaomi(Context context, String[] opstrArrays) {
        AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService(Context.APP_OPS_SERVICE);
        String packageName = context.getPackageName();
        for (String opstr : opstrArrays) {
            int locationOp = appOpsManager.checkOp(opstr, Binder.getCallingUid(), packageName);
            if (locationOp == AppOpsManager.MODE_IGNORED) {
                return false;
            }
        }

        return true;
    }

    /**
     * 没有权限的提示
     *
     * @param context Context
     * @param tip     对于的提示 {@link #NO_PERMISSION_TIP}
     */
    public static void showNoPermissionTip(Context context, String tip) {
        ToastUtils.show(context, tip, Toast.LENGTH_LONG);
    }

}
